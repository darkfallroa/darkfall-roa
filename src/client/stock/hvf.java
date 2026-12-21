// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

public class hvf {
    public final jzr aorp;
    public final SFPoint aorq;
    public final SFPoint aorr;
    public final int aors;
    static final /* synthetic */ boolean aort;

    public hvf(jzr jzr2, SFPoint sFPoint, SFPoint sFPoint2, int n) {
        if (!aort && jzr2 == null) {
            throw new AssertionError();
        }
        this.aorp = jzr2;
        this.aorq = sFPoint;
        this.aorr = sFPoint2;
        this.aors = n;
    }

    static {
        aort = !hus.class.desiredAssertionStatus();
    }
}

