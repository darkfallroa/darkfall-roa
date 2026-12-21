// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public final class rby {
    public final int[] akfl;
    public final float[] cldy;

    rby(int[] nArray, float[] fArray) {
        this.akfl = nArray;
        this.cldy = fArray;
    }

    public boolean aab(rby rby2) {
        if (rby2 == null) {
            return false;
        }
        return Arrays.equals(this.akfl, rby2.akfl) && Arrays.equals(this.cldy, rby2.cldy);
    }

    public boolean aac(rby rby2) {
        if (rby2 == null) {
            return false;
        }
        return rby.aad(this).aab(rby.aad(rby2));
    }

    private static rby aad(rby rby2) {
        int n = 0;
        for (int n2 : rby2.akfl) {
            if (n2 == -500 || n2 == -501) continue;
            ++n;
        }
        int[] nArray = new int[n];
        float[] fArray = new float[n];
        int n3 = 0;
        for (int n2 = 0; n2 < rby2.akfl.length; ++n2) {
            if (rby2.akfl[n2] == -500 || rby2.akfl[n2] == -501) continue;
            nArray[n3] = rby2.akfl[n2];
            fArray[n3] = rby2.cldy[n2];
            ++n3;
        }
        return new rby(nArray, fArray);
    }
}

