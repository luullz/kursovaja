package com.app.model;

import com.app.model.enums.EstateCategory;
import com.app.model.enums.EstateCondition;
import com.app.model.enums.EstateRepair;
import com.app.model.enums.EstateStatus;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import static com.app.controller.global.Global.round;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Estate implements Serializable {
    @Setter(AccessLevel.NONE)
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false, updatable = false)
    private Long id;

    private String name;
    private int year;
    private int room;
    private String address;
    private float price;
    private String tel;
    private int seat;

    @Enumerated(EnumType.STRING)
    private EstateCategory category;
    @Enumerated(EnumType.STRING)
    private EstateRepair repair;
    @Enumerated(EnumType.STRING)
    private EstateStatus status;
    @Enumerated(EnumType.STRING)
    @Column(name = "estate_condition")
    private EstateCondition condition = EstateCondition.ACTIVE;

    @Column(length = 5000)
    private String description;

    @Column(length = 1000)
    private String img;

    @OneToMany(mappedBy = "estate", cascade = CascadeType.ALL)
    private List<EstateImg> imgs = new ArrayList<>();
    @OneToMany(mappedBy = "estate", cascade = CascadeType.ALL)
    private List<Ordering> orderings = new ArrayList<>();

    public Estate(String name, int year, int room, String address, float price, String tel, int seat, EstateCategory category, EstateRepair repair, EstateStatus status, String description) {
        this.name = name;
        this.year = year;
        this.room = room;
        this.address = address;
        this.price = price;
        this.tel = tel;
        this.seat = seat;
        this.category = category;
        this.repair = repair;
        this.status = status;
        this.description = description;
    }

    public void update(String name, int year, int room, String address, float price, String tel, int seat, EstateCategory category, EstateRepair repair, String description) {
        this.name = name;
        this.year = year;
        this.room = room;
        this.address = address;
        this.price = price;
        this.tel = tel;
        this.seat = seat;
        this.category = category;
        this.repair = repair;
        this.description = description;
    }

    public String getImgBackground() {
        return "background-image: url('" + img + "')";
    }

    public List<String> getImgsImg() {
        return imgs.stream().map(EstateImg::getImg).toList();
    }

    public float getIncome() {
        return round(orderings.stream().reduce(0f, (i, ordering) -> i + ordering.getSum(), Float::sum));
    }


}
