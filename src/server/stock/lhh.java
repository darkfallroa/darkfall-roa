// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class lhh
extends dzi {
    protected SFVector3 Hg = null;
    protected SFVector3 Rotation = null;
    protected float Scale = -1.0f;
    protected String[] Hh = null;

    public lhh() {
        super(8969);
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

