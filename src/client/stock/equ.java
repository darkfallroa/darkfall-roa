// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class equ
extends eqs {
    public static final int afut = 1;
    public static final int afuu = 2;
    public static final int afuv = 4;
    public static final int afuw = 8;
    public static final int afux = 16;
    public static final int afuy = 256;
    public static final int afuz = 4096;
    protected int afva = 0;
    protected SFVector3 Position = null;
    protected nir Rotation = null;
    protected SFVector3 afvb = null;

    public equ() {
        super(2049);
    }

    public int krd() {
        return this.afva;
    }

    public void cjg(int n) {
        this.afva = n;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public SFVector3 kre() {
        return this.afvb;
    }

    public void agx(SFVector3 sFVector3) {
        this.afvb = sFVector3;
    }

    public void aam(float f, float f2, float f3) {
        this.Position = new SFVector3(f, f2, f3);
    }
}

