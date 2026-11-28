
package org.example.demo.controller;

import org.example.demo.entity.User;
import org.example.demo.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.example.demo.service.MessageService;
import org.example.demo.service.SzeleromuService;

import java.security.Principal;
import java.time.format.DateTimeFormatter;

@Controller
public class Controller1 {

    private final UserRepository userRepository;
    private final MessageService messageService;
    private final SzeleromuService szeleromuService;

    public Controller1(UserRepository userRepository,
                       MessageService messageService,
                       SzeleromuService szeleromuService) {

        this.userRepository = userRepository;
        this.messageService = messageService;
        this.szeleromuService = szeleromuService;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/user")
    public String userPage(Principal principal, Model model) {

        User user = userRepository
                .findByUsername(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "A felhasználó nem található!"
                ));

        model.addAttribute("username", user.getUsername());

        model.addAttribute("fullName",
                user.getFullName() != null
                        ? user.getFullName()
                        : "Nincs megadva");

        model.addAttribute("email",
                user.getEmail() != null
                        ? user.getEmail()
                        : "Nincs megadva");

        model.addAttribute("role", user.getRole());

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy.MM.dd. HH:mm");

        model.addAttribute("createdAt",
                user.getCreatedAt() != null
                        ? user.getCreatedAt().format(formatter)
                        : "Nem ismert");

        return "user";
    }

    @GetMapping("/admin")
    public String adminPage(Model model) {

        model.addAttribute("messageCount",
                messageService.getMessageCount());

        model.addAttribute("toronyCount",
                szeleromuService.getToronyCount());

        return "admin";
    }
}
