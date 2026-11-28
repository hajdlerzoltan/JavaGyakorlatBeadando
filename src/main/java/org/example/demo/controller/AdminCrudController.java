
package org.example.demo.controller;

import org.example.demo.dto.ToronyForm;
import org.example.demo.service.SzeleromuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.Year;

@Controller
@RequestMapping("/admin/crud")
public class AdminCrudController {

    private final SzeleromuService szeleromuService;

    public AdminCrudController(SzeleromuService szeleromuService) {
        this.szeleromuService = szeleromuService;
    }

    // READ - Összes rekord megjelenítése
    @GetMapping
    public String lista(Model model) {

        model.addAttribute("tornyok",
                szeleromuService.getAllTornyok());

        model.addAttribute("toronyCount",
                szeleromuService.getToronyCount());

        return "crud-list";
    }

    // CREATE - Új rekord űrlapja
    @GetMapping("/uj")
    public String ujTorony(Model model) {

        model.addAttribute("toronyForm", new ToronyForm());

        prepareForm(model, false, null);

        return "crud-form";
    }

    // CREATE - Új rekord mentése
    @PostMapping("/uj")
    public String createTorony(
            @ModelAttribute("toronyForm") ToronyForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {

            model.addAttribute("error",
                    "Ellenőrizd a megadott adatokat!");

            prepareForm(model, false, null);

            return "crud-form";
        }

        try {

            szeleromuService.createTorony(form);

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());

            prepareForm(model, false, null);

            return "crud-form";
        }

        redirectAttributes.addFlashAttribute(
                "success",
                "Az új toronyrekord sikeresen létrejött!"
        );

        return "redirect:/admin/crud";
    }

    // UPDATE - Szerkesztési űrlap megjelenítése
    @GetMapping("/szerkesztes/{id}")
    public String szerkesztes(
            @PathVariable Integer id,
            Model model) {

        model.addAttribute("toronyForm",
                szeleromuService.getToronyForm(id));

        prepareForm(model, true, id);

        return "crud-form";
    }

    // UPDATE - Módosított rekord mentése
    @PostMapping("/szerkesztes/{id}")
    public String updateTorony(
            @PathVariable Integer id,
            @ModelAttribute("toronyForm") ToronyForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {

            model.addAttribute("error",
                    "Ellenőrizd a megadott adatokat!");

            prepareForm(model, true, id);

            return "crud-form";
        }

        try {

            szeleromuService.updateTorony(id, form);

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());

            prepareForm(model, true, id);

            return "crud-form";
        }

        redirectAttributes.addFlashAttribute(
                "success",
                "A toronyrekord sikeresen módosítva!"
        );

        return "redirect:/admin/crud";
    }

    // DELETE - Rekord törlése
    @PostMapping("/torles/{id}")
    public String deleteTorony(
            @PathVariable Integer id,
            RedirectAttributes redirectAttributes) {

        szeleromuService.deleteTorony(id);

        redirectAttributes.addFlashAttribute(
                "success",
                "A toronyrekord sikeresen törölve!"
        );

        return "redirect:/admin/crud";
    }

    // Az űrlap közös adatainak előkészítése
    private void prepareForm(
            Model model,
            boolean editMode,
            Integer id) {

        model.addAttribute("helyszinek",
                szeleromuService.getAllHelyszinek());

        model.addAttribute("editMode", editMode);

        model.addAttribute("toronyId", id);

        model.addAttribute("currentYear",
                Year.now().getValue());
    }
}
