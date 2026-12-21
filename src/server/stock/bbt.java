// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;

public class bbt {
    public static final /* synthetic */ int[] Wi;
    public static final /* synthetic */ int[] ajX;
    public static final /* synthetic */ int[] bwg;

    static {
        bwg = new int[SFSkillConstants$RelationTypes.values().length];
        try {
            bbt.bwg[SFSkillConstants$RelationTypes.DEFAULT_WEAPON_SKILL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.bwg[SFSkillConstants$RelationTypes.MAGIC_SCHOOL_SKILL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ajX = new int[SFSkillConstants$ProgressTypes.values().length];
        try {
            bbt.ajX[SFSkillConstants$ProgressTypes.PROGRESS_BREATH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.ajX[SFSkillConstants$ProgressTypes.PROGRESS_RESPAWN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.ajX[SFSkillConstants$ProgressTypes.PROGRESS_SKILL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.ajX[SFSkillConstants$ProgressTypes.PROGRESS_PURIFICATION.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.ajX[SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.ajX[SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_ATTACH.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.ajX[SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_DETACH.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.ajX[SFSkillConstants$ProgressTypes.PROGRESS_INVENTORY_USEKEY.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        Wi = new int[SFSkillConstants$BlockingTypes.values().length];
        try {
            bbt.Wi[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_AND_ROTATION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.Wi[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_FIRE_CANNON.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.Wi[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_EXCEPT_ROTATION_FIRE_SHOCK_CHARGE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.Wi[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.Wi[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.Wi[SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_EXCEPT_ROTATION.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.Wi[SFSkillConstants$BlockingTypes.BLOCK_NOTHING.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bbt.Wi[SFSkillConstants$BlockingTypes.BLOCK_ONLY_ITSELF.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

