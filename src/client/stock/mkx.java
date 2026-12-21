// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mkx
extends mlk {
    public static final int blxc = 1;
    public static final int blxd = 2;
    public static final int blxe = 4;
    public static final int blxf = 8;
    public static final int blxg = 16;
    private int blxh = 0;
    private boolean Active = false;
    private SFVector3 DeltaPos = null;
    private nir DeltaRot = null;

    mkx() {
        this.clt(772);
    }

    public int rhn() {
        return this.blxh;
    }

    public void drl(int n) {
        this.blxh = n;
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public SFVector3 getDeltaPos() {
        return this.DeltaPos;
    }

    public void abu(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public nir getDeltaRot() {
        return this.DeltaRot;
    }

    public void aac(nir nir2) {
        this.DeltaRot = nir2;
    }
}

