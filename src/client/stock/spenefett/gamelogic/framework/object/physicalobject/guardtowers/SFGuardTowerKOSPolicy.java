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
    private static SFGuardTowerKOSPolicy[] rwh;
    private static final /* synthetic */ SFGuardTowerKOSPolicy[] rwi;

    public static SFGuardTowerKOSPolicy[] values() {
        return (SFGuardTowerKOSPolicy[])rwi.clone();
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
        return rwh.length;
    }

    public static final SFGuardTowerKOSPolicy getValueByOrdinal(int n) {
        return rwh[n];
    }

    public static boolean isSafeOrdinal(int n) {
        return n >= 0 && n < SFGuardTowerKOSPolicy.getValueCount();
    }

    public String toString() {
        switch (this.ordinal()) {
            case 0: {
                return "kill all but allies";
            }
            case 1: {
                return "kill only enemies";
            }
            case 2: {
                return "never attack anyone";
            }
        }
        assert (false);
        return "Unknown";
    }

    private static /* synthetic */ SFGuardTowerKOSPolicy[] hij() {
        return new SFGuardTowerKOSPolicy[]{KillAllButAllies, KillOnlyEnemies, NeverAttack};
    }

    static {
        rwi = SFGuardTowerKOSPolicy.hij();
        rwh = (SFGuardTowerKOSPolicy[])SFGuardTowerKOSPolicy.class.getEnumConstants();
    }
}

