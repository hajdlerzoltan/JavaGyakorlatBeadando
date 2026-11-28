
package org.example.demo.controller;

import org.example.demo.service.StatisztikaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisztikaController {

    private final StatisztikaService statisztikaService;

    public StatisztikaController(StatisztikaService statisztikaService) {
        this.statisztikaService = statisztikaService;
    }

    @GetMapping("/grafikonok")
    public String grafikonok(Model model) {

        model.addAttribute("megyeStatisztika",
                statisztikaService.getMegyeStatisztika());

        model.addAttribute("regioStatisztika",
                statisztikaService.getRegioStatisztika());

        model.addAttribute("evStatisztika",
                statisztikaService.getEvStatisztika());

        return "grafikonok";
    }
}
