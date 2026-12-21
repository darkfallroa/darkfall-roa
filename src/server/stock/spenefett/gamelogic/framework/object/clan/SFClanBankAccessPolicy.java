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
    private static SFClanBankAccessPolicy[] lGB;
    private static final /* synthetic */ SFClanBankAccessPolicy[] lGC;

    public static SFClanBankAccessPolicy[] values() {
        return (SFClanBankAccessPolicy[])lGC.clone();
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
        return lGB.length;
    }

    public static final SFClanBankAccessPolicy getValueByOrdinal(int n2) {
        return lGB[n2];
    }

    public static boolean isSafeOrdinal(int n2) {
        return n2 >= 0 && n2 < SFClanBankAccessPolicy.getValueCount();
    }

    public String toString() {
        switch (this) {
            case AccessToAll: {
                return "Access to all";
            }
            case AccessToAllButEnemies: {
                return "Access to all but enemies";
            }
            case AccessToAllies: {
                return "Access to allies";
            }
            case AccessOnlyToClan: {
                return "Access only to clan members";
            }
        }
        assert (false);
        return "Unknown";
    }

    static {
        lGC = new SFClanBankAccessPolicy[]{AccessToAll, AccessToAllButEnemies, AccessToAllies, AccessOnlyToClan};
        lGB = (SFClanBankAccessPolicy[])SFClanBankAccessPolicy.class.getEnumConstants();
    }
}

