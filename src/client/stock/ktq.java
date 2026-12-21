// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ktq
extends kay {
    static final int badk = 0;
    static final int badl = 1;
    private final int badm;
    private float badn;
    private float bado;
    private boolean badp;
    final /* synthetic */ krv badq;

    ktq(krv krv2, SFGuiDarkfall sFGuiDarkfall, int n, SFPoint sFPoint, SFSize sFSize) {
        this.badq = krv2;
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        this.badm = n;
        this.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aaa(sFGuiDarkfall.awyn);
    }

    @Override
    public void lyq() {
        if (this.badq.azuh != null && this.badq.azuh.okr()) {
            return;
        }
        super.lyq();
        this.badn = this.badq.azxp;
        this.bado = this.badq.azxq;
        this.badp = true;
    }

    @Override
    public void lxy() {
        if (this.badp && this.axfv.pad() && this.oxe()) {
            int n = this.badq.ovt();
            if (n > 0) {
                int n2 = this.axfv.pai().X;
                this.aaa((float)n2 / (float)n, n);
            }
            return;
        }
        super.lxy();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.badp = false;
    }

    private void aaa(float f, int n) {
        float f2;
        float f3 = this.badn;
        float f4 = this.bado;
        if (this.badm == 0) {
            f3 += f;
            f4 -= f;
        } else {
            f4 += f;
        }
        float f5 = 150.0f / (float)n;
        if (f3 < f5) {
            if (this.badm == 0) {
                f4 -= f5 - f3;
            }
            f3 = f5;
        }
        if (f4 < f5) {
            if (this.badm == 0) {
                f3 -= f5 - f4;
            }
            f4 = f5;
        }
        if ((f2 = 1.0f - f3 - f4) < f5) {
            float f6 = f5 - f2;
            if (this.badm == 0) {
                f3 -= f6;
            } else {
                f4 -= f6;
            }
        }
        if (f3 < f5 || f4 < f5) {
            return;
        }
        this.badq.azxp = f3;
        this.badq.azxq = f4;
        this.badq.lzw();
    }
}

