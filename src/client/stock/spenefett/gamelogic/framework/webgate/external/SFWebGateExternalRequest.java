// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.external;

public final class SFWebGateExternalRequest
extends Enum {
    public static final /* enum */ SFWebGateExternalRequest Login = new SFWebGateExternalRequest("Login", 0);
    public static final /* enum */ SFWebGateExternalRequest ChallengeRequest = new SFWebGateExternalRequest("ChallengeRequest", 1);
    public static final /* enum */ SFWebGateExternalRequest Characters = new SFWebGateExternalRequest("Characters", 2);
    public static final /* enum */ SFWebGateExternalRequest Sections = new SFWebGateExternalRequest("Sections", 3);
    private static final /* synthetic */ SFWebGateExternalRequest[] accl;

    public static SFWebGateExternalRequest[] values() {
        return (SFWebGateExternalRequest[])accl.clone();
    }

    public static SFWebGateExternalRequest valueOf(String string) {
        return Enum.valueOf(SFWebGateExternalRequest.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWebGateExternalRequest() {
        void var2_-1;
        void var1_-1;
    }

    public static SFWebGateExternalRequest getRequestByType(int n) {
        if (SFWebGateExternalRequest.values().length > n && n >= 0) {
            return SFWebGateExternalRequest.values()[n];
        }
        return Login;
    }

    private static /* synthetic */ SFWebGateExternalRequest[] knn() {
        return new SFWebGateExternalRequest[]{Login, ChallengeRequest, Characters, Sections};
    }

    static {
        accl = SFWebGateExternalRequest.knn();
    }
}

