// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util.target;

public final class SFAIMonsterTarget$SFAIWeaponWieldedType
extends Enum {
    public static final /* enum */ SFAIMonsterTarget$SFAIWeaponWieldedType MAGIC = new SFAIMonsterTarget$SFAIWeaponWieldedType("MAGIC", 0);
    public static final /* enum */ SFAIMonsterTarget$SFAIWeaponWieldedType MELEE = new SFAIMonsterTarget$SFAIWeaponWieldedType("MELEE", 1);
    public static final /* enum */ SFAIMonsterTarget$SFAIWeaponWieldedType NONE = new SFAIMonsterTarget$SFAIWeaponWieldedType("NONE", 2);
    public static final /* enum */ SFAIMonsterTarget$SFAIWeaponWieldedType RANGE = new SFAIMonsterTarget$SFAIWeaponWieldedType("RANGE", 3);
    public static final /* enum */ SFAIMonsterTarget$SFAIWeaponWieldedType THROW = new SFAIMonsterTarget$SFAIWeaponWieldedType("THROW", 4);
    private static final /* synthetic */ SFAIMonsterTarget$SFAIWeaponWieldedType[] jix;

    public static SFAIMonsterTarget$SFAIWeaponWieldedType[] values() {
        return (SFAIMonsterTarget$SFAIWeaponWieldedType[])jix.clone();
    }

    public static SFAIMonsterTarget$SFAIWeaponWieldedType valueOf(String string) {
        return Enum.valueOf(SFAIMonsterTarget$SFAIWeaponWieldedType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIMonsterTarget$SFAIWeaponWieldedType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIMonsterTarget$SFAIWeaponWieldedType[] dpz() {
        return new SFAIMonsterTarget$SFAIWeaponWieldedType[]{MAGIC, MELEE, NONE, RANGE, THROW};
    }

    static {
        jix = SFAIMonsterTarget$SFAIWeaponWieldedType.dpz();
    }
}

