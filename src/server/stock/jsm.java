// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SynchronizedObjectTypes;

class jsm {
    static final /* synthetic */ int[] efB;

    static {
        efB = new int[SFSkillConstants$SynchronizedObjectTypes.values().length];
        try {
            jsm.efB[SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_ANIMATION_DYNAMIC.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsm.efB[SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_ANIMATION_SIMPLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsm.efB[SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_SPECIALEFFECT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jsm.efB[SFSkillConstants$SynchronizedObjectTypes.SYNCHRONIZED_STATECHANGE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

