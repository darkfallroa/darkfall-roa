// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.jni.SFJNStub;

public class ddb
extends ddg {
    public static final boolean tro = false;
    private boolean trp = false;
    public static final boolean trq = false;
    private boolean tqm = false;
    public static final boolean trr = false;
    private boolean tqn = false;
    public static final int trs = 0;
    private int tqo = 0;
    public static final int trt = 3;
    public static final int tru = 0;
    public static final boolean ccdu = true;
    private boolean ccdv = true;
    public static final float ccdw = 0.75f;
    public static final boolean coml = true;
    private boolean comm = true;

    @Override
    public void aaa(dbk dbk2) {
        boolean bl;
        int n;
        int n2;
        if (dbk2.iar().sse() != this.icv()) {
            this.aqe(dbk2.iar().sse());
            this.icy();
        }
        if (dbk2.ias().sse() != this.icw()) {
            this.aqf(dbk2.ias().sse());
            this.icz();
        }
        if ((n2 = SFJNStub.getMaxFPS()) != (n = dbk2.iat().sti())) {
            SFJNStub.setMaxFPS(n);
        }
        if (dbk2.xfc().sse() != this.xfe()) {
            this.bxh(dbk2.xfc().sse());
            this.xff();
        }
        boolean bl2 = false;
        if (dbk2.iav().sti() != this.icu()) {
            this.bpj(dbk2.iav().sti());
            bl2 = true;
        }
        boolean bl3 = bl = this.icu() > 0;
        if (bl != this.icx()) {
            this.aqg(bl);
            bl2 = true;
        }
        if (bl2) {
            this.ujn();
        }
        if (dbk2.ujg().sse() != this.ujm()) {
            this.bsv(dbk2.ujg().sse());
            this.ujo();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.iar().bqe(this.icv());
        dbk2.ias().bqe(this.icw());
        int n = SFJNStub.getMaxFPS();
        dbk2.iat().eag(n);
        dbk2.iav().eag(this.icu());
        dbk2.iau().bqe(this.icx());
        dbk2.ujg().bqe(this.ujm());
        dbk2.xfc().bqe(this.xfe());
    }

    public int icu() {
        return this.tqo;
    }

    public int bpj(int n) {
        if (n < 0) {
            n = 0;
        }
        if (n > 3) {
            n = 3;
        }
        this.tqo = n;
        return this.tqo;
    }

    public boolean icv() {
        return this.trp;
    }

    public void aqe(boolean bl) {
        this.trp = bl;
    }

    public boolean icw() {
        return this.tqm;
    }

    public void aqf(boolean bl) {
        this.tqm = bl;
    }

    public boolean icx() {
        return this.tqn;
    }

    public void aqg(boolean bl) {
        this.tqn = bl;
    }

    public boolean ujm() {
        return this.ccdv;
    }

    public void bsv(boolean bl) {
        this.ccdv = bl;
    }

    public boolean xfe() {
        return this.comm;
    }

    public void bxh(boolean bl) {
        this.comm = bl;
    }

    private void icy() {
        mer mer2 = this.dvu();
        mer2.dmu(4);
        mer2.aqe(this.icv());
        this.MessageDelegator.aab(mer2);
    }

    private void icz() {
        mer mer2 = this.dvu();
        mer2.dmu(8);
        mer2.bjm(this.icw());
        this.MessageDelegator.aab(mer2);
    }

    public void eej(int n) {
        this.bpj(n);
        this.aqg(this.icu() > 0);
        this.ujn();
    }

    public void bsw(boolean bl) {
        this.bsv(bl);
        this.ujo();
    }

    public void bxi(boolean bl) {
        this.bxh(bl);
        this.xff();
    }

    private void ujn() {
        mer mer2 = this.dvu();
        mer2.dmu(64);
        mer2.dmx(this.icu());
        this.MessageDelegator.aab(mer2);
    }

    private void ujo() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(0x4000000);
        mfg2.btb(this.ujm());
        mfg2.bcf(0.75f);
        this.MessageDelegator.aab(mfg2);
    }

    private void xff() {
        SFJNStub.setBackgroundFrameCapEnabled(this.xfe());
    }
}

