// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

class clm {
    static final /* synthetic */ int[] dJl;

    static {
        dJl = new int[SFPaperdollConstants$LayerTypes.values().length];
        try {
            clm.dJl[SFPaperdollConstants$LayerTypes.LAYER_HELMET.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            clm.dJl[SFPaperdollConstants$LayerTypes.LAYER_TORSO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

