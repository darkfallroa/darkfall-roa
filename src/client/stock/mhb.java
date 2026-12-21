// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mhb
extends mhc {
    public static final int bkmj = 1;
    public static final int bkmk = 2;
    public static final int bkml = 4;
    public static final int bkmm = 8;
    public static final int bkmn = 16;
    private int ahnd = 0;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private SFVector3 afvb = null;

    mhb() {
        this.clt(2049);
    }

    public void cqj(int n) {
        this.ahnd = n;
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

    public SFVector3 kre() {
        return this.afvb;
    }

    public void agx(SFVector3 sFVector3) {
        this.afvb = sFVector3;
    }
}

