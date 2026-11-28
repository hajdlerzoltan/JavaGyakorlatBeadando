
package org.example.demo.controller;

import org.example.demo.entity.User;
import org.example.demo.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Locale;
import java.nio.charset.StandardCharsets;

@Controller
public class Controller2 {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public Controller2(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam(defaultValue = "") String fullName,
            @RequestParam(defaultValue = "") String username,
            @RequestParam(defaultValue = "") String email,
            @RequestParam(defaultValue = "") String password,
            @RequestParam(defaultValue = "") String confirmPassword,
            Model model) {

        fullName = fullName.trim();
        username = username.trim();
        email = email.trim().toLowerCase(Locale.ROOT);

        // A megadott adatok megőrzése hiba esetén
        model.addAttribute("fullName", fullName);
        model.addAttribute("username", username);
        model.addAttribute("email", email);

        // Kötelező mezők ellenőrzése
        if (fullName.isBlank() || username.isBlank()
                || email.isBlank() || password.isBlank()
                || confirmPassword.isBlank()) {

            model.addAttribute("error",
                    "Minden mező kitöltése kötelező!");
            return "register";
        }

        // Teljes név ellenőrzése
        if (fullName.length() > 100) {
            model.addAttribute("error",
                    "A teljes név legfeljebb 100 karakter lehet!");
            return "register";
        }

        // Felhasználónév ellenőrzése
        if (username.length() < 3 || username.length() > 30) {
            model.addAttribute("error",
                    "A felhasználónév 3-30 karakter hosszú lehet!");
            return "register";
        }

        // E-mail-cím formátumának ellenőrzése
        if (email.length() > 254
                || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            model.addAttribute("error",
                    "Érvénytelen e-mail-cím!");
            return "register";
        }

        // Jelszó hosszának ellenőrzése
        if (password.length() < 8) {
            model.addAttribute("error",
                    "A jelszónak legalább 8 karakterből kell állnia!");
            return "register";
        }

        // BCrypt hosszkorlát ellenőrzése
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            model.addAttribute("error",
                    "A megadott jelszó túl hosszú!");
            return "register";
        }

        // A két jelszó egyezésének ellenőrzése
        if (!password.equals(confirmPassword)) {
            model.addAttribute("error",
                    "A két megadott jelszó nem egyezik!");
            return "register";
        }

        // Felhasználónév foglaltságának ellenőrzése
        if (userRepository.findByUsername(username).isPresent()) {
            model.addAttribute("error",
                    "Ez a felhasználónév már foglalt!");
            return "register";
        }

        // E-mail-cím foglaltságának ellenőrzése
        if (userRepository.existsByEmailIgnoreCase(email)) {
            model.addAttribute("error",
                    "Ez az e-mail-cím már foglalt!");
            return "register";
        }

        // Új felhasználó létrehozása
        User user = new User(
                username,
                passwordEncoder.encode(password),
                "USER",
                fullName,
                email
        );

        // Felhasználó mentése az adatbázisba
        try {
            userRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error",
                    "A regisztráció nem sikerült. "
                            + "A felhasználónév vagy az e-mail-cím már foglalt lehet!");
            return "register";
        }

        return "redirect:/login?registered";
    }
}
