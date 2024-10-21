package com.runemate.dailywoes.aiobot.GameSettings;

import com.runemate.game.api.hybrid.input.Keyboard;
import com.runemate.game.api.hybrid.local.Varbit;
import com.runemate.game.api.hybrid.local.Varbits;
import com.runemate.game.api.hybrid.local.hud.interfaces.InterfaceComponent;
import com.runemate.game.api.hybrid.local.hud.interfaces.Interfaces;
import com.runemate.game.api.hybrid.util.Regex;
import com.runemate.game.api.osrs.local.hud.interfaces.OptionsTab;
import com.runemate.game.api.script.Execution;
import lombok.extern.log4j.Log4j2;
import org.jetbrains.annotations.Nullable;

import java.awt.event.KeyEvent;
import java.util.regex.Pattern;

@Log4j2
public class OptionsTabExtended extends OptionsTab {

    private final static Pattern SEARCH_PATTERN = Pattern.compile(".*\\*");

    private static boolean isSearching() {
        if (isAdvancedOptionsMenuOpen()) {
            InterfaceComponent searchbar = getSearchBar();
            //If it's null it's because it's been clicked into and something is being searched for.
            return searchbar == null;
        }
        return false;

    }

    @Nullable
    private static InterfaceComponent getSearchBar() {
        return Interfaces.newQuery()
                .containers(134)
                .grandchildren(false)
                .types(InterfaceComponent.Type.CONTAINER)
                .actions("Search")
                .results()
                .first();
    }

    @Nullable
    private static String getCurrentSearchTerm() {
        if (!isSearching()) {
            return null;
        }
        final InterfaceComponent searchTerm = Interfaces.newQuery()
                .containers(134)
                .types(InterfaceComponent.Type.LABEL)
                .texts(SEARCH_PATTERN)
                .grandchildren(false)
                .results()
                .first();

        String text;
        if (searchTerm == null || (text = searchTerm.getText()) == null) {
            return null;
        } else {
            return text.substring(0, text.length() - 1);
        }
    }

    public enum AllSettingsPlus {
        ALCH_ITEM_WARNING_PRICE("alchemy spells warning", -1, -1)
        ;

        private final String searchTerm;
        private final int varbit;
        private final int enabledValue;
        private String settingValue = null;

        AllSettingsPlus(String searchTerm, int varbit, int enabledValue) {
            this.searchTerm = searchTerm;
            this.varbit = varbit;
            this.enabledValue = enabledValue;
        }

        public boolean isEnabled() {
            Varbit varbit = Varbits.load(this.varbit);
            return varbit != null && varbit.getValue() == enabledValue;
        }

        public void addSettingValue(String settingValue){
            this.settingValue = settingValue;
        }

        public boolean toggle() {
            log.info("Toggling {}", this);
            boolean initialState = isEnabled();
            if (OptionsTab.openAdvancedOptionsMenu()) {
                if (!isSearching()) {
                    final InterfaceComponent search = getSearchBar();
                    if (search != null && search.interact("Search")) {
                        Execution.delayUntil(OptionsTabExtended::isSearching, 500, 1000);
                    }
                }
                if (isSearching()) {
                    String currentSearchTerm = getCurrentSearchTerm();
                    if (currentSearchTerm == null || currentSearchTerm.isEmpty()) {
                        Keyboard.type(searchTerm, false);
                        Execution.delayUntil(() -> searchTerm.equals(getCurrentSearchTerm()), 600, 1200);
                        currentSearchTerm = getCurrentSearchTerm();
                    }
                    if (currentSearchTerm != null && currentSearchTerm.equals(searchTerm)) {
                        final InterfaceComponent toggle = Interfaces.newQuery()
                                .containers(134)
                                .types(InterfaceComponent.Type.BOX)
                                .actions("Select", "Toggle")
                                .results()
                                .first();
                        if (toggle != null && settingValue == null) {
                            return toggle.interact(Regex.getPatternContainingOneOf("Select", "Toggle"))
                                    && Execution.delayUntil(() -> isEnabled() != initialState, 500, 1000);
                        }else if(toggle != null) {
                            toggle.interact(Regex.getPatternContainingOneOf("Select", "Toggle"));
                            Execution.delayUntil(() -> isEnabled() != initialState, 500, 1000);
                            //String currentSettingValue = getCurrentSettingValue();
                            //if (currentSettingValue == null || currentSettingValue.isEmpty()) {
                            return Keyboard.type(settingValue, true);
                            //Execution.delayUntil(() -> searchTerm.equals(getCurrentSearchTerm()), 600, 1200);
                            //currentSettingValue = getCurrentSettingValue();
                            //}
                        }
                    } else {
                        Keyboard.typeKey(KeyEvent.VK_BACK_SPACE);
                    }
                }
            }
            return false;
        }
    }

}
