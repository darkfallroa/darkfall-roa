// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util.target;

public final class SFAIMonsterTarget$SFAITargetType
extends Enum {
    public static final /* enum */ SFAIMonsterTarget$SFAITargetType ARTILLERY = new SFAIMonsterTarget$SFAITargetType("ARTILLERY", 0);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetType MONSTER = new SFAIMonsterTarget$SFAITargetType("MONSTER", 1);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetType MOUNT = new SFAIMonsterTarget$SFAITargetType("MOUNT", 2);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetType PLAYER = new SFAIMonsterTarget$SFAITargetType("PLAYER", 3);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetType SHIP = new SFAIMonsterTarget$SFAITargetType("SHIP", 4);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetType SPAWN = new SFAIMonsterTarget$SFAITargetType("SPAWN", 5);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetType WILDLIFE = new SFAIMonsterTarget$SFAITargetType("WILDLIFE", 6);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetType VEHICLE_WAR = new SFAIMonsterTarget$SFAITargetType("VEHICLE_WAR", 7);
    public static final /* enum */ SFAIMonsterTarget$SFAITargetType VEHICLE_FUN = new SFAIMonsterTarget$SFAITargetType("VEHICLE_FUN", 8);
    private static final /* synthetic */ SFAIMonsterTarget$SFAITargetType[] jiw;

    public static SFAIMonsterTarget$SFAITargetType[] values() {
        return (SFAIMonsterTarget$SFAITargetType[])jiw.clone();
    }

    public static SFAIMonsterTarget$SFAITargetType valueOf(String string) {
        return Enum.valueOf(SFAIMonsterTarget$SFAITargetType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIMonsterTarget$SFAITargetType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIMonsterTarget$SFAITargetType[] dpy() {
        return new SFAIMonsterTarget$SFAITargetType[]{ARTILLERY, MONSTER, MOUNT, PLAYER, SHIP, SPAWN, WILDLIFE, VEHICLE_WAR, VEHICLE_FUN};
    }

    static {
        jiw = SFAIMonsterTarget$SFAITargetType.dpy();
    }
}

