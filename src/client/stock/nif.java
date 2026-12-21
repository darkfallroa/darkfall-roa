// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistentStore$Direction;

class nif {
    static final /* synthetic */ int[] btke;

    static {
        btke = new int[SFPersistentStore$Direction.values().length];
        try {
            nif.btke[SFPersistentStore$Direction.INPUT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nif.btke[SFPersistentStore$Direction.OUTPUT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

