// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.input.SFMessageInputBindResponse$Result;

class bjx {
    static final /* synthetic */ int[] kef;

    static {
        kef = new int[SFMessageInputBindResponse$Result.values().length];
        try {
            bjx.kef[SFMessageInputBindResponse$Result.NotBound.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjx.kef[SFMessageInputBindResponse$Result.Ok.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjx.kef[SFMessageInputBindResponse$Result.UnparsableBinding.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjx.kef[SFMessageInputBindResponse$Result.ExpectedLinearBinding.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bjx.kef[SFMessageInputBindResponse$Result.ExpectedSwitchBinding.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

