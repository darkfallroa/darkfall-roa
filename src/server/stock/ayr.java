// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class ayr
extends cxd {
    public static final int bqs = 1;
    public static final int bqt = 2;
    public static final int bqu = 4;
    public static final int bqv = 8;
    public static final int bqw = 16;
    public static final int bqx = 32;
    private int bqy;
    private float Radius;
    private float bqz;
    private float bqA;
    private float bqB;
    private float bqC;
    private int bqD;
    private int bqE;
    private int bqF;
    private int bqG;
    private SFVector3 Position;
    private SFVector3 Rotation;
    protected boolean V = false;

    ayr() {
        this.cd(1033);
    }

    public int GD() {
        return this.bqy;
    }

    public void gz(int n2) {
        this.bqy = n2;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public float GE() {
        return this.bqz;
    }

    public void bS(float f2) {
        this.bqz = f2;
    }

    public int GF() {
        return this.bqD;
    }

    public void gA(int n2) {
        this.bqD = n2;
    }

    public int GG() {
        return this.bqE;
    }

    public void gB(int n2) {
        this.bqE = n2;
    }

    public float getWidth() {
        return this.bqA;
    }

    public void setWidth(float f2) {
        this.bqA = f2;
    }

    public float getHeight() {
        return this.bqB;
    }

    public void bT(float f2) {
        this.bqB = f2;
    }

    public float GH() {
        return this.bqC;
    }

    public void bU(float f2) {
        this.bqC = f2;
    }

    public int GI() {
        return this.bqF;
    }

    public void gC(int n2) {
        this.bqF = n2;
    }

    public int GJ() {
        return this.bqG;
    }

    public void gD(int n2) {
        this.bqG = n2;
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

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }
}

