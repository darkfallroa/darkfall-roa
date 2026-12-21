// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

final class hrx
implements IPersistor {
    static final /* synthetic */ boolean s;

    hrx() {
    }

    public inm a(SFPersistence sFPersistence, inm inm2) {
        int n2;
        int n3 = inm.e(inm2);
        if (n3 == (n2 = sFPersistence.persist("Type", n3))) {
            return inm2;
        }
        n3 = n2;
        if (n3 == -1) {
            return null;
        }
        if (!s && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return inm.Dw(n3);
    }

    static {
        s = !inm.class.desiredAssertionStatus();
    }
}

