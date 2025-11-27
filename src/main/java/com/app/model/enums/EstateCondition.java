package com.app.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum EstateCondition {
    ACTIVE("Активно"),
    RENTED("Арендовано"),
    SOLD("Продано"),
    ;

    private final String name;
}

