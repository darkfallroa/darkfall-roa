// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class IObserverForMarkers$Type
extends Enum {
    public static final /* enum */ IObserverForMarkers$Type Created = new IObserverForMarkers$Type("Created", 0);
    public static final /* enum */ IObserverForMarkers$Type Deleted = new IObserverForMarkers$Type("Deleted", 1);
    public static final /* enum */ IObserverForMarkers$Type Updated = new IObserverForMarkers$Type("Updated", 2);
    private static final /* synthetic */ IObserverForMarkers$Type[] alhh;

    public static IObserverForMarkers$Type[] values() {
        return (IObserverForMarkers$Type[])alhh.clone();
    }

    public static IObserverForMarkers$Type valueOf(String string) {
        return Enum.valueOf(IObserverForMarkers$Type.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IObserverForMarkers$Type() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ IObserverForMarkers$Type[] lyg() {
        return new IObserverForMarkers$Type[]{Created, Deleted, Updated};
    }

    static {
        alhh = IObserverForMarkers$Type.lyg();
    }
}

