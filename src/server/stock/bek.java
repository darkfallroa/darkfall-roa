// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

class bek {
    static final /* synthetic */ int[] cmo;

    static {
        cmo = new int[SFSkillConstants$TargetInfoTypes.values().length];
        try {
            bek.cmo[SFSkillConstants$TargetInfoTypes.TARGETINFO_DISC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bek.cmo[SFSkillConstants$TargetInfoTypes.TARGETINFO_LINE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bek.cmo[SFSkillConstants$TargetInfoTypes.TARGETINFO_MOUNT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bek.cmo[SFSkillConstants$TargetInfoTypes.TARGETINFO_SPHERE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bek.cmo[SFSkillConstants$TargetInfoTypes.TARGETINFO_WHIRLWIND.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

