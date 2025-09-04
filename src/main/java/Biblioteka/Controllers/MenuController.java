package Biblioteka.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MenuController {

    @GetMapping("/menu")
    public String menu() {
        return "Menu/menu";
    }

    @GetMapping("/credits")
    public String credits() {
        return "Menu/credits";
    }
}
