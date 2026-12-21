// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.globalmarket;

public final class SFComponentMarketOtherFilterSection$TileOption
extends Enum {
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption All = new SFComponentMarketOtherFilterSection$TileOption("All", 0, nfb.brpd.fjh(), null);
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption Charybdis = new SFComponentMarketOtherFilterSection$TileOption("Charybdis", 1, "Charybdis", "h18");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption FlamingSkull = new SFComponentMarketOtherFilterSection$TileOption("FlamingSkull", 2, "Flaming Skull", "v13");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption Hintenfau = new SFComponentMarketOtherFilterSection$TileOption("Hintenfau", 3, "Hintenfau", "n16");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption Jhali = new SFComponentMarketOtherFilterSection$TileOption("Jhali", 4, "Jhali", "j27");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption RedMoon = new SFComponentMarketOtherFilterSection$TileOption("RedMoon", 5, "Red Moon", "j12");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption Sanguine = new SFComponentMarketOtherFilterSection$TileOption("Sanguine", 6, "Sanguine", "u19");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption Shoal = new SFComponentMarketOtherFilterSection$TileOption("Shoal", 7, "Shoal", "n23");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption Simiran = new SFComponentMarketOtherFilterSection$TileOption("Simiran", 8, "Simiran", "y25");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption Tolenque = new SFComponentMarketOtherFilterSection$TileOption("Tolenque", 9, "Tolenque", "y06");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption WhiteView = new SFComponentMarketOtherFilterSection$TileOption("WhiteView", 10, "White View", "g07");
    public static final /* enum */ SFComponentMarketOtherFilterSection$TileOption YmirsTear = new SFComponentMarketOtherFilterSection$TileOption("YmirsTear", 11, "Ymir's Tear", "p09");
    final String atsl;
    private final String atsm;
    public static final SFComponentMarketOtherFilterSection$TileOption[] VALUES;
    private static final /* synthetic */ SFComponentMarketOtherFilterSection$TileOption[] atsn;

    public static SFComponentMarketOtherFilterSection$TileOption[] values() {
        return (SFComponentMarketOtherFilterSection$TileOption[])atsn.clone();
    }

    public static SFComponentMarketOtherFilterSection$TileOption valueOf(String string) {
        return Enum.valueOf(SFComponentMarketOtherFilterSection$TileOption.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFComponentMarketOtherFilterSection$TileOption() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.atsl = var3_1;
        this.atsm = var4_2;
    }

    public String getTileID() {
        return this.atsm;
    }

    private static /* synthetic */ SFComponentMarketOtherFilterSection$TileOption[] nvi() {
        return new SFComponentMarketOtherFilterSection$TileOption[]{All, Charybdis, FlamingSkull, Hintenfau, Jhali, RedMoon, Sanguine, Shoal, Simiran, Tolenque, WhiteView, YmirsTear};
    }

    static {
        atsn = SFComponentMarketOtherFilterSection$TileOption.nvi();
        VALUES = SFComponentMarketOtherFilterSection$TileOption.values();
    }
}

