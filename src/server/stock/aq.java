// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;

class aq {
    static final /* synthetic */ int[] bg;

    static {
        bg = new int[SFWebGateRequestOwner.values().length];
        try {
            aq.bg[SFWebGateRequestOwner.EXTERNAL_BROWSER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aq.bg[SFWebGateRequestOwner.JOURNAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aq.bg[SFWebGateRequestOwner.CLAN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

