// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;

class bpl {
    static final /* synthetic */ int[] mar;

    static {
        mar = new int[SFClanKOSOperationType.values().length];
        try {
            bpl.mar[SFClanKOSOperationType.AddPlayer.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpl.mar[SFClanKOSOperationType.RemovePlayer.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

