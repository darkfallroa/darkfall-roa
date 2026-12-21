// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.useableobject;

final class SFGunTank$SFGunTankType
extends Enum {
    public static final /* enum */ SFGunTank$SFGunTankType FUN = new SFGunTank$SFGunTankType("FUN", 0);
    public static final /* enum */ SFGunTank$SFGunTankType WAR = new SFGunTank$SFGunTankType("WAR", 1);
    public static final /* enum */ SFGunTank$SFGunTankType NONE = new SFGunTank$SFGunTankType("NONE", 2);
    private static final /* synthetic */ SFGunTank$SFGunTankType[] spo;

    public static SFGunTank$SFGunTankType[] values() {
        return (SFGunTank$SFGunTankType[])spo.clone();
    }

    public static SFGunTank$SFGunTankType valueOf(String string) {
        return Enum.valueOf(SFGunTank$SFGunTankType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGunTank$SFGunTankType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGunTank$SFGunTankType[] hsd() {
        return new SFGunTank$SFGunTankType[]{FUN, WAR, NONE};
    }

    static {
        spo = SFGunTank$SFGunTankType.hsd();
    }
}

