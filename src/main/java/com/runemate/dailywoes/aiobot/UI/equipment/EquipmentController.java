package com.runemate.dailywoes.aiobot.UI.equipment;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.Environment;
import com.runemate.game.api.hybrid.local.hud.interfaces.Equipment;
import com.runemate.game.api.hybrid.local.hud.interfaces.SpriteItem;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import static com.runemate.dailywoes.aiobot.Utils.Utils.convertName;

@Log4j2
public class EquipmentController extends EquipmentView {
    final Bot bot;

    public EquipmentController() {
        bot = (Bot) Environment.getBot();
    }

    @Override
    public void updateSettings() {
        applySettings();
    }

    public String[] removeEmpties(String[] equipment){
        if(equipment == null) return null;
        for(int i = 0; i < equipment.length; i++){
            equipment[i] = equipment[i].replace("NONE", "");
        }
        return equipment;
    }

    public void applySettings() {
        if(!bot.getMetadata().getVariantName().contains("Prayer Helper")){
            boolean[] es = bot.equipSettings();
            int offset = 0;
            String inferno_ranged_amulet_name = null;
            String inferno_ranged_pants_name = null;
            String inferno_freeze_amulet_name = null;
            String inferno_freeze_pants_name = null;
            for (int x = 0; x < es.length; x++) {
                List<SpriteItem> items = new ArrayList<>();
                String[] equipment = new String[11];
                if(es[x]){
                    equipment = removeEmpties(((GearBoxController) getNodes().getEquipment()[x - offset].getChildren().get(1)).getProps().getEquipment());
                    items = ((GearBoxController) getNodes().getEquipment()[x - offset].getChildren().get(1)).getProps().getItems().get();
                }else{
                    offset++;
                }

                if(x == 0 && es[0]) bot.getConfig().setMELEE_EQUIPMENT(equipment);
                if(x == 1 && es[1]) bot.getConfig().setRANGE_EQUIPMENT(equipment);
                if(x == 2 && es[2]) bot.getConfig().setMAGIC_EQUIPMENT(equipment);

                if(x == 3 && es[3]) bot.getConfig().setKALPHITE_EQUIPMENT(equipment);
                if(x == 4 && es[4]) bot.getConfig().setKALPHITE_QUEEN_P1_EQUIPMENT(equipment);
                if(x == 5 && es[5]) bot.getConfig().setKALPHITE_QUEEN_P2_EQUIPMENT(equipment);

                if(x == 6 && es[6]) bot.getConfig().setDRAGON_EQUIPMENT(equipment);

                if(x == 7 && es[7]) bot.getConfig().setDAGANNOTH_SUPREME_EQUIPMENT(equipment);
                if(x == 8 && es[8]) bot.getConfig().setDAGANNOTH_PRIME_EQUIPMENT(equipment);
                if(x == 9 && es[9]) bot.getConfig().setDAGANNOTH_REX_EQUIPMENT(equipment);

                if(x == 10 && es[10]) bot.getConfig().setDUSK_EQUIPMENT(equipment);
                if(x == 11 && es[11]) bot.getConfig().setDAWN_EQUIPMENT(equipment);

                if(x == 12 && es[12]) bot.getConfig().setVORKATH_EQUIPMENT(equipment);
                if(x == 13 && es[13]) bot.getConfig().setKRAKEN_EQUIPMENT(equipment);
                if(x == 14 && es[14]) bot.getConfig().setCERBERUS_EQUIPMENT(equipment);
                if(x == 15 && es[15]) bot.getConfig().setTHERMY_EQUIPMENT(equipment);
                if(x == 16 && es[16]) bot.getConfig().setHYDRA_EQUIPMENT(equipment);

                if(x == 17 && es[17]) bot.getConfig().setFIGHT_CAVES_EQUIPMENT(equipment);

                if(x == 18 && es[18]){
                    bot.getConfig().setINFERNO_EQUIPMENT(equipment);
                    for(SpriteItem item : items){
                        if(item.getDefinition().getEquipmentSlot() == Equipment.Slot.NECK){
                            inferno_ranged_amulet_name = convertName(item.getDefinition().getName());
                        }
                        if(item.getDefinition().getEquipmentSlot() == Equipment.Slot.LEGS){
                            inferno_ranged_pants_name = convertName(item.getDefinition().getName());
                        }
                    }
                }
                if(x == 19 && es[19]){
                    bot.getConfig().setNIBBLER_FREEZE_EQUIPMENT(equipment);
                    for(SpriteItem item : items){
                        if(item.getDefinition().getEquipmentSlot() == Equipment.Slot.NECK){
                            inferno_freeze_amulet_name = convertName(item.getDefinition().getName());
                        }
                        if(item.getDefinition().getEquipmentSlot() == Equipment.Slot.LEGS){
                            inferno_freeze_pants_name = convertName(item.getDefinition().getName());
                        }
                    }
                    String[] inferno_hybrid_equipment = new String[11];
                    for(int y = 0; y < bot.getConfig().getNIBBLER_FREEZE_EQUIPMENT().length; y++){
                        if(bot.getConfig().getNIBBLER_FREEZE_EQUIPMENT()[y].equals(inferno_freeze_amulet_name)){
                            inferno_hybrid_equipment[y] = inferno_ranged_amulet_name;
                        }else if(bot.getConfig().getNIBBLER_FREEZE_EQUIPMENT()[y].equals(inferno_freeze_pants_name)){
                            inferno_hybrid_equipment[y] = inferno_ranged_pants_name;
                        }else{
                            inferno_hybrid_equipment[y] = bot.getConfig().getNIBBLER_FREEZE_EQUIPMENT()[y];
                        }
                    }
                    bot.getConfig().setINFERNO_HYBRID_EQUIPMENT(inferno_hybrid_equipment);
                }
                if(x == 20 && es[20]){
                    bot.getConfig().setINFERNO_DEFENSIVE_EQUIPMENT(equipment);
                }
                if(x == 21 && es[21]) bot.getConfig().setTEKTON_EQUIPMENT(equipment);
            }
        }
    }

    public List<String> saveSettings() {
        List<String> settings = new ArrayList<>();
        boolean[] es = bot.equipSettings();

        settings.add("Equipment Settings");
        int offset = 0;
        for (int x = 0; x < es.length; x++) {
            if(es[x]){
                settings.add(getNodes().getGearSet()[x] + ":" + Arrays.toString(removeEmpties(((GearBoxController) getNodes().getEquipment()[x - offset].getChildren().get(1)).getProps().getEquipment())));
                settings.add(getNodes().getGearSet()[x] + ":" + Arrays.toString(((GearBoxController) getNodes().getEquipment()[x - offset].getChildren().get(1)).getProps().getItemIDs()));
            }else{
                offset++;
            }
        }
        settings.add(" ");

        return settings;
    }

    public void loadSettings(List<String> settings) {
        List<String> equipmentSettings = new ArrayList<>();
        boolean flag = false;
        for(String s : settings){
            if(flag){
                equipmentSettings.add(s);
            }
            if(s.equals("Equipment Settings")){
                flag = true;
            }
            if(flag && s.equals(" ")){
                break;
            }
        }

        boolean[] es = bot.equipSettings();
        if(equipmentSettings.size() == 0) return;

        int offset = 0;
        for (int i = 0; i < es.length; i++) {
            if (es[i]) {
                if(Objects.equals(equipmentSettings.get((2 * (i - offset))).split(":")[1], "null")) continue;
                //log.info(equipmentSettings.get((2*(x-offset))+0).split(":")[1].replaceAll("\\[", "").replaceAll("]", ""));
                //log.info(equipmentSettings.get((2*(x-offset))+1).split(":")[1].replaceAll("\\[", "").replaceAll("]", ""));
                ((GearBoxController) getNodes().getEquipment()[i - offset].getChildren().get(1)).getProps().setEquipment(
                        equipmentSettings.get((2 * (i - offset))).split(":")[1].replaceAll("\\[", "").replaceAll("]", "").split(", ")
                );
                ((GearBoxController) getNodes().getEquipment()[i - offset].getChildren().get(1)).getProps().setItemIDs(
                        Stream.of(equipmentSettings.get((2*(i-offset))+1).split(":")[1].replaceAll("\\[", "").replaceAll("]", "").split(", ")).mapToInt(Integer::parseInt).toArray()
                );
                ((GearBoxController) getNodes().getEquipment()[i - offset].getChildren().get(1)).loadSettings();
            } else {
                offset++;
            }
        }
    }
}
