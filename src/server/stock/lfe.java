// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ModificationTypes;

class lfe {
    static final /* synthetic */ int[] kWV;

    static {
        kWV = new int[SFConstraintConstants$ModificationTypes.values().length];
        try {
            lfe.kWV[SFConstraintConstants$ModificationTypes.DECREASE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lfe.kWV[SFConstraintConstants$ModificationTypes.INCREASE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lfe.kWV[SFConstraintConstants$ModificationTypes.WITHIN_RANGE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

