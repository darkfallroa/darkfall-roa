// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iyh
extends bwb {
    public final lrb jB;

    public static SFSize a(hnf hnf2, uz uz2, dfv[] dfvArray, String[][] stringArray) {
        int n2 = 0;
        for (int i2 = 0; i2 < dfvArray.length; ++i2) {
            dhe dhe2 = dfvArray[i2].eqb.axJ;
            int n3 = 0;
            for (int i3 = 0; i3 < stringArray.length; ++i3) {
                int n4 = hnf2.b((dhe)dhe2, (String)stringArray[i3][i2]).W;
                n3 = Math.max(n3, n4);
            }
            n2 += (n3 += hnf2.b((dhe)dhe2, (String)"W").W);
        }
        return new SFSize(uz2.To.ang.W + n2, uz2.To.ang.H);
    }

    public iyh(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, uz uz2, dfv[] dfvArray, int[] nArray, hcz hcz2) {
        this(hnf2, string, sFPoint, sFSize, uz2, dfvArray, nArray, new lrb(dfvArray.length), hcz2);
    }

    private iyh(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, uz uz2, dfv[] dfvArray, int[] nArray, lrb lrb2, hcz hcz2) {
        super(hnf2, string, sFPoint, sFSize, uz2, dfvArray, nArray, (gyr)lrb2, hcz2);
        this.jB = lrb2;
    }
}

