package id.ac.cwe.portofolio.controller;

import id.ac.cwe.portofolio.service.PortfolioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    private final PortfolioService portfolioService;

    public PageController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("profile", portfolioService.getProfile());
        model.addAttribute("skills", portfolioService.getAllSkills());
        model.addAttribute("projects", portfolioService.getAllProjects());
        return "index";
    }
}
