// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFAIChatManager$SFAIChatParameters {
    MONSTER_NAME,
    PLAYER_FIRST_NAME,
    PLAYER_LAST_NAME,
    PLAYER_RACE,
    PLAYER_GENDER;

    public static List Values;

    public String getChatVariable() {
        return "%" + (SFAIChatManager$SFAIChatParameters.getArrayPositionForParameter(this) + 1);
    }

    public static int getArrayPositionForParameter(SFAIChatManager$SFAIChatParameters sFAIChatManager$SFAIChatParameters) {
        switch (sFAIChatManager$SFAIChatParameters) {
            case MONSTER_NAME: {
                return 0;
            }
            case PLAYER_FIRST_NAME: {
                return 1;
            }
            case PLAYER_LAST_NAME: {
                return 2;
            }
            case PLAYER_RACE: {
                return 3;
            }
            case PLAYER_GENDER: {
                return 4;
            }
        }
        return -1;
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFAIChatManager$SFAIChatParameters.class.getEnumConstants()));
    }
}

