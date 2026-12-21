// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.glyph;

public final class SFGlyphRule
extends Enum {
    public static final /* enum */ SFGlyphRule NO_RULES = new SFGlyphRule("NO_RULES", 0, nfb.bsfr.fjh(), nfb.bsfs.fjh());
    public static final /* enum */ SFGlyphRule CLAN_ONLY = new SFGlyphRule("CLAN_ONLY", 1, nfb.bsft.fjh(), nfb.bsfu.fjh());
    public static final /* enum */ SFGlyphRule ALLIES = new SFGlyphRule("ALLIES", 2, nfb.bsfv.fjh(), nfb.bsfw.fjh());
    public static final /* enum */ SFGlyphRule TAX_OPTION = new SFGlyphRule("TAX_OPTION", 3, nfb.bsfx.fjh(), nfb.bsfy.fjh());
    public static final /* enum */ SFGlyphRule TAX_AMOUNT = new SFGlyphRule("TAX_AMOUNT", 4, nfb.bsfz.fjh(), nfb.bsga.fjh());
    private final String mab;
    private final String mac;
    private static SFGlyphRule[] mad;
    private static final /* synthetic */ SFGlyphRule[] mae;

    public static SFGlyphRule[] values() {
        return (SFGlyphRule[])mae.clone();
    }

    public static SFGlyphRule valueOf(String string) {
        return Enum.valueOf(SFGlyphRule.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFGlyphRule() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.mab = var3_1;
        this.mac = var4_2;
    }

    public static SFGlyphRule[] getValuesArray() {
        if (mad == null) {
            mad = SFGlyphRule.values();
        }
        return mad;
    }

    public String getDisplayName() {
        return this.mab;
    }

    public String getDescription() {
        return this.mac;
    }

    private static /* synthetic */ SFGlyphRule[] erh() {
        return new SFGlyphRule[]{NO_RULES, CLAN_ONLY, ALLIES, TAX_OPTION, TAX_AMOUNT};
    }

    static {
        mae = SFGlyphRule.erh();
    }
}

