package com.example.Artifact.controller;

import com.example.Artifact.entity.User;
import com.example.Artifact.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserService userService;


    @GetMapping("/")
    public String index(Model model) {

        if (!model.containsAttribute("user")) {
            model.addAttribute("user", new User());
        }

        model.addAttribute("listUsers", userService.getAllUsers());
        return "index"; // View engine sẽ tìm file templates/index.html để hiển thị
    }


    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") User user, RedirectAttributes redirectAttributes) {
        try {
            boolean isUpdate = (user.getId() != null);


            userService.saveUser(user);


            String successMsg = isUpdate ? "User updated successfully" : "User created successfully";
            redirectAttributes.addFlashAttribute("successMessage", successMsg);

        } catch (Exception e) {

            String errorPrefix = (user.getId() == null) ? "Error while creating User: " : "Error while updating User: ";
            redirectAttributes.addFlashAttribute("errorMessage", errorPrefix + e.getMessage());


            redirectAttributes.addFlashAttribute("user", user);
        }


        return "redirect:/";
    }


    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        User userToEdit = userService.getUserById(id);
        if (userToEdit != null) {

            model.addAttribute("user", userToEdit);
        }

        model.addAttribute("listUsers", userService.getAllUsers());
        return "index"; // Trả về cùng một trang index
    }


    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        userService.deleteUser(id);
        redirectAttributes.addFlashAttribute("successMessage", "User deleted successfully");
        return "redirect:/";
    }


    @GetMapping("/search")
    public String searchUser(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<User> searchResults = userService.searchUsers(keyword);

        model.addAttribute("listUsers", searchResults);
        model.addAttribute("user", new User()); // Vẫn giữ form nhập liệu trống
        model.addAttribute("keyword", keyword); // Giữ lại từ khóa trên ô tìm kiếm

        return "index";
    }
}