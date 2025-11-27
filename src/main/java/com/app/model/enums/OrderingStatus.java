package com.app.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum OrderingStatus {
    WAITING("Ожидание"),
    CONFIRMED("Подтверждено"),
    CHECKOUT("Выселились"),
    REJECTED("Отказано"),
    ;

    private final String name;
}

