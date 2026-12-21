// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class koc {
    public final bjl Tm;
    public final List kFj;
    public final iey col;
    public final SFPoint bhq;
    static final /* synthetic */ boolean s;

    public koc(bjl bjl2, fvv[] fvvArray, eig[][] eigArray, SFPoint sFPoint) {
        if (!s && bjl2 == null) {
            throw new AssertionError();
        }
        if (!s && fvvArray == null) {
            throw new AssertionError();
        }
        if (!s && fvvArray.length != SFDimension.ListOfValue.size()) {
            throw new AssertionError();
        }
        if (!s && fvvArray[SFDimension.HORIZONTAL.ordinal()].cRz == null) {
            throw new AssertionError();
        }
        if (!s && fvvArray[SFDimension.VERTICAL.ordinal()].cRz == null) {
            throw new AssertionError();
        }
        if (!s && fvvArray[SFDimension.HORIZONTAL.ordinal()].cRz.length <= 0) {
            throw new AssertionError();
        }
        if (!s && fvvArray[SFDimension.VERTICAL.ordinal()].cRz.length <= 0) {
            throw new AssertionError();
        }
        if (!s && eigArray == null) {
            throw new AssertionError();
        }
        if (!s && eigArray.length != fvvArray[SFDimension.VERTICAL.ordinal()].cRz.length) {
            throw new AssertionError();
        }
        if (!s && eigArray[0].length != fvvArray[SFDimension.HORIZONTAL.ordinal()].cRz.length) {
            throw new AssertionError();
        }
        if (!(s || sFPoint == null || sFPoint.X >= 0 && sFPoint.X < eigArray[0].length && sFPoint.Y >= 0 && sFPoint.Y < eigArray.length)) {
            throw new AssertionError();
        }
        this.Tm = bjl2;
        this.kFj = Collections.unmodifiableList(Arrays.asList(fvvArray));
        this.col = new lgp(eigArray);
        this.bhq = sFPoint;
    }

    public koc(bjl bjl2, eig eig2, boolean bl2) {
        this(bjl2, new fvv[]{new fvv(eig2.ang.W), new fvv(eig2.ang.H)}, new eig[][]{{eig2}}, bl2 ? SFPoint.ZERO : null);
    }

    public SFSize cdm() {
        return new SFSize(((fvv)this.kFj.get((int)SFDimension.HORIZONTAL.ordinal())).cRz.length, ((fvv)this.kFj.get((int)SFDimension.VERTICAL.ordinal())).cRz.length);
    }

    public SFSize avP() {
        return new SFSize(((fvv)this.kFj.get(SFDimension.HORIZONTAL.ordinal())).aWM(), ((fvv)this.kFj.get(SFDimension.VERTICAL.ordinal())).aWM());
    }

    static {
        s = !gtt.class.desiredAssertionStatus();
    }
}

