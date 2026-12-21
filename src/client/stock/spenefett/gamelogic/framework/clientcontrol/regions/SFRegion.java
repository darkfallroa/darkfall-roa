// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.regions;

public final class SFRegion
extends Enum {
    public static final /* enum */ SFRegion NIFLHEIM = new SFRegion("NIFLHEIM", 0, "Niflheim");
    public static final /* enum */ SFRegion YSSAM = new SFRegion("YSSAM", 1, "Yssam");
    public static final /* enum */ SFRegion RUBAIYAT = new SFRegion("RUBAIYAT", 2, "Rubaiyat");
    public static final /* enum */ SFRegion CAIRN = new SFRegion("CAIRN", 3, "Cairn");
    public static final /* enum */ SFRegion CENTER = new SFRegion("CENTER", 4, "Center");
    public static final /* enum */ SFRegion SEA = new SFRegion("SEA", 5, "Sea");
    private final String gpr;
    private static final /* synthetic */ SFRegion[] gps;

    public static SFRegion[] values() {
        return (SFRegion[])gps.clone();
    }

    public static SFRegion valueOf(String string) {
        return Enum.valueOf(SFRegion.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFRegion() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.gpr = var3_1;
    }

    public String getConfigKey() {
        return this.gpr;
    }

    private static /* synthetic */ SFRegion[] bzv() {
        return new SFRegion[]{NIFLHEIM, YSSAM, RUBAIYAT, CAIRN, CENTER, SEA};
    }

    static {
        gps = SFRegion.bzv();
    }
}

