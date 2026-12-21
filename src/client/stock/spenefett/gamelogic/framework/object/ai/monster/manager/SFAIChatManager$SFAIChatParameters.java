// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFAIChatManager$SFAIChatParameters
extends Enum {
    public static final /* enum */ SFAIChatManager$SFAIChatParameters MONSTER_NAME = new SFAIChatManager$SFAIChatParameters("MONSTER_NAME", 0);
    public static final /* enum */ SFAIChatManager$SFAIChatParameters PLAYER_FIRST_NAME = new SFAIChatManager$SFAIChatParameters("PLAYER_FIRST_NAME", 1);
    public static final /* enum */ SFAIChatManager$SFAIChatParameters PLAYER_LAST_NAME = new SFAIChatManager$SFAIChatParameters("PLAYER_LAST_NAME", 2);
    public static final /* enum */ SFAIChatManager$SFAIChatParameters PLAYER_RACE = new SFAIChatManager$SFAIChatParameters("PLAYER_RACE", 3);
    public static final /* enum */ SFAIChatManager$SFAIChatParameters PLAYER_GENDER = new SFAIChatManager$SFAIChatParameters("PLAYER_GENDER", 4);
    public static List Values;
    private static final /* synthetic */ SFAIChatManager$SFAIChatParameters[] ikt;

    public static SFAIChatManager$SFAIChatParameters[] values() {
        return (SFAIChatManager$SFAIChatParameters[])ikt.clone();
    }

    public static SFAIChatManager$SFAIChatParameters valueOf(String string) {
        return Enum.valueOf(SFAIChatManager$SFAIChatParameters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIChatManager$SFAIChatParameters() {
        void var2_-1;
        void var1_-1;
    }

    public String getChatVariable() {
        return "%" + (SFAIChatManager$SFAIChatParameters.getArrayPositionForParameter(this) + 1);
    }

    public static int getArrayPositionForParameter(SFAIChatManager$SFAIChatParameters sFAIChatManager$SFAIChatParameters) {
        switch (sFAIChatManager$SFAIChatParameters.ordinal()) {
            case 0: {
                return 0;
            }
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
            case 3: {
                return 3;
            }
            case 4: {
                return 4;
            }
        }
        return -1;
    }

    private static /* synthetic */ SFAIChatManager$SFAIChatParameters[] cxd() {
        return new SFAIChatManager$SFAIChatParameters[]{MONSTER_NAME, PLAYER_FIRST_NAME, PLAYER_LAST_NAME, PLAYER_RACE, PLAYER_GENDER};
    }

    static {
        ikt = SFAIChatManager$SFAIChatParameters.cxd();
        Values = Collections.unmodifiableList(Arrays.asList((SFAIChatManager$SFAIChatParameters[])SFAIChatManager$SFAIChatParameters.class.getEnumConstants()));
    }
}

