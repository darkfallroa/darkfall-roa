// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.manager.SFCommandConstants$TeamCommandTypes;

class cgv {
    static final /* synthetic */ int[] ozv;

    static {
        ozv = new int[SFCommandConstants$TeamCommandTypes.values().length];
        try {
            cgv.ozv[SFCommandConstants$TeamCommandTypes.CREATE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cgv.ozv[SFCommandConstants$TeamCommandTypes.REMOVE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cgv.ozv[SFCommandConstants$TeamCommandTypes.JOIN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cgv.ozv[SFCommandConstants$TeamCommandTypes.LEAVE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cgv.ozv[SFCommandConstants$TeamCommandTypes.LIST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

