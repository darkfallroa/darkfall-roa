// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;

class kal {
    static final /* synthetic */ int[] iLU;

    static {
        iLU = new int[SFClanClearanceLevel.values().length];
        try {
            kal.iLU[SFClanClearanceLevel.TopSecret.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kal.iLU[SFClanClearanceLevel.Secret.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kal.iLU[SFClanClearanceLevel.Confidential.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kal.iLU[SFClanClearanceLevel.Restricted.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kal.iLU[SFClanClearanceLevel.UNRESTRICTED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

