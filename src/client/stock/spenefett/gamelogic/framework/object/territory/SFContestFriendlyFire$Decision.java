// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.territory;

public final class SFContestFriendlyFire$Decision
extends Enum {
    public static final /* enum */ SFContestFriendlyFire$Decision NONE = new SFContestFriendlyFire$Decision("NONE", 0);
    public static final /* enum */ SFContestFriendlyFire$Decision TAG = new SFContestFriendlyFire$Decision("TAG", 1);
    public static final /* enum */ SFContestFriendlyFire$Decision UNTAG = new SFContestFriendlyFire$Decision("UNTAG", 2);
    public static final /* enum */ SFContestFriendlyFire$Decision RETAG = new SFContestFriendlyFire$Decision("RETAG", 3);
    private static final /* synthetic */ SFContestFriendlyFire$Decision[] cpgx;

    public static SFContestFriendlyFire$Decision[] values() {
        return (SFContestFriendlyFire$Decision[])cpgx.clone();
    }

    public static SFContestFriendlyFire$Decision valueOf(String string) {
        return Enum.valueOf(SFContestFriendlyFire$Decision.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFContestFriendlyFire$Decision() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFContestFriendlyFire$Decision[] xjk() {
        return new SFContestFriendlyFire$Decision[]{NONE, TAG, UNTAG, RETAG};
    }

    static {
        cpgx = SFContestFriendlyFire$Decision.xjk();
    }
}

