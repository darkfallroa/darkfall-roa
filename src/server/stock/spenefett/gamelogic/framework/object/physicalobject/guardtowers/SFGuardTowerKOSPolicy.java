// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.guardtowers;

public final class SFGuardTowerKOSPolicy
extends Enum {
    public static final /* enum */ SFGuardTowerKOSPolicy KillAllButAllies = new SFGuardTowerKOSPolicy("KillAllButAllies", 0);
    public static final /* enum */ SFGuardTowerKOSPolicy KillOnlyEnemies = new SFGuardTowerKOSPolicy("KillOnlyEnemies", 1);
    public static final /* enum */ SFGuardTowerKOSPolicy NeverAttack = new SFGuardTowerKOSPolicy("NeverAttack", 2);
    private static SFGuardTowerKOSPolicy[] iYl;
    private static final /* synthetic */ SFGuardTowerKOSPolicy[] iYm;

    public static SFGuardTowerKOSPolicy[] values() {
        return (SFGuardTowerKOSPolicy[])iYm.clone();
    }

    public static SFGuardTowerKOSPolicy valueOf(String string) {
        return Enum.valueOf(SFGuardTowerKOSPolicy.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGuardTowerKOSPolicy() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return iYl.length;
    }

    public static final SFGuardTowerKOSPolicy getValueByOrdinal(int n2) {
        return iYl[n2];
    }

    public static boolean isSafeOrdinal(int n2) {
        return n2 >= 0 && n2 < SFGuardTowerKOSPolicy.getValueCount();
    }

    public String toString() {
        switch (this) {
            case KillAllButAllies: {
                return "kill all but allies";
            }
            case KillOnlyEnemies: {
                return "kill only enemies";
            }
            case NeverAttack: {
                return "never attack anyone";
            }
        }
        assert (false);
        return "Unknown";
    }

    static {
        iYm = new SFGuardTowerKOSPolicy[]{KillAllButAllies, KillOnlyEnemies, NeverAttack};
        iYl = (SFGuardTowerKOSPolicy[])SFGuardTowerKOSPolicy.class.getEnumConstants();
    }
}

