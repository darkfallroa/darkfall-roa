// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

class sl {
    static final /* synthetic */ int[] NT;

    static {
        NT = new int[SFSkillExtension$ExtensionType.values().length];
        try {
            sl.NT[SFSkillExtension$ExtensionType.ALLOW_JUMPING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sl.NT[SFSkillExtension$ExtensionType.EXTRA_DAMAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sl.NT[SFSkillExtension$ExtensionType.FASTER_MISSILE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sl.NT[SFSkillExtension$ExtensionType.LONGER_MAX_TRAVEL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

