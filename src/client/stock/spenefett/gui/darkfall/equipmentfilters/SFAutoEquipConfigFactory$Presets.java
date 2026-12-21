// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.equipmentfilters;

public final class SFAutoEquipConfigFactory$Presets
extends Enum {
    public static final /* enum */ SFAutoEquipConfigFactory$Presets AUTO_GENERATE = new SFAutoEquipConfigFactory$Presets("AUTO_GENERATE", 0, nfb.brvw.fjh());
    public static final /* enum */ SFAutoEquipConfigFactory$Presets FASTEST_LONG_WEAPON = new SFAutoEquipConfigFactory$Presets("FASTEST_LONG_WEAPON", 1, nfb.brvx.fjh());
    public static final /* enum */ SFAutoEquipConfigFactory$Presets LONG_WEAPONS_GREATSWORDS_FIRST = new SFAutoEquipConfigFactory$Presets("LONG_WEAPONS_GREATSWORDS_FIRST", 2, nfb.brvy.fjh());
    public static final /* enum */ SFAutoEquipConfigFactory$Presets LONG_WEAPONS_GREATCLUBS_FIRST = new SFAutoEquipConfigFactory$Presets("LONG_WEAPONS_GREATCLUBS_FIRST", 3, nfb.brvz.fjh());
    public static final /* enum */ SFAutoEquipConfigFactory$Presets ONE_HAND_WEAPONS_SWORD_FIRST = new SFAutoEquipConfigFactory$Presets("ONE_HAND_WEAPONS_SWORD_FIRST", 4, nfb.brwa.fjh());
    public static final /* enum */ SFAutoEquipConfigFactory$Presets ONE_HAND_WEAPONS_AXE_FIRST = new SFAutoEquipConfigFactory$Presets("ONE_HAND_WEAPONS_AXE_FIRST", 5, nfb.brwb.fjh());
    public static final /* enum */ SFAutoEquipConfigFactory$Presets KNIVES = new SFAutoEquipConfigFactory$Presets("KNIVES", 6, nfb.brwc.fjh());
    public static final /* enum */ SFAutoEquipConfigFactory$Presets FAST_STAFFS = new SFAutoEquipConfigFactory$Presets("FAST_STAFFS", 7, nfb.brwd.fjh());
    public static final /* enum */ SFAutoEquipConfigFactory$Presets RAY_STAFFS = new SFAutoEquipConfigFactory$Presets("RAY_STAFFS", 8, nfb.brwe.fjh());
    private final String atjs;
    private static final /* synthetic */ SFAutoEquipConfigFactory$Presets[] atjt;

    public static SFAutoEquipConfigFactory$Presets[] values() {
        return (SFAutoEquipConfigFactory$Presets[])atjt.clone();
    }

    public static SFAutoEquipConfigFactory$Presets valueOf(String string) {
        return Enum.valueOf(SFAutoEquipConfigFactory$Presets.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAutoEquipConfigFactory$Presets() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.atjs = var3_1;
    }

    public String getLabel() {
        return this.atjs;
    }

    public static SFAutoEquipConfigFactory$Presets fromLabel(String string) {
        for (SFAutoEquipConfigFactory$Presets sFAutoEquipConfigFactory$Presets : SFAutoEquipConfigFactory$Presets.values()) {
            if (!sFAutoEquipConfigFactory$Presets.getLabel().equalsIgnoreCase(string)) continue;
            return sFAutoEquipConfigFactory$Presets;
        }
        return null;
    }

    private static /* synthetic */ SFAutoEquipConfigFactory$Presets[] nsy() {
        return new SFAutoEquipConfigFactory$Presets[]{AUTO_GENERATE, FASTEST_LONG_WEAPON, LONG_WEAPONS_GREATSWORDS_FIRST, LONG_WEAPONS_GREATCLUBS_FIRST, ONE_HAND_WEAPONS_SWORD_FIRST, ONE_HAND_WEAPONS_AXE_FIRST, KNIVES, FAST_STAFFS, RAY_STAFFS};
    }

    static {
        atjt = SFAutoEquipConfigFactory$Presets.nsy();
    }
}

