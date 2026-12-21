// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;

final class icc
implements IPersistor {
    static final /* synthetic */ boolean s;

    icc() {
    }

    public dhe a(SFPersistence sFPersistence, dhe dhe2) {
        String string = sFPersistence.persist("Facename", dhe2 == null ? null : dhe2.era);
        int n2 = sFPersistence.persist("Pointsize", dhe2 == null ? 0 : dhe2.erb);
        int n3 = sFPersistence.persist("Weight", dhe2 == null ? 0 : dhe2.erc);
        boolean bl2 = sFPersistence.persist("Italic", dhe2 == null ? false : dhe2.erd);
        if (dhe2 != null && dhe2.b(string, n2, n3, bl2)) {
            return dhe2;
        }
        if (!s && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new dhe(string, n2, n3, bl2);
    }

    static {
        s = !dhe.class.desiredAssertionStatus();
    }
}

