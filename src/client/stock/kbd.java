// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

class kbd {
    static final /* synthetic */ int[] axhw;

    static {
        axhw = new int[SFSkillExtension$ExtensionType.values().length];
        try {
            kbd.axhw[SFSkillExtension$ExtensionType.ALLOW_JUMPING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kbd.axhw[SFSkillExtension$ExtensionType.EXTRA_DAMAGE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kbd.axhw[SFSkillExtension$ExtensionType.FASTER_MISSILE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kbd.axhw[SFSkillExtension$ExtensionType.LONGER_MAX_TRAVEL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

