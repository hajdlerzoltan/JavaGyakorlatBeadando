
package org.example.demo.controller;

import org.example.demo.service.SzeleromuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class SzeleromuController {

    private final SzeleromuService szeleromuService;

    public SzeleromuController(SzeleromuService szeleromuService) {
        this.szeleromuService = szeleromuService;
    }

    @GetMapping("/adatbazis")
    public String adatbazis(Model model) {

        model.addAttribute("tornyok",
                szeleromuService.getAllTornyok());

        model.addAttribute("megyeCount",
                szeleromuService.getMegyeCount());

        model.addAttribute("helyszinCount",
                szeleromuService.getHelyszinCount());

        model.addAttribute("toronyCount",
                szeleromuService.getToronyCount());

        return "adatbazis";
    }
}
