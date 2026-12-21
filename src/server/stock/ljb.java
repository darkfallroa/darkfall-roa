// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

class ljb
implements fbm {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eqs cDU;

    ljb(eqs eqs2) {
        this.cDU = eqs2;
    }

    @Override
    public gve aLY() {
        return eqs.g(this.cDU);
    }

    @Override
    public gve aLZ() {
        return eqs.h(this.cDU);
    }

    @Override
    public String Dq() {
        return eqs.i(this.cDU).getText();
    }

    @Override
    public boolean iJ(String string) {
        if (!eqs.a(this.cDU, string)) {
            return false;
        }
        this.setCaretPosition(0);
        return true;
    }

    @Override
    public int getCaretPosition() {
        if (!s && !eqs.a(this.cDU)) {
            throw new AssertionError();
        }
        return eqs.j(this.cDU);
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
        int n3 = bl2 ? eqs.k(this.cDU) : n2;
        eqs.a(this.cDU, n2, n3);
    }

    @Override
    public void selectAll() {
        if (!s && !eqs.a(this.cDU)) {
            throw new AssertionError();
        }
        SFPoint sFPoint = this.cDU.aFX();
        eqs.a(this.cDU, eqs.i(this.cDU).getText().length(), 0);
        this.cDU.x(sFPoint);
    }

    @Override
    public String aMa() {
        int n2;
        int n3 = eqs.k(this.cDU);
        if (n3 > (n2 = eqs.j(this.cDU))) {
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
        int n3 = eqs.k(this.cDU);
        if (n3 > (n2 = eqs.j(this.cDU))) {
            int n4 = n3;
            n3 = n2;
            n2 = n4;
        }
        String string2 = this.Dq();
        string2 = string2.substring(0, n3) + string + string2.substring(n2);
        this.t(n2, false);
        if (!eqs.a(this.cDU, string2)) {
            return false;
        }
        string2 = this.Dq();
        int n5 = n3 + string.length();
        if (n5 > string2.length()) {
            n5 = string2.length();
        }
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
        this.cDU.fvt.clipboardWrite(string);
    }

    @Override
    public void Xp() {
        String string = this.cDU.fvt.clipboardRead();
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
        String string = this.cDU.fvt.clipboardRead();
        if (string == null) {
            string = "";
        }
        string = string + this.aMa();
        this.cDU.fvt.clipboardWrite(string);
    }

    @Override
    public boolean aMd() {
        return eqs.l(this.cDU);
    }

    @Override
    public boolean id(boolean bl2) {
        if (bl2 == eqs.l(this.cDU)) {
            return false;
        }
        eqs.b(this.cDU, bl2);
        this.cDU.aHa();
        return true;
    }

    @Override
    public int aMe() {
        return eqs.i(this.cDU).getLineCount();
    }

    static {
        s = !eqs.class.desiredAssertionStatus();
    }
}

