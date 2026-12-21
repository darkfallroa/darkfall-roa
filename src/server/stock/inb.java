// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class inb
extends dzi {
    protected SFVector3 Position = null;
    protected SFVector3 Rotation = null;
    protected float Scale = -1.0f;
    protected String iYc = null;
    protected String iYd = null;
    protected String iYe = null;
    protected SFGUID iYf = null;
    protected int iYg = -1;
    protected int iYh = -1;
    protected float iYi = -1.0f;
    protected float iYj = -1.0f;
    protected float iYk = -1.0f;

    inb() {
        super(8969);
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }

    public String bGH() {
        return this.iYc;
    }

    public void nW(String string) {
        this.iYc = string;
    }

    public String bGI() {
        return this.iYd;
    }

    public void nX(String string) {
        this.iYd = string;
    }

    public String bGJ() {
        return this.iYe;
    }

    public void nY(String string) {
        this.iYe = string;
    }

    public SFGUID bGK() {
        return this.iYf;
    }

    public void kd(SFGUID sFGUID) {
        this.iYf = sFGUID;
    }

    public int bGL() {
        return this.iYg;
    }

    public void Ds(int n2) {
        this.iYg = n2;
    }

    public int bGM() {
        return this.iYh;
    }

    public void Dt(int n2) {
        this.iYh = n2;
    }

    public float bGN() {
        return this.iYi;
    }

    public void ie(float f2) {
        this.iYi = f2;
    }

    public float bGO() {
        return this.iYj;
    }

    public void if(float f2) {
        this.iYj = f2;
    }

    public float bGP() {
        return this.iYk;
    }

    public void ig(float f2) {
        this.iYk = f2;
    }
}

