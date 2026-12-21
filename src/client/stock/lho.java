// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lho
extends lhl {
    private static final boolean bbzm = false;
    private static final boolean bbzn = false;
    private final SFVector2 bbzo = new SFVector2(1.0f, 1.0f);
    private final SFRectangle bbzp = new SFRectangle();
    private float bbzq;
    private float bbzr;
    private float bbzs;
    private String TextureName;
    private boolean UseScaling;
    private boolean UseRotation;
    private float Rotation;
    private boolean bbzt = true;
    private boolean bbzj = true;
    private SFColorRGBA aosn = SFColorRGBA.COLORSHIFT_NEUTRAL;
    private SFPoint erc = SFPoint.ZERO;
    private SFSize erd = SFSize.btwg;
    private static final boolean bbzu = true;
    private int uae = 0;

    public lho(lid lid2, String string) {
        super(lid2, string, 1, 2, 512);
    }

    public final void ack(SFPoint sFPoint) {
        if (this.erc.equals(sFPoint)) {
            return;
        }
        this.erc = sFPoint;
        this.djf(128);
    }

    public final void aar(SFSize sFSize) {
        if (this.erd.aaw(sFSize)) {
            return;
        }
        this.erd = sFSize;
        if (this.UseRotation && this.pxt()) {
            this.djf(64);
        }
    }

    public final void bej(String string) {
        assert (string != null);
        if (string.equals(this.TextureName)) {
            return;
        }
        this.TextureName = string;
        this.djf(256);
    }

    public final void atu(float f) {
        if (nfu.abs(this.Rotation, f)) {
            return;
        }
        this.Rotation = f;
        if (this.pxw()) {
            this.djf(16);
            if (this.UseRotation && this.pxt()) {
                this.djf(64);
            }
        }
        if (this.UseRotation) {
            this.djf(32);
        }
    }

    public final void aam(SFVector2 sFVector2) {
        if (sFVector2.equals(this.bbzo)) {
            return;
        }
        this.bbzo.copyFrom(sFVector2);
        if (this.pxu()) {
            this.djf(4);
        }
        if (this.UseRotation && this.pxt()) {
            this.djf(64);
        }
        if (this.UseScaling) {
            this.djf(8);
        }
    }

    public final void ace(SFColorRGBA sFColorRGBA) {
        if (this.aosn.equals(sFColorRGBA)) {
            return;
        }
        this.aosn = sFColorRGBA;
        this.djf(4096);
        this.pxv();
    }

    public final void aal(SFRectangle sFRectangle) {
        assert (sFRectangle.W >= 0 && sFRectangle.H >= 0) : sFRectangle;
        if (this.bbzp.equals(sFRectangle)) {
            return;
        }
        this.bbzp.copyFrom(sFRectangle);
        this.djf(2048);
        this.pxv();
    }

    public final void bhf(boolean bl) {
        if (this.bbzt == bl) {
            return;
        }
        this.bbzt = bl;
        this.pxv();
    }

    public final void atv(float f) {
        if (nfu.abs(f, this.bbzs)) {
            return;
        }
        this.bbzs = f;
        this.djf(8192);
    }

    public final void dji(int n) {
        if (n == this.uae) {
            return;
        }
        this.uae = n;
        this.djf(32768);
    }

    @Override
    protected final void pxl() {
        assert (this.pxo() != 0);
        assert (this.TextureName.length() > 0);
        int n = this.pxo();
        mlv mlv2 = (mlv)this.dje(259);
        if ((n & 1) != 0) {
            mlv2.bjk(true);
            mlv2.bnh(true);
        }
        mlv2.dsn(n);
        if ((n & 0x8001) != 0) {
            mlv2.ddt(this.uae);
        }
        if ((n & 0x81) != 0) {
            mlv2.aao(new SFVector2(this.erc.X, this.erc.Y));
        }
        if ((n & 0x2001) != 0) {
            mlv2.setZPos(this.bbzs);
        }
        if ((n & 5) != 0) {
            mlv2.bne(this.UseScaling);
        }
        if ((n & 9) != 0) {
            mlv2.aan(this.bbzo);
        }
        if ((n & 0x1001) != 0) {
            mlv2.acn(this.aosn);
        }
        if ((n & 0x201) != 0) {
            mlv2.setVisible(this.bbzj);
        }
        if ((n & 0x101) != 0) {
            mlv2.bly(this.TextureName);
        }
        if ((n & 0x401) != 0) {
            mlv2.bng(true);
        }
        if ((n & 0x801) != 0) {
            mlv2.aar(this.bbzp);
        }
        if ((n & 0x11) != 0) {
            mlv2.bnf(this.UseRotation);
        }
        if (this.UseRotation) {
            if ((n & 0x21) != 0) {
                mlv2.axa(this.Rotation);
            }
            if ((n & 0x41) != 0) {
                mlv2.ain(new SFVector3(this.bbzq, this.bbzr, 0.0f));
            }
        }
        this.aab(mlv2);
    }

    @Override
    protected final void aab(mqs mqs2, mlr mlr2) {
        if (mlr2 instanceof mlv) {
            mlv mlv2 = (mlv)mlr2;
            if ((mlv2.riw() & 1) != 0) {
                if (mqs2.kph() == 0) {
                    this.pxp();
                } else {
                    if (mlv2.TextureName.equals(this.bbyy.bccu)) {
                        return;
                    }
                    this.TextureName = this.bbyy.bccu;
                    this.pxq();
                }
                return;
            }
            if ((mlv2.riw() & 0x100) != 0) {
                if (mqs2.kph() != 0) {
                    if (mlv2.TextureName.equals(this.bbyy.bccu)) {
                        return;
                    }
                    this.TextureName = this.bbyy.bccu;
                    this.djf(256);
                }
                return;
            }
        }
        super.aab(mqs2, mlr2);
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    protected boolean isVisible() {
        return this.bbzj;
    }

    private boolean pxt() {
        assert (this.UseRotation);
        float f = nfu.abs(this.bbzo.x, 0.0f) ? 1.0f : this.bbzo.x;
        float f2 = nfu.abs(this.bbzo.y, 0.0f) ? 1.0f : this.bbzo.y;
        float f3 = (float)this.erd.W / 2.0f / f;
        float f4 = (float)this.erd.H / 2.0f / f2;
        if (nfu.abs(this.bbzq, f3) && nfu.abs(this.bbzr, f4)) {
            return false;
        }
        this.bbzq = f3;
        this.bbzr = f4;
        return true;
    }

    private boolean pxu() {
        boolean bl;
        boolean bl2 = bl = !nfu.abs(this.bbzo.x, 1.0f) || !nfu.abs(this.bbzo.y, 1.0f);
        if (bl == this.UseScaling) {
            return false;
        }
        this.UseScaling = bl;
        return true;
    }

    private void pxv() {
        boolean bl = this.bbzt && !this.bbzp.isEmpty() && this.aosn.a > 0.001f;
        this.bhg(bl);
    }

    private void bhg(boolean bl) {
        if (bl == this.bbzj) {
            return;
        }
        this.bbzj = bl;
        this.djf(512);
    }

    private boolean pxw() {
        boolean bl;
        boolean bl2 = bl = !nfu.abs(this.Rotation, 0.0f);
        if (bl == this.UseRotation) {
            return false;
        }
        this.UseRotation = bl;
        return true;
    }
}

