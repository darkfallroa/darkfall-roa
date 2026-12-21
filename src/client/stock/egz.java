// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;

class egz {
    static final /* synthetic */ int[] acck;

    static {
        acck = new int[SFWebGateExternalRequest.values().length];
        try {
            egz.acck[SFWebGateExternalRequest.Login.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egz.acck[SFWebGateExternalRequest.ChallengeRequest.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egz.acck[SFWebGateExternalRequest.Characters.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            egz.acck[SFWebGateExternalRequest.Sections.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

