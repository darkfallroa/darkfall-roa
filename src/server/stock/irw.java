// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class irw
extends azz {
    public final kxi fcd;

    public irw(kxi kxi2) {
        super(kxi2.ffv.aK, null, SFPoint.ZERO, new SFSize(0, kxi2.ffv.aK.kET.hRd.fvi), kxi2.ffv.aK.kET.hRd, true, true);
        this.fcd = kxi2;
    }

    public void d(ecy ecy2) {
        dpk dpk2 = this.e(ecy2);
        dpk2.a(ecy2.aAL());
    }

    public void azq() {
        int n2;
        int n3 = this.fcd.cih();
        for (n2 = 0; n2 < this.fcd.getViewCount(); ++n2) {
            ecy ecy2 = this.fcd.Iu(n2);
            int n4 = this.d((evu)ecy2);
            if (n4 == n2) continue;
            if (n4 > n2) {
                this.c(ecy2);
                this.a((evu)ecy2, n2);
                continue;
            }
            if (n4 == -1) {
                this.a((evu)ecy2, n2);
                continue;
            }
            assert (false);
        }
        n2 = this.fcd.getViewCount();
        while (n2 < this.getTabCount()) {
            this.c(((gem)this.bhU.get((int)n2)).hgw);
        }
        if (this.Ex() != n3) {
            this.g(-1, false);
            this.g(n3, true);
        }
        for (int i2 = 0; i2 < this.fcd.getViewCount(); ++i2) {
            this.d(this.fcd.Iu(i2));
        }
    }

    private dpk e(ecy ecy2) {
        for (int i2 = 0; i2 < this.bhU.size(); ++i2) {
            if (((gem)this.bhU.get((int)i2)).hgw != ecy2) continue;
            return (dpk)this.bhU.get(i2);
        }
        return null;
    }

    public int F(SFPoint sFPoint) {
        eqi eqi2 = this.a(sFPoint, gh.class);
        if (this.bhU.isEmpty()) {
            return 0;
        }
        for (int i2 = 0; i2 < this.bhU.size(); ++i2) {
            if (this.bhU.get(i2) != eqi2) continue;
            if (sFPoint.X >= eqi2.aFX().X + eqi2.getWidth() / 2) {
                ++i2;
            }
            return i2;
        }
        return this.bhU.size();
    }

    @Override
    protected gem a(evu evu2, String string) {
        ecy ecy2 = (ecy)evu2;
        return new dpk(ecy2, this.bhT.fvk);
    }

    @Override
    protected void EA() {
        super.EA();
        ecy ecy2 = (ecy)this.Ey();
        if (ecy2 == null) {
            this.fcd.h(null);
        } else {
            ecy2.ju();
        }
    }

    @Override
    protected int b(SFDimension sFDimension) {
        return 25;
    }
}

