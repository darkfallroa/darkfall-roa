// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.traderoutesystem;

public enum SFTradeRouteSystemType {
    NO_TYPE,
    NORMAL_TRADING_ROUTE;

    public static SFTradeRouteSystemType[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFTradeRouteSystemType.getValueCount();
    }

    public static final SFTradeRouteSystemType getValueByOrdinal(int n2) {
        return Values[n2];
    }

    static {
        Values = (SFTradeRouteSystemType[])SFTradeRouteSystemType.class.getEnumConstants();
    }
}

