// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public final class sdy {
    public final int cuwu;
    public final int[] cuwv;
    public final String[] cuww;
    public final int cuwx;

    public sdy(int n, int[] nArray, String[] stringArray, int n2) {
        this.cuwu = n;
        this.cuwv = nArray;
        this.cuww = stringArray;
        this.cuwx = n2;
    }

    final boolean aaa(sdy sdy2) {
        return sdy2 != null && sdy2.cuwu == this.cuwu && Arrays.equals(sdy2.cuwv, this.cuwv);
    }
}

