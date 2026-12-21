// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ibr
implements kah {
    static final /* synthetic */ boolean apmw;
    final /* synthetic */ iav apmx;

    ibr(iav iav2) {
        this.apmx = iav2;
    }

    @Override
    public ndi mvj() {
        return this.apmx.apkd;
    }

    @Override
    public ndi mvk() {
        return this.apmx.apke;
    }

    @Override
    public String mvl() {
        return this.apmx.allx;
    }

    @Override
    public boolean bao(String string) {
        if (!this.apmx.ban(string)) {
            return false;
        }
        this.cyj(0);
        return true;
    }

    @Override
    public int mvm() {
        if (!apmw && !this.apmx.Initialized) {
            throw new AssertionError();
        }
        return this.apmx.apkn;
    }

    @Override
    public void cyj(int n) {
        this.abb(n, false);
    }

    @Override
    public void abb(int n, boolean bl) {
        if (!(apmw || n >= 0 && n <= this.mvl().length())) {
            throw new AssertionError((Object)(n + " " + this.mvl().length()));
        }
        int n2 = bl ? this.apmx.apko : n;
        this.apmx.agl(n, n2);
    }

    @Override
    public void mvn() {
        if (!apmw && !this.apmx.Initialized) {
            throw new AssertionError();
        }
        this.apmx.agl(this.apmx.allx.length(), 0);
    }

    @Override
    public String mvo() {
        int n = this.apmx.apko;
        int n2 = this.apmx.apkn;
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
        int n = this.apmx.apko;
        int n2 = this.apmx.apkn;
        if (n > n2) {
            int n3 = n;
            n = n2;
            n2 = n3;
        }
        Object object = this.mvl();
        object = ((String)object).substring(0, n) + string + ((String)object).substring(n2);
        this.abb(n, false);
        if (!this.apmx.ban((String)object)) {
            return false;
        }
        object = this.mvl();
        int n4 = n + string.length();
        if (n4 > ((String)object).length()) {
            n4 = ((String)object).length();
        }
        this.apmx.apkn = -1;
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
        this.apmx.axfv.clipboardWrite(string);
    }

    public String baq(String string) {
        if (string != null) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < string.length(); ++i) {
                char c = string.charAt(i);
                if (c == '^') {
                    return "";
                }
                stringBuilder.append(c);
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    @Override
    public void mul() {
        String string = this.baq(this.apmx.axfv.paj());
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
        Object object = this.apmx.axfv.paj();
        if (object == null) {
            object = "";
        }
        object = (String)object + this.mvo();
        this.apmx.axfv.clipboardWrite((String)object);
    }

    @Override
    public boolean mvr() {
        return this.apmx.apks;
    }

    @Override
    public boolean bbx(boolean bl) {
        if (bl == this.apmx.apks) {
            return false;
        }
        this.apmx.apks = bl;
        this.apmx.mux();
        return true;
    }

    @Override
    public int mvs() {
        return 1;
    }

    static {
        apmw = !iav.class.desiredAssertionStatus();
    }
}

