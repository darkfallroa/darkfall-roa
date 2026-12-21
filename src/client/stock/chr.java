// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.manager.SFCommandConstants$TeamCommandTypes;

class chr {
    static final /* synthetic */ int[] pdw;

    static {
        pdw = new int[SFCommandConstants$TeamCommandTypes.values().length];
        try {
            chr.pdw[SFCommandConstants$TeamCommandTypes.CREATE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            chr.pdw[SFCommandConstants$TeamCommandTypes.JOIN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            chr.pdw[SFCommandConstants$TeamCommandTypes.LEAVE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            chr.pdw[SFCommandConstants$TeamCommandTypes.REMOVE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

