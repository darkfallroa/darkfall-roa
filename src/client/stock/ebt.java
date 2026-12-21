// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;

class ebt {
    static final /* synthetic */ int[] abkv;

    static {
        abkv = new int[SFWebGateRequestOwner.values().length];
        try {
            ebt.abkv[SFWebGateRequestOwner.EXTERNAL_BROWSER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebt.abkv[SFWebGateRequestOwner.JOURNAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ebt.abkv[SFWebGateRequestOwner.CLAN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

