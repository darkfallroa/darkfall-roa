// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

public final class SFManagerForCitybuilding$SESSIONSTATE
extends Enum {
    public static final /* enum */ SFManagerForCitybuilding$SESSIONSTATE INACTIVE = new SFManagerForCitybuilding$SESSIONSTATE("INACTIVE", 0);
    public static final /* enum */ SFManagerForCitybuilding$SESSIONSTATE CATEGORIES = new SFManagerForCitybuilding$SESSIONSTATE("CATEGORIES", 1);
    public static final /* enum */ SFManagerForCitybuilding$SESSIONSTATE ITEMS = new SFManagerForCitybuilding$SESSIONSTATE("ITEMS", 2);
    public static final /* enum */ SFManagerForCitybuilding$SESSIONSTATE MAINTENANCE = new SFManagerForCitybuilding$SESSIONSTATE("MAINTENANCE", 3);
    private static final /* synthetic */ SFManagerForCitybuilding$SESSIONSTATE[] auwn;

    public static SFManagerForCitybuilding$SESSIONSTATE[] values() {
        return (SFManagerForCitybuilding$SESSIONSTATE[])auwn.clone();
    }

    public static SFManagerForCitybuilding$SESSIONSTATE valueOf(String string) {
        return Enum.valueOf(SFManagerForCitybuilding$SESSIONSTATE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFManagerForCitybuilding$SESSIONSTATE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFManagerForCitybuilding$SESSIONSTATE[] ogd() {
        return new SFManagerForCitybuilding$SESSIONSTATE[]{INACTIVE, CATEGORIES, ITEMS, MAINTENANCE};
    }

    static {
        auwn = SFManagerForCitybuilding$SESSIONSTATE.ogd();
    }
}

