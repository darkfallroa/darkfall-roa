// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gsq
extends gss
implements ekp {
    private int nhn = -1;
    public int ResourceType = 0;
    public boolean afsg = false;
    public SFVector3 Position;
    public nir Rotation;
    public SFGUID afuh = null;

    gsq() {
        super(25089);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final int lnk() {
        return this.ResourceType;
    }

    public final void cto(int n) {
        this.ResourceType = n;
    }

    public final boolean lnl() {
        return this.afsg;
    }

    public final void ayu(boolean bl) {
        this.afsg = bl;
    }

    public final SFVector3 lnm() {
        return this.Position;
    }

    public final void ahl(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir lnn() {
        return this.Rotation;
    }

    public final void acd(nir nir2) {
        this.Rotation = nir2;
    }

    public final SFGUID lno() {
        return this.afuh;
    }

    public final void bit(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }
}

