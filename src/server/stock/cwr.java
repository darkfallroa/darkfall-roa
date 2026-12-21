// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class cwr
extends djr {
    public boolean Active = true;
    public SFVector3 Position = null;
    public jei Rotation = null;
    public float[] efm = null;
    public float[] efn = null;
    public float[] efo = null;
    public float[] efp = null;
    public boolean efq = false;
    public SFVector3 efr = null;
    public SFVector3 efs = null;

    public cwr() {
        this.fdI = 2306;
    }

    public boolean isActive() {
        return this.Active;
    }

    public boolean ald() {
        return this.efq;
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

    public SFVector3 ale() {
        return this.efr;
    }

    public void am(SFVector3 sFVector3) {
        this.efr = sFVector3;
    }

    public SFVector3 alf() {
        return this.efs;
    }

    public void an(SFVector3 sFVector3) {
        this.efs = sFVector3;
    }
}

