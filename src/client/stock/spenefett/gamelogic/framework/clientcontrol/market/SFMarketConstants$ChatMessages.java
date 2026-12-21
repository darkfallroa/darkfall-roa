// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.market;

public final class SFMarketConstants$ChatMessages
extends Enum {
    public static final /* enum */ SFMarketConstants$ChatMessages SELL_ORDER_CANCEL_SUCCESS = new SFMarketConstants$ChatMessages("SELL_ORDER_CANCEL_SUCCESS", 0, nfb.broj.fjh());
    public static final /* enum */ SFMarketConstants$ChatMessages BUY_ORDER_CANCEL_SUCCESS = new SFMarketConstants$ChatMessages("BUY_ORDER_CANCEL_SUCCESS", 1, nfb.brok.fjh());
    public static final /* enum */ SFMarketConstants$ChatMessages ORDER_CANCEL_FAILED = new SFMarketConstants$ChatMessages("ORDER_CANCEL_FAILED", 2, nfb.brol.fjh());
    public static final /* enum */ SFMarketConstants$ChatMessages ORDER_UPDATE_SUCCESS = new SFMarketConstants$ChatMessages("ORDER_UPDATE_SUCCESS", 3, nfb.brom.fjh());
    public static final /* enum */ SFMarketConstants$ChatMessages ORDER_UPDATE_FAIL = new SFMarketConstants$ChatMessages("ORDER_UPDATE_FAIL", 4, nfb.bron.fjh());
    public static final /* enum */ SFMarketConstants$ChatMessages MARKET_REFRESH = new SFMarketConstants$ChatMessages("MARKET_REFRESH", 5, "");
    private String eyg;
    private static final /* synthetic */ SFMarketConstants$ChatMessages[] eyh;

    public static SFMarketConstants$ChatMessages[] values() {
        return (SFMarketConstants$ChatMessages[])eyh.clone();
    }

    public static SFMarketConstants$ChatMessages valueOf(String string) {
        return Enum.valueOf(SFMarketConstants$ChatMessages.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMarketConstants$ChatMessages() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.eyg = var3_1;
    }

    public String getText() {
        return this.eyg;
    }

    private static /* synthetic */ SFMarketConstants$ChatMessages[] bkb() {
        return new SFMarketConstants$ChatMessages[]{SELL_ORDER_CANCEL_SUCCESS, BUY_ORDER_CANCEL_SUCCESS, ORDER_CANCEL_FAILED, ORDER_UPDATE_SUCCESS, ORDER_UPDATE_FAIL, MARKET_REFRESH};
    }

    static {
        eyh = SFMarketConstants$ChatMessages.bkb();
    }
}

