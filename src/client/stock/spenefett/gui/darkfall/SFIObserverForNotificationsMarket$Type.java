// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFIObserverForNotificationsMarket$Type
extends Enum {
    public static final /* enum */ SFIObserverForNotificationsMarket$Type Update = new SFIObserverForNotificationsMarket$Type("Update", 0);
    public static final /* enum */ SFIObserverForNotificationsMarket$Type Cancel = new SFIObserverForNotificationsMarket$Type("Cancel", 1);
    public static final /* enum */ SFIObserverForNotificationsMarket$Type Buy = new SFIObserverForNotificationsMarket$Type("Buy", 2);
    public static final /* enum */ SFIObserverForNotificationsMarket$Type Sell = new SFIObserverForNotificationsMarket$Type("Sell", 3);
    private static final /* synthetic */ SFIObserverForNotificationsMarket$Type[] aoli;

    public static SFIObserverForNotificationsMarket$Type[] values() {
        return (SFIObserverForNotificationsMarket$Type[])aoli.clone();
    }

    public static SFIObserverForNotificationsMarket$Type valueOf(String string) {
        return Enum.valueOf(SFIObserverForNotificationsMarket$Type.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFIObserverForNotificationsMarket$Type() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFIObserverForNotificationsMarket$Type[] mlo() {
        return new SFIObserverForNotificationsMarket$Type[]{Update, Cancel, Buy, Sell};
    }

    static {
        aoli = SFIObserverForNotificationsMarket$Type.mlo();
    }
}

