// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fmz
extends dzi {
    protected SFVector3 Position = null;
    protected SFVector3 Rotation = null;
    protected int ddP = -1;

    fmz() {
        super(8962);
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public int Yv() {
        return this.ddP;
    }

    public void jZ(int n2) {
        this.ddP = n2;
    }
}

