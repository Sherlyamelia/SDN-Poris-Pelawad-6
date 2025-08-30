package web.sekolah.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import web.sekolah.model.User;
import web.sekolah.service.UserService;

@Controller
@RequestMapping("/admin/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Menampilkan daftar user guru untuk diverifikasi
    @GetMapping("/verifikasi-guru")
    public String listUsers(Model model) {
        model.addAttribute("userList", userService.getAllUsers());
        return "admin/user/verifikasi-guru";
    }

    // Form tambah user guru
    @GetMapping("/tambah-user")
    public String createUserForm(Model model) {
        model.addAttribute("tambahUser", new User());
        return "admin/user/tambah-user";
    }

    // Proses simpan user guru (role & password default akan diset di service)
    @PostMapping("/simpan")
    public String saveUser(@ModelAttribute("user") User user) {
        userService.createGuruByAdmin(user);
        return "redirect:/admin/user/verifikasi-guru";
    }

    // Form edit user guru
    @GetMapping("/edit/{id}")
    public String editUserForm(@PathVariable Long id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "admin/user/tambah-user";
    }

    // Proses update data user guru
    @PostMapping("/update/{id}")
    public String updateUser(@PathVariable Long id, @ModelAttribute("user") User user) {
        userService.updateGuruByAdmin(id, user);
        return "redirect:/admin/user/verifikasi-guru";
    }

    // Hapus user guru
    @GetMapping("/hapus/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/admin/user/verifikasi-guru";
    }
}
