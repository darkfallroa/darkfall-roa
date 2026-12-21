// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class jsw {
    static final /* synthetic */ int[] avux;

    static {
        avux = new int[SFManagerForCitybuilding$SESSIONSTATE.values().length];
        try {
            jsw.avux[SFManagerForCitybuilding$SESSIONSTATE.INACTIVE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsw.avux[SFManagerForCitybuilding$SESSIONSTATE.CATEGORIES.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsw.avux[SFManagerForCitybuilding$SESSIONSTATE.ITEMS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsw.avux[SFManagerForCitybuilding$SESSIONSTATE.MAINTENANCE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

