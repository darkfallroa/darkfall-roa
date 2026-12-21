// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

public final class IObserverTableHeaderButton$SortOrder
extends Enum {
    public static final /* enum */ IObserverTableHeaderButton$SortOrder Ascending = new IObserverTableHeaderButton$SortOrder("Ascending", 0, "asc");
    public static final /* enum */ IObserverTableHeaderButton$SortOrder Descending = new IObserverTableHeaderButton$SortOrder("Descending", 1, "desc");
    private final String booh;
    private static final /* synthetic */ IObserverTableHeaderButton$SortOrder[] booi;

    public static IObserverTableHeaderButton$SortOrder[] values() {
        return (IObserverTableHeaderButton$SortOrder[])booi.clone();
    }

    public static IObserverTableHeaderButton$SortOrder valueOf(String string) {
        return Enum.valueOf(IObserverTableHeaderButton$SortOrder.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IObserverTableHeaderButton$SortOrder() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.booh = var3_1;
    }

    public String toString() {
        return this.booh;
    }

    private static /* synthetic */ IObserverTableHeaderButton$SortOrder[] ryo() {
        return new IObserverTableHeaderButton$SortOrder[]{Ascending, Descending};
    }

    static {
        booi = IObserverTableHeaderButton$SortOrder.ryo();
    }
}

