// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ivd
extends kay {
    public final nkh[] asfx = new nkh[]{new nkh(32, 32, "gui/powerbar/powerbar_01.dds"), new nkh(32, 32, "gui/powerbar/powerbar_02.dds"), new nkh(32, 32, "gui/powerbar/powerbar_03.dds"), new nkh(32, 32, "gui/powerbar/powerbar_04.dds")};
    private final kvo asfy;
    private int kwz = 0;
    private boolean alim = false;
    private float alin = 1.0f;
    private boolean alio;
    private double alip = 0.0;
    private static final float asfz = 0.05f;
    private static final float asga = 0.99f;
    private static final float asgb = 0.45f;
    private final SFGuiDarkfall asgc;
    private final ndk asgd = new ive(this);

    public ivd(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(kbr2, string, sFPoint, sFSize);
        this.asfy = new kvo(kbr2, "Sprite", SFPoint.ZERO, new SFSize(32, 32), nkh.btxu);
        this.aal(this.asfy);
        this.asgc = (SFGuiDarkfall)this.axfv;
        this.asgc.axkj.rym().aaa(true, this.asgd);
    }

    @Override
    public void cne() {
        this.asgc.axkj.rym().aaa(false, this.asgd);
        super.cne();
    }

    private void nnk() {
        this.asfy.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.99f));
        this.alim = false;
    }

    private void nnl() {
        this.alim = true;
        this.alin = 0.99f;
        this.alip = this.asgc.axkj.ryj();
        this.alio = false;
    }

    void tick() {
        if (!this.alim) {
            return;
        }
        if (this.asgc.axkj.ryj() - this.alip > (double)0.225f) {
            this.alin = this.alio ? 0.99f : 0.05f;
        } else {
            double d = (this.asgc.axkj.ryj() - this.alip) / (double)0.225f;
            double d2 = d * (double)0.94f;
            if (d2 < 0.0) {
                nhv.aav(5, "SFComponentPowerBar", "tick(): Val=" + d2 + " Frac=" + d);
                d2 = 0.0;
            }
            if (this.alio) {
                this.alin = (float)((double)this.alin + d2);
                if (this.alin > 0.99f) {
                    this.alio = false;
                    this.alin = 0.99f;
                }
            } else {
                this.alin = (float)((double)this.alin - d2);
                if (this.alin < 0.05f) {
                    this.alio = true;
                    this.alin = 0.05f;
                }
            }
        }
        this.alin = Math.min(0.99f, Math.max(0.05f, this.alin));
        this.alip = this.asgc.axkj.ryj();
        this.asfy.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, this.alin));
    }

    public void cga(int n) {
        if (n < 0) {
            n = 0;
        }
        if (n > 4) {
            n = 4;
        }
        if (n == this.kwz) {
            return;
        }
        if (n == 0) {
            this.asfy.aag(nkh.btxu);
            this.nnk();
        } else if (n <= 3) {
            this.asfy.aag(this.asfx[n - 1]);
            this.nnk();
        } else if (n == 4) {
            this.asfy.aag(this.asfx[3]);
            this.nnl();
        }
        this.kwz = n;
        int n2 = this.asgc.axln.ovl().W / 2;
        int n3 = this.asgc.axln.ovl().H / 2;
        this.ahl(n2 - 16, n3 - 16);
        this.aak(this.asfy.ovl());
    }
}

