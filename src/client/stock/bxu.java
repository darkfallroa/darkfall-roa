// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;

class bxu {
    static final /* synthetic */ int[] nqm;

    static {
        nqm = new int[SFAlignmentInteractionType.values().length];
        try {
            bxu.nqm[SFAlignmentInteractionType.MOUNT_USE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxu.nqm[SFAlignmentInteractionType.WARHULK_USE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxu.nqm[SFAlignmentInteractionType.BOAT_USE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxu.nqm[SFAlignmentInteractionType.PLAYER_GRAVE_USE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bxu.nqm[SFAlignmentInteractionType.MONSTER_GRAVE_USE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

