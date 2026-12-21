// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gaa
extends gac
implements ekp {
    private int nhn = -1;
    public int ResourceType = 0;
    public boolean afsg = false;
    public SFVector3 Position;
    public nir Rotation;
    public SFGUID afuh = null;

    gaa() {
        super(25857);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final int lgg() {
        return this.ResourceType;
    }

    public final void cpw(int n) {
        this.ResourceType = n;
    }

    public final boolean lgh() {
        return this.afsg;
    }

    public final void axo(boolean bl) {
        this.afsg = bl;
    }

    public final SFVector3 lgi() {
        return this.Position;
    }

    public final void ahf(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir lgj() {
        return this.Rotation;
    }

    public final void aby(nir nir2) {
        this.Rotation = nir2;
    }

    public final SFGUID lgk() {
        return this.afuh;
    }

    public final void bhy(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }
}

