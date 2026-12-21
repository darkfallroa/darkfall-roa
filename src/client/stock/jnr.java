// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFItemInteractionDispatcher$InteractionEvent;

class jnr {
    static final /* synthetic */ int[] avbu;

    static {
        avbu = new int[SFItemInteractionDispatcher$InteractionEvent.values().length];
        try {
            jnr.avbu[SFItemInteractionDispatcher$InteractionEvent.LEFT_CLICK_PRESSED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jnr.avbu[SFItemInteractionDispatcher$InteractionEvent.RIGHT_CLICK_PRESSED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jnr.avbu[SFItemInteractionDispatcher$InteractionEvent.KEY_PRESSED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

