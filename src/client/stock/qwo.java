// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

final class qwo {
    final String cjph;
    final int[] cjpi;
    final float[] ajlj;

    qwo(String string, int[] nArray, float[] fArray) {
        this.cjph = string;
        this.cjpi = nArray;
        this.ajlj = fArray;
    }

    boolean aaa(String string, int[] nArray, float[] fArray) {
        return this.cjph.equals(string) && Arrays.equals(this.cjpi, nArray) && Arrays.equals(this.ajlj, fArray);
    }
}

