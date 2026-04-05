package re.demo1.Session01.Bai03;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderFoodService {
    // Tiêm các phụ thuộc thông qua Interface (DI)
    private final InventoryRepository inventoryRepo;
    private final UserAccountRepository userRepo;

    @Autowired
    public OrderFoodService(InventoryRepository inventoryRepo, UserAccountRepository userRepo) {
        this.inventoryRepo = inventoryRepo;
        this.userRepo = userRepo;
    }

    public String processOrder(String userId, String foodName, double price) {
        // Bước 1: Kiểm tra kho
        if (!inventoryRepo.checkStock(foodName)) {
            return "Lỗi: Món " + foodName + " đã hết hàng!";
        }

        // Bước 2: Kiểm tra và trừ tiền
        if (!userRepo.deductBalance(userId, price)) {
            return "Lỗi: Tài khoản của người dùng " + userId + " không đủ số dư!";
        }

        // Bước 3: Thành công
        return "Đặt món [" + foodName + "] thành công cho User: " + userId;
    }
}