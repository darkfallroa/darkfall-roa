// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.market;

public final class SFMarketConstants$OrderLength
extends Enum {
    public static final /* enum */ SFMarketConstants$OrderLength INSTANT = new SFMarketConstants$OrderLength("INSTANT", 0, nfb.broo.fjh(), 0);
    public static final /* enum */ SFMarketConstants$OrderLength ONE_MONTH = new SFMarketConstants$OrderLength("ONE_MONTH", 1, nfb.brop.fjh(), 30);
    public static final /* enum */ SFMarketConstants$OrderLength TWO_WEEKS = new SFMarketConstants$OrderLength("TWO_WEEKS", 2, nfb.broq.fjh(), 14);
    public static final /* enum */ SFMarketConstants$OrderLength ONE_WEEK = new SFMarketConstants$OrderLength("ONE_WEEK", 3, nfb.bror.fjh(), 7);
    public static final /* enum */ SFMarketConstants$OrderLength THREE_DAYS = new SFMarketConstants$OrderLength("THREE_DAYS", 4, nfb.bros.fjh(), 3);
    public static final /* enum */ SFMarketConstants$OrderLength ONE_DAY = new SFMarketConstants$OrderLength("ONE_DAY", 5, nfb.brot.fjh(), 1);
    private final String eyj;
    private final int eyk;
    public static final SFMarketConstants$OrderLength[] VALUES;
    private static final /* synthetic */ SFMarketConstants$OrderLength[] eyl;

    public static SFMarketConstants$OrderLength[] values() {
        return (SFMarketConstants$OrderLength[])eyl.clone();
    }

    public static SFMarketConstants$OrderLength valueOf(String string) {
        return Enum.valueOf(SFMarketConstants$OrderLength.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFMarketConstants$OrderLength() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.eyj = var3_1;
        this.eyk = var4_2;
    }

    public String getLabel() {
        return this.eyj;
    }

    public int getDays() {
        return this.eyk;
    }

    public int getHours() {
        return this.eyk * 24;
    }

    private static /* synthetic */ SFMarketConstants$OrderLength[] bkd() {
        return new SFMarketConstants$OrderLength[]{INSTANT, ONE_MONTH, TWO_WEEKS, ONE_WEEK, THREE_DAYS, ONE_DAY};
    }

    static {
        eyl = SFMarketConstants$OrderLength.bkd();
        VALUES = SFMarketConstants$OrderLength.values();
    }
}

