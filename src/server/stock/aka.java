// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class aka
extends cot {
    public static final int aDL = 1;
    public static final int aDM = 2;
    public static final int aDN = 4;
    public static final int aDO = 8;
    public static final int aDP = 16;
    public static final int MOVE = 256;
    public static final int ROTATE = 4096;
    protected int aDQ = 0;
    protected SFVector3 Position = null;
    protected jei Rotation = null;
    protected SFVector3 aDR = null;

    public aka() {
        super(2049);
    }

    public int xV() {
        return this.aDQ;
    }

    public void dZ(int n2) {
        this.aDQ = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public SFVector3 xW() {
        return this.aDR;
    }

    public void D(SFVector3 sFVector3) {
        this.aDR = sFVector3;
    }

    public void d(float f2, float f3, float f4) {
        this.Position = new SFVector3(f2, f3, f4);
    }
}

