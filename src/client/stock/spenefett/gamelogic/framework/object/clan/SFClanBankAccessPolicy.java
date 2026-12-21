// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanBankAccessPolicy
extends Enum {
    public static final /* enum */ SFClanBankAccessPolicy AccessToAll = new SFClanBankAccessPolicy("AccessToAll", 0);
    public static final /* enum */ SFClanBankAccessPolicy AccessToAllButEnemies = new SFClanBankAccessPolicy("AccessToAllButEnemies", 1);
    public static final /* enum */ SFClanBankAccessPolicy AccessToAllies = new SFClanBankAccessPolicy("AccessToAllies", 2);
    public static final /* enum */ SFClanBankAccessPolicy AccessOnlyToClan = new SFClanBankAccessPolicy("AccessOnlyToClan", 3);
    private static SFClanBankAccessPolicy[] lgm;
    private static final /* synthetic */ SFClanBankAccessPolicy[] lgn;

    public static SFClanBankAccessPolicy[] values() {
        return (SFClanBankAccessPolicy[])lgn.clone();
    }

    public static SFClanBankAccessPolicy valueOf(String string) {
        return Enum.valueOf(SFClanBankAccessPolicy.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanBankAccessPolicy() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return lgm.length;
    }

    public static final SFClanBankAccessPolicy getValueByOrdinal(int n) {
        return lgm[n];
    }

    public static boolean isSafeOrdinal(int n) {
        return n >= 0 && n < SFClanBankAccessPolicy.getValueCount();
    }

    public String toString() {
        switch (this.ordinal()) {
            case 0: {
                return "Access to all";
            }
            case 1: {
                return "Access to all but enemies";
            }
            case 2: {
                return "Access to allies";
            }
            case 3: {
                return "Access only to clan members";
            }
        }
        assert (false);
        return "Unknown";
    }

    private static /* synthetic */ SFClanBankAccessPolicy[] ega() {
        return new SFClanBankAccessPolicy[]{AccessToAll, AccessToAllButEnemies, AccessToAllies, AccessOnlyToClan};
    }

    static {
        lgn = SFClanBankAccessPolicy.ega();
        lgm = (SFClanBankAccessPolicy[])SFClanBankAccessPolicy.class.getEnumConstants();
    }
}

