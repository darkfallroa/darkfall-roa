// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class rbq {
    public final SFVector3 ckws;
    public final nir ckwt;
    public final float ckwu;
    public float ckwv;

    public rbq(SFVector3 sFVector3, nir nir2, float f, float f2) {
        this.ckws = new SFVector3(sFVector3);
        this.ckwt = new nir(nir2);
        this.ckwt.normalize();
        this.ckwu = f;
        this.ckwv = f2 < 0.0f ? 0.0f : f2;
    }
}

