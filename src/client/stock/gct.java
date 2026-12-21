// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gct
extends gcy {
    protected float aisz = 0.0f;
    protected float aita = 0.0f;
    protected float Z = 0.0f;
    protected float aitb = 0.0f;
    protected float aitc = 0.0f;
    protected float aitd = 0.0f;
    private String aite = null;
    private String aitf = null;
    protected String aitg = null;
    protected String oxm = null;
    protected String aith = null;
    protected int ObjectType = -1;

    gct() {
        super(1026);
    }

    public void aam(float f, float f2, float f3) {
        this.aisz = f;
        this.aita = f2;
        this.Z = f3;
    }

    public void aan(float f, float f2, float f3) {
        this.aitb = f;
        this.aitc = f2;
        this.aitd = f3;
    }

    public float[] lgy() {
        return new float[]{this.aisz, this.aita, this.Z};
    }

    public float lgz() {
        return this.aisz;
    }

    public float lha() {
        return this.aita;
    }

    public float lhb() {
        return this.Z;
    }

    public float lhc() {
        return this.aisz;
    }

    public float lhd() {
        return this.aita;
    }

    public float lhe() {
        return this.Z;
    }

    public float[] lhf() {
        return new float[]{this.aitb, this.aitc, this.aitd};
    }

    public int ccj() {
        return this.ObjectType;
    }

    public void amu(int n) {
        this.ObjectType = n;
    }

    public String lhg() {
        return this.aitg;
    }

    public void avu(String string) {
        this.aitg = string;
    }

    public String fvj() {
        return this.oxm;
    }

    public void ami(String string) {
        this.oxm = string;
    }

    public String lhh() {
        return this.aith;
    }

    public void avv(String string) {
        this.aith = string;
    }
}

