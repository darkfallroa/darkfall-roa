// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class IObserverForItems$Type
extends Enum {
    public static final /* enum */ IObserverForItems$Type Created = new IObserverForItems$Type("Created", 0);
    public static final /* enum */ IObserverForItems$Type Deleted = new IObserverForItems$Type("Deleted", 1);
    public static final /* enum */ IObserverForItems$Type Updated = new IObserverForItems$Type("Updated", 2);
    private static final /* synthetic */ IObserverForItems$Type[] alhg;

    public static IObserverForItems$Type[] values() {
        return (IObserverForItems$Type[])alhg.clone();
    }

    public static IObserverForItems$Type valueOf(String string) {
        return Enum.valueOf(IObserverForItems$Type.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IObserverForItems$Type() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ IObserverForItems$Type[] lyf() {
        return new IObserverForItems$Type[]{Created, Deleted, Updated};
    }

    static {
        alhg = IObserverForItems$Type.lyf();
    }
}

