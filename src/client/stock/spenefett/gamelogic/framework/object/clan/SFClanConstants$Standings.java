// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanConstants$Standings
extends Enum {
    public static final /* enum */ SFClanConstants$Standings TEN = new SFClanConstants$Standings("TEN", 0, "10", nfb.bsig.fjh());
    public static final /* enum */ SFClanConstants$Standings NINE = new SFClanConstants$Standings("NINE", 1, "9", nfb.bsih.fjh());
    public static final /* enum */ SFClanConstants$Standings EIGHT = new SFClanConstants$Standings("EIGHT", 2, "8", nfb.bsii.fjh());
    public static final /* enum */ SFClanConstants$Standings SEVEN = new SFClanConstants$Standings("SEVEN", 3, "7", nfb.bsij.fjh());
    public static final /* enum */ SFClanConstants$Standings SIX = new SFClanConstants$Standings("SIX", 4, "6", nfb.bsik.fjh());
    public static final /* enum */ SFClanConstants$Standings FIVE = new SFClanConstants$Standings("FIVE", 5, "5", nfb.bsil.fjh());
    public static final /* enum */ SFClanConstants$Standings FOUR = new SFClanConstants$Standings("FOUR", 6, "4", nfb.bsim.fjh());
    public static final /* enum */ SFClanConstants$Standings THREE = new SFClanConstants$Standings("THREE", 7, "3", nfb.bsin.fjh());
    public static final /* enum */ SFClanConstants$Standings TWO = new SFClanConstants$Standings("TWO", 8, "2", nfb.bsio.fjh());
    public static final /* enum */ SFClanConstants$Standings ONE = new SFClanConstants$Standings("ONE", 9, "1", nfb.bsip.fjh());
    public static final /* enum */ SFClanConstants$Standings NEUTRAL = new SFClanConstants$Standings("NEUTRAL", 10, nfb.bsjb.fjh(), nfb.bsiq.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_ONE = new SFClanConstants$Standings("NEG_ONE", 11, "-1", nfb.bsir.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_TWO = new SFClanConstants$Standings("NEG_TWO", 12, "-2", nfb.bsis.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_THREE = new SFClanConstants$Standings("NEG_THREE", 13, "-3", nfb.bsit.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_FOUR = new SFClanConstants$Standings("NEG_FOUR", 14, "-4", nfb.bsiu.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_FIVE = new SFClanConstants$Standings("NEG_FIVE", 15, "-5", nfb.bsiv.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_SIX = new SFClanConstants$Standings("NEG_SIX", 16, "-6", nfb.bsiw.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_SEVEN = new SFClanConstants$Standings("NEG_SEVEN", 17, "-7", nfb.bsix.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_EIGHT = new SFClanConstants$Standings("NEG_EIGHT", 18, "-8", nfb.bsiy.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_NINE = new SFClanConstants$Standings("NEG_NINE", 19, "-9", nfb.bsiz.fjh());
    public static final /* enum */ SFClanConstants$Standings NEG_TEN = new SFClanConstants$Standings("NEG_TEN", 20, "-10", nfb.bsja.fjh());
    private String liq;
    private String lir;
    private static final /* synthetic */ SFClanConstants$Standings[] lis;

    public static SFClanConstants$Standings[] values() {
        return (SFClanConstants$Standings[])lis.clone();
    }

    public static SFClanConstants$Standings valueOf(String string) {
        return Enum.valueOf(SFClanConstants$Standings.class, string);
    }

    public String getStandingVal() {
        return this.liq;
    }

    public String getDescription() {
        return this.lir;
    }

    /*
     * WARNING - void declaration
     */
    private SFClanConstants$Standings() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.liq = var3_1;
        this.lir = var4_2;
    }

    private static /* synthetic */ SFClanConstants$Standings[] egg() {
        return new SFClanConstants$Standings[]{TEN, NINE, EIGHT, SEVEN, SIX, FIVE, FOUR, THREE, TWO, ONE, NEUTRAL, NEG_ONE, NEG_TWO, NEG_THREE, NEG_FOUR, NEG_FIVE, NEG_SIX, NEG_SEVEN, NEG_EIGHT, NEG_NINE, NEG_TEN};
    }

    static {
        lis = SFClanConstants$Standings.egg();
    }
}

