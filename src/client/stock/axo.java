// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;

class axo {
    static final /* synthetic */ int[] hci;

    static {
        hci = new int[SFConstraintConstants$CheckTypes.values().length];
        try {
            axo.hci[SFConstraintConstants$CheckTypes.CHECK_INITIAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            axo.hci[SFConstraintConstants$CheckTypes.CHECK_INITIAL_AND_PERFORMING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            axo.hci[SFConstraintConstants$CheckTypes.CHECK_PERFORMING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

