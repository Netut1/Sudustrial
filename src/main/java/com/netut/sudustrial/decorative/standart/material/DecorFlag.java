package com.netut.sudustrial.decorative.standart.material;

public enum DecorFlag {
    /** Как рисуется: полупрозрачная модель. Соседние грани и коллизию сам по себе не трогает. */
    TRANSLUCENT,

    /** Не считается «сплошным» для отрисовки соседей и света (грани соседей не срезаются). */
    NO_OCCLUSION,

    /** Нет коллизии: сквозь блок можно проходить. */
    NO_COLLISION
}
