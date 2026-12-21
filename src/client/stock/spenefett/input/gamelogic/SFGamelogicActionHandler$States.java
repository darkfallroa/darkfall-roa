// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic;

public final class SFGamelogicActionHandler$States
extends Enum {
    public static final /* enum */ SFGamelogicActionHandler$States INACTIVE = new SFGamelogicActionHandler$States("INACTIVE", 0);
    public static final /* enum */ SFGamelogicActionHandler$States NORMAL = new SFGamelogicActionHandler$States("NORMAL", 1);
    public static final /* enum */ SFGamelogicActionHandler$States GANKMODE = new SFGamelogicActionHandler$States("GANKMODE", 2);
    public static final /* enum */ SFGamelogicActionHandler$States RESPAWNING = new SFGamelogicActionHandler$States("RESPAWNING", 3);
    public static final /* enum */ SFGamelogicActionHandler$States RESTING = new SFGamelogicActionHandler$States("RESTING", 4);
    public static final /* enum */ SFGamelogicActionHandler$States SPAWNSELECTION = new SFGamelogicActionHandler$States("SPAWNSELECTION", 5);
    public static final /* enum */ SFGamelogicActionHandler$States ZOONING = new SFGamelogicActionHandler$States("ZOONING", 6);
    private static final /* synthetic */ SFGamelogicActionHandler$States[] beac;

    public static SFGamelogicActionHandler$States[] values() {
        return (SFGamelogicActionHandler$States[])beac.clone();
    }

    public static SFGamelogicActionHandler$States valueOf(String string) {
        return Enum.valueOf(SFGamelogicActionHandler$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGamelogicActionHandler$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGamelogicActionHandler$States[] qjb() {
        return new SFGamelogicActionHandler$States[]{INACTIVE, NORMAL, GANKMODE, RESPAWNING, RESTING, SPAWNSELECTION, ZOONING};
    }

    static {
        beac = SFGamelogicActionHandler$States.qjb();
    }
}

