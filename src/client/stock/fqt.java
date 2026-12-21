// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fqt
extends fqw
implements ekp {
    private int nhn = -1;
    public int ResourceType = 0;
    public boolean afsg = false;
    public SFVector3 Position;
    public nir Rotation;
    public SFGUID afuh = null;

    fqt() {
        super(23809);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final int ldc() {
        return this.ResourceType;
    }

    public final void cou(int n) {
        this.ResourceType = n;
    }

    public final boolean ldd() {
        return this.afsg;
    }

    public final void axb(boolean bl) {
        this.afsg = bl;
    }

    public final SFVector3 lde() {
        return this.Position;
    }

    public final void ahb(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir ldf() {
        return this.Rotation;
    }

    public final void abx(nir nir2) {
        this.Rotation = nir2;
    }

    public final SFGUID ldg() {
        return this.afuh;
    }

    public final void bho(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }
}

