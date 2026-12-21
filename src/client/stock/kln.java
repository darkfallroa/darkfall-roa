// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$TitleType;

class kln {
    static final /* synthetic */ int[] azai;

    static {
        azai = new int[SFDarkfallConstants$TitleType.values().length];
        try {
            kln.azai[SFDarkfallConstants$TitleType.PREFIX.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kln.azai[SFDarkfallConstants$TitleType.SUFFIX.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

