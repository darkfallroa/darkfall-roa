// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.gamelogic.SFGamelogicActionHandler$States;

class mbb {
    static final /* synthetic */ int[] lFW;

    static {
        lFW = new int[SFGamelogicActionHandler$States.values().length];
        try {
            mbb.lFW[SFGamelogicActionHandler$States.NORMAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbb.lFW[SFGamelogicActionHandler$States.GANKMODE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbb.lFW[SFGamelogicActionHandler$States.RESPAWNING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbb.lFW[SFGamelogicActionHandler$States.RESTING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbb.lFW[SFGamelogicActionHandler$States.ZOONING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbb.lFW[SFGamelogicActionHandler$States.INACTIVE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

