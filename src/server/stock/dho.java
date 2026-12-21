// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dho
extends gcc {
    public static final int erH = 1;
    public static final int erI = 2;
    public static final int erJ = 1;
    public static final int erK = 2;
    public static final int erL = 4;
    private int erM = 0;
    private int erN = 0;
    private float Length = 0.0f;
    private boolean erO = true;
    private boolean erP = false;
    private int erQ = -1;
    private int erR = -1;
    private SFVector3 GS = null;
    private SFVector3 Direction = null;
    private jei Rotation = null;
    private boolean erS = true;
    public boolean eiL = false;
    public boolean erT = false;

    dho() {
        this.cd(2818);
    }

    public int apW() {
        return this.erM;
    }

    public void nR(int n2) {
        this.erM = n2;
    }

    public int apX() {
        return this.erN;
    }

    public void nS(int n2) {
        this.erN = n2;
    }

    public int getScreenX() {
        return this.erQ;
    }

    public void nT(int n2) {
        this.erQ = n2;
    }

    public int getScreenY() {
        return this.erR;
    }

    public void nU(int n2) {
        this.erR = n2;
    }

    public SFVector3 kA() {
        return this.GS;
    }

    public void r(SFVector3 sFVector3) {
        this.GS = sFVector3;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public float getLength() {
        return this.Length;
    }

    public void setLength(float f2) {
        this.Length = f2;
    }

    public boolean apY() {
        return this.erO;
    }

    public void fk(boolean bl2) {
        this.erO = bl2;
    }

    public boolean apZ() {
        return this.erP;
    }

    public void fl(boolean bl2) {
        this.erP = bl2;
    }

    public boolean aqa() {
        return this.erS;
    }

    public void fm(boolean bl2) {
        this.erS = bl2;
    }
}

