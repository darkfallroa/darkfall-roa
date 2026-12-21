// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class fkb
extends att {
    public final SFPoint gfT;
    public final iey col;

    public fkb(hnf hnf2, int n2, int n3, SFSize sFSize, iey iey2, SFPoint sFPoint, float f2) {
        this(hnf2, new SFPoint(n2, n3), sFSize, iey2, (lzk)iey2.bz(sFPoint.Y, sFPoint.X), sFPoint, f2);
    }

    private fkb(hnf hnf2, SFPoint sFPoint, SFSize sFSize, iey iey2, lzk lzk2, SFPoint sFPoint2, float f2) {
        super(hnf2, (String)null, sFPoint, sFSize, lzk2);
        this.gfT = sFPoint2;
        this.col = iey2;
        this.d(f2, f2);
    }
}

