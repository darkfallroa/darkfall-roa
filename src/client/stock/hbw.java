// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hbw
extends hby
implements ekp {
    private int nhn = -1;
    public int ResourceType = 0;
    public boolean afsg = false;
    public SFVector3 Position;
    public nir Rotation;
    public SFGUID afuh = null;

    hbw() {
        super(27137);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final int lqv() {
        return this.ResourceType;
    }

    public final void cuu(int n) {
        this.ResourceType = n;
    }

    public final boolean lqw() {
        return this.afsg;
    }

    public final void azi(boolean bl) {
        this.afsg = bl;
    }

    public final SFVector3 lqx() {
        return this.Position;
    }

    public final void aho(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir lqy() {
        return this.Rotation;
    }

    public final void acf(nir nir2) {
        this.Rotation = nir2;
    }

    public final SFGUID lqz() {
        return this.afuh;
    }

    public final void bji(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }
}

