// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

class lzg {
    static final /* synthetic */ int[] bite;

    static {
        bite = new int[SFSkillConstants$TargetInfoTypes.values().length];
        try {
            lzg.bite[SFSkillConstants$TargetInfoTypes.TARGETINFO_DISC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lzg.bite[SFSkillConstants$TargetInfoTypes.TARGETINFO_LINE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lzg.bite[SFSkillConstants$TargetInfoTypes.TARGETINFO_MISSILE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lzg.bite[SFSkillConstants$TargetInfoTypes.TARGETINFO_SPHERE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

