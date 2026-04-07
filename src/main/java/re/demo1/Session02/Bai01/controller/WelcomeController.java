package re.demo1.Session02.Bai01.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class WelcomeController {

    @RequestMapping("/welcome")
    public String welcomePage(Model model) {
        // Gửi dữ liệu sang View
        model.addAttribute("employeeName", "Nguyễn Tùng Dương");
        // Trả về tên View (ViewResolver sẽ tự thêm tiền tố/hậu tố)
        return "welcome";
    }
}