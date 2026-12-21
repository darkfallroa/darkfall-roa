// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.politics.SFClanPlayerBindManagementOperationType;

class bpp {
    static final /* synthetic */ int[] mbn;

    static {
        mbn = new int[SFClanPlayerBindManagementOperationType.values().length];
        try {
            bpp.mbn[SFClanPlayerBindManagementOperationType.AddPlayerToAllowedBindList.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpp.mbn[SFClanPlayerBindManagementOperationType.RemovePlayerFromAllowedBindList.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

