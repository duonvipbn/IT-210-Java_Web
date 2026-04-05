package re.demo1.Session01.Bai01;

public class InternalPaymentGateway implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán nội bộ: " + amount);
    }
}