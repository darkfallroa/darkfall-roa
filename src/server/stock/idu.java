// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;

class idu {
    static final /* synthetic */ int[] iLU;

    static {
        iLU = new int[SFClanClearanceLevel.values().length];
        try {
            idu.iLU[SFClanClearanceLevel.UNRESTRICTED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            idu.iLU[SFClanClearanceLevel.Restricted.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            idu.iLU[SFClanClearanceLevel.Confidential.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            idu.iLU[SFClanClearanceLevel.Secret.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            idu.iLU[SFClanClearanceLevel.TopSecret.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

