// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class eyp
extends bwb {
    public final ti fIx;

    public static SFSize a(hnf hnf2, uz uz2, dfv dfv2, String[] stringArray) {
        dhe dhe2 = dfv2.eqb.axJ;
        int n2 = 0;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n3 = hnf2.b((dhe)dhe2, (String)stringArray[i2]).W;
            n2 = Math.max(n2, n3);
        }
        return new SFSize(uz2.To.ang.W + (n2 += uz2.To.ang.W), uz2.To.ang.H);
    }

    public eyp(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, uz uz2, dfv dfv2, int n2, hcz hcz2) {
        this(hnf2, string, sFPoint, sFSize, uz2, dfv2, n2, new ti(), hcz2);
    }

    private eyp(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, uz uz2, dfv dfv2, int n2, ti ti2, hcz hcz2) {
        super(hnf2, string, sFPoint, sFSize, uz2, new dfv[]{dfv2}, new int[]{n2}, (gyr)ti2, hcz2);
        this.fIx = ti2;
    }
}

