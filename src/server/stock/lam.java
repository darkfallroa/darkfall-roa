// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class lam
extends fui {
    private lof kTd = null;

    public lam() {
        super(SFStateObjectConstants$EventPropertyTypes.MODIFIER_INFO);
        this.gUr = new hyr[3];
        this.gUr[0] = new hyr(this, 1);
        this.gUr[1] = new hyr(this, 4);
        this.gUr[2] = new hyr(this, 8);
    }

    public lof cjM() {
        return this.kTd;
    }

    public void f(lof lof2) {
        this.kTd = lof2;
    }

    public boolean equals(Object object) {
        assert (this.kTd != null);
        if (object instanceof lam) {
            lam lam2 = (lam)object;
            return lam2.cjM().equals(this.kTd);
        }
        return false;
    }

    @Override
    public all cl(int n2) {
        hzs hzs2 = new hzs();
        hzs2.tj = this.aPj();
        if (this.ur(1) > n2 && !this.gUq) {
            hzs2.aGI = 1;
            hzs2.iHn = this.kTd.coH();
            return hzs2;
        }
        if (this.ur(8) > n2) {
            hzs2.aGI |= 8;
            hzs2.iHn = this.kTd.coH();
        }
        if (this.ur(4) > n2 && this.gUq) {
            if (this.uu(n2)) {
                return null;
            }
            hzs2.aGI = 4;
            hzs2.iHn = this.kTd.coH();
        }
        if (hzs2.iHn == null) {
            return null;
        }
        return hzs2;
    }

    public String toString() {
        return "SFModifierInfoEventProperty: " + this.kTd;
    }
}

