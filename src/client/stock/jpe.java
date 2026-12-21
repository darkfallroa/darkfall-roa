// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;

class jpe {
    static final /* synthetic */ int[] avhf;

    static {
        avhf = new int[SFGuiMarkerRequestMessage$OPERATION.values().length];
        try {
            jpe.avhf[SFGuiMarkerRequestMessage$OPERATION.CREATE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpe.avhf[SFGuiMarkerRequestMessage$OPERATION.DELETE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jpe.avhf[SFGuiMarkerRequestMessage$OPERATION.MODIFY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

