
package org.example.demo.controller;

import org.example.demo.service.MessageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ContactController {

    private final MessageService messageService;

    public ContactController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/kapcsolat")
    public String contactPage() {
        return "contact";
    }

    @PostMapping("/kapcsolat")
    public String sendMessage(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "") String email,
            @RequestParam(defaultValue = "") String subject,
            @RequestParam(defaultValue = "") String content,
            Model model) {

        name = name.trim();
        email = email.trim();
        subject = subject.trim();
        content = content.trim();

        model.addAttribute("name", name);
        model.addAttribute("email", email);
        model.addAttribute("subject", subject);
        model.addAttribute("content", content);

        if (name.isBlank() || email.isBlank()
                || subject.isBlank() || content.isBlank()) {

            model.addAttribute("error",
                    "Minden mező kitöltése kötelező!");

            return "contact";
        }

        if (name.length() > 100) {
            model.addAttribute("error",
                    "A név legfeljebb 100 karakter lehet!");

            return "contact";
        }

        if (email.length() > 254
                || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            model.addAttribute("error",
                    "Érvényes e-mail-címet adj meg!");

            return "contact";
        }

        if (subject.length() > 150) {
            model.addAttribute("error",
                    "A tárgy legfeljebb 150 karakter lehet!");

            return "contact";
        }

        if (content.length() > 3000) {
            model.addAttribute("error",
                    "Az üzenet legfeljebb 3000 karakter lehet!");

            return "contact";
        }

        messageService.saveMessage(
                name,
                email,
                subject,
                content
        );

        return "redirect:/kapcsolat?success";
    }
}
