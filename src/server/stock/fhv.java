// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fhv
extends aeq {
    public static final int aDL = 1;
    public static final int aDM = 2;
    public static final int aDN = 4;
    public static final int aDO = 8;
    public static final int aDP = 16;
    private int bnA = 0;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private SFVector3 aDR = null;

    fhv() {
        this.cd(2049);
    }

    public void qT(int n2) {
        this.bnA = n2;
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
}

