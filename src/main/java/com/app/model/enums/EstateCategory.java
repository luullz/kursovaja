package com.app.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum EstateCategory{
    ECONOMY("Эконом"),
    AVERAGE("Средний"),
    PREMIUM("Премиум"),
    ;

    private final String name;
}

