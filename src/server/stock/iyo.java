// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.IObserverForMarkers$Type;

class iyo {
    static final /* synthetic */ int[] jpk;

    static {
        jpk = new int[IObserverForMarkers$Type.values().length];
        try {
            iyo.jpk[IObserverForMarkers$Type.Created.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iyo.jpk[IObserverForMarkers$Type.Deleted.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iyo.jpk[IObserverForMarkers$Type.Updated.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

