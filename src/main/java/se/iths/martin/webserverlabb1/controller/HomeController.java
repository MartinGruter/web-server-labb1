package se.iths.martin.webserverlabb1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import se.iths.martin.webserverlabb1.service.GeminiService;

@Controller
@RequestMapping("/")
public class HomeController {

    private final GeminiService geminiService;

    public HomeController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }


    @GetMapping
    public String home() {
        return "home";
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt, Model model) {
        model.addAttribute("answer", geminiService.geminiAnswer(prompt));
        return "home";
    }
}
