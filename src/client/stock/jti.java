// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class jti
extends hpd {
    private final ndk avvp = new jtj(this);
    private final ndk avvq = new jtk(this);
    private final ndk avvr = new jtl(this);
    private static final double cvya = 0.25;
    private static final double cvyb = 2.0;
    sdh cvyc;
    boolean cvyd;
    private double cvye;
    private static final double cvyf = 15.0;
    private boolean cvyg;
    boolean cvyh;
    private double cvyi = -1.0;
    private int cvyj;
    private boolean cgzt;
    private final ndk cvyk = new sim(this);

    void byw(boolean bl) {
        if (bl == this.cgzt) {
            return;
        }
        this.cgzt = bl;
        this.amlx.axkj.rym().aaa(bl, this.cvyk);
    }

    void tick() {
        double d = this.amlx.axkj.ryj();
        if (this.cvyd) {
            if (!this.lyu().aogi.ohi()) {
                this.cvyd = false;
            } else if (!this.amlx.yor()) {
                this.cvyd = false;
                this.mfo();
            } else if (smt.yrz() >= 0.25) {
                this.cvyd = false;
                this.yns();
            }
        }
        if (this.cvyc != null) {
            this.cvyc.acy(this.amlx.anux.ovk());
            if (!this.amlx.yor()) {
                this.ynt();
            } else if (d - this.cvye > 15.0) {
                this.cqy("safety timeout");
                this.lyu().aogi.ohl();
            }
        }
        if (this.cvyi >= 0.0) {
            if (!this.lyu().aogi.ohi()) {
                this.cvyi = -1.0;
                if (this.amlx.mgd() && this.ynu() <= this.cvyj) {
                    this.cvyh = true;
                    this.amlx.aal(false, true);
                    this.cvyh = false;
                }
            } else if (d > this.cvyi) {
                this.cvyi = -1.0;
            }
        }
        if (!this.cvyd && this.cvyc == null && this.cvyi < 0.0) {
            this.byw(false);
        }
    }

    private void yns() {
        hkk[] hkkArray = this.lyu().aogi.ohj();
        if (hkkArray == null || hkkArray.length == 0 || hkkArray.length > 10) {
            nhv.aav(3, "SFFactoryOfWindowForContextMenu", "Radial use menu: list instead (" + (hkkArray == null ? 0 : hkkArray.length) + " entries)");
            this.mfo();
            return;
        }
        boolean bl = this.cvyg = !this.amlx.mgd();
        if (this.cvyg) {
            this.amlx.aal(true, false);
        }
        ifm ifm2 = this.amlx.anux;
        SFPoint sFPoint = new SFPoint(ifm2.ovt() / 2, ifm2.ovu() / 2);
        this.cvyc = new sdh(this.amlx, hkkArray, sFPoint, ifm2.ovk());
        ifm2.aal(this.cvyc);
        this.cvyc.ovx();
        this.amlx.cag(true);
        this.cvye = this.amlx.axkj.ryj();
        this.byw(true);
    }

    private void ynt() {
        int n = this.cvyc.yik();
        boolean bl = this.cvyg;
        this.cqz((String)(n >= 0 ? "released, command " + n : "released, nothing picked"));
        this.cvyj = this.ynu();
        if (n >= 0) {
            this.lyu().aogi.dci(n);
        } else {
            this.lyu().aogi.ohl();
        }
        if (bl) {
            this.cvyi = this.amlx.axkj.ryj() + 2.0;
            this.byw(true);
        }
    }

    void cqy(String string) {
        boolean bl = this.cvyg;
        this.cqz(string);
        if (bl) {
            this.cvyj = this.ynu();
            this.cvyi = this.amlx.axkj.ryj() + 2.0;
            this.byw(true);
        }
    }

    void cqz(String string) {
        if (this.cvyc != null) {
            nhv.aav(3, "SFFactoryOfWindowForContextMenu", "Radial use menu closed: " + string + " after " + Math.round((this.amlx.axkj.ryj() - this.cvye) * 1000.0) + " ms (use key " + (this.amlx.yor() ? "held" : "up") + ")");
        }
        this.amlx.cag(false);
        this.cvyg = false;
        if (this.cvyc != null && this.cvyc.ovj() != null) {
            this.cvyc.ous();
        }
        this.cvyc = null;
    }

    private int ynu() {
        int n = 0;
        for (SFComponent sFComponent : this.amlx.anux.oxp()) {
            if (!(sFComponent instanceof lay) || sFComponent.ovr()) continue;
            ++n;
        }
        return n;
    }

    public jti(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CONTEXT_MENU", 64, null);
        this.bal(true);
    }

    @Override
    protected hus mfr() {
        Object object;
        Object object2;
        ArrayList<isl> arrayList = new ArrayList<isl>();
        Object object3 = this.amlx.mfz().aogi.ohj();
        for (int i = 0; i < ((hkk[])object3).length; ++i) {
            object2 = object3[i].alnq ? null : new jtm(this, object3[i].alno);
            object = new isl((ndk)object2, object3[i].alnp);
            arrayList.add((isl)object);
        }
        Object object4 = new isl(this.avvp, nfb.bqlh);
        arrayList.add((isl)object4);
        object3 = this.amlx.anow;
        object4 = new isj(this.amlx, null, SFPoint.ZERO, this.amlx.anou, 0, arrayList, this.avvp);
        object2 = ((SFComponent)object4).ovl().aau(object3.aorp.axdw.axud.piq());
        object = this.amlx.axln.ovw().getPointToCenter((SFSize)object2);
        hus hus2 = new hus(this.amlx, null, (SFPoint)object, (SFSize)object2, (hvf)object3, new kea[0]);
        hus2.aaz((SFComponent)object4);
        return hus2;
    }

    @Override
    protected void lxh() {
        this.cvyd = false;
        this.cvyi = -1.0;
        if (this.cvyc != null) {
            this.cqz("GUI disposed");
        }
        this.byw(false);
        this.bal(false);
        super.lxh();
    }

    SFGuiManagerDarkfall lyu() {
        return this.amlx.mfz();
    }

    private void bal(boolean bl) {
        this.amlx.mgb().aaa(bl, this.avvq);
        this.lyu().aogi.ohk().aaa(bl, this.avvr);
    }

    static /* synthetic */ SFGuiDarkfall aaa(jti jti2) {
        return jti2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(jti jti2) {
        return jti2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aac(jti jti2) {
        return jti2.amlx;
    }
}

