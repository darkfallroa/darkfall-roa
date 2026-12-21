// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class kyz
extends krd {
    public final kze bavd;
    public final lgd bave;
    public final lgr bavf;
    public final kcy bavg;
    public final kbi bavh;
    private final ndn bavi = new kza(this);
    private final ndn bavj = new kzb(this);
    private final ndk bavk = new kzc(this);
    private boolean Initialized;

    public kyz(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kze kze2, boolean bl, lgr lgr2, int n, int[] nArray) {
        this(kbr2, string, sFPoint, sFSize, kze2, bl, new lgd(lgr2), n, nArray);
    }

    private kyz(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kze kze2, boolean bl, lgd lgd2, int n, int[] nArray) {
        this(kbr2, string, sFPoint, sFSize, kze2, bl, lgd2, kyz.aaa((lfz)lgd2, nArray), kyz.aaa((lfz)lgd2, n));
    }

    private kyz(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kze kze2, boolean bl, lgd lgd2, kbi kbi2, kbf kbf2) {
        super(kbr2, string, sFPoint, sFSize, kze2.bavr, lgd2, new kbf[]{kbi2, kbf2});
        this.bavd = kze2;
        this.bave = lgd2;
        this.bavf = lgd2.bbvu;
        this.bavh = kbi2;
        this.bavg = bl ? new kcy(this.azot.aar(SFDimension.VERTICAL)) : null;
    }

    public final void aaa(Object object, boolean bl, boolean bl2) {
        assert (this.Initialized);
        this.bave.aaa(object, bl);
        if (bl) {
            this.afm(object);
        }
        if (bl && bl2) {
            this.bave.abe(object);
            Object object2 = this.bave.abg(object);
            this.aba(object2);
            this.aba(object);
        }
    }

    protected void afm(Object object) {
    }

    protected final void afn(Object object) {
        Object object2 = this.bavf.abl(object);
        while (object2 != null) {
            if (this.bave.abc(object2)) {
                this.bave.aaa(object2, true);
                this.afn(object2);
            }
            object2 = this.bavf.abm(object2);
        }
    }

    public final void aaz(Object object) {
        assert (this.Initialized);
        boolean bl = this.bave.abd(object);
        this.aaa(object, !bl, true);
    }

    public final void aba(Object object) {
        int n = this.bave.abf(object);
        if (n == -1) {
            return;
        }
        this.dgm(n);
    }

    public final ndi prj() {
        return super.plh();
    }

    public final Object prk() {
        int n = this.bavg.pca();
        if (n == -1) {
            return null;
        }
        if (n >= this.bave.aas(SFDimension.VERTICAL).getSize()) {
            return null;
        }
        return this.bave.cxb(n);
    }

    public final void abb(Object object) {
        assert (this.Initialized);
        if (object == null) {
            this.bavg.dem(-1);
        } else {
            this.bave.abe(object);
            int n = this.bave.abf(object);
            assert (n != -1);
            this.bavg.dem(n);
        }
    }

    public final Object prl() {
        assert (this.Initialized);
        int n = this.ply();
        if (n == -1) {
            return null;
        }
        return this.bave.cxb(n);
    }

    public final void prm() {
        this.bave.pwa();
    }

    public Object dhx(int n) {
        if (n < 0 || n >= this.bave.aas(SFDimension.VERTICAL).getSize()) {
            assert (false);
            return null;
        }
        return this.bave.cxb(n);
    }

    public final int dhy(int n) {
        return this.bavd.bavs.bazb + this.bavd.bavs.bazc * this.bave.diq(n);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bat(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    protected int aaf(int n, Object object) {
        assert (nfe.dwt(n));
        assert (nfe.ahn(object));
        assert (false);
        return 0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void pro() {
        this.bgm(true);
        try {
            kbf kbf2 = this.aal(SFDimension.VERTICAL);
            if (kbf2 instanceof kbi) {
                kbi kbi2 = (kbi)kbf2;
                int n = kbf2.oya();
                for (int i = 0; i < n; ++i) {
                    Object object = this.bave.cxb(i);
                    int n2 = this.aaf(i, object);
                    kbi2.aho(i, n2);
                }
            }
            this.ddx(kbf2.oyc());
            this.psm();
        }
        finally {
            this.bgm(false);
        }
    }

    void aad(SFDirection1D sFDirection1D) {
        int n;
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        Object object = this.prk();
        if (object == null) {
            return;
        }
        if (this.bave.abc(object) && (n = this.bave.abd(object)) == (sFDirection1D == SFDirection1D.BACKWARD ? 1 : 0)) {
            this.aaa(object, n == 0, true);
            return;
        }
        Object object2 = object = sFDirection1D == SFDirection1D.BACKWARD ? this.bavf.abj(object) : this.bavf.abl(object);
        if (object != null) {
            n = this.bave.abf(object);
            this.bavg.dem(n);
        }
    }

    private static kbi aaa(lfz lfz2, int[] nArray) {
        lgs lgs2 = lfz2.aas(SFDimension.HORIZONTAL);
        assert (nArray.length == lgs2.getSize());
        kbi kbi2 = new kbi(lgs2, nArray[0]);
        kbi2.acm(nArray);
        return kbi2;
    }

    private static kbf aaa(lfz lfz2, int n) {
        lgs lgs2 = lfz2.aas(SFDimension.VERTICAL);
        if (n == 0) {
            return new kbi(lgs2, 16);
        }
        return new kbh(lgs2, n);
    }

    private void bat(boolean bl) {
        this.aaa(bl, this.bavi, 37, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.bavj, 39, SFKeyModifier.SetOfNone);
        this.bave.pvy().aaa(bl, this.bavk);
        if (this.bavg != null) {
            this.bavg.aaa(bl, this);
        }
    }
}

