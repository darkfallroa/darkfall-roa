// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;

class bau {
    static final /* synthetic */ int[] btg;

    static {
        btg = new int[SFWebGateExternalRequest.values().length];
        try {
            bau.btg[SFWebGateExternalRequest.Login.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bau.btg[SFWebGateExternalRequest.ChallengeRequest.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bau.btg[SFWebGateExternalRequest.Characters.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bau.btg[SFWebGateExternalRequest.Sections.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

