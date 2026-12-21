// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jvg
extends hpd {
    private static final SFSize cvzk = new SFSize(760, 560);
    private static final int cvzl = 80;
    private final SFGuiDarkfall avyx;
    private final ndk avyy = new jvh(this);
    private final ndk avyz = new jvi(this);
    private final ndk avza = new jvj(this);
    private final ndk avzb = new jvk(this);
    private final ndk avzc = new jvl(this);
    private final ndk avzd = new jvm(this);
    htr argr;
    private kay avze;

    public jvg(SFGuiDarkfall sFGuiDarkfall, htr htr2) {
        super(sFGuiDarkfall, null, htr2.aoma.toString(), 204, null);
        this.avyx = sFGuiDarkfall;
        this.aah(htr2);
        this.ahp(true);
    }

    public void aah(htr htr2) {
        if (this.argr != null) {
            if (this.argr.mmg()) {
                this.argr.mmk();
                if (this.mfm()) {
                    this.mfp();
                }
            }
            this.ahp(false);
        }
        this.argr = htr2;
        if (this.argr != null) {
            this.ahp(true);
            if (this.argr.mmg()) {
                this.mfo();
            }
        }
    }

    @Override
    protected hus mfr() {
        Object object;
        Object object2;
        Object object3;
        SFSize sFSize = this.avyx.axln.ovl();
        SFSize sFSize2 = new SFSize(Math.max(this.avyx.annr.amoj.W, Math.min(jvg.cvzk.W, sFSize.W - 80)), Math.max(this.avyx.annr.amoj.H, Math.min(jvg.cvzk.H, sFSize.H - 80)));
        sFSize2 = sFSize2.aau(this.avyx.anpy.aorp.axdw.axud.piq());
        if (this.argr.aoly.adi(3080) != null && this.argr.aoly.adi(3081) != null) {
            object3 = this.argr.aoly.adi(3080);
            object2 = this.argr.aoly.adi(3081);
            object = new SFSize(((afx)object2).aop(), ((afx)object3).aop());
            sFSize2 = ((SFSize)object).aau(this.avyx.anpy.aorp.axdw.axud.piq());
        }
        this.avze = object3 = new kvt(this.avyx, SFPoint.ZERO, sFSize2, this.argr);
        object2 = new SFPoint(Math.max(0, (sFSize.W - sFSize2.W) / 2), Math.max(0, (sFSize.H - sFSize2.H) / 2));
        object = new hun(this.avyx, null, (SFPoint)object2, sFSize2, this.avyx.anpy, true, this.avzd, this.argr.mls(), this.avze);
        ((hun)object).aopy.aak(new qmc(this, (kvt)object3));
        ((kdw)object).aaz(this.avze);
        return object;
    }

    @Override
    protected void bax(boolean bl) {
        if (bl) {
            if (this.argr != null && !this.argr.mmg()) {
                this.argr.mmi();
                return;
            }
        } else if (this.argr != null && this.argr.mmg()) {
            this.argr.mmk();
            return;
        }
        super.bax(bl);
    }

    @Override
    protected void lxh() {
        super.lxh();
        if (this.argr != null) {
            this.ahp(false);
        }
    }

    @Override
    protected void mfh() {
        if (this.argr != null) {
            this.argr.mmi();
        }
    }

    private void ahp(boolean bl) {
        this.argr.mlx().aaa(bl, this.avyy);
        this.argr.mly().aaa(bl, this.avyz);
        this.argr.mlz().aaa(bl, this.avza);
        this.argr.mmd().aaa(bl, this.avzb);
        this.argr.mme().aaa(bl, this.avzc);
    }
}

