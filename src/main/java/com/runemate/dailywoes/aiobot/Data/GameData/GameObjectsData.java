package com.runemate.dailywoes.aiobot.Data.GameData;

import com.fasterxml.jackson.core.type.TypeReference;
import com.runemate.dailywoes.Bot;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static com.runemate.dailywoes.aiobot.Utils.SlayerUtils.getAndMapContentsFromJson;

public class GameObjectsData {

    public static Map<String, GameObjectsData.GameObject> gameObjectsMap;

    public static void loadGameObjects() {
        gameObjectsMap = new HashMap<>();
        TypeReference<HashMap<String,GameObjectsData.GameObject>> typeRef = new TypeReference<>() {};
        gameObjectsMap = getAndMapContentsFromJson("GameObjects.json", typeRef);
        for (java.util.Map.Entry<String, GameObjectsData.GameObject> entry : gameObjectsMap.entrySet()) {
            entry.getValue().setName(entry.getKey());
        }
    }

    public static Map<String, GameObjectsData.GameObject> getGameObjectsMap() {
        if (gameObjectsMap == null) loadGameObjects();
        return gameObjectsMap;
    }

    public static GameObjectsData.GameObject getGameObject(String name) {
        if (gameObjectsMap == null) loadGameObjects();
        return gameObjectsMap.get(name);
    }

    @Getter
    @Setter
    public static class GameObject {
        private String name;
        private String fullName;
        private String action;
        private String coordinates;
        private boolean hasDialog;
        private String[] getDialog;

        public boolean hasDialog(){
            return this.hasDialog;
        }

        public String[] getDialog(){
            return this.getDialog;
        }

        public ItemsData.Item getItem(Bot bot) {
            return switch (this.getName()) {
                case "ENTRANCE_BRIMHAVEN_DUNGEON", "TRAVEL_CART_BRIMHAVEN" -> ItemsData.getItem("COINS");
                case "ROOTS_BRIMHAVEN_DUNGEON" -> ItemsData.getItem("AXE");
                case "TUNNEL_KALPHITE_LAIR", "TUNNEL_KALPHITE_QUEEN" -> bot.getConfig().DIARY_DESERT_HARD ? null : ItemsData.getItem("ROPE");
                case "GATE_TAVERLEY_2" -> ItemsData.getItem("DUSTY_KEY");
                default -> null;
            };
        }

        public String getAction(Bot bot) {
            if (bot.getConfig().DIARY_DESERT_HARD) {
                if (Objects.equals(this.getName(), "TUNNEL_KALPHITE_LAIR")) {
                    return "Climb-down";
                }
                if (Objects.equals(this.getName(), "TUNNEL_KALPHITE_QUEEN")) {
                    return "Climb-down";
                }
            }
            return action;
        }

        public String getBackupAction() {
            if (Objects.equals(this.getName(), "THE_CLOISTER_BELL")) {
                return "Ring";
            } else {
                return null;
            }
        }

        public boolean isInstanced() {
            return switch (this.getName()) {
                case "DOOR_ALCHEMICAL_HYDRA", "CHEMICAL_VENT", "SOUL_DEVOURER", "PORTCULLIS_CERBERUS", "EXIT_GG",
                     "EXIT_KBD", "EXIT_KRAKEN", "EXIT_VORKATH", "EXIT_ZUK" ->
                        true;
                default -> false;
            };
        }
    }
}
