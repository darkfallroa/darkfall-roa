// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ldl
extends koc {
    private final ldn bbmk;
    final SFDimension bbml;
    private final ndk bbmm;
    private final lft bbmn;
    private final lft bbmo;
    private final ldo bbmp;
    private final lft bbmq;
    private final lft bbmr;
    private boolean Initialized;
    private boolean cxcu;
    private int bbms;
    int bbmt;
    private int bbmu;

    public final void cau(boolean bl) {
        this.cxcu = bl;
        this.bbmo.bew(bl);
        this.bbmq.bew(bl);
        if (this.Initialized) {
            this.ndm();
        } else {
            this.bbmp.bew(bl);
        }
    }

    public ldl(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ldn ldn2, SFDimension sFDimension, ndk ndk2, ndk ndk3, ndk ndk4, ndk ndk5, ndk ndk6) {
        super(kbr2, string, sFPoint, sFSize, ldn2.bbnf);
        assert (ndk2 != null);
        assert (ndk3 != null);
        assert (ndk4 != null);
        assert (ndk5 != null);
        assert (ndk6 != null);
        this.bbmk = ldn2;
        this.bbml = sFDimension;
        this.bbmm = ndk4;
        this.bbmn = this.aaa(ndk2, ldn2.bbnh, null);
        this.bbmo = this.aaa(ndk3, ldn2.bbnj, null);
        this.bbmq = this.aaa(ndk5, ldn2.bbnk, null);
        this.bbmr = this.aaa(ndk6, ldn2.bbni, null);
        this.bbmp = new ldo(this.axfv, null, SFPoint.ZERO, SFSize.btwg, ldn2.bbnl, this);
        this.aal(this.bbmp);
    }

    public final int pup() {
        assert (this.Initialized);
        return this.bbms;
    }

    public void aip(int n, int n2) {
        if (this.bbmt == n && this.bbmu == n2) {
            return;
        }
        this.bbmt = n;
        this.bbmu = n2;
        if (this.bbmp.pus()) {
            return;
        }
        this.ndm();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bat(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.ndm();
    }

    protected final void dii(int n) {
        ldm ldm2 = this.pur();
        n -= ldm2.bbmx;
        n = Math.max(n, 0);
        this.bbms = (n = Math.min(n, ldm2.bbnb)) >= ldm2.bbnb ? this.bbmt : ldm2.dij(n);
        this.bbmp.abk(new SFPoint(this.bbml, n += ldm2.bbmx, 0));
        this.bbmm.observeEvent();
    }

    protected final void puq() {
        assert (this.Initialized);
        this.ndm();
    }

    private lft aaa(ndk ndk2, nki nki2, String string) {
        lft lft2 = new lft(this.axfv, string, SFPoint.ZERO, SFSize.btwg, SFControlButton$Mode.Keyboard, this.bbmk.bbng, nki2);
        lft2.pti().aaa(true, ndk2);
        this.aal(lft2);
        return lft2;
    }

    private ldm pur() {
        int n = 0;
        for (int i = 0; i < 3; ++i) {
            SFPoint sFPoint = new SFPoint(this.bbml, i, 0);
            n += this.bbmp.aiq((int)sFPoint.X, (int)sFPoint.Y).btyc.aaf(this.bbml);
        }
        return new ldm(this, this.aaf(this.bbml), this.bbmn.pvw().btyc.aaf(this.bbml), this.bbmr.pvw().btyc.aaf(this.bbml), n);
    }

    private void ndm() {
        ldm ldm2 = this.pur();
        int n = ldm2.dik(this.bbmu);
        assert (n >= 0);
        assert (n <= ldm2.bbnb);
        boolean bl = this.bbmu <= 0;
        boolean bl2 = this.bbmu >= this.bbmt - ldm2.bbmw;
        int n2 = 0;
        int n3 = ldm2.bbmx;
        this.aaa(this.bbmn, n2, n3, bl);
        n2 = n3;
        this.aaa(this.bbmo, n2, n3 += n + ldm2.bbmz / 2, bl);
        n2 = n3;
        n3 = ldm2.bbmw - ldm2.bbmy;
        this.aaa(this.bbmq, n2, n3, bl2);
        n2 = n3;
        n3 = ldm2.bbmw;
        this.aaa(this.bbmr, n2, n3, bl2);
        n2 = ldm2.bbmx + n;
        n3 = n2 + ldm2.bbmz;
        this.aaa(this.bbmp, n2, n3, bl && bl2);
        this.bbmp.bew(this.cxcu || !ldm2.bbna);
    }

    private void aaa(SFControlButton sFControlButton, int n, int n2, boolean bl) {
        SFRectangle sFRectangle = new SFRectangle(0, 0, this.ovt(), this.ovu());
        sFRectangle.setCoordinate(this.bbml, n);
        int n3 = Math.max(0, n2 - n);
        sFRectangle.setExtent(this.bbml, n3);
        sFControlButton.aai(sFRectangle);
        sFControlButton.bga(bl);
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

