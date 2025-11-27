package com.app.controller;

import com.app.controller.global.Global;
import com.app.model.Estate;
import com.app.model.Ordering;
import com.app.model.enums.EstateCondition;
import com.app.model.enums.OrderingStatus;
import com.app.model.enums.Role;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/orderings")
public class OrderingCont extends Global {

    @GetMapping
    public String orderings(Model model) {
        addAttributes(model);
        List<Ordering> orderings;

        if (getUser().getRole() == Role.USER) {
            orderings = getUser().getOrderingsOwner();
        } else {
            orderings = orderingRepo.findAll();
        }

        orderings.sort(Comparator.comparing(Ordering::getId));
        Collections.reverse(orderings);

        model.addAttribute("orderings", orderings);
        return "orderings";
    }

    @GetMapping("/{id}/rent")
    public String orderingRent(Model model, @PathVariable Long id) {
        addAttributes(model);
        model.addAttribute("ordering", orderingRepo.getReferenceById(id));
        return "ordering_rent";
    }

    @GetMapping("/{id}/sell")
    public String orderingSold(Model model, @PathVariable Long id) {
        addAttributes(model);
        model.addAttribute("ordering", orderingRepo.getReferenceById(id));
        return "ordering_sell";
    }

    @GetMapping("/{id}/confirmed")
    public String confirmed(@PathVariable Long id) {
        Ordering ordering = orderingRepo.getReferenceById(id);
        ordering.setStatus(OrderingStatus.CONFIRMED);
        ordering.setManager(getUser());
        orderingRepo.save(ordering);

        Estate estate = ordering.getEstate();
        switch (estate.getStatus()) {
            case RENT -> estate.setCondition(EstateCondition.RENTED);
            case SELL -> estate.setCondition(EstateCondition.SOLD);
        }
        estateRepo.save(estate);

        return "redirect:/orderings";
    }

    @GetMapping("/{id}/rejected")
    public String rejected(@PathVariable Long id) {
        Ordering ordering = orderingRepo.getReferenceById(id);
        ordering.setStatus(OrderingStatus.REJECTED);
        ordering.setManager(getUser());
        orderingRepo.save(ordering);
        return "redirect:/orderings";
    }

    @GetMapping("/{id}/checkout")
    public String active(@PathVariable Long id) {
        Ordering ordering = orderingRepo.getReferenceById(id);
        ordering.setStatus(OrderingStatus.CHECKOUT);
        orderingRepo.save(ordering);

        Estate estate = ordering.getEstate();
        estate.setCondition(EstateCondition.ACTIVE);
        estateRepo.save(estate);
        return "redirect:/orderings";
    }

}
