package com.app.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum EstateStatus {
    RENT("Аренда"),
    SELL("Продажа"),
    ;

    private final String name;
}
