// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFDragDropServer$STATE;

class kub {
    static final /* synthetic */ int[] kKM;

    static {
        kKM = new int[SFDragDropServer$STATE.values().length];
        try {
            kub.kKM[SFDragDropServer$STATE.CHECKING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kub.kKM[SFDragDropServer$STATE.ACTIVE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

