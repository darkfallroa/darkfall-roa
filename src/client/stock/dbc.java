// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;

class dbc {
    static final /* synthetic */ int[] tdr;

    static {
        tdr = new int[SFCityType.values().length];
        try {
            dbc.tdr[SFCityType.FactionCity.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbc.tdr[SFCityType.FactionHamlet.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

