// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fir
extends fit
implements ekp {
    private int nhn = -1;
    public int ResourceType = 0;
    public boolean afsg = false;
    public SFVector3 Position;
    public nir Rotation;
    private SFGUID afuh = null;

    fir() {
        super(24065);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final int lal() {
        return this.ResourceType;
    }

    public final void cnl(int n) {
        this.ResourceType = n;
    }

    public final boolean lam() {
        return this.afsg;
    }

    public final void aws(boolean bl) {
        this.afsg = bl;
    }

    public final SFVector3 lan() {
        return this.Position;
    }

    public final void agz(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir lao() {
        return this.Rotation;
    }

    public final void abv(nir nir2) {
        this.Rotation = nir2;
    }

    public final SFGUID lap() {
        return this.afuh;
    }

    public final void bhg(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }
}

