package Biblioteka.Controllers;

import Biblioteka.Models.Chelovek;
import Biblioteka.Models.Kniga;
import Biblioteka.Services.ChelovekService;
import Biblioteka.Services.KnigaService;
import Biblioteka.Util.KnigaValidator;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/Kniga")
public class KnigaController {

    private final KnigaValidator knigaValidator;
    private final KnigaService knigaService;
    private final ChelovekService chelovekService;

    @Autowired
    public KnigaController(KnigaValidator knigaValidator, KnigaService knigaService, ChelovekService chelovekService) {
        this.knigaValidator = knigaValidator;
        this.knigaService = knigaService;
        this.chelovekService = chelovekService;
    }

    @GetMapping()
    public String showKnigi(Model model,
                            @RequestParam(value = "page", defaultValue = "0") int page,
                            @RequestParam(value = "size",defaultValue = "10") int size,
                            @RequestParam(value = "search", required = false) String search) {

        model.addAttribute("isYearSort", knigaService.getYearSort());

        if (search != null) {
            model.addAttribute("knigi", knigaService.findKnigi(search));
            return "Knizhka/search";
        } else {
            model.addAttribute("knigi", knigaService.getKnigi(page,size));
            return "Knizhka/knigi";
        }
    }

    @PostMapping("/toggle-sort")
    public String toggler(){
        knigaService.toggleSort();
        return "redirect:/Kniga";
    }

    @GetMapping("/{id}")
    public String showKniga(Model model, @PathVariable("id") int id, @ModelAttribute("xxx") Chelovek chelovek) {
        model.addAttribute("kniga", knigaService.getKniga(id));
        Optional<Chelovek> chel = knigaService.showOwner(id);
        if(chel.isPresent()) {
            model.addAttribute("owner", chel.get());
        } else {
            model.addAttribute("owners", chelovekService.getCheloveki());
        }
        return "Knizhka/kniga";
    }

    @GetMapping("/{id}/edit")
    public String showEditKniga(Model model, @PathVariable("id") int id) {
        model.addAttribute("kniga", knigaService.getKniga(id));
        return "Knizhka/editKniga";
    }

    @PatchMapping("/{id}")
    public String updateKniga(@ModelAttribute("kniga") @Valid Kniga kniga, BindingResult br, @PathVariable("id") int id) {
        knigaValidator.validate(kniga, br);
        if(br.hasErrors()) {
            return "Knizhka/editKniga";
        }
        knigaService.updateKniga(id, kniga);
        return "redirect:/Kniga";
    }

    @GetMapping("/add")
    public String addKniga(Model model) {
        model.addAttribute("kniga", new Kniga());
        return "Knizhka/addKniga";
    }

    @PostMapping
    public String saveKniga(Model model, @ModelAttribute("kniga") @Valid Kniga kniga, BindingResult br) {
        knigaValidator.validate(kniga, br);
        if(br.hasErrors()) {
            return "Knizhka/addKniga";
        }
        knigaService.addKniga(kniga);
        return "redirect:/Kniga";
    }

    @DeleteMapping("/{id}")
    public String deleteKniga(@PathVariable("id") int id) {
        knigaService.deleteKniga(id);
        return "redirect:/Kniga";
    }

    @PatchMapping("/{id}/change")
    public String changeKniga(@PathVariable("id") int id, @ModelAttribute("xxx") Chelovek chelovek) {
        knigaService.change(id, chelovek);
        return "redirect:/Kniga";
    }


    @PatchMapping("/{id}/release")
    public String releaseKniga(@PathVariable("id") int id ) {
        knigaService.release(id);
        return "redirect:/Kniga";
    }

}
