// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanBankAccessPolicy;

public class mbl {
    public static final /* synthetic */ int[] lGX;

    static {
        lGX = new int[SFClanBankAccessPolicy.values().length];
        try {
            mbl.lGX[SFClanBankAccessPolicy.AccessToAll.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbl.lGX[SFClanBankAccessPolicy.AccessToAllButEnemies.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbl.lGX[SFClanBankAccessPolicy.AccessToAllies.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbl.lGX[SFClanBankAccessPolicy.AccessOnlyToClan.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

