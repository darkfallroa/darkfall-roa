// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFSize;

public class lfe {
    public final lfg bbsp;
    public final SFSize bbsq;
    static final /* synthetic */ boolean bbsr;

    public lfe(lfg lfg2, SFSize sFSize) {
        if (!bbsr && lfg2 == null) {
            throw new AssertionError();
        }
        if (!bbsr && sFSize == null) {
            throw new AssertionError();
        }
        this.bbsp = lfg2;
        this.bbsq = sFSize;
    }

    static {
        bbsr = !lfd.class.desiredAssertionStatus();
    }
}

