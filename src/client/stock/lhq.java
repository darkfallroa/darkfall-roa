// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;

public class lhq
extends lhl {
    public static final int bcaa = 44;
    public static final int bcab = 322;
    public static final int bcac = 144;
    public static final boolean bcad = true;
    private int vtx;
    private String gnq = "";
    private float bbzs;
    private SFGUID FontGUID;
    private boolean bbzj = true;
    private final SFRectangle bcae = new SFRectangle();
    private SFColorRGBA Color = SFColorRGBA.BRIGHT_WHITE;
    private SFPoint erc = SFPoint.ZERO;
    private SFSize erd = SFSize.btwg;
    private int uae = 0;

    public static boolean djj(int n) {
        if ((n & 1) != 0) {
            n &= 0xFFFFFFFE;
        } else {
            switch (n & 0x2C) {
                case 4: 
                case 8: 
                case 32: {
                    break;
                }
                default: {
                    return false;
                }
            }
            switch ((n &= 0xFFFFFFD3) & 0x142) {
                case 2: 
                case 64: 
                case 256: {
                    break;
                }
                default: {
                    return false;
                }
            }
            switch ((n &= 0xFFFFFEBD) & 0x90) {
                case 0: 
                case 16: 
                case 128: {
                    break;
                }
                default: {
                    return false;
                }
            }
            n &= 0xFFFFFF6F;
        }
        return n == 0;
    }

    public lhq(lid lid2, String string) {
        super(lid2, string, 1, 2048, 32);
    }

    public final void djk(int n) {
        assert (lhq.djj(n));
        if (n == this.vtx) {
            return;
        }
        this.vtx = n;
        this.djf(128);
    }

    public final void acm(SFPoint sFPoint) {
        if (this.erc.equals(sFPoint)) {
            return;
        }
        this.erc = sFPoint;
        this.djf(4);
        this.djf(256);
    }

    public final void aat(SFSize sFSize) {
        if (this.erd.aaw(sFSize)) {
            return;
        }
        this.erd = sFSize;
        this.djf(256);
    }

    public final void bek(String string) {
        if (this.gnq.equals(string)) {
            return;
        }
        this.gnq = string;
        this.djf(2);
    }

    public void bas(SFGUID sFGUID) {
        if (SFGUID.equal(this.FontGUID, sFGUID)) {
            return;
        }
        this.FontGUID = sFGUID;
        this.djf(64);
    }

    public final void acg(SFColorRGBA sFColorRGBA) {
        if (this.Color.equals(sFColorRGBA)) {
            return;
        }
        this.Color = sFColorRGBA;
        this.djf(8);
    }

    public final void aan(SFRectangle sFRectangle) {
        if (this.bcae.equals(sFRectangle)) {
            return;
        }
        this.bcae.copyFrom(sFRectangle);
        this.djf(1024);
    }

    public final void atx(float f) {
        if (nfu.abs(this.bbzs, f)) {
            return;
        }
        this.bbzs = f;
        this.djf(16);
    }

    public final void djl(int n) {
        if (n == this.uae) {
            return;
        }
        this.uae = n;
        this.djf(4096);
    }

    public final void bhi(boolean bl) {
        if (this.bbzj == bl) {
            return;
        }
        this.bbzj = bl;
        this.djf(32);
    }

    @Override
    protected void pxl() {
        assert (this.pxo() != 0);
        assert (this.gnq.length() > 0);
        mlw mlw2 = (mlw)this.dje(257);
        int n = this.pxo();
        if ((n & 1) != 0) {
            n |= 0x200;
            mlw2.setUsePostClippingRectangle(true);
            mlw2.bjk(true);
        }
        if ((n & 0x1001) != 0) {
            mlw2.ddt(this.uae);
        }
        if ((n & 5) != 0) {
            mlw2.setPosition(new SFVector2(this.erc.X, this.erc.Y));
        }
        if ((n & 0x41) != 0) {
            mlw2.bas(this.FontGUID);
        }
        if ((n & 0x11) != 0) {
            mlw2.setZPos(this.bbzs);
        }
        if ((n & 9) != 0) {
            mlw2.setColor(this.Color);
        }
        if ((n & 0x21) != 0) {
            mlw2.setVisible(this.bbzj);
        }
        if ((n & 3) != 0) {
            mlw2.setText(this.gnq);
        }
        if ((n & 0x81) != 0) {
            mlw2.setDisplayMethod(this.vtx);
        }
        if ((n & 0x101) != 0) {
            mlw2.setRectStop(new SFVector2(this.erc.X + this.erd.W, this.erc.Y + this.erd.H));
        }
        if ((n & 0x504) != 0) {
            mlw2.setUsePostClippingRectangle(true);
            n |= 0x400;
            mlw2.setPostClippingRectangleLeft(this.bcae.X);
            mlw2.setPostClippingRectangleTop(this.bcae.Y);
            mlw2.setPostClippingRectangleRight(this.bcae.X + this.bcae.W);
            mlw2.setPostClippingRectangleBottom(this.bcae.Y + this.bcae.H);
        }
        mlw2.csy(n);
        this.aab(mlw2);
        n = 0;
    }

    @Override
    protected void aab(mqs mqs2, mlr mlr2) {
        mlw mlw2;
        if (mlr2 instanceof mlw && ((mlw2 = (mlw)mlr2).lly() & 1) != 0) {
            switch (mqs2.kph()) {
                case 0: {
                    this.pxp();
                    return;
                }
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
}

