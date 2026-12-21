// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

public final class SFDarkfallConstants$RaceGenderEnum
extends Enum {
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum UKNOWN = new SFDarkfallConstants$RaceGenderEnum("UKNOWN", 0);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum HUMAN_FEMALE = new SFDarkfallConstants$RaceGenderEnum("HUMAN_FEMALE", 1);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum HUMAN_MALE = new SFDarkfallConstants$RaceGenderEnum("HUMAN_MALE", 2);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum ALFAR_FEMALE = new SFDarkfallConstants$RaceGenderEnum("ALFAR_FEMALE", 3);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum ALFAR_MALE = new SFDarkfallConstants$RaceGenderEnum("ALFAR_MALE", 4);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum ORK_FEMALE = new SFDarkfallConstants$RaceGenderEnum("ORK_FEMALE", 5);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum ORK_MALE = new SFDarkfallConstants$RaceGenderEnum("ORK_MALE", 6);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum DWARF_FEMALE = new SFDarkfallConstants$RaceGenderEnum("DWARF_FEMALE", 7);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum DWARF_MALE = new SFDarkfallConstants$RaceGenderEnum("DWARF_MALE", 8);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum MAHIRIM_FEMALE = new SFDarkfallConstants$RaceGenderEnum("MAHIRIM_FEMALE", 9);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum MAHIRIM_MALE = new SFDarkfallConstants$RaceGenderEnum("MAHIRIM_MALE", 10);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum MIRDAIN_FEMALE = new SFDarkfallConstants$RaceGenderEnum("MIRDAIN_FEMALE", 11);
    public static final /* enum */ SFDarkfallConstants$RaceGenderEnum MIRDAIN_MALE = new SFDarkfallConstants$RaceGenderEnum("MIRDAIN_MALE", 12);
    private static final /* synthetic */ SFDarkfallConstants$RaceGenderEnum[] amq;

    public static SFDarkfallConstants$RaceGenderEnum[] values() {
        return (SFDarkfallConstants$RaceGenderEnum[])amq.clone();
    }

    public static SFDarkfallConstants$RaceGenderEnum valueOf(String string) {
        return Enum.valueOf(SFDarkfallConstants$RaceGenderEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallConstants$RaceGenderEnum() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDarkfallConstants$RaceGenderEnum[] acv() {
        return new SFDarkfallConstants$RaceGenderEnum[]{UKNOWN, HUMAN_FEMALE, HUMAN_MALE, ALFAR_FEMALE, ALFAR_MALE, ORK_FEMALE, ORK_MALE, DWARF_FEMALE, DWARF_MALE, MAHIRIM_FEMALE, MAHIRIM_MALE, MIRDAIN_FEMALE, MIRDAIN_MALE};
    }

    static {
        amq = SFDarkfallConstants$RaceGenderEnum.acv();
    }
}

