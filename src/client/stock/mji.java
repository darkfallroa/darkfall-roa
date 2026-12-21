// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mji
extends mje {
    public static final int blcc = 1;
    public static final int blcd = 2;
    public static final int blce = 4;
    public static final int blcf = 8;
    public static final int blcg = 16;
    public static final int blch = 32;
    private int akrf;
    private float Radius;
    private float zoa;
    private float zob;
    private float zoc;
    private float zod;
    private int zoe;
    private int zof;
    private int zog;
    private int zoh;
    private SFVector3 Position;
    private SFVector3 Rotation;
    protected boolean njs = false;

    mji() {
        this.clt(1033);
    }

    public int lsu() {
        return this.akrf;
    }

    public void cvr(int n) {
        this.akrf = n;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    public float jtc() {
        return this.zoa;
    }

    public void apj(float f) {
        this.zoa = f;
    }

    public int jtg() {
        return this.zoe;
    }

    public void cez(int n) {
        this.zoe = n;
    }

    public int jth() {
        return this.zof;
    }

    public void cfa(int n) {
        this.zof = n;
    }

    public float jtd() {
        return this.zob;
    }

    public void apk(float f) {
        this.zob = f;
    }

    public float jte() {
        return this.zoc;
    }

    public void apl(float f) {
        this.zoc = f;
    }

    public float jtf() {
        return this.zod;
    }

    public void apm(float f) {
        this.zod = f;
    }

    public int jti() {
        return this.zog;
    }

    public void cfb(int n) {
        this.zog = n;
    }

    public int jtj() {
        return this.zoh;
    }

    public void cfc(int n) {
        this.zoh = n;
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

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }
}

