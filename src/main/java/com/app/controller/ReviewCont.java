package com.app.controller;

import com.app.controller.global.Global;
import com.app.model.Review;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/reviews")
public class ReviewCont extends Global {

    @GetMapping
    public String reviews(Model model) {
        addAttributes(model);
        model.addAttribute("reviews", reviewRepo.findAll(Sort.by(Sort.Direction.DESC, "id")));
        return "reviews";
    }

    @PostMapping("/add")
    public String add(@RequestParam String text) {
        reviewRepo.save(new Review(text, getUser()));
        return "redirect:/reviews";
    }

}
