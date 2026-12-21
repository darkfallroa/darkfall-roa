// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.input.SFMessageInputBindResponse$Result;

class iox {
    static final /* synthetic */ int[] jaU;

    static {
        jaU = new int[SFMessageInputBindResponse$Result.values().length];
        try {
            iox.jaU[SFMessageInputBindResponse$Result.NotBound.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iox.jaU[SFMessageInputBindResponse$Result.Ok.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iox.jaU[SFMessageInputBindResponse$Result.UnparsableBinding.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iox.jaU[SFMessageInputBindResponse$Result.ExpectedLinearBinding.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iox.jaU[SFMessageInputBindResponse$Result.ExpectedSwitchBinding.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

