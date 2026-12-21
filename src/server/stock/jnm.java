// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistentStore$Direction;

class jnm {
    static final /* synthetic */ int[] jLk;

    static {
        jLk = new int[SFPersistentStore$Direction.values().length];
        try {
            jnm.jLk[SFPersistentStore$Direction.INPUT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jnm.jLk[SFPersistentStore$Direction.OUTPUT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

