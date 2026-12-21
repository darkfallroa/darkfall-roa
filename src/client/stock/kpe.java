// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class kpe {
    public final lbb azng;
    public final SFPoint aznh;
    public final SFPoint azni;
    public final SFSize aznj;
    static final /* synthetic */ boolean aznk;

    public kpe(lbb lbb2, SFPoint sFPoint, SFPoint sFPoint2, SFSize sFSize) {
        if (!aznk && lbb2 == null) {
            throw new AssertionError();
        }
        this.azng = lbb2;
        this.aznh = sFPoint;
        this.azni = sFPoint2;
        this.aznj = sFSize;
    }

    static {
        aznk = !kpb.class.desiredAssertionStatus();
    }
}

