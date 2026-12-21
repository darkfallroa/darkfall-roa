// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;

public class boo {
    public static final /* synthetic */ int[] ltj;

    static {
        ltj = new int[SFCityType.values().length];
        try {
            boo.ltj[SFCityType.ClanCity.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            boo.ltj[SFCityType.ClanHamlet.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

