// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.regions;

public final class SFFactionRegion
extends Enum {
    public static final /* enum */ SFFactionRegion HUMANLANDS = new SFFactionRegion("HUMANLANDS", 0, "Humanlands");
    public static final /* enum */ SFFactionRegion ALFARLANDS = new SFFactionRegion("ALFARLANDS", 1, "Alfarlands");
    public static final /* enum */ SFFactionRegion ELFLANDS = new SFFactionRegion("ELFLANDS", 2, "Elflands");
    public static final /* enum */ SFFactionRegion MAHIRIMLANDS = new SFFactionRegion("MAHIRIMLANDS", 3, "Mahirimlands");
    public static final /* enum */ SFFactionRegion DWARFLANDS = new SFFactionRegion("DWARFLANDS", 4, "Dwarflands");
    public static final /* enum */ SFFactionRegion ORCLANDS = new SFFactionRegion("ORCLANDS", 5, "Orclands");
    private final String gpp;
    private static final /* synthetic */ SFFactionRegion[] gpq;

    public static SFFactionRegion[] values() {
        return (SFFactionRegion[])gpq.clone();
    }

    public static SFFactionRegion valueOf(String string) {
        return Enum.valueOf(SFFactionRegion.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFFactionRegion() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.gpp = var3_1;
    }

    public String getConfigKey() {
        return this.gpp;
    }

    private static /* synthetic */ SFFactionRegion[] bzu() {
        return new SFFactionRegion[]{HUMANLANDS, ALFARLANDS, ELFLANDS, MAHIRIMLANDS, DWARFLANDS, ORCLANDS};
    }

    static {
        gpq = SFFactionRegion.bzu();
    }
}

