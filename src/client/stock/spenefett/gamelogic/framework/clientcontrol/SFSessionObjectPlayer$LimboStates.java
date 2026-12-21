// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFSessionObjectPlayer$LimboStates
extends Enum {
    public static final /* enum */ SFSessionObjectPlayer$LimboStates INITIAL_SPAWN = new SFSessionObjectPlayer$LimboStates("INITIAL_SPAWN", 0);
    public static final /* enum */ SFSessionObjectPlayer$LimboStates PLAYING_MONSTER = new SFSessionObjectPlayer$LimboStates("PLAYING_MONSTER", 1);
    public static final /* enum */ SFSessionObjectPlayer$LimboStates PLAYING_MONSTER_NO_MORE = new SFSessionObjectPlayer$LimboStates("PLAYING_MONSTER_NO_MORE", 2);
    public static final /* enum */ SFSessionObjectPlayer$LimboStates RESPAWNING = new SFSessionObjectPlayer$LimboStates("RESPAWNING", 3);
    public static final /* enum */ SFSessionObjectPlayer$LimboStates SETTING_UP_CAMP = new SFSessionObjectPlayer$LimboStates("SETTING_UP_CAMP", 4);
    public static final /* enum */ SFSessionObjectPlayer$LimboStates TELEPORTING = new SFSessionObjectPlayer$LimboStates("TELEPORTING", 5);
    public static SFSessionObjectPlayer$LimboStates[] Values;
    private static final /* synthetic */ SFSessionObjectPlayer$LimboStates[] egv;

    public static SFSessionObjectPlayer$LimboStates[] values() {
        return (SFSessionObjectPlayer$LimboStates[])egv.clone();
    }

    public static SFSessionObjectPlayer$LimboStates valueOf(String string) {
        return Enum.valueOf(SFSessionObjectPlayer$LimboStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSessionObjectPlayer$LimboStates() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFSessionObjectPlayer$LimboStates.getValueCount();
    }

    public static final SFSessionObjectPlayer$LimboStates getValueByOrdinal(int n) {
        return Values[n];
    }

    private static /* synthetic */ SFSessionObjectPlayer$LimboStates[] bfj() {
        return new SFSessionObjectPlayer$LimboStates[]{INITIAL_SPAWN, PLAYING_MONSTER, PLAYING_MONSTER_NO_MORE, RESPAWNING, SETTING_UP_CAMP, TELEPORTING};
    }

    static {
        egv = SFSessionObjectPlayer$LimboStates.bfj();
        Values = (SFSessionObjectPlayer$LimboStates[])SFSessionObjectPlayer$LimboStates.class.getEnumConstants();
    }
}

