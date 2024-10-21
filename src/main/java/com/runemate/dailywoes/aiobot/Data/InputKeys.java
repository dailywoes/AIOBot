package com.runemate.dailywoes.aiobot.Data;

public enum InputKeys {
    KEY_0,
    KEY_1,
    KEY_2,
    KEY_3,
    KEY_4,
    KEY_5,
    KEY_6,
    KEY_7,
    KEY_8,
    KEY_9,
    KEY_A,
    KEY_B,
    KEY_C,
    KEY_D,
    KEY_E,
    KEY_F,
    KEY_G,
    KEY_H,
    KEY_I,
    KEY_J,
    KEY_K,
    KEY_L,
    KEY_M,
    KEY_N,
    KEY_O,
    KEY_P,
    KEY_Q,
    KEY_R,
    KEY_S,
    KEY_T,
    KEY_U,
    KEY_V,
    KEY_W,
    KEY_X,
    KEY_SPACE;

    public int getValue(){
        return switch (this) {
            case KEY_0 -> 48;
            case KEY_1 -> 49;
            case KEY_2 -> 50;
            case KEY_3 -> 51;
            case KEY_4 -> 52;
            case KEY_5 -> 53;
            case KEY_6 -> 54;
            case KEY_7 -> 55;
            case KEY_8 -> 56;
            case KEY_9 -> 57;
            case KEY_A -> 65;
            case KEY_B -> 66;
            case KEY_C -> 67;
            case KEY_D -> 68;
            case KEY_E -> 69;
            case KEY_F -> 70;
            case KEY_G -> 71;
            case KEY_H -> 72;
            case KEY_I -> 73;
            case KEY_J -> 74;
            case KEY_K -> 75;
            case KEY_L -> 76;
            case KEY_M -> 77;
            case KEY_N -> 78;
            case KEY_O -> 79;
            case KEY_P -> 80;
            case KEY_Q -> 81;
            case KEY_R -> 82;
            case KEY_S -> 83;
            case KEY_T -> 84;
            case KEY_U -> 85;
            case KEY_V -> 86;
            case KEY_W -> 87;
            case KEY_X -> 88;
            case KEY_SPACE -> 32;
        };
    }
}
