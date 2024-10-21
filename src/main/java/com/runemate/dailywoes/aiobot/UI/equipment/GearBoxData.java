package com.runemate.dailywoes.aiobot.UI.equipment;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class GearBoxData {
    String gearSet = "Unknown";
    List<String> equipment = new ArrayList<>();
    List<Integer> itemIDs = new ArrayList<>();
}
