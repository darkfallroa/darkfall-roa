// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFIObserverForItemsMarket$Type
extends Enum {
    public static final /* enum */ SFIObserverForItemsMarket$Type Sell = new SFIObserverForItemsMarket$Type("Sell", 0);
    public static final /* enum */ SFIObserverForItemsMarket$Type Buy = new SFIObserverForItemsMarket$Type("Buy", 1);
    public static final /* enum */ SFIObserverForItemsMarket$Type View = new SFIObserverForItemsMarket$Type("View", 2);
    private static final /* synthetic */ SFIObserverForItemsMarket$Type[] aolh;

    public static SFIObserverForItemsMarket$Type[] values() {
        return (SFIObserverForItemsMarket$Type[])aolh.clone();
    }

    public static SFIObserverForItemsMarket$Type valueOf(String string) {
        return Enum.valueOf(SFIObserverForItemsMarket$Type.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFIObserverForItemsMarket$Type() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFIObserverForItemsMarket$Type[] mln() {
        return new SFIObserverForItemsMarket$Type[]{Sell, Buy, View};
    }

    static {
        aolh = SFIObserverForItemsMarket$Type.mln();
    }
}

