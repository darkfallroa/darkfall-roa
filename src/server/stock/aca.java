// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aca {
    public static final int aev = 1;
    public static final int aew = 2;
    public static final int aex = 4;
    private int ConfigType = 0;
    private lkp rQ = null;
    private lkp rR = null;
    private float Power = 0.0f;

    public int rY() {
        return this.ConfigType;
    }

    public lkp hI() {
        return this.rQ;
    }

    public void a(lkp lkp2) {
        assert (lkp2 != null);
        this.rQ = lkp2;
        this.ConfigType |= 1;
    }

    public lkp hJ() {
        return this.rR;
    }

    public void b(lkp lkp2) {
        assert (lkp2 != null);
        this.rR = lkp2;
        this.ConfigType |= 2;
    }

    public float getPower() {
        return this.Power;
    }

    public void setPower(float f2) {
        assert (f2 != 0.0f);
        this.Power = f2;
        this.ConfigType |= 4;
    }

    public aca rZ() {
        aca aca2 = new aca();
        if (this.rQ != null) {
            aca2.a(new lkp(this.rQ));
        }
        if (this.rR != null) {
            aca2.b(new lkp(this.rR));
        }
        if (this.Power != 0.0f) {
            aca2.setPower(this.Power);
        }
        return aca2;
    }

    public boolean equals(Object object) {
        aca aca2;
        assert (this.rQ != null);
        assert (this.rR != null);
        return object instanceof aca && this.rQ.equals((aca2 = (aca)object).hI()) && this.rR.equals(aca2.hJ()) && this.Power == this.Power;
    }

    public String toString() {
        return "SFMaterialValues: Ambient=" + this.rQ + " Diffuse=" + this.rR + " Power=" + this.Power;
    }
}

