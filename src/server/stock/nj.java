// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nj
extends lyx {
    public static final int Hb = 1;
    public static final int Hc = 2;
    public static final int Hd = 4;
    public static final int ModifyRotation = 8;
    public static final int He = 16;
    private int Hf = 0;
    private SFVector3 Hg;
    private SFVector3 Rotation;
    private float Scale;
    private String[] Hh;

    nj() {
        this.cd(1799);
        this.Hg = new SFVector3();
        this.Rotation = new SFVector3();
        this.Hh = new String[]{"."};
    }

    public int kC() {
        return this.Hf;
    }

    public void bv(int n2) {
        this.Hf = n2;
    }

    public SFVector3 kD() {
        return this.Hg;
    }

    public void s(SFVector3 sFVector3) {
        this.Hg = sFVector3;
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

    public String[] kE() {
        return this.Hh;
    }

    public void c(String[] stringArray) {
        this.Hh = stringArray;
    }
}

