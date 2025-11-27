package com.app.model;

import com.app.controller.global.Global;
import com.app.model.enums.OrderingStatus;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Ordering implements Serializable {
    @Setter(AccessLevel.NONE)
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false, updatable = false)
    private Long id;

    private String date = "";
    private int days = 1;
    private float price = 0f;

    @Enumerated(EnumType.STRING)
    private OrderingStatus status = OrderingStatus.WAITING;

    @ManyToOne
    private Estate estate;
    @ManyToOne
    private User owner;
    @ManyToOne
    private User manager;

    public Ordering(String date, int days, Estate estate, User owner) {
        this.date = date;
        this.days = days;
        this.price = estate.getPrice();
        this.estate = estate;
        this.owner = owner;
    }

    public Ordering(Estate estate, User owner) {
        this.price = estate.getPrice();
        this.estate = estate;
        this.owner = owner;
    }

    public float getSum() {
        return Global.round(price * days);
    }

}
