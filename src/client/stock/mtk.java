// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mtk
extends mtm {
    private int xwa = -1;
    private SFVector3 Position = null;
    private nir Rotation = null;

    public mtk() {
        this.bmzb = 516;
    }

    public int jcq() {
        return this.xwa;
    }

    public void cbz(int n) {
        this.xwa = n;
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

    @Override
    public String toString() {
        return " WindowCounter=" + this.xwa + " Position=" + String.valueOf(this.Position) + " Rotation=" + String.valueOf(this.Rotation);
    }
}

