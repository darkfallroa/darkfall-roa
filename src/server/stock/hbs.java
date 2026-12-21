// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;

class hbs {
    static final /* synthetic */ int[] ig;

    static {
        ig = new int[SFClanKOSOperationType.values().length];
        try {
            hbs.ig[SFClanKOSOperationType.AddPlayer.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hbs.ig[SFClanKOSOperationType.RemovePlayer.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

