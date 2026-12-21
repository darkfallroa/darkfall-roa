// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kre {
    protected gfh jxW = null;
    private int kIe = -1;
    private jfm kIf = null;
    private exv MessageDelegator = null;
    private kfi jxX = null;
    private double kIg = -1.7976931348623157E308;
    private static final double kIh = 1.0;

    public kre(gfh gfh2) {
        this.jxW = gfh2;
    }

    public void ceO() {
        if (this.kIf != null) {
            this.jxW.gu(this.bcZ());
            this.jxW.vU(this.bda());
            this.jxW.setEnabled(this.isEnabled());
            this.jxW.bcH();
        }
    }

    public boolean ceP() {
        if (this.jxW == null) {
            return false;
        }
        return this.kIf.bda() == this.jxW.bcN();
    }

    public int HO(int n2) {
        return this.jxW.bcL();
    }

    public int ceQ() {
        return this.kIe;
    }

    public void HP(int n2) {
        this.kIe = n2;
    }

    public gfh bPr() {
        return this.jxW;
    }

    public void d(gfh gfh2) {
        this.jxW = gfh2;
    }

    public void ceR() {
        assert (this.MessageDelegator != null);
        this.kIf = this.ceS();
        assert (this.bPv() != null);
        this.kIf.b(this.bPv());
        assert (this.kIf != null);
        this.kIf.setGUID(this.MessageDelegator.DT());
        this.kIf.d(this.jxW);
        this.MessageDelegator.a(this.kIf);
        this.kIf.bPo();
    }

    public void bPp() {
        assert (this.MessageDelegator != null);
        this.kIf = this.ceS();
        assert (this.bPv() != null);
        this.kIf.b(this.bPv());
        assert (this.kIf != null);
        this.kIf.setGUID(this.MessageDelegator.DT());
        this.kIf.d(this.jxW);
        this.MessageDelegator.a(this.kIf);
        this.kIf.bPp();
    }

    public exv getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    private jfm ceS() {
        assert (this.jxW.bcL() > 0);
        if (hsj.bvJ().isDescendant(this.jxW.bcL(), lft.lew)) {
            return new lml();
        }
        if (hsj.bvJ().isDescendant(this.jxW.bcL(), lft.ldc)) {
            return new bgn();
        }
        if (hsj.bvJ().isDescendant(this.jxW.bcL(), lft.lcA)) {
            return new ith();
        }
        if (hsj.bvJ().isDescendant(this.jxW.bcL(), lft.ldj)) {
            return new pb();
        }
        return new cin();
    }

    public kfi bPv() {
        return this.jxX;
    }

    public void b(kfi kfi2) {
        this.jxX = kfi2;
    }

    public boolean ceT() {
        return this.kIf.bda() >= 0;
    }

    public int bda() {
        return this.kIf.bda();
    }

    public int bcN() {
        return this.jxW.bcN();
    }

    public boolean bcX() {
        return this.jxW.bcX();
    }

    public void kc(boolean bl2) {
        this.jxW.kc(bl2);
    }

    public boolean bK(double d2) {
        return this.kIg + 1.0 < d2;
    }

    public float bL(double d2) {
        return (float)(this.kIg + 1.0 - d2);
    }

    public double ceU() {
        return this.kIg;
    }

    public void bM(double d2) {
        this.kIg = d2;
    }

    public void ceV() {
        assert (this.kIf != null);
        assert (this.kIf.bda() + 1 <= this.jxW.bcN());
        if (this.kIf.bda() + 1 == 0) {
            this.kIf.lF();
        } else {
            this.kIf.EW(this.kIf.bda() + 1);
        }
    }

    public void ceW() {
        assert (this.kIf != null);
        assert (this.kIf.bda() >= 0);
        if (this.kIf.bda() - 1 == -1) {
            this.lG();
        } else {
            this.kIf.EW(this.kIf.bda() - 1);
        }
    }

    private void lG() {
        this.kIf.lG();
    }

    public int bPn() {
        return this.kIf.bPn();
    }

    public boolean isEnabled() {
        return this.kIf.isEnabled();
    }

    public hjo[] ceX() {
        if (this.kIf.jE() == null) {
            return null;
        }
        hjo[] hjoArray = new hjo[this.kIf.jE().hw().size()];
        this.kIf.jE().hw().toArray(hjoArray);
        return hjoArray;
    }

    public jfm ceY() {
        return this.kIf;
    }

    public void hh(SFGUID sFGUID) {
        if (this.kIf != null) {
            this.kIf.hh(sFGUID);
        }
    }

    public float bcZ() {
        if (this.kIf == null) {
            return 0.0f;
        }
        return this.kIf.bcZ();
    }

    public float bPm() {
        if (this.kIf == null) {
            return 0.0f;
        }
        return this.kIf.bPm();
    }

    public void h(jfm jfm2) {
        this.kIf = jfm2;
    }
}

