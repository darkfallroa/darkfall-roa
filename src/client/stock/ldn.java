// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;

public class ldn {
    public final kod bbnf;
    public final lcp bbng;
    public final nki bbnh;
    public final nki bbni;
    public final nki bbnj;
    public final nki bbnk;
    public final lfg bbnl;
    static final /* synthetic */ boolean bbnm;

    public ldn(SFDimension sFDimension, kod kod2, lcp lcp2, nki nki2, nki nki3, nki nki4, nki nki5, lfg lfg2) {
        if (!bbnm && kod2 == null) {
            throw new AssertionError();
        }
        if (!bbnm && lcp2 == null) {
            throw new AssertionError();
        }
        if (!bbnm && nki2 == null) {
            throw new AssertionError();
        }
        if (!bbnm && nki3 == null) {
            throw new AssertionError();
        }
        if (!bbnm && nki4 == null) {
            throw new AssertionError();
        }
        if (!bbnm && nki5 == null) {
            throw new AssertionError();
        }
        if (!bbnm && lfg2 == null) {
            throw new AssertionError();
        }
        if (!bbnm && nki3.btyc.aaf(sFDimension.other()) != nki2.btyc.aaf(sFDimension.other())) {
            throw new AssertionError();
        }
        if (!bbnm && lfg2.pvo().aaf(sFDimension.other()) != nki2.btyc.aaf(sFDimension.other())) {
            throw new AssertionError();
        }
        this.bbnf = kod2;
        this.bbng = lcp2;
        this.bbnh = nki2;
        this.bbni = nki3;
        this.bbnj = nki4;
        this.bbnk = nki5;
        this.bbnl = lfg2;
    }

    static {
        bbnm = !ldl.class.desiredAssertionStatus();
    }
}

