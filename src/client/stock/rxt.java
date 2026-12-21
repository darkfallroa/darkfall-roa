// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFClanCapitalHeader$Kind;

class rxt {
    static final /* synthetic */ int[] cszn;

    static {
        cszn = new int[SFClanCapitalHeader$Kind.values().length];
        try {
            rxt.cszn[SFClanCapitalHeader$Kind.NEAR.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rxt.cszn[SFClanCapitalHeader$Kind.PENDING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rxt.cszn[SFClanCapitalHeader$Kind.CLEARED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

