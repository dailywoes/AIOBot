package com.runemate.dailywoes.aiobot.Data.Variables;

import com.runemate.dailywoes.aiobot.Data.GameData.ItemsData;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class BankVariables {

    private ArrayList<Integer> additionalItemsQtys  = new ArrayList<>();
    private ArrayList<String> additionalItems       = new ArrayList<>();
    private ArrayList<Integer> potionQtys           = new ArrayList<>();
    private ArrayList<String> potions               = new ArrayList<>();
    private ArrayList<Integer> spellRunesQtys    = new ArrayList<>();
    private ArrayList<String> spellRunes        = new ArrayList<>();
    private ArrayList<String> equipment         = new ArrayList<>();

    private boolean antipoison;
    private boolean antifire;
    private boolean melee;
    private boolean range;
    private boolean magic;

    private boolean runepouch;
    private boolean deposit;
    private String healing;
    private int healingQty;
    private int healingEscapeQty;

    private ItemsData.Item curItem;
    private int curQty;

    public void addAdditionalItems(ArrayList<String> items){
        this.additionalItems.addAll(items);
    }

    public void addAdditionalItemsQtys(ArrayList<Integer> items){
        this.additionalItemsQtys.addAll(items);
    }

    public void addSpellRunes(ArrayList<String> items){
        this.spellRunes.addAll(items);
    }

    public void addSpellRunesQtys(ArrayList<Integer> items){
        this.spellRunesQtys.addAll(items);
    }

}
