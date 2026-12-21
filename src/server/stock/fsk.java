// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;

public class fsk {
    public static final /* synthetic */ int[] ig;

    static {
        ig = new int[SFClanKOSOperationType.values().length];
        try {
            fsk.ig[SFClanKOSOperationType.AddPlayer.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsk.ig[SFClanKOSOperationType.RemovePlayer.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsk.ig[SFClanKOSOperationType.ChangeGuardOperationPolicy.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsk.ig[SFClanKOSOperationType.GetGuardOperationPolicy.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsk.ig[SFClanKOSOperationType.GetKosList.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

