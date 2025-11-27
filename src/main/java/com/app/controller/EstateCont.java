package com.app.controller;

import com.app.controller.global.Global;
import com.app.model.Estate;
import com.app.model.EstateImg;
import com.app.model.Ordering;
import com.app.model.enums.*;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/estates")
public class EstateCont extends Global {

    @GetMapping
    public String estates(Model model) {
        addAttributes(model);

        if (getUser() == null) {
            model.addAttribute("estates", estateRepo.findAllByCondition(EstateCondition.ACTIVE, Sort.by(Sort.Direction.DESC, "id")));
        } else {
            if (getUser().getRole() == Role.USER) {
                model.addAttribute("estates", estateRepo.findAllByCondition(EstateCondition.ACTIVE, Sort.by(Sort.Direction.DESC, "id")));
            } else {
                model.addAttribute("estates", estateRepo.findAll(Sort.by(Sort.Direction.DESC, "id")));
            }
        }
        return "estates";
    }

    @GetMapping("/filter")
    public String filter(
            Model model, @RequestParam(defaultValue = "") String name, @RequestParam(defaultValue = "") String address,
            @RequestParam(defaultValue = "0") int roomMin, @RequestParam(defaultValue = "0") int roomMax,
            @RequestParam(defaultValue = "0") int seatMin, @RequestParam(defaultValue = "0") int seatMax,
            @RequestParam(defaultValue = "0") float priceMin, @RequestParam(defaultValue = "0") float priceMax,
            @RequestParam EstateStatus status
    ) {
        addAttributes(model);
        model.addAttribute("name", name);
        model.addAttribute("address", address);

        List<Estate> estates;

        if (getUser().getRole() == Role.USER) {
            estates = estateRepo.findAllByNameContainingAndAddressContainingAndStatusAndCondition(name, address, status, EstateCondition.ACTIVE, Sort.by(Sort.Direction.DESC, "id"));
        } else {
            estates = estateRepo.findAllByNameContainingAndAddressContainingAndStatus(name, address, status, Sort.by(Sort.Direction.DESC, "id"));
        }

        if (roomMin != 0) {
            model.addAttribute("roomMin", roomMin);
            estates = estates.stream().filter(estate -> estate.getRoom() >= roomMin).toList();
        }
        if (roomMax != 0) {
            model.addAttribute("roomMax", roomMax);
            estates = estates.stream().filter(estate -> estate.getRoom() <= roomMax).toList();
        }

        if (seatMin != 0) {
            model.addAttribute("seatMin", seatMin);
            estates = estates.stream().filter(estate -> estate.getSeat() >= seatMin).toList();
        }
        if (seatMax != 0) {
            model.addAttribute("seatMax", seatMax);
            estates = estates.stream().filter(estate -> estate.getSeat() <= seatMax).toList();
        }

        if (priceMin != 0) {
            model.addAttribute("priceMin", priceMin);
            estates = estates.stream().filter(estate -> estate.getPrice() >= priceMin).toList();
        }
        if (priceMax != 0) {
            model.addAttribute("priceMax", priceMax);
            estates = estates.stream().filter(estate -> estate.getPrice() <= priceMax).toList();
        }

        model.addAttribute("estates", estates);

        return "estates";
    }

    @GetMapping("/{id}")
    public String estate(Model model, @PathVariable Long id) {
        addAttributes(model);
        model.addAttribute("estate", estateRepo.getReferenceById(id));
        return "estate";
    }

    @GetMapping("/{id}/ordering/sell")
    public String sell(@PathVariable Long id) {
        orderingRepo.save(new Ordering(estateRepo.getReferenceById(id), getUser()));
        return "redirect:/estates/" + id;
    }

    @PostMapping("/{id}/ordering/rent")
    public String sell(@PathVariable Long id, @RequestParam String date, @RequestParam int days) {
        orderingRepo.save(new Ordering(date, days, estateRepo.getReferenceById(id), getUser()));
        return "redirect:/estates/" + id;
    }

    @GetMapping("/add")
    public String add(Model model) {
        addAttributes(model);
        return "estate_add";
    }

    @PostMapping("/add")
    public String add(
            Model model, @RequestParam String name, @RequestParam int year, @RequestParam int room,
            @RequestParam String address, @RequestParam float price, @RequestParam String tel, @RequestParam int seat,
            @RequestParam EstateCategory category, @RequestParam EstateRepair repair, @RequestParam EstateStatus status,
            @RequestParam String description, @RequestParam MultipartFile img, @RequestParam MultipartFile[] imgs
    ) {
        Estate estate = new Estate(name, year, room, address, price, tel, seat, category, repair, status, description);

        try {
            if (img != null && !Objects.requireNonNull(img.getOriginalFilename()).isEmpty()) {
                estate.setImg(saveFile(img, "estate"));
            } else throw new IOException();
        } catch (IOException e) {
            estateRepo.deleteById(estate.getId());
            model.addAttribute("message", "Некорректное изображение");
            addAttributes(model);
            return "estate_add";
        }

        estate = estateRepo.save(estate);

        try {
            for (MultipartFile i : imgs) {
                if (i != null && !Objects.requireNonNull(i.getOriginalFilename()).isEmpty()) {
                    estateImgRepo.save(new EstateImg(saveFile(i, "estate"), estate));
                }
            }
        } catch (IOException e) {
            estateRepo.deleteById(estate.getId());
            model.addAttribute("message", "Некорректное изображение");
            addAttributes(model);
            return "estate_add";
        }


        return "redirect:/estates/" + estate.getId();
    }

    @GetMapping("/{id}/update")
    public String update(Model model, @PathVariable Long id) {
        addAttributes(model);
        model.addAttribute("estate", estateRepo.getReferenceById(id));
        return "estate_update";
    }

    @PostMapping("/{id}/update")
    public String update(
            Model model, @RequestParam String name, @RequestParam int year, @RequestParam int room,
            @RequestParam String address, @RequestParam float price, @RequestParam String tel, @RequestParam int seat,
            @RequestParam EstateCategory category, @RequestParam EstateRepair repair, @RequestParam String description,
            @RequestParam MultipartFile img, @RequestParam MultipartFile[] imgs, @PathVariable Long id
    ) {
        Estate estate = estateRepo.getReferenceById(id);
        estate.update(name, year, room, address, price, tel, seat, category, repair, description);

        try {
            if (img != null && !Objects.requireNonNull(img.getOriginalFilename()).isEmpty()) {
                estate.setImg(saveFile(img, "estate"));
            }
        } catch (IOException e) {
            addAttributes(model);
            model.addAttribute("estate", estateRepo.getReferenceById(id));
            return "estate_update";
        }

        estate = estateRepo.save(estate);

        if (!Objects.requireNonNull(imgs[0].getOriginalFilename()).isEmpty()) {
            List<Long> ids = estate.getImgs().stream().map(EstateImg::getId).toList();
            estateImgRepo.deleteAllByIdInBatch(ids);
        }

        try {
            for (MultipartFile i : imgs) {
                if (i != null && !Objects.requireNonNull(i.getOriginalFilename()).isEmpty()) {
                    estateImgRepo.save(new EstateImg(saveFile(i, "estate"), estate));
                }
            }
        } catch (IOException e) {
            addAttributes(model);
            model.addAttribute("estate", estateRepo.getReferenceById(id));
            return "estate_update";
        }


        return "redirect:/estates/" + estate.getId();
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        estateRepo.deleteById(id);
        return "redirect:/estates";
    }

}
