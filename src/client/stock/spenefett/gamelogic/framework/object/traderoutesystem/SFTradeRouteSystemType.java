// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.traderoutesystem;

public final class SFTradeRouteSystemType
extends Enum {
    public static final /* enum */ SFTradeRouteSystemType NO_TYPE = new SFTradeRouteSystemType("NO_TYPE", 0);
    public static final /* enum */ SFTradeRouteSystemType NORMAL_TRADING_ROUTE = new SFTradeRouteSystemType("NORMAL_TRADING_ROUTE", 1);
    public static SFTradeRouteSystemType[] Values;
    private static final /* synthetic */ SFTradeRouteSystemType[] yxp;

    public static SFTradeRouteSystemType[] values() {
        return (SFTradeRouteSystemType[])yxp.clone();
    }

    public static SFTradeRouteSystemType valueOf(String string) {
        return Enum.valueOf(SFTradeRouteSystemType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTradeRouteSystemType() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFTradeRouteSystemType.getValueCount();
    }

    public static final SFTradeRouteSystemType getValueByOrdinal(int n) {
        return Values[n];
    }

    private static /* synthetic */ SFTradeRouteSystemType[] jmb() {
        return new SFTradeRouteSystemType[]{NO_TYPE, NORMAL_TRADING_ROUTE};
    }

    static {
        yxp = SFTradeRouteSystemType.jmb();
        Values = (SFTradeRouteSystemType[])SFTradeRouteSystemType.class.getEnumConstants();
    }
}

