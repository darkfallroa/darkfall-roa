// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

final class rna {
    final Object comc;
    final float comd;
    final float come;
    final float comf;
    final float R;
    final long comg;

    rna(Object object, SFVector3 sFVector3, float f, long l) {
        this.comc = object;
        this.comd = sFVector3.getX();
        this.come = sFVector3.getY();
        this.comf = sFVector3.getZ();
        this.R = f;
        this.comg = l;
    }

    boolean afc(long l) {
        return l < this.comg;
    }

    double anc(SFVector3 sFVector3) {
        double d = sFVector3.getX() - this.comd;
        double d2 = sFVector3.getY() - this.come;
        double d3 = sFVector3.getZ() - this.comf;
        return d * d + d2 * d2 + d3 * d3 - (double)this.R * (double)this.R;
    }
}

