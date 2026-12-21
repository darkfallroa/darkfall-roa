// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;

class sfo {
    static final /* synthetic */ int[] cvfp;

    static {
        cvfp = new int[SFDuelMemberStatus.values().length];
        try {
            sfo.cvfp[SFDuelMemberStatus.READY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfo.cvfp[SFDuelMemberStatus.NOT_READY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfo.cvfp[SFDuelMemberStatus.FIGHTING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfo.cvfp[SFDuelMemberStatus.KNOCKED_OUT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

