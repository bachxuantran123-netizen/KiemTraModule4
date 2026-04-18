package com.example.appspringboot.controllers.admin;

import com.example.appspringboot.entities.Promotion;
import com.example.appspringboot.services.IPromotionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/promotions")
public class PromotionController {

    @Autowired
    private IPromotionService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("promotions", service.findAll());
        return "admin/promotions/index"; // Sẽ tạo file HTML này [cite: 24]
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("promotion", new Promotion());
        return "admin/promotions/create"; // [cite: 28]
    }

    @PostMapping("/create")
    public String save(@Valid @ModelAttribute Promotion promotion, BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) return "admin/promotions/create"; //
        try {
            service.save(promotion);
            ra.addFlashAttribute("message", "Thêm mới thành công!");
            return "redirect:/admin/promotions";
        } catch (Exception e) {
            result.rejectValue("endDate", "error.promotion", e.getMessage());
            return "admin/promotions/create";
        }
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id) {
        service.delete(id);
        return "redirect:/admin/promotions"; // [cite: 62]
    }
}
