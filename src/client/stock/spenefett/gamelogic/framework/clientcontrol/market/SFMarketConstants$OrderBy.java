// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.market;

public final class SFMarketConstants$OrderBy
extends Enum {
    public static final /* enum */ SFMarketConstants$OrderBy RESOURCE_NAME = new SFMarketConstants$OrderBy("RESOURCE_NAME", 0);
    public static final /* enum */ SFMarketConstants$OrderBy QUANTITY = new SFMarketConstants$OrderBy("QUANTITY", 1);
    public static final /* enum */ SFMarketConstants$OrderBy PRICE = new SFMarketConstants$OrderBy("PRICE", 2);
    public static final /* enum */ SFMarketConstants$OrderBy LOCATION = new SFMarketConstants$OrderBy("LOCATION", 3);
    public static final /* enum */ SFMarketConstants$OrderBy EXPIRATION = new SFMarketConstants$OrderBy("EXPIRATION", 4);
    public static final /* enum */ SFMarketConstants$OrderBy SELLER = new SFMarketConstants$OrderBy("SELLER", 5);
    public static final /* enum */ SFMarketConstants$OrderBy START_DATE = new SFMarketConstants$OrderBy("START_DATE", 6);
    public static final /* enum */ SFMarketConstants$OrderBy ID = new SFMarketConstants$OrderBy("ID", 7);
    private static final /* synthetic */ SFMarketConstants$OrderBy[] eyi;

    public static SFMarketConstants$OrderBy[] values() {
        return (SFMarketConstants$OrderBy[])eyi.clone();
    }

    public static SFMarketConstants$OrderBy valueOf(String string) {
        return Enum.valueOf(SFMarketConstants$OrderBy.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMarketConstants$OrderBy() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMarketConstants$OrderBy[] bkc() {
        return new SFMarketConstants$OrderBy[]{RESOURCE_NAME, QUANTITY, PRICE, LOCATION, EXPIRATION, SELLER, START_DATE, ID};
    }

    static {
        eyi = SFMarketConstants$OrderBy.bkc();
    }
}

