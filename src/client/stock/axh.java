// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ModificationTypes;

class axh {
    static final /* synthetic */ int[] hbo;

    static {
        hbo = new int[SFConstraintConstants$ModificationTypes.values().length];
        try {
            axh.hbo[SFConstraintConstants$ModificationTypes.DECREASE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            axh.hbo[SFConstraintConstants$ModificationTypes.INCREASE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            axh.hbo[SFConstraintConstants$ModificationTypes.WITHIN_RANGE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

