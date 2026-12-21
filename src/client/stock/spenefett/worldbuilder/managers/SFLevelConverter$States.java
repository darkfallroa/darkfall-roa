// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.managers;

public final class SFLevelConverter$States
extends Enum {
    public static final /* enum */ SFLevelConverter$States ALL_DONE = new SFLevelConverter$States("ALL_DONE", 0);
    public static final /* enum */ SFLevelConverter$States CONVERTING_LEVEL = new SFLevelConverter$States("CONVERTING_LEVEL", 1);
    public static final /* enum */ SFLevelConverter$States CREATE_AI_LEVELS = new SFLevelConverter$States("CREATE_AI_LEVELS", 2);
    public static final /* enum */ SFLevelConverter$States CREATE_EMPTY_LEVELS = new SFLevelConverter$States("CREATE_EMPTY_LEVELS", 3);
    public static final /* enum */ SFLevelConverter$States CREATE_NORMAL_LEVEL = new SFLevelConverter$States("CREATE_NORMAL_LEVEL", 4);
    public static final /* enum */ SFLevelConverter$States IDLE = new SFLevelConverter$States("IDLE", 5);
    public static final /* enum */ SFLevelConverter$States WAITING_LEVEL_CREATION_AI = new SFLevelConverter$States("WAITING_LEVEL_CREATION_AI", 6);
    public static final /* enum */ SFLevelConverter$States WAITING_LEVEL_CREATION_EMPTY = new SFLevelConverter$States("WAITING_LEVEL_CREATION_EMPTY", 7);
    public static final /* enum */ SFLevelConverter$States WAITING_LEVEL_CREATION_NORMAL = new SFLevelConverter$States("WAITING_LEVEL_CREATION_NORMAL", 8);
    private static final /* synthetic */ SFLevelConverter$States[] cbxk;

    public static SFLevelConverter$States[] values() {
        return (SFLevelConverter$States[])cbxk.clone();
    }

    public static SFLevelConverter$States valueOf(String string) {
        return Enum.valueOf(SFLevelConverter$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFLevelConverter$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFLevelConverter$States[] uhk() {
        return new SFLevelConverter$States[]{ALL_DONE, CONVERTING_LEVEL, CREATE_AI_LEVELS, CREATE_EMPTY_LEVELS, CREATE_NORMAL_LEVEL, IDLE, WAITING_LEVEL_CREATION_AI, WAITING_LEVEL_CREATION_EMPTY, WAITING_LEVEL_CREATION_NORMAL};
    }

    static {
        cbxk = SFLevelConverter$States.uhk();
    }
}

