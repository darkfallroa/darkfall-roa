// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;

class fiv {
    static final /* synthetic */ int[] geE;

    static {
        geE = new int[SFConstraintConstants$CheckTypes.values().length];
        try {
            fiv.geE[SFConstraintConstants$CheckTypes.CHECK_INITIAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fiv.geE[SFConstraintConstants$CheckTypes.CHECK_INITIAL_AND_PERFORMING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fiv.geE[SFConstraintConstants$CheckTypes.CHECK_PERFORMING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

