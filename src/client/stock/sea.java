// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

class sea {
    static final /* synthetic */ int[] cuxi;

    static {
        cuxi = new int[SFSkillExtension$ExtensionType.values().length];
        try {
            sea.cuxi[SFSkillExtension$ExtensionType.ALLOW_JUMPING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sea.cuxi[SFSkillExtension$ExtensionType.EXTRA_DAMAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sea.cuxi[SFSkillExtension$ExtensionType.FASTER_MISSILE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sea.cuxi[SFSkillExtension$ExtensionType.LONGER_MAX_TRAVEL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

