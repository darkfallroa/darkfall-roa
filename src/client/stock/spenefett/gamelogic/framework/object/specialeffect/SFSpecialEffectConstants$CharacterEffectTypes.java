// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect;

public final class SFSpecialEffectConstants$CharacterEffectTypes
extends Enum {
    public static final /* enum */ SFSpecialEffectConstants$CharacterEffectTypes None = new SFSpecialEffectConstants$CharacterEffectTypes("None", 0);
    public static final /* enum */ SFSpecialEffectConstants$CharacterEffectTypes DeathEffect = new SFSpecialEffectConstants$CharacterEffectTypes("DeathEffect", 1);
    private static final /* synthetic */ SFSpecialEffectConstants$CharacterEffectTypes[] yhz;

    public static SFSpecialEffectConstants$CharacterEffectTypes[] values() {
        return (SFSpecialEffectConstants$CharacterEffectTypes[])yhz.clone();
    }

    public static SFSpecialEffectConstants$CharacterEffectTypes valueOf(String string) {
        return Enum.valueOf(SFSpecialEffectConstants$CharacterEffectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSpecialEffectConstants$CharacterEffectTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSpecialEffectConstants$CharacterEffectTypes[] jda() {
        return new SFSpecialEffectConstants$CharacterEffectTypes[]{None, DeathEffect};
    }

    static {
        yhz = SFSpecialEffectConstants$CharacterEffectTypes.jda();
    }
}

