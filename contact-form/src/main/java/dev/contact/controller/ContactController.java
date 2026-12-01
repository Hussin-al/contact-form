package dev.contact.controller;

import dev.contact.dto.ContactForm;
import dev.contact.service.ContactService;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Hidden // Thymeleaf-Controller nicht in Swagger anzeigen
@Controller
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String form(Model model) {
        model.addAttribute("contactForm", new ContactForm());
        return "contact";
    }

    @PostMapping("/contact")
    public String submit(@Valid @ModelAttribute("contactForm") ContactForm form,
                         BindingResult result,
                         RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "contact";
        }
        service.save(form);
        redirect.addFlashAttribute("success", "Danke! Deine Nachricht wurde gesendet.");
        return "redirect:/";
    }

    @GetMapping("/messages")
    public String list(Model model) {
        model.addAttribute("messages", service.findAll());
        return "messages";
    }
}
