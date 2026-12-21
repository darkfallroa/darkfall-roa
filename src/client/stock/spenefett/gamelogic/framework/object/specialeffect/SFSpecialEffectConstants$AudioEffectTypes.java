// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect;

public final class SFSpecialEffectConstants$AudioEffectTypes
extends Enum {
    public static final /* enum */ SFSpecialEffectConstants$AudioEffectTypes SINGLE_AUDIO = new SFSpecialEffectConstants$AudioEffectTypes("SINGLE_AUDIO", 0);
    public static final /* enum */ SFSpecialEffectConstants$AudioEffectTypes RANDOM_SINGLE_AUDIO = new SFSpecialEffectConstants$AudioEffectTypes("RANDOM_SINGLE_AUDIO", 1);
    public static final /* enum */ SFSpecialEffectConstants$AudioEffectTypes RANDOM_SINGLE_CHANCE_AUDIO = new SFSpecialEffectConstants$AudioEffectTypes("RANDOM_SINGLE_CHANCE_AUDIO", 2);
    private static final /* synthetic */ SFSpecialEffectConstants$AudioEffectTypes[] yhy;

    public static SFSpecialEffectConstants$AudioEffectTypes[] values() {
        return (SFSpecialEffectConstants$AudioEffectTypes[])yhy.clone();
    }

    public static SFSpecialEffectConstants$AudioEffectTypes valueOf(String string) {
        return Enum.valueOf(SFSpecialEffectConstants$AudioEffectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSpecialEffectConstants$AudioEffectTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSpecialEffectConstants$AudioEffectTypes[] jcz() {
        return new SFSpecialEffectConstants$AudioEffectTypes[]{SINGLE_AUDIO, RANDOM_SINGLE_AUDIO, RANDOM_SINGLE_CHANCE_AUDIO};
    }

    static {
        yhy = SFSpecialEffectConstants$AudioEffectTypes.jcz();
    }
}

