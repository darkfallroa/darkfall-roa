// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

final class cqc
implements IPersistor {
    static final /* synthetic */ boolean s;

    cqc() {
    }

    public glt a(SFPersistence sFPersistence, glt glt2) {
        if (sFPersistence.isWriting()) {
            int n2;
            if (glt2 == null) {
                return null;
            }
            if (glt2 instanceof fho) {
                n2 = 0;
            } else if (glt2 instanceof dlq) {
                n2 = 1;
            } else {
                if (!s) {
                    throw new AssertionError();
                }
                n2 = 0;
            }
            sFPersistence.persist("Type", n2);
            glt2.h(sFPersistence);
        } else {
            int n3 = sFPersistence.persist("Type", 0);
            switch (n3) {
                case 0: {
                    glt2 = fho.k(sFPersistence);
                    break;
                }
                case 1: {
                    glt2 = dlq.i(sFPersistence);
                    break;
                }
                default: {
                    if (!s) {
                        throw new AssertionError();
                    }
                    glt2 = null;
                }
            }
        }
        return glt2;
    }

    static {
        s = !glt.class.desiredAssertionStatus();
    }
}

