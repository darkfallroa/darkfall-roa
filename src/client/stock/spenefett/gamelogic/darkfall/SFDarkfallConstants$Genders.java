// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

public final class SFDarkfallConstants$Genders
extends Enum {
    public static final /* enum */ SFDarkfallConstants$Genders DF_GENDER_UNKNOWN_ENUM = new SFDarkfallConstants$Genders("DF_GENDER_UNKNOWN_ENUM", 0, "unknown");
    public static final /* enum */ SFDarkfallConstants$Genders DF_GENDER_MALE_ENUM = new SFDarkfallConstants$Genders("DF_GENDER_MALE_ENUM", 1, "male");
    public static final /* enum */ SFDarkfallConstants$Genders DF_GENDER_FEMALE_ENUM = new SFDarkfallConstants$Genders("DF_GENDER_FEMALE_ENUM", 2, "female");
    String amm;
    private static final /* synthetic */ SFDarkfallConstants$Genders[] amn;

    public static SFDarkfallConstants$Genders[] values() {
        return (SFDarkfallConstants$Genders[])amn.clone();
    }

    public static SFDarkfallConstants$Genders valueOf(String string) {
        return Enum.valueOf(SFDarkfallConstants$Genders.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallConstants$Genders() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.amm = var3_1;
    }

    private static /* synthetic */ SFDarkfallConstants$Genders[] act() {
        return new SFDarkfallConstants$Genders[]{DF_GENDER_UNKNOWN_ENUM, DF_GENDER_MALE_ENUM, DF_GENDER_FEMALE_ENUM};
    }

    static {
        amn = SFDarkfallConstants$Genders.act();
    }
}

