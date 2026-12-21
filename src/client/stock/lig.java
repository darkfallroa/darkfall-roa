// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class lig
implements kad {
    protected final lhy bcdh;
    private boolean Initialized;
    private SFPoint bcdi = SFPoint.ZERO;
    private SFSize erd = SFSize.btwg;
    private final SFRectangle bcdj = new SFRectangle();
    private boolean bcdk;
    private SFColorRGBA aosn = SFColorRGBA.COLORSHIFT_NEUTRAL;
    private float bbzs;
    private int uae = 0;

    public lig(lhy lhy2) {
        this.bcdh = lhy2;
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        this.cnd();
    }

    @Override
    public final void abg() {
        assert (this.Initialized);
        this.cne();
    }

    @Override
    public final void abh(SFPoint sFPoint) {
        if (sFPoint.equals(this.bcdi)) {
            return;
        }
        this.bcdi = sFPoint;
        if (this.Initialized) {
            this.pyk();
        }
    }

    @Override
    public final void aaa(SFSize sFSize) {
        if (sFSize.aaw(this.erd)) {
            return;
        }
        this.erd = sFSize;
        if (this.Initialized) {
            this.pyl();
        }
    }

    @Override
    public final void aaf(SFRectangle sFRectangle) {
        if (sFRectangle.equals(this.bcdj)) {
            return;
        }
        this.bcdj.copyFrom(sFRectangle);
        if (this.Initialized) {
            this.mum();
        }
    }

    @Override
    public final void bev(boolean bl) {
        if (bl == this.bcdk) {
            return;
        }
        this.bcdk = bl;
        if (this.Initialized) {
            this.pym();
        }
    }

    @Override
    public final void abe(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.aosn)) {
            return;
        }
        this.aosn = sFColorRGBA;
        if (this.Initialized) {
            this.psf();
        }
    }

    @Override
    public final void aeg(List list) {
        this.aei(list);
    }

    @Override
    public final void atm(float f) {
        assert (this.Initialized);
        if (nfu.abs(f, this.bbzs)) {
            return;
        }
        this.bbzs = f;
        this.owz();
    }

    @Override
    public final void ddt(int n) {
        if (n == this.uae) {
            return;
        }
        this.uae = n;
        if (this.Initialized) {
            this.pyn();
        }
    }

    public final int pyj() {
        return this.uae;
    }

    protected void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.bal(true);
    }

    protected void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
    }

    protected void pyk() {
    }

    protected void pyl() {
    }

    protected void mum() {
    }

    protected void pym() {
    }

    protected void psf() {
    }

    protected void owz() {
    }

    protected void pyn() {
    }

    protected void aei(List list) {
        list.add(new nhn("Position Absolute", this.bcdi.toString()));
        list.add(new nhn("Cliprect Local", this.bcdj.toString()));
        list.add(new nhn("Z-Order", nfe.bqt("#0.00000").format(this.bbzs)));
    }

    protected final SFColorRGBA pyo() {
        return this.aosn;
    }

    public final SFPoint pyp() {
        return this.bcdi;
    }

    protected final SFSize pyq() {
        return this.erd;
    }

    protected final boolean pyr() {
        return this.bcdk;
    }

    protected final float pys() {
        return this.bbzs;
    }

    protected final SFRectangle pyt() {
        return new SFRectangle(this.bcdj);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

