package re.demo1.Session01.Bai03;

import org.springframework.stereotype.Repository;

@Repository
public class UserAccountRepositoryImpl implements UserAccountRepository {
    @Override
    public boolean deductBalance(String userId, double amount) {
        // Ở đây bạn có thể thêm logic kiểm tra số dư thực tế
        // Tạm thời trả về true để giả định khách luôn đủ tiền
        System.out.println("Da tru " + amount + " tu tai khoan: " + userId);
        return true;
    }
}