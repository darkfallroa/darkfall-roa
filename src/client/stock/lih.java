// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;

public class lih
extends lig
implements kae {
    private boolean Initialized;
    private nkh Texture;
    private final SFVector2 bcdm;
    private float Rotation;
    private lho bcdn;
    private SFPoint bcdo = SFPoint.ZERO;
    private SFRectangle bcdp = new SFRectangle();

    public lih(lhy lhy2) {
        super(lhy2);
        this.Texture = nkh.btxu;
        this.bcdm = new SFVector2(1.0f, 1.0f);
    }

    @Override
    public final kad oue() {
        return this;
    }

    @Override
    public final void aaa(nkh nkh2) {
        if (nkh2.aam(this.Texture)) {
            return;
        }
        this.Texture = nkh2;
        if (this.Initialized) {
            this.ppk();
        }
    }

    @Override
    public final void aag(SFVector2 sFVector2) {
        if (sFVector2.equals(this.bcdm)) {
            return;
        }
        this.bcdm.copyFrom(sFVector2);
        if (this.Initialized) {
            this.nhq();
        }
    }

    @Override
    public void setRotation(float f) {
        if (nfu.abs(f, this.Rotation)) {
            return;
        }
        this.Rotation = f;
        if (this.Initialized) {
            this.pyu();
        }
    }

    @Override
    protected void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.pyx();
        this.pyy();
        this.pyz();
    }

    @Override
    protected void cne() {
        assert (this.Initialized);
        if (this.bcdn != null) {
            this.bcdn.pxj();
            this.bcdn = null;
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void pyk() {
        this.pyx();
    }

    @Override
    protected void pyl() {
        assert (this.Initialized);
        if (this.pyz()) {
            this.bcdn.aar(this.pyq());
        }
    }

    @Override
    protected void mum() {
        this.pyy();
    }

    @Override
    protected void pym() {
        assert (this.Initialized);
        if (this.pyz()) {
            this.bcdn.bhf(!this.pyr());
        }
    }

    @Override
    protected void psf() {
        assert (this.Initialized);
        if (this.bcdn != null) {
            this.bcdn.ace(this.pyo());
        }
    }

    @Override
    protected void owz() {
        assert (this.Initialized);
        if (this.bcdn != null) {
            this.bcdn.atv(this.pys());
        }
    }

    @Override
    protected void pyn() {
        if (this.bcdn != null) {
            this.bcdn.dji(this.pyj());
        }
    }

    @Override
    protected void aei(List list) {
        super.aei(list);
        list.add(new nhn("Effective Position Absolute", this.bcdo.toString()));
        list.add(new nhn("Effective Cliprect Local", this.bcdp.toString()));
    }

    public String toString() {
        return super.toString();
    }

    protected void nhq() {
        assert (this.Initialized);
        if (this.bcdn != null) {
            this.bcdn.aam(this.bcdm);
        }
    }

    protected void pyu() {
        assert (this.Initialized);
        if (this.bcdn != null) {
            this.bcdn.atu(this.Rotation);
        }
    }

    protected void ppk() {
        assert (this.Initialized);
        this.pyx();
        this.pyy();
        if (this.pyz()) {
            this.bcdn.bej(this.Texture.btxv);
        }
    }

    protected void pyv() {
        assert (this.Initialized);
        if (this.pyz()) {
            this.bcdn.ack(this.bcdo);
        }
    }

    protected final void pyw() {
        assert (this.Initialized);
        if (this.pyz()) {
            this.bcdn.aal(this.bcdp);
        }
    }

    private void pyx() {
        SFPoint sFPoint = this.pyp();
        sFPoint = new SFPoint(sFPoint.X - this.Texture.btxw.X, sFPoint.Y - this.Texture.btxw.Y);
        this.acn(sFPoint);
    }

    private void acn(SFPoint sFPoint) {
        if (sFPoint.equals(this.bcdo)) {
            return;
        }
        this.bcdo = sFPoint;
        if (this.Initialized) {
            this.pyv();
        }
    }

    private void pyy() {
        SFRectangle sFRectangle = this.pyt();
        sFRectangle.X += this.Texture.btxw.X;
        sFRectangle.Y += this.Texture.btxw.Y;
        this.aao(sFRectangle);
    }

    private void aao(SFRectangle sFRectangle) {
        if (sFRectangle.equals(this.bcdp)) {
            return;
        }
        this.bcdp = sFRectangle;
        if (this.Initialized) {
            this.pyw();
        }
    }

    private boolean pyz() {
        assert (this.Initialized);
        boolean bl = this.pza();
        if (bl == (this.bcdn != null)) {
            return bl;
        }
        if (!bl) {
            this.bcdn.pxj();
            this.bcdn = null;
            return false;
        }
        this.bcdn = new lho(this.bcdh.bcbx, null);
        this.bcdn.bej(this.Texture.btxv);
        this.bcdn.aam(this.bcdm);
        this.bcdn.ace(this.pyo());
        this.bcdn.atu(this.Rotation);
        this.bcdn.ack(this.bcdo);
        this.bcdn.aar(this.pyq());
        this.bcdn.bhf(!this.pyr());
        this.bcdn.atv(this.pys());
        this.bcdn.aal(this.bcdp);
        return true;
    }

    private boolean pza() {
        return this.Texture != nkh.btxu;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

