// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

public final class SFCityMassConverter$States
extends Enum {
    public static final /* enum */ SFCityMassConverter$States IDLE = new SFCityMassConverter$States("IDLE", 0);
    public static final /* enum */ SFCityMassConverter$States CONVERTING = new SFCityMassConverter$States("CONVERTING", 1);
    public static final /* enum */ SFCityMassConverter$States FINISHED_CONVERTING = new SFCityMassConverter$States("FINISHED_CONVERTING", 2);
    public static final /* enum */ SFCityMassConverter$States ALL_DONE = new SFCityMassConverter$States("ALL_DONE", 3);
    private static final /* synthetic */ SFCityMassConverter$States[] kyn;

    public static SFCityMassConverter$States[] values() {
        return (SFCityMassConverter$States[])kyn.clone();
    }

    public static SFCityMassConverter$States valueOf(String string) {
        return Enum.valueOf(SFCityMassConverter$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCityMassConverter$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCityMassConverter$States[] ead() {
        return new SFCityMassConverter$States[]{IDLE, CONVERTING, FINISHED_CONVERTING, ALL_DONE};
    }

    static {
        kyn = SFCityMassConverter$States.ead();
    }
}

