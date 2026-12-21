// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class llf
extends eon {
    protected float kUA = 0.0f;
    protected float kUB = 0.0f;
    protected float Z = 0.0f;
    protected float lnd = 0.0f;
    protected float lne = 0.0f;
    protected float lnf = 0.0f;
    private String lng = null;
    private String lnh = null;
    protected String lni = null;
    protected String gQv = null;
    protected String lnj = null;
    protected int ObjectType = -1;

    llf() {
        super(1026);
    }

    public void d(float f2, float f3, float f4) {
        this.kUA = f2;
        this.kUB = f3;
        this.Z = f4;
    }

    public void D(float f2, float f3, float f4) {
        this.lnd = f2;
        this.lne = f3;
        this.lnf = f4;
    }

    public float[] cnb() {
        return new float[]{this.kUA, this.kUB, this.Z};
    }

    public float cnc() {
        return this.kUA;
    }

    public float cnd() {
        return this.kUB;
    }

    public float cne() {
        return this.Z;
    }

    public float cnf() {
        return this.kUA;
    }

    public float cng() {
        return this.kUB;
    }

    public float cnh() {
        return this.Z;
    }

    public float[] cni() {
        return new float[]{this.lnd, this.lne, this.lnf};
    }

    public int getObjectType() {
        return this.ObjectType;
    }

    public void setObjectType(int n2) {
        this.ObjectType = n2;
    }

    public String cnj() {
        return this.lni;
    }

    public void rO(String string) {
        this.lni = string;
    }

    public String aVV() {
        return this.gQv;
    }

    public void jB(String string) {
        this.gQv = string;
    }

    public String cnk() {
        return this.lnj;
    }

    public void rP(String string) {
        this.lnj = string;
    }
}

