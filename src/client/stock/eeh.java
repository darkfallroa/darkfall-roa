// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;

class eeh {
    static final /* synthetic */ int[] abvu;

    static {
        abvu = new int[SFClanClearanceLevel.values().length];
        try {
            eeh.abvu[SFClanClearanceLevel.TopSecret.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eeh.abvu[SFClanClearanceLevel.Secret.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eeh.abvu[SFClanClearanceLevel.Confidential.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eeh.abvu[SFClanClearanceLevel.Restricted.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eeh.abvu[SFClanClearanceLevel.UNRESTRICTED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

