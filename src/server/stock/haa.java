// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class haa {
    private float hPJ = 0.0f;
    private float hPK = 0.0f;
    private float hPL = 0.0f;
    private float hPM = 0.0f;
    private float hPN = 0.0f;

    public float bmJ() {
        return this.hPJ;
    }

    public void gS(float f2) {
        assert (f2 >= -1.0f && f2 <= 1.0f);
        this.hPJ = f2;
    }

    public float bmK() {
        return this.hPK;
    }

    public void gT(float f2) {
        assert (f2 >= -1.0f && f2 <= 1.0f);
        this.hPK = f2;
    }

    public float bmL() {
        return this.hPL;
    }

    public void gU(float f2) {
        assert (f2 >= -1.0f && f2 <= 1.0f);
        this.hPL = f2;
    }

    public float bmM() {
        return this.hPM;
    }

    public void gV(float f2) {
        assert (f2 >= 0.0f && f2 <= 1.0f);
        this.hPM = f2;
    }

    public float bmN() {
        return this.hPN;
    }

    public void gW(float f2) {
        assert (f2 >= 0.0f && f2 <= 1.0f);
        this.hPN = f2;
    }

    public abstract haa axu();

    protected void a(haa haa2) {
        haa2.gS(this.hPJ);
        haa2.gT(this.hPK);
        haa2.gU(this.hPL);
        haa2.gV(this.hPM);
        haa2.gW(this.hPN);
    }
}

