// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;

class eed {
    static final /* synthetic */ int[] abvp;

    static {
        abvp = new int[SFClanClearanceLevel.values().length];
        try {
            eed.abvp[SFClanClearanceLevel.UNRESTRICTED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eed.abvp[SFClanClearanceLevel.Restricted.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eed.abvp[SFClanClearanceLevel.Confidential.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eed.abvp[SFClanClearanceLevel.Secret.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eed.abvp[SFClanClearanceLevel.TopSecret.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

