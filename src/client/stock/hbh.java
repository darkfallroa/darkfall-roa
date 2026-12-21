// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hbh
extends hbj
implements ekp {
    private int nhn = -1;
    public int ResourceType = 0;
    public boolean afsg = false;
    public SFVector3 Position;
    public nir Rotation;
    public SFGUID afuh = null;

    hbh() {
        super(24577);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final int lqm() {
        return this.ResourceType;
    }

    public final void cur(int n) {
        this.ResourceType = n;
    }

    public final boolean lqn() {
        return this.afsg;
    }

    public final void azg(boolean bl) {
        this.afsg = bl;
    }

    public final SFVector3 lqo() {
        return this.Position;
    }

    public final void ahn(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir lqp() {
        return this.Rotation;
    }

    public final void ace(nir nir2) {
        this.Rotation = nir2;
    }

    public final SFGUID lqq() {
        return this.afuh;
    }

    public final void bjf(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }
}

