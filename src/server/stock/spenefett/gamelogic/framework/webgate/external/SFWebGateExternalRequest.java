// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.external;

public enum SFWebGateExternalRequest {
    Login,
    ChallengeRequest,
    Characters,
    Sections;


    public static SFWebGateExternalRequest getRequestByType(int n2) {
        if (SFWebGateExternalRequest.values().length > n2 && n2 >= 0) {
            return SFWebGateExternalRequest.values()[n2];
        }
        return Login;
    }
}

