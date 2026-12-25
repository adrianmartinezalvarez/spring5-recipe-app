package guru.springframework;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
class PortionCalculatorController {
    private final PortionCalculator service;

    PortionCalculatorController(PortionCalculator service) {
        this.service = service;
    }

    @GetMapping("/")
    String index(@RequestParam(defaultValue = "2") int servings, Model model) {
        model.addAttribute("servings", servings);
        try {
            model.addAttribute("ingredients", service.scale(servings));
        } catch (IllegalArgumentException invalid) {
            model.addAttribute("error", invalid.getMessage());
        }
        return "index";
    }
}
