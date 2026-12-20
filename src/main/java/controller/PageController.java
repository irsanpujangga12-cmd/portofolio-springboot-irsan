package controller;

import service.PortfolioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    private final PortfolioService service;

    public PageController(PortfolioService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("profile", service.getProfile());
        model.addAttribute("skills", service.getSkills());
        model.addAttribute("projects", service.getAllProjects());
        model.addAttribute("certificates", service.getCertificates());
        return "index";
    }
}