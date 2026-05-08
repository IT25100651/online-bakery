package com.onlinebakery.bakery.controller;

import com.onlinebakery.bakery.entity.Cake;
import com.onlinebakery.bakery.repository.CakeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CakeController {

    @Autowired
    private CakeRepository cakeRepository;

    @GetMapping("/add-cake")
    public String addCakePage() {
        return "add-cake";
    }

    @PostMapping("/save-cake")
    public String saveCake(@ModelAttribute Cake cake) {

        cakeRepository.save(cake);

        return "redirect:/cakes";
    }

    @GetMapping("/cakes")
    public String showCakes(Model model) {

        model.addAttribute("cakes", cakeRepository.findAll());

        return "cakes";
    }
}