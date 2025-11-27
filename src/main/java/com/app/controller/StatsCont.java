package com.app.controller;

import com.app.controller.global.Global;
import com.app.model.Estate;
import com.app.model.User;
import com.app.model.enums.EstateCondition;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/stats")
@RequiredArgsConstructor
public class StatsCont extends Global {

    @GetMapping
    public String Statistics(Model model) {
        addAttributes(model);

        User user = getUser();

        switch (user.getRole()) {
            case MANAGER -> model.addAttribute("orderings", user.getOrderingsManager());
            case ADMIN -> {
                List<EstateCondition> conditions = List.of(EstateCondition.values());

                List<String> conditionsNames = new ArrayList<>();
                List<Integer> conditionsValues = new ArrayList<>();

                for (EstateCondition i : conditions) {
                    conditionsNames.add(i.getName());
                    conditionsValues.add(estateRepo.findAllByCondition(i).size());
                }

                model.addAttribute("conditionsNames", conditionsNames);
                model.addAttribute("conditionsValues", conditionsValues);

                List<Estate> estates = estateRepo.findAll();

                estates.sort(Comparator.comparing(Estate::getIncome));
                Collections.reverse(estates);

                List<String> estatesNames = new ArrayList<>();
                List<Float> estatesValues = new ArrayList<>();

                for (int i = 0; i < estates.size(); i++) {
                    if (i == 5) break;
                    estatesNames.add(estates.get(i).getName());
                    estatesValues.add(estates.get(i).getIncome());
                }

                model.addAttribute("estatesNames", estatesNames);
                model.addAttribute("estatesValues", estatesValues);

            }
        }

        return "stats";
    }
}
