// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gdk
extends gcy {
    public static final int aivo = 1;
    public static final int aivp = 2;
    public static final int aivq = 4;
    private int aivr;
    private SFVector3 Position;
    private nir Rotation;

    public gdk() {
        super(1035);
    }

    public int lhy() {
        return this.aivr;
    }

    public void cqp(int n) {
        this.aivr = n;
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
}

