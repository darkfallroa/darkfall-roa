// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gzv
extends haf {
    protected SFVector3 Position = null;
    protected SFVector3 Rotation = null;
    protected int zus = -1;

    gzv() {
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

    public int jvr() {
        return this.zus;
    }

    public void cff(int n) {
        this.zus = n;
    }
}

