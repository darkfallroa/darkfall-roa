// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

final class rra {
    final int cqff;
    final SFVector3 cqfg;
    final SFVector3 cqfh;
    final double cqfi;
    final boolean cqfj;
    float[] cqfk;
    boolean cqfl;
    double cqfm = -1.0;
    boolean cqfn;
    double cqfo;
    rrb cqfp;
    rrb cqfq;
    rrb cqfr;
    rrb cqfs;
    rrb[] cqft;
    SFGUID cqfu;

    rra(int n, float[] fArray, SFVector3 sFVector3, SFVector3 sFVector32, double d, boolean bl) {
        this.cqff = n;
        this.cqfk = fArray;
        this.cqfg = sFVector3;
        this.cqfh = sFVector32;
        this.cqfi = d;
        this.cqfj = bl;
        this.cqfl = !bl;
    }
}

