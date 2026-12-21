// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dit
extends fwe {
    private int Vs = -1;
    private SFVector3 Position = null;
    private jei Rotation = null;

    public dit() {
        this.fdI = 516;
    }

    public int oN() {
        return this.Vs;
    }

    public void co(int n2) {
        this.Vs = n2;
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

    @Override
    public String toString() {
        return " WindowCounter=" + this.Vs + " Position=" + this.Position + " Rotation=" + this.Rotation;
    }
}

