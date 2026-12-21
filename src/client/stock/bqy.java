// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;

class bqy {
    static final /* synthetic */ int[] min;

    static {
        min = new int[SFDuelMemberStatus.values().length];
        try {
            bqy.min[SFDuelMemberStatus.NOT_READY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bqy.min[SFDuelMemberStatus.READY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bqy.min[SFDuelMemberStatus.FIGHTING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bqy.min[SFDuelMemberStatus.KNOCKED_OUT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

