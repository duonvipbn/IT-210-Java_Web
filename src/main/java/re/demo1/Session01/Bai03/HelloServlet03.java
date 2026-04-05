package re.demo1.Session01.Bai03;

import org.springframework.web.context.support.WebApplicationContextUtils;
import org.springframework.context.ApplicationContext;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "HelloServlet03", value = "/hello-servlet-03")
public class HelloServlet03 extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        ApplicationContext context = WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext());
        OrderFoodService service = context.getBean(OrderFoodService.class);

        // Test trường hợp lỗi (Mì xào bò hết hàng theo logic trong Repo)
        String result = service.processOrder("Dương_B24DTCN207", "Mi xao bo", 35000);

        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().println(result);
    }
}


//Định nghĩa dữ liệu (Input/Output)
//Input:
//
//userId: ID của khách hàng đang ngồi tại máy.
//
//foodName: Tên món ăn khách muốn gọi (ví dụ: "Mì xào bò").
//
//price: Giá tiền của món ăn.
//
//        Output:
//
//Thông báo thành công: "Đặt món thành công! Món ăn đang được chế biến."
//
//Thông báo lỗi: "Hết hàng trong kho" hoặc "Số dư tài khoản không đủ".
//
//        2. Thiết kế các bước xử lý Logic
//Các bước thực hiện tuần tự trong OrderFoodService:
//
//Tiếp nhận yêu cầu: Nhận thông tin userId và foodName.
//
//Kiểm tra kho (Inventory Check): Gọi InventoryRepository để kiểm tra món ăn còn hàng hay không.
//
//Nếu số lượng = 0: Trả về lỗi "Hết hàng".
//
//Nếu còn hàng: Chuyển sang bước 3.
//
//Kiểm tra tài khoản (User Account Check): Gọi UserAccountRepository để kiểm tra số dư của userId.
//
//Nếu số dư < giá món ăn: Trả về lỗi "Không đủ tiền".
//
//Nếu đủ tiền: Thực hiện trừ tiền và chuyển sang bước 4.
//
//Hoàn tất: Trừ 1 suất trong kho, xác nhận đơn hàng và trả về thông báo thành công.