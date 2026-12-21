// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class biz {
    static final /* synthetic */ int[] cvf;

    static {
        cvf = new int[SFManagerForCitybuilding$SESSIONSTATE.values().length];
        try {
            biz.cvf[SFManagerForCitybuilding$SESSIONSTATE.INACTIVE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            biz.cvf[SFManagerForCitybuilding$SESSIONSTATE.CATEGORIES.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            biz.cvf[SFManagerForCitybuilding$SESSIONSTATE.ITEMS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

