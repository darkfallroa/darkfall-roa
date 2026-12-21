// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

class kbq
implements IPersistor {
    static final /* synthetic */ boolean axkf;

    kbq() {
    }

    public kbp aaa(SFPersistence sFPersistence, kbp kbp2) {
        String string = sFPersistence.persist("Facename", kbp2 == null ? null : kbp2.axka);
        int n = sFPersistence.persist("Pointsize", kbp2 == null ? 0 : kbp2.axkb);
        int n2 = sFPersistence.persist("Weight", kbp2 == null ? 0 : kbp2.axkc);
        boolean bl = sFPersistence.persist("Italic", kbp2 == null ? false : kbp2.axkd);
        if (kbp2 != null && kbp2.aab(string, n, n2, bl)) {
            return kbp2;
        }
        if (!axkf && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new kbp(string, n, n2, bl);
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (kbp)iPersistable);
    }

    static {
        axkf = !kbp.class.desiredAssertionStatus();
    }
}

