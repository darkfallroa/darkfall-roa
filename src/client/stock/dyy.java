// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dyy {
    public static final int aaql = 1;
    public static final int aaqm = 2;
    public static final int aaqn = 4;
    private int ConfigType = 0;
    private nmh aaqo = null;
    private nmh aaqp = null;
    private float Power = 0.0f;

    public int fmf() {
        return this.ConfigType;
    }

    public nmh key() {
        return this.aaqo;
    }

    public void aaa(nmh nmh2) {
        assert (nmh2 != null);
        this.aaqo = nmh2;
        this.ConfigType |= 1;
    }

    public nmh kez() {
        return this.aaqp;
    }

    public void aab(nmh nmh2) {
        assert (nmh2 != null);
        this.aaqp = nmh2;
        this.ConfigType |= 2;
    }

    public float ghz() {
        return this.Power;
    }

    public void abu(float f) {
        assert (f != 0.0f);
        this.Power = f;
        this.ConfigType |= 4;
    }

    public dyy kfa() {
        dyy dyy2 = new dyy();
        if (this.aaqo != null) {
            dyy2.aaa(new nmh(this.aaqo));
        }
        if (this.aaqp != null) {
            dyy2.aab(new nmh(this.aaqp));
        }
        if (this.Power != 0.0f) {
            dyy2.abu(this.Power);
        }
        return dyy2;
    }

    public boolean equals(Object object) {
        dyy dyy2;
        assert (this.aaqo != null);
        assert (this.aaqp != null);
        return object instanceof dyy && this.aaqo.equals((dyy2 = (dyy)object).key()) && this.aaqp.equals(dyy2.kez()) && this.Power == this.Power;
    }

    public String toString() {
        return "SFMaterialValues: Ambient=" + String.valueOf(this.aaqo) + " Diffuse=" + String.valueOf(this.aaqp) + " Power=" + this.Power;
    }
}

