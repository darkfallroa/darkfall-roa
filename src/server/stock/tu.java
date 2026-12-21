// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class tu {
    public final bsp Rb;
    public final SFPoint Rc;
    public final SFPoint Rd;
    public final SFSize Re;
    static final /* synthetic */ boolean s;

    public tu(bsp bsp2, SFPoint sFPoint, SFPoint sFPoint2, SFSize sFSize) {
        if (!s && bsp2 == null) {
            throw new AssertionError();
        }
        this.Rb = bsp2;
        this.Rc = sFPoint;
        this.Rd = sFPoint2;
        this.Re = sFSize;
    }

    static {
        s = !hfa.class.desiredAssertionStatus();
    }
}

