package com.runemate.dailywoes.aiobot.Data;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NPC {

    private String name;
    private String fullName;

    private String coordinates;
    private String action;
    private boolean dialog;
    private String[] dialogSequence;

    public boolean hasDialog(){
            return this.dialog;
    }
}
