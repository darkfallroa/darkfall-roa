// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

public final class SFDarkfallConstants$TitleOwnerType
extends Enum {
    public static final /* enum */ SFDarkfallConstants$TitleOwnerType ANY = new SFDarkfallConstants$TitleOwnerType("ANY", 0);
    public static final /* enum */ SFDarkfallConstants$TitleOwnerType SINGLE_CHANGEABLE = new SFDarkfallConstants$TitleOwnerType("SINGLE_CHANGEABLE", 1);
    public static final /* enum */ SFDarkfallConstants$TitleOwnerType SINGLE_PERMANENT = new SFDarkfallConstants$TitleOwnerType("SINGLE_PERMANENT", 2);
    private static final /* synthetic */ SFDarkfallConstants$TitleOwnerType[] amy;

    public static SFDarkfallConstants$TitleOwnerType[] values() {
        return (SFDarkfallConstants$TitleOwnerType[])amy.clone();
    }

    public static SFDarkfallConstants$TitleOwnerType valueOf(String string) {
        return Enum.valueOf(SFDarkfallConstants$TitleOwnerType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallConstants$TitleOwnerType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDarkfallConstants$TitleOwnerType[] acy() {
        return new SFDarkfallConstants$TitleOwnerType[]{ANY, SINGLE_CHANGEABLE, SINGLE_PERMANENT};
    }

    static {
        amy = SFDarkfallConstants$TitleOwnerType.acy();
    }
}

