// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

class kyc
implements kah {
    static final /* synthetic */ boolean batc;
    final /* synthetic */ kxb batd;

    kyc(kxb kxb2) {
        this.batd = kxb2;
    }

    @Override
    public ndi mvj() {
        return this.batd.baqg;
    }

    @Override
    public ndi mvk() {
        return this.batd.baqh;
    }

    @Override
    public String mvl() {
        return this.batd.baqk.pqo();
    }

    @Override
    public boolean bao(String string) {
        if (!this.batd.ban(string)) {
            return false;
        }
        this.cyj(0);
        return true;
    }

    @Override
    public int mvm() {
        if (!batc && !this.batd.Initialized) {
            throw new AssertionError();
        }
        return this.batd.apkn;
    }

    @Override
    public void cyj(int n) {
        this.abb(n, false);
    }

    @Override
    public void abb(int n, boolean bl) {
        if (!(batc || n >= 0 && n <= this.mvl().length())) {
            throw new AssertionError((Object)(n + " " + this.mvl().length()));
        }
        int n2 = bl ? this.batd.apko : n;
        this.batd.agl(n, n2);
    }

    @Override
    public void mvn() {
        if (!batc && !this.batd.Initialized) {
            throw new AssertionError();
        }
        SFPoint sFPoint = this.batd.ovm();
        this.batd.agl(this.batd.baqk.pqo().length(), 0);
        this.batd.abk(sFPoint);
    }

    @Override
    public String mvo() {
        int n = this.batd.apko;
        int n2 = this.batd.apkn;
        if (n > n2) {
            int n3 = n;
            n = n2;
            n2 = n3;
        }
        String string = this.mvl();
        return string.substring(n, n2);
    }

    @Override
    public boolean bap(String string) {
        int n = this.batd.apko;
        int n2 = this.batd.apkn;
        if (n > n2) {
            int n3 = n;
            n = n2;
            n2 = n3;
        }
        Object object = this.mvl();
        object = ((String)object).substring(0, n) + string + ((String)object).substring(n2);
        this.abb(n2, false);
        if (!this.batd.ban((String)object)) {
            return false;
        }
        object = this.mvl();
        int n4 = n + string.length();
        if (n4 > ((String)object).length()) {
            n4 = ((String)object).length();
        }
        this.abb(n4, false);
        return true;
    }

    @Override
    public void muj() {
        this.muk();
        this.bap("");
    }

    @Override
    public void muk() {
        String string = this.mvo();
        this.batd.axfv.clipboardWrite(string);
    }

    @Override
    public void mul() {
        String string = this.batd.axfv.clipboardRead();
        if (string != null) {
            this.bap(string);
        }
    }

    @Override
    public void mvp() {
        this.mvq();
        this.bap("");
    }

    @Override
    public void mvq() {
        Object object = this.batd.axfv.clipboardRead();
        if (object == null) {
            object = "";
        }
        object = (String)object + this.mvo();
        this.batd.axfv.clipboardWrite((String)object);
    }

    @Override
    public boolean mvr() {
        return this.batd.apks;
    }

    @Override
    public boolean bbx(boolean bl) {
        if (bl == this.batd.apks) {
            return false;
        }
        this.batd.apks = bl;
        this.batd.mux();
        return true;
    }

    @Override
    public int mvs() {
        return this.batd.baqk.pqn();
    }

    static {
        batc = !kxb.class.desiredAssertionStatus();
    }
}

