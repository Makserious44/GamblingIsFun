package com.proj.stsr_project_casino.web.game;

import lombok.Getter;

@Getter
public enum PlayResult {
    LOAF(0),
    JOTARO(1),
    KETTLE(2),
    DETECTIVE(3),
    ALIEN(4),
    HACKER(5),
    CLOWN(6),
    TETO(7);

    private final int value;
    PlayResult(int value) { this.value = value; }
}


