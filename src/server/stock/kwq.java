// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

public final class kwq
implements IPersistor {
    static final /* synthetic */ boolean s;

    public SFPoint a(SFPersistence sFPersistence, SFPoint sFPoint) {
        int n2 = sFPersistence.persist("X", sFPoint == null ? 0 : sFPoint.X);
        int n3 = sFPersistence.persist("Y", sFPoint == null ? 0 : sFPoint.Y);
        if (sFPoint != null && sFPoint.equals(n2, n3)) {
            return sFPoint;
        }
        if (!s && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new SFPoint(n2, n3);
    }

    static {
        s = !SFPoint.class.desiredAssertionStatus();
    }
}

