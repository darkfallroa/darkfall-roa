// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class enl
extends eon {
    public static final int AXIS_X = 1;
    public static final int AXIS_Y = 2;
    public static final int AXIS_Z = 4;
    public static final int fts = 1;
    public static final int ftt = 2;
    public static final int ftu = 3;
    protected int czZ = 0;
    protected int ftv = 0;
    public static final int ftw = 1;
    public static final int ftx = 2;
    public static final int fty = 4;
    public static final int ftz = 8;
    public static final int ftA = 16;
    public static final int ftB = 32;
    public static final int cIy = 64;
    public static final int cIz = 128;
    public static final int ftC = 32;
    public static final int ftD = 33;
    protected int bnA = 0;
    protected SFVector3 Position;
    protected jei Rotation;
    private boolean ftE = false;

    enl() {
        super(1025);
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

    public int aEZ() {
        return this.bnA;
    }

    public void qT(int n2) {
        this.bnA = n2;
    }

    public int aFa() {
        return this.czZ;
    }

    public void qU(int n2) {
        this.czZ = n2;
    }

    public int aFb() {
        return this.ftv;
    }

    public void qV(int n2) {
        this.ftv = n2;
    }

    public boolean aFc() {
        return this.ftE;
    }

    public void hr(boolean bl2) {
        this.ftE = bl2;
    }
}

