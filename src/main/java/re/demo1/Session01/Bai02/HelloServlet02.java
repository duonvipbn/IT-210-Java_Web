package re.demo1.Session01.Bai02;

import org.springframework.web.context.support.WebApplicationContextUtils;
import org.springframework.context.ApplicationContext;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "HelloServlet02", value = "/hello-servlet-02")
public class HelloServlet02 extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        ApplicationContext context = WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext());

        // Mo phong may 01 dang nhap
        PlaySession session1 = context.getBean(PlaySession.class);
        session1.setMachineId("May_01");
        session1.addTime(60);

        // Mo phong may 02 dang nhap (se la doi tuong khac biet hoan toan)
        PlaySession session2 = context.getBean(PlaySession.class);
        session2.setMachineId("May_02");
        session2.addTime(30);

        response.getWriter().println("He thong Cyber da tach biet phien choi. Xem console de kiem tra log!");
    }
}

//Giải thích (Giữ nguyên theo yêu cầu)
//Trong code ban đầu:
//
//        this.gateway = new InternalPaymentGateway();
//
//Trong lớp RechargeService, việc tự khởi tạo InternalPaymentGateway làm cho lớp này phụ thuộc trực tiếp vào một implementation cụ thể.
//
//Điều này vi phạm nguyên lý IoC (Inversion of Control) vì:
//
//Dependency không được truyền từ bên ngoài vào
//
//Class tự kiểm soát việc tạo đối tượng → không đảo ngược điều khiển
//
//Hậu quả:
//
//Tạo ra phụ thuộc chặt (tight coupling)
//
//Khó mở rộng khi thêm cổng thanh toán mới (Momo, ZaloPay)
//
//Phải sửa code cũ → vi phạm nguyên lý Open/Closed
//
//Khó kiểm thử (không thể mock)
//
//Giải pháp:
//
//Áp dụng Dependency Injection
//
//Truyền PaymentGateway từ bên ngoài vào