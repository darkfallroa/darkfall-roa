// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class aug
extends ids {
    public final eps bhT;
    protected final List bhU = new ArrayList();
    private final eys bhV = new eys();
    public final boolean bhW;
    public final boolean bhX;
    private boolean Initialized;
    private int bhY = -1;
    private boolean bhZ;

    public aug(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, eps eps2, boolean bl2, boolean bl3) {
        super(hnf2, string, sFPoint, sFSize, eps2.Rb);
        this.bhT = eps2;
        this.bhW = bl2;
        this.bhX = bl3;
    }

    public final gve Ew() {
        return this.bhV;
    }

    public final boolean a(evu evu2) {
        return this.d(evu2) != -1;
    }

    public final void b(evu evu2) {
        this.a(evu2, (evu)null);
    }

    public final void a(evu evu2, evu evu3) {
        assert (evu2 != null);
        assert (!this.a(evu2));
        assert (evu3 == null || this.a(evu3));
        int n2 = this.d(evu3);
        this.a(evu2, n2);
    }

    public final void c(evu evu2) {
        assert (evu2 != null);
        assert (this.a(evu2));
        int n2 = this.d(evu2);
        gem gem2 = (gem)this.bhU.get(n2);
        this.g(-1, false);
        gem2.remove();
        this.bhU.remove(n2);
        if (n2 < this.bhU.size()) {
            this.g(n2, false);
        } else {
            this.g(n2 - 1, false);
        }
        this.oZ();
    }

    public final void a(evu evu2, boolean bl2) {
        assert (this.Initialized);
        int n2 = this.d(evu2);
        this.g(n2, bl2);
    }

    public final int Ex() {
        return this.bhY;
    }

    public final evu Ey() {
        assert (this.Initialized);
        if (this.bhY == -1) {
            return null;
        }
        return ((gem)this.bhU.get((int)this.bhY)).hgw;
    }

    public final void bG(boolean bl2) {
        int n2 = this.bhY + 1;
        if (n2 >= this.bhU.size()) {
            n2 = 0;
        }
        this.g(n2, bl2);
    }

    public final void bH(boolean bl2) {
        int n2 = this.bhY - 1;
        if (n2 < 0) {
            n2 = this.bhU.size() - 1;
        }
        this.g(n2, bl2);
    }

    public final evu d(SFPoint sFPoint) {
        int n2 = this.e(sFPoint);
        if (n2 == -1 || n2 >= this.bhU.size()) {
            return null;
        }
        return ((gem)this.bhU.get((int)n2)).hgw;
    }

    public final boolean Ez() {
        return this.bhZ;
    }

    public final int getTabCount() {
        return this.bhU.size();
    }

    public final void g(int n2, boolean bl2) {
        if (this.bhY == n2) {
            return;
        }
        this.fZ(n2);
        this.bhZ = bl2;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.oZ();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected int b(SFDimension sFDimension) {
        switch (sFDimension) {
            case HORIZONTAL: {
                return 32;
            }
            case VERTICAL: {
                return 0;
            }
        }
        assert (false);
        return 0;
    }

    protected gem a(evu evu2, String string) {
        return new gem(this.fvt, string, evu2, this.bhT.fvk, this.bhW, this.bhX);
    }

    protected void EA() {
        this.oZ();
        this.bhV.aKM();
    }

    private void fZ(int n2) {
        gem gem2;
        assert (n2 < this.bhU.size());
        if (n2 == this.bhY) {
            return;
        }
        if (this.bhY != -1) {
            gem2 = (gem)this.bhU.get(this.bhY);
            gem2.p(false);
            gem2.dK(false);
        }
        this.bhY = n2;
        if (this.bhY != -1) {
            gem2 = (gem)this.bhU.get(this.bhY);
            gem2.aGf();
            gem2.p(true);
            gem2.dK(true);
        }
        if (this.Initialized) {
            this.EA();
        }
    }

    public void a(evu evu2, int n2) {
        assert (evu2 != null);
        assert (!this.a(evu2));
        gem gem2 = this.a(evu2, (String)null);
        this.c(gem2);
        if (n2 == -1) {
            n2 = this.bhU.size();
        }
        this.bhU.add(n2, gem2);
        this.oZ();
    }

    protected final void oZ() {
        gem gem2 = this.bhY == -1 ? null : (gem)this.bhU.get(this.bhY);
        int n2 = 0;
        for (gem gem3 : this.bhU) {
            SFSize sFSize = this.fvt.b(this.bhT.fvk.aLH.eqb.axJ, gem3.hgw.zL());
            int n3 = sFSize.W;
            if (gem3 == gem2 && gem3.hgy) {
                n3 += this.bhT.fvk.ggO.ang.W + 2;
            }
            if (gem3 == gem2 && gem3.hgz) {
                n3 += this.bhT.fvk.ggP.ang.W + 2;
            }
            gem3.f(n2, 0, n3 + this.bhT.fvj * 2, this.bhT.fvi);
            n2 += n3 + this.bhT.fvj;
        }
        if (this.bhU.size() > 0) {
            n2 += this.bhT.fvj;
        }
        this.rj(n2);
        if (gem2 != null) {
            gem2.aGf();
        }
    }

    protected final int d(evu evu2) {
        for (int i2 = 0; i2 < this.bhU.size(); ++i2) {
            if (((gem)this.bhU.get((int)i2)).hgw != evu2) continue;
            return i2;
        }
        return -1;
    }

    protected final int e(SFPoint sFPoint) {
        eqi eqi2 = this.a(sFPoint, gh.class);
        int n2 = 0;
        while (true) {
            if (n2 >= this.bhU.size()) {
                return -1;
            }
            if (this.bhU.get(n2) == eqi2) break;
            ++n2;
        }
        if (sFPoint.X >= eqi2.aFX().X + eqi2.getWidth() / 2) {
            ++n2;
        }
        return n2;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

