// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;

class jci {
    static final /* synthetic */ int[] athy;

    static {
        athy = new int[SFDuelMemberStatus.values().length];
        try {
            jci.athy[SFDuelMemberStatus.READY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jci.athy[SFDuelMemberStatus.NOT_READY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jci.athy[SFDuelMemberStatus.FIGHTING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jci.athy[SFDuelMemberStatus.KNOCKED_OUT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

