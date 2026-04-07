//PHẦN 1: PHÂN TÍCH LOGIC (GIẢI THÍCH TỪNG CÁI)
//1. Lỗi tại MyWebAppInitializer.java (Servlet Mapping)
//Tại sao /api/* gây lỗi 404?
//
//Trong Spring MVC, DispatcherServlet đóng vai trò là "Cổng chính" (Front Controller). Khi bạn cấu hình mapping là /api/*, bạn đang ra lệnh cho Tomcat rằng: "Chỉ những yêu cầu nào bắt đầu bằng /api/ mới được phép đi qua cổng này vào Spring."
//
//Thực tế: Khi người dùng truy cập /welcome, nó không bắt đầu bằng /api/. Vì vậy, Tomcat không tìm thấy ai xử lý URL này và trả về 404 Not Found.
//
//DispatcherServlet đang nghe gì? Nó chỉ nghe các URL như: /api/login, /api/welcome, /api/test, v.v.
//
//2. Lỗi tại WebConfig.java (Component Scan)
//Hậu quả của @ComponentScan(basePackages = "com.demo.service"):
//
//Annotation này giống như một cái máy quét. Với cấu hình này, Spring chỉ đi vào folder service để tìm kiếm các hạt đậu (Beans).
//
//Vị trí tìm thấy: Các lớp có đánh dấu @Service.
//
//Vị trí không tìm thấy: Toàn bộ các lớp trong package controller, dao, bao gồm cả WelcomeController.
//
//Kết quả: Spring MVC không hề biết sự tồn tại của WelcomeController. Khi có request đến, nó lục tung "tủ chứa" của nó lên mà không thấy Handler nào khớp với /welcome.
//
//3. Tổng hợp logic
//Ứng dụng có chạy không nếu chỉ sửa lỗi 1? KHÔNG.
//
//Tại sao? Nếu bạn sửa mapping thành /, request /welcome sẽ đi qua được "Cổng chính". Tuy nhiên, sau khi vào bên trong, DispatcherServlet hỏi "Máy quét" (Bean Factory): "Có Controller nào nhận xử lý /welcome không?". Vì lỗi số 2 (quét sai package), máy quét trả lời: "Không thấy ai cả". Luồng xử lý bị chết tại đây, ứng dụng vẫn trả về 404 hoặc lỗi trắng trang.

package re.demo1.Session02.Bai01;

import Session02.Bai01.config.WebConfig;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        // Trỏ chính xác đến file WebConfig trong package con config
        return new Class[] { WebConfig.class };
    }

    @Override
    protected String[] getServletMappings() {
        // SỬA LỖI 1: Để dấu "/" để DispatcherServlet nhận mọi request
        return new String[] { "/" };
    }
}