// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class lhl {
    public static final hhq bbyx = hhq.akxy;
    public final lid bbyy;
    public final String bbyz;
    private final int bbza;
    private final int bbzb;
    private final int bbzc;
    private SFGUID lkt;
    private int bbzd;
    private boolean bbze;
    private boolean bbzf;
    private boolean bbzg;

    public lhl(lid lid2, String string, int n, int n2, int n3) {
        this.bbyy = lid2;
        this.bbyz = string;
        this.bbza = n;
        this.bbzc = n2;
        this.bbzb = n3;
        this.lkt = this.bbyy.bccr.lwl();
        assert (this.lkt != null);
        this.bbyy.aaa(true, this);
        this.djf(this.bbza);
    }

    public final void pxj() {
        assert (this.lkt != null);
        assert (!this.bbzf);
        assert ((this.bbzd & this.bbzc) == 0);
        if ((this.bbzd & this.bbza) != 0) {
            this.bbzd = 0;
            this.aay(false, false);
            this.pxr();
            return;
        }
        if (this.bbzd != 0) {
            this.bbzd = 0;
            this.aay(false, true);
        }
        this.djf(this.bbzc);
    }

    public final void aaa(mqs mqs2, mlr mlr2) {
        assert (this.lkt != null);
        assert ((mqs2.roa() & 0xFFF00) == 256);
        assert (mqs2.qvt().equals(this.lkt));
        assert (mlr2 == null || mlr2.qvt() == this.lkt);
        assert (mlr2 == null || mqs2.qvs().equals(mlr2.getGUID()));
        if (mlr2 instanceof mlp) {
            assert (this.bbzf);
            this.pxr();
            return;
        }
        this.aab(mqs2, mlr2);
    }

    public void pxk() {
        assert (this.lkt != null);
        assert (!this.bbzf);
        assert (this.bbzd != 0);
        if ((this.bbzd & this.bbzc) != 0) {
            assert (this.bbzd == this.bbzc);
            this.pxm();
            this.bbzf = true;
        } else {
            this.pxl();
            if ((this.bbzd & this.bbza) != 0) {
                this.bbze = true;
            }
        }
        this.bbzd = 0;
    }

    protected boolean isVisible() {
        return true;
    }

    protected abstract void pxl();

    protected void aab(mqs mqs2, mlr mlr2) {
        assert (this.lkt != null);
    }

    public String toString() {
        return super.toString();
    }

    protected final void aay(boolean bl, boolean bl2) {
        assert (this.lkt != null);
        assert (!this.bbzf);
        this.bbyy.aaa(bl, this, bl2);
    }

    protected final mlr dje(int n) {
        assert (this.lkt != null);
        assert (!this.bbzf);
        return this.bbyy.abc(n, this.lkt);
    }

    protected final void aab(mlr mlr2) {
        assert (this.lkt != null);
        assert (!this.bbzf);
        this.bbyy.aaa(this.bbyz, mlr2);
    }

    protected final void pxm() {
        assert (this.lkt != null);
        assert (!this.bbzf);
        this.bbyy.aaf(this.bbyz, this.lkt);
    }

    protected final SFGUID pxn() {
        assert (this.lkt != null);
        return this.lkt;
    }

    protected final int pxo() {
        assert (this.lkt != null);
        assert (!this.bbzf);
        return this.bbzd;
    }

    protected final void pxp() {
        assert (this.lkt != null);
        assert (this.bbze);
        this.bbze = false;
    }

    protected final void pxq() {
        assert (this.lkt != null);
        assert (this.bbze);
        if ((this.bbzd & this.bbzc) != 0) {
            return;
        }
        if (this.bbzf) {
            return;
        }
        this.djf(this.bbza);
    }

    protected final void djf(int n) {
        assert (this.lkt != null);
        assert (n != 0);
        if ((this.bbzd & this.bbzc) != 0) {
            return;
        }
        if (this.bbzf) {
            return;
        }
        if ((this.bbzd & n) == n) {
            return;
        }
        boolean bl = this.bbzd == 0;
        this.bbzd |= n;
        if (bl || this.bbzg) {
            if (this.isVisible() || (this.bbzd & (this.bbzb | this.bbza | this.bbzc)) != 0) {
                this.aay(true, false);
                this.bbzg = false;
            } else {
                this.bbzg = true;
            }
        }
    }

    private final void pxr() {
        assert (this.lkt != null);
        this.bbyy.aaa(false, this);
        this.bbyy.bccr.bjy(this.lkt);
        this.lkt = null;
    }
}

