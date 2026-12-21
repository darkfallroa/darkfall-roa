// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFXPGainCategories;

public class dhg {
    public static final /* synthetic */ int[] wqo;

    static {
        wqo = new int[SFXPGainCategories.values().length];
        try {
            dhg.wqo[SFXPGainCategories.AllMultiplier.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhg.wqo[SFXPGainCategories.Base.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhg.wqo[SFXPGainCategories.Crafting.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhg.wqo[SFXPGainCategories.Melee.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhg.wqo[SFXPGainCategories.AttackByMonster.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhg.wqo[SFXPGainCategories.MonsterAttack.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhg.wqo[SFXPGainCategories.MonsterAttackDebuff.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhg.wqo[SFXPGainCategories.ResistanceSkills.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhg.wqo[SFXPGainCategories.Spells.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dhg.wqo[SFXPGainCategories.SpellHeirs.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

