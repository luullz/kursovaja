package com.app.model;

import com.app.controller.global.Global;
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
public class Review implements Serializable {
    @Setter(AccessLevel.NONE)
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false, updatable = false)
    private Long id;

    private String date = Global.getDateNow();

    @Column(length = 5000)
    private String text;

    @ManyToOne
    private User owner;

    public Review(String text, User owner) {
        this.text = text;
        this.owner = owner;
    }
}
