package org.example.it210_project.controller;

import jakarta.servlet.http.HttpSession;
import org.example.it210_project.model.User;
import org.example.it210_project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    @Autowired private UserService userService;

    @GetMapping("/login")
    public String loginPage() { return "auth/login"; }

    // LOGIC: Xử lý đăng nhập và phân quyền (Case 2)
    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, @RequestParam String password,
                              HttpSession session, Model model) {
        return userService.login(username, password)
                .map(user -> {
                    session.setAttribute("user", user); // Lưu user vào session

                    // Kiểm tra Role để điều hướng
                    if (user.getRole() == User.Role.ADMIN) {
                        return "redirect:/admin/movies";
                    } else if (user.getRole() == User.Role.STAFF) {
                        return "redirect:/staff/counter"; // ĐƯỜNG DẪN CHO NHÂN VIÊN
                    } else {
                        return "redirect:/profile";
                    }
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Sai tài khoản hoặc mật khẩu!");
                    return "auth/login";
                });
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "auth/register";
    }

    // LOGIC: Lưu người dùng mới vào DB (Case 1)
    @PostMapping("/register")
    public String handleRegister(@ModelAttribute User user) {
        user.setRole(User.Role.CUSTOMER); // Mặc định là khách hàng
        userService.register(user);
        return "redirect:/login";
    }
}