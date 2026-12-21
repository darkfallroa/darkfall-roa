// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAttachHandler$SFPlayerAttachState;

class ljm {
    static final /* synthetic */ int[] llM;

    static {
        llM = new int[SFPlayerAttachHandler$SFPlayerAttachState.values().length];
        try {
            ljm.llM[SFPlayerAttachHandler$SFPlayerAttachState.NOT_ATTACHED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljm.llM[SFPlayerAttachHandler$SFPlayerAttachState.ATTACHING_TO_OTHER_PLAYER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljm.llM[SFPlayerAttachHandler$SFPlayerAttachState.ATTACHED_TO_OTHER_PLAYER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljm.llM[SFPlayerAttachHandler$SFPlayerAttachState.DETACHING_FROM_OTHER_PLAYER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljm.llM[SFPlayerAttachHandler$SFPlayerAttachState.OTHER_PLAYER_ATTACHED_TO_ME.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

