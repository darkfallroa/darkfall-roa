// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

public class nil
implements IPersistor {
    static final /* synthetic */ boolean btly;

    public SFPoint aaa(SFPersistence sFPersistence, SFPoint sFPoint) {
        int n = sFPersistence.persist("X", sFPoint == null ? 0 : sFPoint.X);
        int n2 = sFPersistence.persist("Y", sFPoint == null ? 0 : sFPoint.Y);
        if (sFPoint != null && sFPoint.equals(n, n2)) {
            return sFPoint;
        }
        if (!btly && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new SFPoint(n, n2);
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (SFPoint)iPersistable);
    }

    static {
        btly = !SFPoint.class.desiredAssertionStatus();
    }
}

