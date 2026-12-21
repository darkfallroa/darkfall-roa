// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public enum SFSessionObjectPlayer$LimboStates {
    INITIAL_SPAWN,
    PLAYING_MONSTER,
    PLAYING_MONSTER_NO_MORE,
    RESPAWNING,
    SETTING_UP_CAMP,
    TELEPORTING;

    public static SFSessionObjectPlayer$LimboStates[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFSessionObjectPlayer$LimboStates.getValueCount();
    }

    public static final SFSessionObjectPlayer$LimboStates getValueByOrdinal(int n2) {
        return Values[n2];
    }

    static {
        Values = (SFSessionObjectPlayer$LimboStates[])SFSessionObjectPlayer$LimboStates.class.getEnumConstants();
    }
}

