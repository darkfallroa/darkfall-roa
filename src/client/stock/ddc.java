// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ddc
extends ddg {
    public static final boolean trv = true;
    private boolean trw = false;
    public static final boolean ccdx = false;
    private boolean bjna = true;
    public static final boolean ccdy = true;
    private boolean ccdz = true;
    public static final int ccea = 75;
    private int cceb = 75;
    public static final int ccec = 0;
    public static final int cced = 100;
    public static final boolean ccee = false;
    private boolean ccef = true;
    public static final float cceg = 1.0f;
    private float cceh = 1.0f;
    public static final float ccei = 0.0f;
    public static final float ccej = 2.0f;

    @Override
    public void aaa(dbk dbk2) {
        if (dbk2.ibm().sse() != this.idb()) {
            this.aqh(dbk2.ibm().sse());
            this.ida();
        }
        if (dbk2.ujh().sse() != this.qvu()) {
            this.bjy(dbk2.ujh().sse());
            this.ujp();
        }
        boolean bl = false;
        if (dbk2.ujj().sti() != this.ujs()) {
            this.eek(dbk2.ujj().sti());
            bl = true;
        }
        if (dbk2.uji().sse() != this.ujr()) {
            this.bsx(dbk2.uji().sse());
            bl = true;
        }
        if (bl) {
            this.ujq();
        }
        boolean bl2 = false;
        if (dbk2.ujl().sta() != this.ujv()) {
            this.bcc(dbk2.ujl().sta());
            bl2 = true;
        }
        if (dbk2.ujk().sse() != this.uju()) {
            this.bsy(dbk2.ujk().sse());
            bl2 = true;
        }
        if (bl2) {
            this.ujt();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.ibm().bqe(this.idb());
        dbk2.ujh().bqe(this.qvu());
        dbk2.uji().bqe(this.ujr());
        dbk2.ujj().eag(this.ujs());
        dbk2.ujk().bqe(this.uju());
        dbk2.ujl().ayr(this.ujv());
    }

    private void ida() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(0x100000);
        mfg2.blq(this.idb());
        this.MessageDelegator.aab(mfg2);
    }

    public boolean idb() {
        return this.trw;
    }

    public void aqh(boolean bl) {
        this.trw = bl;
    }

    private void ujp() {
        mfc mfc2 = this.dvq();
        mfc2.dne(1);
        mfc2.bjy(this.qvu());
        this.MessageDelegator.aab(mfc2);
    }

    public boolean qvu() {
        return this.bjna;
    }

    public void bjy(boolean bl) {
        this.bjna = bl;
    }

    private void ujq() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(0x8000000);
        mfg2.btc(this.ujr());
        mfg2.bcg((float)this.ujs() / 100.0f);
        this.MessageDelegator.aab(mfg2);
    }

    public boolean ujr() {
        return this.ccdz;
    }

    public void bsx(boolean bl) {
        this.ccdz = bl;
    }

    public int ujs() {
        return this.cceb;
    }

    public int eek(int n) {
        if (n < 0) {
            n = 0;
        }
        if (n > 100) {
            n = 100;
        }
        this.cceb = n;
        return this.cceb;
    }

    private void ujt() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(0x10000000);
        mfg2.bsy(this.uju());
        mfg2.bch(this.ujv());
        this.MessageDelegator.aab(mfg2);
    }

    public boolean uju() {
        return this.ccef;
    }

    public void bsy(boolean bl) {
        this.ccef = bl;
    }

    public float ujv() {
        return this.cceh;
    }

    public float bcc(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 2.0f) {
            f = 2.0f;
        }
        this.cceh = f;
        return this.cceh;
    }
}

