package com.runemate.dailywoes.aiobot.Utils;

import com.runemate.dailywoes.Bot;
import com.runemate.game.api.hybrid.entities.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InfernoSpawnConditions {

    public static int checkInfernoStartingCase(Bot bot, Player player) {
        if (isWaveTicksOutOfRange(bot)) return 0;

        InfernoCase specialCase = determineSpecialCase(bot);
        if (specialCase != null) {
            return handleSpecialCase(bot, specialCase);
        }

        return 0;
    }

    private static boolean isWaveTicksOutOfRange(Bot bot) {
        return !new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4, 5)).contains(bot.getCombatVariables().getWaveTicks());
    }

    private static int handleSpecialCase(Bot bot, InfernoCase specialCase) {
        if (isValidWaveCounter(bot)) {
            return specialCase.value;
        }
        return 0;
    }

    private enum InfernoCase {
        BOTH_WEST(1),
        PILLAR_STACK_SW(2),
        PILLAR_STACK_S(3),
        WEST_EAST_SAFE(4),
        NORTH_HIDE(5);

        private final int value;
        InfernoCase(int value) {
            this.value = value;
        }
    }

    private static InfernoCase determineSpecialCase(Bot bot) {
        if (isBothWestCase(bot)) return InfernoCase.BOTH_WEST;
        if (isPillarStackSWCase(bot)) return InfernoCase.PILLAR_STACK_SW;
        if (isPillarStackSCase(bot)) return InfernoCase.PILLAR_STACK_S;
        if (isWestEastSafeCase(bot)) return InfernoCase.WEST_EAST_SAFE;
        if (isNorthHideCase(bot)) return InfernoCase.NORTH_HIDE;
        return null;
    }

    private static boolean isBothWestCase(Bot bot) {
        return (isMageRangeWestSpawn(bot) ||
                isMageBlobWestSpawn(bot) ||
                isRangeBlobWestSpawn(bot) ||
                isBothBlobsWestSpawn(bot));
    }

    private static boolean isPillarStackSWCase(Bot bot) {
        return (isMageRangeSWSpawn(bot) ||
                isMageBlobSWSpawn(bot) ||
                isRangeBlobSWSpawn(bot) ||
                isBothBlobsSWSpawn(bot));
    }

    private static boolean isPillarStackSCase(Bot bot) {
        return (isMageRangeSSpawn(bot) ||
                isMageBlobSSpawn(bot) ||
                isRangeBlobSSpawn(bot) ||
                isBothBlobsSSpawn(bot));
    }

    private static boolean isWestEastSafeCase(Bot bot) {
        return (isMageRangeWESpawn(bot) ||
                isMageBlobWESpawn(bot) ||
                isRangeBlobWESpawn(bot) ||
                isBothBlobsWESpawn(bot));
    }

    private static boolean isNorthHideCase(Bot bot) {
        return (isMageRangeNorthSpawn(bot) ||
                isMageBlobNorthSpawn(bot) ||
                isRangeBlobNorthSpawn(bot) ||
                isBothBlobsNorthSpawn(bot));
    }

    private static boolean isValidWaveCounter(Bot bot) {
        int counter = bot.getCombatVariables().getEventCounter();
        return counter <= getWaveCounterThreshold(bot);
    }

    private static int getWaveCounterThreshold(Bot bot) {
        if (hasRangeAndMage(bot)) return 66;
        if (hasMageOrRange(bot)) return 49;
        return 34;
    }

    private static boolean hasRangeAndMage(Bot bot) {
        return !bot.getCombatVariables().getMage().isEmpty() && !bot.getCombatVariables().getRange().isEmpty();
    }

    private static boolean hasMageOrRange(Bot bot) {
        return !bot.getCombatVariables().getMage().isEmpty() || !bot.getCombatVariables().getRange().isEmpty();
    }

    private static boolean isMageRangeWestSpawn(Bot bot) {
        return (bot.getCombatVariables().getMage().contains(1) && bot.getCombatVariables().getRange().contains(3)) ||
                (bot.getCombatVariables().getRange().contains(1) && bot.getCombatVariables().getMage().contains(3));
    }

    private static boolean isMageBlobWestSpawn(Bot bot) {
        return (bot.getCombatVariables().getMage().contains(1) && bot.getCombatVariables().getBlob().contains(3)) ||
                (bot.getCombatVariables().getBlob().contains(1) && bot.getCombatVariables().getMage().contains(3));
    }

    private static boolean isRangeBlobWestSpawn(Bot bot) {
        return (bot.getCombatVariables().getRange().contains(1) && bot.getCombatVariables().getBlob().contains(3)) ||
                (bot.getCombatVariables().getBlob().contains(1) && bot.getCombatVariables().getRange().contains(3));
    }

    private static boolean isBothBlobsWestSpawn(Bot bot) {
        return bot.getCombatVariables().getBlob().contains(1) && bot.getCombatVariables().getBlob().contains(3);
    }

    private static boolean isMageRangeSWSpawn(Bot bot) {
        return (bot.getCombatVariables().getMage().contains(6) &&
                (bot.getCombatVariables().getRange().contains(8) || bot.getCombatVariables().getRange().contains(9))) ||
                (bot.getCombatVariables().getRange().contains(6) &&
                        (bot.getCombatVariables().getMage().contains(8) || bot.getCombatVariables().getMage().contains(9)));
    }

    private static boolean isMageBlobSWSpawn(Bot bot) {
        return (bot.getCombatVariables().getMage().contains(6) &&
                (bot.getCombatVariables().getBlob().contains(8) || bot.getCombatVariables().getBlob().contains(9))) ||
                (bot.getCombatVariables().getBlob().contains(6) &&
                        (bot.getCombatVariables().getMage().contains(8) || bot.getCombatVariables().getMage().contains(9)));
    }

    private static boolean isRangeBlobSWSpawn(Bot bot) {
        return (bot.getCombatVariables().getRange().contains(6) &&
                (bot.getCombatVariables().getBlob().contains(8) || bot.getCombatVariables().getBlob().contains(9))) ||
                (bot.getCombatVariables().getBlob().contains(6) &&
                        (bot.getCombatVariables().getRange().contains(8) || bot.getCombatVariables().getRange().contains(9)));
    }

    private static boolean isBothBlobsSWSpawn(Bot bot) {
        return bot.getCombatVariables().getBlob().contains(6) &&
                (bot.getCombatVariables().getBlob().contains(8) || bot.getCombatVariables().getBlob().contains(9));
    }

    private static boolean isMageRangeSSpawn(Bot bot) {
        return (bot.getCombatVariables().getMage().contains(5) && isInSouthRange(bot.getCombatVariables().getRange())) ||
                (bot.getCombatVariables().getRange().contains(5) && isInSouthRange(bot.getCombatVariables().getMage()));
    }

    private static boolean isMageBlobSSpawn(Bot bot) {
        return (bot.getCombatVariables().getMage().contains(5) && isInSouthRange(bot.getCombatVariables().getBlob())) ||
                (bot.getCombatVariables().getBlob().contains(5) && isInSouthRange(bot.getCombatVariables().getMage()));
    }

    private static boolean isRangeBlobSSpawn(Bot bot) {
        return (bot.getCombatVariables().getRange().contains(5) && isInSouthRange(bot.getCombatVariables().getBlob())) ||
                (bot.getCombatVariables().getBlob().contains(5) && isInSouthRange(bot.getCombatVariables().getRange()));
    }

    private static boolean isBothBlobsSSpawn(Bot bot) {
        return bot.getCombatVariables().getBlob().contains(5) && isInSouthRange(bot.getCombatVariables().getBlob());
    }

    private static boolean isInSouthRange(List<Integer> positions) {
        return positions.stream().anyMatch(pos -> pos >= 6 && pos <= 9);
    }

    private static boolean isMageRangeWESpawn(Bot bot) {
        return (isInWestPositions(bot.getCombatVariables().getMage()) && isInEastPositions(bot.getCombatVariables().getRange())) ||
                (isInWestPositions(bot.getCombatVariables().getRange()) && isInEastPositions(bot.getCombatVariables().getMage()));
    }

    private static boolean isMageBlobWESpawn(Bot bot) {
        return (isInWestPositions(bot.getCombatVariables().getMage()) && isInEastPositions(bot.getCombatVariables().getBlob())) ||
                (isInWestPositions(bot.getCombatVariables().getBlob()) && isInEastPositions(bot.getCombatVariables().getMage()));
    }

    private static boolean isRangeBlobWESpawn(Bot bot) {
        return (isInWestPositions(bot.getCombatVariables().getRange()) && isInEastPositions(bot.getCombatVariables().getBlob())) ||
                (isInWestPositions(bot.getCombatVariables().getBlob()) && isInEastPositions(bot.getCombatVariables().getRange()));
    }

    private static boolean isBothBlobsWESpawn(Bot bot) {
        return isInWestPositions(bot.getCombatVariables().getBlob()) && isInEastPositions(bot.getCombatVariables().getBlob());
    }

    private static boolean isInWestPositions(List<Integer> positions) {
        return positions.contains(1) || positions.contains(3);
    }

    private static boolean isInEastPositions(List<Integer> positions) {
        return positions.contains(2) || positions.contains(4);
    }

    private static boolean isMageRangeNorthSpawn(Bot bot) {
        return isInNorthSpawn(bot.getCombatVariables().getMage(), bot.getCombatVariables().getRange());
    }

    private static boolean isMageBlobNorthSpawn(Bot bot) {
        return isInNorthSpawn(bot.getCombatVariables().getMage(), bot.getCombatVariables().getBlob());
    }

    private static boolean isRangeBlobNorthSpawn(Bot bot) {
        return isInNorthSpawn(bot.getCombatVariables().getRange(), bot.getCombatVariables().getBlob());
    }

    private static boolean isBothBlobsNorthSpawn(Bot bot) {
        return isInNorthPositions(bot.getCombatVariables().getBlob());
    }

    private static boolean isInNorthSpawn(List<Integer> first, List<Integer> second) {
        return ((first.contains(7) && (second.contains(6) || second.contains(8))) ||
                (second.contains(7) && (first.contains(6) || first.contains(8))) ||
                (first.contains(9) && second.contains(8)) ||
                (second.contains(9) && first.contains(8)));
    }

    private static boolean isInNorthPositions(List<Integer> positions) {
        return (positions.contains(7) && (positions.contains(6) || positions.contains(8))) ||
                (positions.contains(9) && positions.contains(8));
    }
}
