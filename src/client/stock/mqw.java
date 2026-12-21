// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mqw
extends mqx {
    public boolean Active = true;
    public SFVector3 Position = null;
    public nir Rotation = null;
    public float[] bmyu = null;
    public float[] bmyv = null;
    public float[] bmyw = null;
    public float[] bmyx = null;
    public boolean bmyy = false;
    public SFVector3 bmyz = null;
    public SFVector3 bmza = null;

    public mqw() {
        this.bmzb = 2306;
    }

    public boolean isActive() {
        return this.Active;
    }

    public boolean rnx() {
        return this.bmyy;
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

    public SFVector3 rny() {
        return this.bmyz;
    }

    public void aiv(SFVector3 sFVector3) {
        this.bmyz = sFVector3;
    }

    public SFVector3 rnz() {
        return this.bmza;
    }

    public void aiw(SFVector3 sFVector3) {
        this.bmza = sFVector3;
    }
}

