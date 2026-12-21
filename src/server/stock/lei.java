// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lei
extends aue {
    public final fvi kVR;
    public final List kVS;
    public final kfp kVT;
    public final gyr px;
    private boolean Initialized;

    public lei(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, fvi fvi2, dfv[] dfvArray, int[] nArray, gyr gyr2, kfp kfp2) {
        super(hnf2, string, sFPoint, sFSize, fvi2.gVa, gyr2, lei.b(gyr2, nArray));
        assert (dfvArray != null);
        assert (dfvArray.length >= 1);
        assert (dfvArray.length == nArray.length);
        for (int i2 = 0; i2 < dfvArray.length; ++i2) {
            assert (dfvArray[i2].eqb != null);
        }
        this.kVR = fvi2;
        this.kVS = Arrays.asList(dfvArray);
        this.kVT = kfp2;
        this.px = gyr2;
    }

    public final int IX(int n2) {
        dhe dhe2 = ((dfv)this.kVS.get((int)n2)).eqb.axJ;
        int n3 = this.cHr.a(SFDimension.VERTICAL).getSize();
        int n4 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            String string = (String)this.cHr.g(i2, n2);
            SFSize sFSize = this.fvt.b(dhe2, string);
            n4 = Math.max(n4, sFSize.W);
        }
        return n4 += this.fvt.b((dhe)dhe2, (String)"W").W;
    }

    public final boolean isRowSelected(int n2) {
        if (this.kVT == null) {
            return false;
        }
        return this.kVT.Hd(n2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    protected dck a(int n2, int n3) {
        return new dck(this.fvt, null, SFPoint.ZERO, SFSize.llm, ((dfv)this.kVS.get((int)n3)).eqb, "");
    }

    protected att IY(int n2) {
        return new att(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, lzk.lEn);
    }

    protected cyd ckE() {
        return new cyd(this);
    }

    private static kdi[] b(gyr gyr2, int[] nArray) {
        assert (nArray != null);
        assert (nArray.length >= 1);
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            assert (nArray[i2] >= 0);
        }
        kdi[] kdiArray = new kdi[SFDimension.ListOfValue.size()];
        hah hah2 = new hah(gyr2.a(SFDimension.HORIZONTAL), nArray[0]);
        hah2.L(nArray);
        kdiArray[SFDimension.HORIZONTAL.ordinal()] = hah2;
        kdiArray[SFDimension.VERTICAL.ordinal()] = new emo(gyr2.a(SFDimension.VERTICAL), 16);
        return kdiArray;
    }

    private void d(boolean bl2) {
        this.kVT.a(bl2, this);
    }
}

