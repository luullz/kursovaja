package com.app.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum EstateRepair {
    COSMETIC("Косметический"),
    CAPITAL("Капитальный"),
    RENOVATION("Евроремонт"),
    ;

    private final String name;
}

