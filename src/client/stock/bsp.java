// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.event.SFGlobalEventType;

class bsp {
    static final /* synthetic */ int[] mtx;

    static {
        mtx = new int[SFGlobalEventType.values().length];
        try {
            bsp.mtx[SFGlobalEventType.SFX_FIREWORKS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

