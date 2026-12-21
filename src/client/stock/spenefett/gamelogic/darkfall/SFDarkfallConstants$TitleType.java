// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

public final class SFDarkfallConstants$TitleType
extends Enum {
    public static final /* enum */ SFDarkfallConstants$TitleType NONE = new SFDarkfallConstants$TitleType("NONE", 0);
    public static final /* enum */ SFDarkfallConstants$TitleType PREFIX = new SFDarkfallConstants$TitleType("PREFIX", 1);
    public static final /* enum */ SFDarkfallConstants$TitleType SUFFIX = new SFDarkfallConstants$TitleType("SUFFIX", 2);
    private static final /* synthetic */ SFDarkfallConstants$TitleType[] amz;

    public static SFDarkfallConstants$TitleType[] values() {
        return (SFDarkfallConstants$TitleType[])amz.clone();
    }

    public static SFDarkfallConstants$TitleType valueOf(String string) {
        return Enum.valueOf(SFDarkfallConstants$TitleType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallConstants$TitleType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDarkfallConstants$TitleType[] acz() {
        return new SFDarkfallConstants$TitleType[]{NONE, PREFIX, SUFFIX};
    }

    static {
        amz = SFDarkfallConstants$TitleType.acz();
    }
}

