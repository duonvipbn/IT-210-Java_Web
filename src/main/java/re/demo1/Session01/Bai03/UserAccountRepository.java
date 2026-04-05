package re.demo1.Session01.Bai03;

public interface UserAccountRepository {
    boolean deductBalance(String userId, double amount);
}