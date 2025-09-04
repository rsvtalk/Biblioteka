package Biblioteka.Controllers;

import Biblioteka.Models.Chelovek;
import Biblioteka.Services.ChelovekService;
import Biblioteka.Services.KnigaService;
import Biblioteka.Util.ChelovekValidator;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/chelovek")
public class ChelovekController {

    private final ChelovekValidator chelovekValidator;
    private final ChelovekService chelovekService;
    private final KnigaService knigaService;


    @Autowired
    public ChelovekController(ChelovekValidator chelovekValidator, ChelovekService chelovekService, KnigaService knigaService) {
        this.chelovekValidator = chelovekValidator;
        this.chelovekService = chelovekService;
        this.knigaService = knigaService;
    }

    @GetMapping("")
    public String showAllChelovek(Model model,
                                  @RequestParam(value = "search" , required = false) String search,
                                  @RequestParam(value = "page", defaultValue = "0") int page,
                                  @RequestParam(value = "size", defaultValue = "10") int size) {
        if(search != null) {
            model.addAttribute("search", search);
            model.addAttribute("chel", chelovekService.searchChelovekiByFio(search));
            return "Chel/search";
        } else {
            model.addAttribute("chel", chelovekService.getCheloveki(page, size));
            return "Chel/cheloveki";
        }
    }

    @GetMapping("/{id}")
    public String showChelovek(Model model, @PathVariable("id") int id) {
        model.addAttribute("chel", chelovekService.getChelovek(id));
        model.addAttribute("knigi", knigaService.showKnigi(id));
        return "Chel/chelovek";
    }

    @GetMapping("/add")
    public String addChelovek(Model model) {
        model.addAttribute("chel", new Chelovek());
        return "Chel/addChelovek";
    }

    @PostMapping()
    public String dobavlenie(@ModelAttribute("chel") @Valid Chelovek chelovek, BindingResult br) {
        chelovekValidator.validate(chelovek, br);
        if (br.hasErrors()) {
            return "Chel/addChelovek";
        }
        chelovekService.addChelovek(chelovek);
        return "redirect:/chelovek";
    }

    @GetMapping("/{id}/edit")
    public String editChelovek(Model model, @PathVariable("id") int id) {
        model.addAttribute("chel", chelovekService.getChelovek(id));
        return "Chel/editChelovek";
    }

    @PatchMapping("/{id}")
    public String updating(@ModelAttribute("chel") @Valid Chelovek chelovek, BindingResult br, @PathVariable("id") int id) {
        chelovekValidator.validate(chelovek, br);
        if (br.hasErrors()) {
            return "Chel/editChelovek";
        }
        chelovekService.updateChelovek(id, chelovek);
        return "redirect:/chelovek";
    }

    @DeleteMapping("/{id}")
    public String deleting(@PathVariable("id") int id) {
        chelovekService.deleteChelovek(id);
        return "redirect:/chelovek";
    }



}
