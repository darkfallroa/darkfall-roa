// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class lju {
    public final ljv bciz;
    SFGUID GUID;
    boolean bcja;
    private int bchb;
    private boolean Visible;
    private boolean UseClipping;
    private int bcjb;
    private int bcjc;
    private int bcjd;
    private int bcje;
    private int X;
    private int Y;
    private float R;
    private float G;
    private float B;
    private float bcjf;
    private int bcjg;
    protected final int bcjh = 1;
    protected final int bcji = 2;
    protected final int bcjj = 4;
    protected final int bcjk = 8;
    protected final int bcjl = 16;
    protected final int bcjm = 32;

    protected lju() {
        this.bciz = lio.pzf().bcej.bcfv;
        this.GUID = null;
        this.bcjg = 0;
        this.bchb = 0;
        this.Visible = false;
        this.UseClipping = false;
        this.bcjb = 0;
        this.bcjc = 0;
        this.bcjd = 0;
        this.bcje = 0;
        this.X = 0;
        this.Y = 0;
        this.R = 1.0f;
        this.G = 1.0f;
        this.B = 1.0f;
        this.bcjf = 1.0f;
    }

    public void qcs() {
        this.GUID = this.bciz.aaa(this);
        this.bcjg = 0;
        this.dju(-1);
    }

    public void remove() {
        this.bciz.aab(this);
        this.GUID = null;
        this.bcjg = 0;
    }

    public boolean cwi() {
        return this.GUID != null;
    }

    public final SFGUID qct() {
        return this.GUID;
    }

    protected final void dju(int n) {
        if ((this.bcjg & n) != 0) {
            return;
        }
        boolean bl = this.bcjg == 0;
        this.bcjg |= n;
        if (bl && this.cwi()) {
            this.bciz.aac(this);
        }
    }

    protected final boolean djv(int n) {
        return (this.bcjg & n) != 0;
    }

    protected final void qcu() {
        this.bcjg = 0;
    }

    public final void djw(int n) {
        if (this.bchb == n) {
            return;
        }
        this.bchb = n;
        this.dju(1);
    }

    public final int qcv() {
        return this.bchb;
    }

    public final boolean qcw() {
        return this.Visible;
    }

    public final void bhr(boolean bl) {
        if (this.Visible == bl) {
            return;
        }
        this.Visible = bl;
        this.dju(2);
    }

    public final void bhs(boolean bl) {
        if (bl == this.UseClipping) {
            return;
        }
        this.UseClipping = bl;
        this.dju(8);
    }

    public final boolean qcx() {
        return this.UseClipping;
    }

    public final int qcy() {
        return this.bcjb;
    }

    public final int qcz() {
        return this.bcjc;
    }

    public final int qda() {
        return this.bcjd;
    }

    public final int qdb() {
        return this.bcje;
    }

    public final void aat(int n, int n2, int n3, int n4) {
        if (this.bcjb == n && this.bcjc == n2 && this.bcjd == n3 && this.bcje == n4) {
            return;
        }
        this.bcjb = n;
        this.bcjc = n2;
        this.bcjd = n3;
        this.bcje = n4;
        this.dju(4);
    }

    public final void aau(int n, int n2, int n3, int n4) {
        if (this.X == n && this.Y == n2) {
            return;
        }
        this.X = n;
        this.Y = n2;
        this.dju(16);
    }

    public final int qdc() {
        return this.X;
    }

    public final int qdd() {
        return this.Y;
    }

    public final void aag(float f, float f2, float f3, float f4) {
        f = Math.max(0.0f, Math.min(f, 1.0f));
        f2 = Math.max(0.0f, Math.min(f2, 1.0f));
        f3 = Math.max(0.0f, Math.min(f3, 1.0f));
        f4 = Math.max(0.0f, Math.min(f4, 1.0f));
        if (nfu.aav(f, this.R, 0.002f) && nfu.aav(f2, this.G, 0.002f) && nfu.aav(f3, this.B, 0.002f) && nfu.aav(f4, this.bcjf, 0.002f)) {
            return;
        }
        this.R = f;
        this.G = f2;
        this.B = f3;
        this.bcjf = f4;
        this.dju(32);
    }

    public final float qde() {
        return this.R;
    }

    public final float qdf() {
        return this.G;
    }

    public final float qdg() {
        return this.B;
    }

    public final float qdh() {
        return this.bcjf;
    }

    abstract boolean qdi();
}

