// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

class hug
implements IPersistor {
    static final /* synthetic */ boolean aoop;

    hug() {
    }

    public huf aaa(SFPersistence sFPersistence, huf huf2) {
        if (sFPersistence.isWriting()) {
            int n;
            if (huf2 == null) {
                return null;
            }
            if (huf2 instanceof huh) {
                n = 0;
            } else if (huf2 instanceof hui) {
                n = 1;
            } else {
                if (!aoop) {
                    throw new AssertionError();
                }
                n = 0;
            }
            sFPersistence.persist("Type", n);
            huf2.aaj(sFPersistence);
        } else {
            int n = sFPersistence.persist("Type", 0);
            switch (n) {
                case 0: {
                    huf2 = huh.aak(sFPersistence);
                    break;
                }
                case 1: {
                    huf2 = hui.aal(sFPersistence);
                    break;
                }
                default: {
                    if (!aoop) {
                        throw new AssertionError();
                    }
                    huf2 = null;
                }
            }
        }
        return huf2;
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (huf)iPersistable);
    }

    static {
        aoop = !huf.class.desiredAssertionStatus();
    }
}

