// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hah
extends haf {
    protected SFVector3 Position = null;
    protected SFVector3 Rotation = null;
    protected float Scale = -1.0f;
    protected String akew = null;
    protected String akex = null;
    protected String akey = null;
    protected SFGUID akez = null;
    protected int akfa = -1;
    protected int akfb = -1;
    protected float akfc = -1.0f;
    protected float akfd = -1.0f;
    protected float akfe = -1.0f;

    hah() {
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

    public void setScale(float f) {
        this.Scale = f;
    }

    public String lqb() {
        return this.akew;
    }

    public void awo(String string) {
        this.akew = string;
    }

    public String lqc() {
        return this.akex;
    }

    public void awp(String string) {
        this.akex = string;
    }

    public String lqd() {
        return this.akey;
    }

    public void awq(String string) {
        this.akey = string;
    }

    public SFGUID lqe() {
        return this.akez;
    }

    public void bje(SFGUID sFGUID) {
        this.akez = sFGUID;
    }

    public int lqf() {
        return this.akfa;
    }

    public void cul(int n) {
        this.akfa = n;
    }

    public int lqg() {
        return this.akfb;
    }

    public void cum(int n) {
        this.akfb = n;
    }

    public float lqh() {
        return this.akfc;
    }

    public void aso(float f) {
        this.akfc = f;
    }

    public float lqi() {
        return this.akfd;
    }

    public void asp(float f) {
        this.akfd = f;
    }

    public float getHeightScale() {
        return this.akfe;
    }

    public void setHeightScale(float f) {
        this.akfe = f;
    }
}

