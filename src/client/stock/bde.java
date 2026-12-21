// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;

class bde {
    static final /* synthetic */ int[] imy;
    static final /* synthetic */ int[] imz;

    static {
        imz = new int[SFSkillConstants$MagicSkillModeTypes.values().length];
        try {
            bde.imz[SFSkillConstants$MagicSkillModeTypes.MODE_NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imz[SFSkillConstants$MagicSkillModeTypes.MODE_BUFF.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imz[SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imz[SFSkillConstants$MagicSkillModeTypes.MODE_HEALING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imz[SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        imy = new int[SFSkillConstants$MagicSkillCategoryTypes.values().length];
        try {
            bde.imy[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_UNDEFINED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imy[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imy[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_AREA_OF_EFFECT_ITSELF.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imy[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_MULTIHIT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imy[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_FRONT_SINGLEHIT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imy[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_AREA_OF_EFFECT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imy[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_MISSILE_SINGLEHIT.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imy[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_SELF.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bde.imy[SFSkillConstants$MagicSkillCategoryTypes.CATEGORY_SPECIAL.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

