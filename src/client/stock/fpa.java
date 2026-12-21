// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fpa
extends fpc
implements ekp {
    private int nhn = -1;
    public int ResourceType = 0;
    public boolean afsg = false;
    public SFVector3 Position;
    public nir Rotation;
    public float Scale = 1.0f;
    public double ahxb = 0.0;
    public SFGUID afuh = null;

    fpa() {
        super(25345);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final int lcc() {
        return this.ResourceType;
    }

    public final void col(int n) {
        this.ResourceType = n;
    }

    public final boolean lcd() {
        return this.afsg;
    }

    public final void aww(boolean bl) {
        this.afsg = bl;
    }

    public final SFVector3 lce() {
        return this.Position;
    }

    public final void aha(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir lcf() {
        return this.Rotation;
    }

    public final void abw(nir nir2) {
        this.Rotation = nir2;
    }

    public final SFGUID lcg() {
        return this.afuh;
    }

    public final void bhj(SFGUID sFGUID) {
        this.afuh = sFGUID;
    }

    public final double lch() {
        return this.ahxb;
    }

    public final void agw(double d) {
        this.ahxb = d;
    }

    public final float lci() {
        return this.Scale;
    }

    public final void ars(float f) {
        this.Scale = f;
    }
}

