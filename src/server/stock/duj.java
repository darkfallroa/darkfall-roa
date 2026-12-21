// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class duj
extends lyx {
    public static final int eFX = 1;
    public static final int eFY = 2;
    public static final int eFZ = 4;
    public static final int buR = 8;
    public static final int eGa = 16;
    public static final int eGb = 32;
    private int eGc;
    private float eyz;
    private float UR;
    private SFVector3 Direction;
    private float eyA;
    private float Speed;

    duj() {
        this.cd(1802);
        this.Direction = new SFVector3();
    }

    public int avO() {
        return this.eGc;
    }

    public void oQ(int n2) {
        this.eGc = n2;
    }

    public float asd() {
        return this.eyz;
    }

    public void eY(float f2) {
        this.eyz = f2;
    }

    public float oL() {
        return this.UR;
    }

    public void an(float f2) {
        this.UR = f2;
    }

    public float ase() {
        return this.eyA;
    }

    public void eZ(float f2) {
        this.eyA = f2;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f2) {
        this.Speed = f2;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }
}

