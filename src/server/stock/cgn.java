// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.manager.SFCommandConstants$TeamCommandTypes;

class cgn {
    static final /* synthetic */ int[] ddE;

    static {
        ddE = new int[SFCommandConstants$TeamCommandTypes.values().length];
        try {
            cgn.ddE[SFCommandConstants$TeamCommandTypes.CREATE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cgn.ddE[SFCommandConstants$TeamCommandTypes.JOIN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cgn.ddE[SFCommandConstants$TeamCommandTypes.LEAVE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cgn.ddE[SFCommandConstants$TeamCommandTypes.REMOVE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

