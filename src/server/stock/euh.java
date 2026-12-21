// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class euh {
    protected int fBc = 0;
    protected String fBd = "Animation";
    protected float fBe = 0.0f;
    protected float fBf = 0.0f;
    protected boolean amM = false;
    protected float fBg = 0.0f;

    public euh() {
    }

    public euh(int n2, float f2, float f3, boolean bl2) {
        this.fBc = n2;
        this.fBe = f2;
        this.fBf = f3;
        this.amM = bl2;
    }

    public int aIf() {
        return this.fBc;
    }

    public void rw(int n2) {
        this.fBc = n2;
    }

    public String aIg() {
        return this.fBd;
    }

    public void iq(String string) {
        this.fBd = string;
    }

    public float aIh() {
        return this.fBe;
    }

    public void fL(float f2) {
        this.fBe = f2;
    }

    public float aIi() {
        return this.fBf;
    }

    public void fM(float f2) {
        this.fBf = f2;
    }

    public boolean uo() {
        return this.amM;
    }

    public void aJ(boolean bl2) {
        this.amM = bl2;
    }

    public float aIj() {
        return this.fBg;
    }

    public void fN(float f2) {
        this.fBg = f2;
    }

    public euh aIk() {
        euh euh2 = new euh();
        euh2.rw(this.fBc);
        euh2.iq(this.fBd);
        euh2.fL(this.fBe);
        euh2.fM(this.fBf);
        euh2.aJ(this.amM);
        euh2.fN(this.fBg);
        return euh2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnimationName=");
        stringBuilder.append(this.fBd);
        stringBuilder.append(" StartValue=");
        stringBuilder.append(this.fBe);
        stringBuilder.append(" StartEnd=");
        stringBuilder.append(this.fBf);
        return stringBuilder.toString();
    }
}

