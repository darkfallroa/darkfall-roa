// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gto
extends fbc {
    private final hcz bpj = new kjz(this);
    private final bbn hFE;
    public final gzh gba;
    private boolean Initialized;
    private bll[] hFF = new bll[0];
    private int[] gbd;
    private int gbe;

    protected gto(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, bbn bbn2, ge ge2) {
        this(bcs2, string, sFPoint, sFSize, bbn2, new hkh(ge2, 2));
    }

    private gto(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, bbn bbn2, gzh gzh2) {
        super((hnf)bcs2, string, sFPoint, sFSize, bbn2.aj, gzh2, new int[]{300, 150});
        this.hFE = bbn2;
        this.gba = gzh2;
        this.ke(false);
    }

    public final gzh aEl() {
        return (gzh)this.aJJ;
    }

    public final void qF(int n2) {
        int n3 = this.aJL.aEJ();
        int n4 = this.aJL.yw(0);
        int n5 = n3 - n4;
        n4 = n2 - n5;
        n4 = Math.max(n4, this.aJH.kLs.eeJ);
        this.aJL.bt(0, n4);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        for (int i2 = 0; i2 < this.hFF.length; ++i2) {
            if (this.hFF[i2] == null) continue;
            this.hFF[i2].dispose();
            this.hFF[i2] = null;
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void a(int n2, int n3, int n4, int n5) {
        assert (this.Initialized);
        assert (n3 >= 0 && n3 <= n5);
        assert (n2 >= 0 && n2 <= n4);
        int n6 = n4 - n2 + 1;
        int n7 = this.hFF.length;
        if (n6 != n7) {
            for (int i2 = n6; i2 < n7; ++i2) {
                this.hFF[i2].dispose();
                this.hFF[i2] = null;
            }
            bll[] bllArray = new bll[n6];
            System.arraycopy(this.hFF, 0, bllArray, 0, Math.min(n7, n6));
            this.hFF = bllArray;
        }
        int n8 = this.aJJ.getFieldCount();
        this.gbd = new int[n8];
        this.gbe = 0;
        for (int i3 = 1; i3 < this.gbd.length; ++i3) {
            int n9;
            this.gbd[i3] = n9 = this.a(SFDimension.HORIZONTAL, i3);
            this.gbe += n9;
        }
        super.a(n2, n3, n4, n5);
    }

    @Override
    protected void c(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        assert (this.Initialized);
        assert (kax.Gm(n3 + n5));
        int n10 = n4 - n2;
        aur aur2 = (aur)this.et(n2 + n10);
        assert (aur2 != null);
        if (this.hFF[n10] == null || !this.e(aur2).isAssignableFrom(this.hFF[n10].getClass())) {
            if (this.hFF[n10] != null) {
                this.hFF[n10].dispose();
            }
            bll bll2 = this.f(aur2) ? new cyf(this, n10) : new bwv(this, n10);
            this.hFF[n10] = bll2;
        }
        this.gbd[0] = n8 - this.gbe;
        this.hFF[n10].a(aur2, n2 + n10, n6, n7, this.gbd, n8, n9);
    }

    private Class e(aur aur2) {
        return this.f(aur2) ? cyf.class : bwv.class;
    }

    protected int a(int n2, aur aur2) {
        assert (kax.Gm(n2));
        return this.f(aur2) ? 56 : 37;
    }

    protected final boolean f(aur aur2) {
        return aur2.bHi() == null;
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void d(boolean bl2) {
        this.Ag().a(bl2, this.bpj);
    }

    static /* synthetic */ bbn a(gto gto2) {
        return gto2.hFE;
    }

    static /* synthetic */ boolean b(gto gto2) {
        return gto2.Initialized;
    }
}

