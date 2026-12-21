// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;
import spenefett.util.SFSize;

public final class cfp
implements IPersistor {
    static final /* synthetic */ boolean s;

    public SFSize a(SFPersistence sFPersistence, SFSize sFSize) {
        int n2 = sFPersistence.persist("W", sFSize == null ? 0 : sFSize.W);
        int n3 = sFPersistence.persist("H", sFSize == null ? 0 : sFSize.H);
        if (sFSize != null && sFSize.equals(n2, n3)) {
            return sFSize;
        }
        if (!s && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new SFSize(n2, n3);
    }

    static {
        s = !SFSize.class.desiredAssertionStatus();
    }
}

