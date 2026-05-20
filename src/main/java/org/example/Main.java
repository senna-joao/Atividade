package org.example;

import core.system.ConfigType;

import static core.system.EngineFunctionsKt.newGame;

public class Main {
    public static void main(String[] args) {
        newGame(new TitleScreen(),
                ConfigType.DESKTOP,
                "Breakout",
                false,
                800,
                1000);
    }
}