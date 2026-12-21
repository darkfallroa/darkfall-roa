// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jhu
implements fbm {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ins hh;

    jhu(ins ins2) {
        this.hh = ins2;
    }

    @Override
    public gve aLY() {
        return ins.l(this.hh);
    }

    @Override
    public gve aLZ() {
        return ins.m(this.hh);
    }

    @Override
    public String Dq() {
        return ins.n(this.hh);
    }

    @Override
    public boolean iJ(String string) {
        if (!ins.a(this.hh, string)) {
            return false;
        }
        this.setCaretPosition(0);
        return true;
    }

    @Override
    public int getCaretPosition() {
        if (!s && !ins.o(this.hh)) {
            throw new AssertionError();
        }
        return ins.p(this.hh);
    }

    @Override
    public void setCaretPosition(int n2) {
        this.t(n2, false);
    }

    @Override
    public void t(int n2, boolean bl2) {
        if (!(s || n2 >= 0 && n2 <= this.Dq().length())) {
            throw new AssertionError((Object)(n2 + " " + this.Dq().length()));
        }
        int n3 = bl2 ? ins.q(this.hh) : n2;
        ins.a(this.hh, n2, n3);
    }

    @Override
    public void selectAll() {
        if (!s && !ins.o(this.hh)) {
            throw new AssertionError();
        }
        ins.a(this.hh, ins.n(this.hh).length(), 0);
    }

    @Override
    public String aMa() {
        int n2;
        int n3 = ins.q(this.hh);
        if (n3 > (n2 = ins.p(this.hh))) {
            int n4 = n3;
            n3 = n2;
            n2 = n4;
        }
        String string = this.Dq();
        return string.substring(n3, n2);
    }

    @Override
    public boolean iK(String string) {
        int n2;
        int n3 = ins.q(this.hh);
        if (n3 > (n2 = ins.p(this.hh))) {
            int n4 = n3;
            n3 = n2;
            n2 = n4;
        }
        String string2 = this.Dq();
        string2 = string2.substring(0, n3) + string + string2.substring(n2);
        this.t(n3, false);
        if (!ins.a(this.hh, string2)) {
            return false;
        }
        string2 = this.Dq();
        int n5 = n3 + string.length();
        if (n5 > string2.length()) {
            n5 = string2.length();
        }
        ins.a(this.hh, -1);
        this.t(n5, false);
        return true;
    }

    @Override
    public void Xn() {
        this.Xo();
        this.iK("");
    }

    @Override
    public void Xo() {
        String string = this.aMa();
        this.hh.fvt.clipboardWrite(string);
    }

    public String pv(String string) {
        if (string != null) {
            boolean bl2 = false;
            StringBuilder stringBuilder = new StringBuilder();
            for (int i2 = 0; i2 < string.length(); ++i2) {
                char c2 = string.charAt(i2);
                if (bl2) {
                    if (c2 == 'O') {
                        c2 = 'P';
                    } else if (c2 == 'S') {
                        c2 = 'T';
                    }
                }
                bl2 = c2 == '^';
                stringBuilder.append(c2);
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    @Override
    public void Xp() {
        String string = this.pv(this.hh.fvt.btp());
        if (string != null) {
            this.iK(string);
        }
    }

    @Override
    public void aMb() {
        this.aMc();
        this.iK("");
    }

    @Override
    public void aMc() {
        String string = this.hh.fvt.btp();
        if (string == null) {
            string = "";
        }
        string = string + this.aMa();
        this.hh.fvt.clipboardWrite(string);
    }

    @Override
    public boolean aMd() {
        return ins.r(this.hh);
    }

    @Override
    public boolean id(boolean bl2) {
        if (bl2 == ins.r(this.hh)) {
            return false;
        }
        ins.b(this.hh, bl2);
        this.hh.aHa();
        return true;
    }

    @Override
    public int aMe() {
        return 1;
    }

    static {
        s = !ins.class.desiredAssertionStatus();
    }
}

