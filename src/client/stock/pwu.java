// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public class pwu {
    private static final float cbri = 0.0025f;
    protected static final llk cbrj = llk.bdbh;
    boolean Initialized;
    private SFGUID GUID;
    aad aen;
    int yqa;
    int yqb;
    int cbrk;
    volatile boolean cywh = false;
    long cywi = 0L;
    private static final long cywj = 250L;
    private static final int cywk = 100;
    private static final int cywl = 4;
    volatile boolean cywm = false;
    boolean cywn = false;
    int cywo;
    int cywp;
    int cywq;
    private static final int cywr = 5;
    private static final int cyws = 60;
    private static final int cywt = 120;
    private static final int cywu = 200;
    int cywv = 0;
    int cyww = 0;
    int cywx;
    int cywy;
    private mef cbrl;
    private final ekn cbrm = new ekn();
    private final ndk cbrn = new pwv(this);
    private final ndk cbro = new pww(this);

    boolean yuj() {
        return System.currentTimeMillis() - this.cywi < 250L;
    }

    public final void aaa(aad aad2, mef mef2) {
        assert (!this.Initialized);
        this.aen = aad2;
        this.cbrl = mef2;
        this.GUID = net.bovv;
        this.Initialized = true;
        this.bsj(true);
    }

    public final void ufs() {
        assert (this.Initialized);
        this.bsj(false);
        this.Initialized = false;
    }

    public final void uft() {
        boolean bl;
        this.cywh = true;
        SFRectangle sFRectangle = this.aen.aak();
        if (sFRectangle == null) {
            return;
        }
        SFPoint sFPoint = this.aen.aai();
        if (sFPoint == null) {
            return;
        }
        boolean bl2 = bl = sFPoint.X < sFRectangle.X || sFPoint.X > sFRectangle.X + sFRectangle.W || sFPoint.Y < sFRectangle.Y || sFPoint.Y > sFRectangle.Y + sFRectangle.H;
        if (bl) {
            SFPoint sFPoint2 = sFRectangle.getCenterPoint();
            this.aen.aaa(sFPoint2);
            this.cywm = true;
        }
    }

    public final SFPoint ufu() {
        return this.aen.aai();
    }

    void ace(int n, boolean bl) {
        fth fth2 = (fth)this.cbrm.chs(2838);
        fth2.aal(this.GUID);
        fth2.bfa(net.boyu);
        fth2.aru(0.0f);
        fth2.arv(0.0f);
        fth2.arw(0.0f);
        fth2.cpa(bl ? 0 : n);
        fth2.coy(bl ? n : 0);
        fth2.coz(bl ? 0 : n);
        this.cbrl.abn(fth2);
    }

    void aab(pwy pwy2) {
        ftg ftg2 = (ftg)this.cbrm.chs(2839);
        ftg2.aal(this.GUID);
        ftg2.bfa(net.boyu);
        ftg2.aaa(new pwy[]{pwy2});
        this.cbrl.abn(ftg2);
    }

    void akm(int n, int n2) {
        if (n == 0 && n2 == 0) {
            return;
        }
        fth fth2 = (fth)this.cbrm.chs(2838);
        fth2.aal(this.GUID);
        fth2.bfa(net.boyu);
        fth2.aru((float)n * 0.0025f);
        fth2.arv((float)n2 * 0.0025f);
        fth2.arw(0.0f);
        fth2.cpa(0);
        fth2.coy(0);
        fth2.coz(0);
        this.cbrl.abn(fth2);
    }

    void ufv() {
        if (this.cbrk == 0) {
            return;
        }
        fth fth2 = (fth)this.cbrm.chs(2838);
        fth2.aal(this.GUID);
        fth2.bfa(net.boyu);
        fth2.aru(0.0f);
        fth2.arv(0.0f);
        fth2.arw(this.cbrk);
        fth2.cpa(0);
        fth2.coy(0);
        fth2.coz(0);
        this.cbrl.abn(fth2);
    }

    private void bsj(boolean bl) {
        this.aen.aal().aaa(bl, this.cbrn);
        this.aen.aam().aaa(bl, this.cbro);
    }
}

