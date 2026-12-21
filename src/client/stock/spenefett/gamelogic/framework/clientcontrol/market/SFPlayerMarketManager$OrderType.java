// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.market;

public final class SFPlayerMarketManager$OrderType
extends Enum {
    public static final /* enum */ SFPlayerMarketManager$OrderType SALE = new SFPlayerMarketManager$OrderType("SALE", 0);
    public static final /* enum */ SFPlayerMarketManager$OrderType BUY = new SFPlayerMarketManager$OrderType("BUY", 1);
    static final int ezm;
    private static final /* synthetic */ SFPlayerMarketManager$OrderType[] ezn;

    public static SFPlayerMarketManager$OrderType[] values() {
        return (SFPlayerMarketManager$OrderType[])ezn.clone();
    }

    public static SFPlayerMarketManager$OrderType valueOf(String string) {
        return Enum.valueOf(SFPlayerMarketManager$OrderType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPlayerMarketManager$OrderType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPlayerMarketManager$OrderType[] bkq() {
        return new SFPlayerMarketManager$OrderType[]{SALE, BUY};
    }

    static {
        ezn = SFPlayerMarketManager$OrderType.bkq();
        ezm = SFPlayerMarketManager$OrderType.values().length;
    }
}

