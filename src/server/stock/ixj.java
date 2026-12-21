// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ixj
extends alc {
    public final lzk[] aES = new lzk[]{new lzk(32, 32, "gui/powerbar/powerbar_01.dds"), new lzk(32, 32, "gui/powerbar/powerbar_02.dds"), new lzk(32, 32, "gui/powerbar/powerbar_03.dds"), new lzk(32, 32, "gui/powerbar/powerbar_04.dds")};
    private final att aEX;
    private int dvo = 0;
    private boolean eyS = false;
    private float eyT = 1.0f;
    private boolean eyU;
    private double eyV = 0.0;
    private static final float eyW = 0.05f;
    private static final float eyX = 0.99f;
    private static final float eyY = 0.45f;
    private final bcs aK;
    private final hcz hz = new dlb(this);

    public ixj(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(hnf2, string, sFPoint, sFSize);
        this.aEX = new att(hnf2, "Sprite", SFPoint.ZERO, new SFSize(32, 32), lzk.lEn);
        this.c(this.aEX);
        this.aK = (bcs)this.fvt;
        this.aK.JP.aun().a(true, this.hz);
    }

    @Override
    protected void B() {
        this.aK.JP.aun().a(false, this.hz);
        super.B();
    }

    private void bLq() {
        this.aEX.b(new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.99f));
        this.eyS = false;
    }

    private void bLr() {
        this.eyS = true;
        this.eyT = 0.99f;
        this.eyV = this.aK.JP.auk();
        this.eyU = false;
    }

    private void cY() {
        if (!this.eyS) {
            return;
        }
        if (this.aK.JP.auk() - this.eyV > (double)0.225f) {
            this.eyT = this.eyU ? 0.99f : 0.05f;
        } else {
            double d2 = (this.aK.JP.auk() - this.eyV) / (double)0.225f;
            double d3 = d2 * (double)0.94f;
            if (d3 < 0.0) {
                dkh.c(5, "SFComponentPowerBar", "tick(): Val=" + d3 + " Frac=" + d2);
                d3 = 0.0;
            }
            if (this.eyU) {
                this.eyT = (float)((double)this.eyT + d3);
                if (this.eyT > 0.99f) {
                    this.eyU = false;
                    this.eyT = 0.99f;
                }
            } else {
                this.eyT = (float)((double)this.eyT - d3);
                if (this.eyT < 0.05f) {
                    this.eyU = true;
                    this.eyT = 0.05f;
                }
            }
        }
        this.eyT = Math.min(0.99f, Math.max(0.05f, this.eyT));
        this.eyV = this.aK.JP.auk();
        this.aEX.b(new SFColorRGBA(1.0f, 1.0f, 1.0f, this.eyT));
    }

    public void setLevel(int n2) {
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > 4) {
            n2 = 4;
        }
        if (n2 == this.dvo) {
            return;
        }
        if (n2 == 0) {
            this.aEX.b(lzk.lEn);
            this.bLq();
        } else if (n2 <= 3) {
            this.aEX.b(this.aES[n2 - 1]);
            this.bLq();
        } else if (n2 == 4) {
            this.aEX.b(this.aES[3]);
            this.bLr();
        }
        this.dvo = n2;
        int n3 = this.aK.iqK.getSize().W / 2;
        int n4 = this.aK.iqK.getSize().H / 2;
        this.aI(n3 - 16, n4 - 16);
        this.e(this.aEX.getSize());
    }

    static /* synthetic */ void a(ixj ixj2) {
        ixj2.cY();
    }
}

