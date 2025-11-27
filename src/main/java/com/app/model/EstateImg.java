package com.app.model;

import com.app.model.enums.EstateCategory;
import com.app.model.enums.EstateRepair;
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
public class EstateImg implements Serializable {
    @Setter(AccessLevel.NONE)
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false, updatable = false)
    private Long id;

    @Column(length = 1000)
    private String img;

    @ManyToOne
    private Estate estate;

    public EstateImg(String img, Estate estate) {
        this.img = img;
        this.estate = estate;
    }
}
