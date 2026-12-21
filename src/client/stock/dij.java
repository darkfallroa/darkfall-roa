// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;

class dij {
    static final /* synthetic */ int[] xas;

    static {
        xas = new int[SFSkillConstants$BlockingTypes.values().length];
        try {
            dij.xas[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_AND_ROTATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dij.xas[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_FIRE_CANNON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dij.xas[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_AND_JUMPING_EXCEPT_MOVEMENT_SKILLS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dij.xas[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dij.xas[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dij.xas[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_EXCEPT_ROTATION.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dij.xas[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_EXCEPT_ROTATION_FIRE_SHOCK_CHARGE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dij.xas[SFSkillConstants$BlockingTypes.BLOCK_ONLY_ITSELF.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

