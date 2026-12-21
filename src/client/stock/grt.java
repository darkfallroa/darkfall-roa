// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class grt
extends grz
implements ekp {
    private int nhn = -1;
    public int ResourceType = 0;
    public boolean afsg = false;
    public SFVector3 Position;
    public nir Rotation;
    public SFGUID afuh = null;

    grt() {
        super(26113);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final int lmx() {
        return this.ResourceType;
    }

    public final void ctj(int n) {
        this.ResourceType = n;
    }

    public final boolean lmy() {
        return this.afsg;
    }

    public final void ayq(boolean bl) {
        this.afsg = bl;
    }

    public final SFVector3 lmz() {
        return this.Position;
    }

    public final void ahk(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir lna() {
        return this.Rotation;
    }

    public final void acc(nir nir2) {
        this.Rotation = nir2;
    }

    public final SFGUID lnb() {
        return this.afuh;
    }

    public final void bip(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }
}

