// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;

public class djo {
    public final aes cvK;
    public final bjl esR;
    public final eig esS;
    public final eig esT;
    public final eig esU;
    public final eig esV;
    public final koc esW;
    static final /* synthetic */ boolean s;

    public djo(SFDimension sFDimension, aes aes2, bjl bjl2, eig eig2, eig eig3, eig eig4, eig eig5, koc koc2) {
        if (!s && aes2 == null) {
            throw new AssertionError();
        }
        if (!s && bjl2 == null) {
            throw new AssertionError();
        }
        if (!s && eig2 == null) {
            throw new AssertionError();
        }
        if (!s && eig3 == null) {
            throw new AssertionError();
        }
        if (!s && eig4 == null) {
            throw new AssertionError();
        }
        if (!s && eig5 == null) {
            throw new AssertionError();
        }
        if (!s && koc2 == null) {
            throw new AssertionError();
        }
        if (!s && eig3.ang.getExtent(sFDimension.other()) != eig2.ang.getExtent(sFDimension.other())) {
            throw new AssertionError();
        }
        if (!s && koc2.avP().getExtent(sFDimension.other()) != eig2.ang.getExtent(sFDimension.other())) {
            throw new AssertionError();
        }
        this.cvK = aes2;
        this.esR = bjl2;
        this.esS = eig2;
        this.esT = eig3;
        this.esU = eig4;
        this.esV = eig5;
        this.esW = koc2;
    }

    static {
        s = !adk.class.desiredAssertionStatus();
    }
}

