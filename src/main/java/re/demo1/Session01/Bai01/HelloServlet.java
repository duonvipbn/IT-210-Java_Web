package re.demo1.Session01.Bai01;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "HelloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PaymentGateway gateway = new InternalPaymentGateway();
        RechargeService service = new RechargeService(gateway);

        service.processRecharge("user1", 100);

        response.getWriter().println("Da thuc hien nap tien! Kiem tra Console de xem chi tiet.");
    }
}

//Giải thích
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