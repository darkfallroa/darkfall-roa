// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$TitleOwnerType;

class eba {
    static final /* synthetic */ int[] aaxk;

    static {
        aaxk = new int[SFDarkfallConstants$TitleOwnerType.values().length];
        try {
            eba.aaxk[SFDarkfallConstants$TitleOwnerType.SINGLE_PERMANENT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eba.aaxk[SFDarkfallConstants$TitleOwnerType.SINGLE_CHANGEABLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

