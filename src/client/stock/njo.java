// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;
import spenefett.util.SFSize;

public class njo
implements IPersistor {
    static final /* synthetic */ boolean btwj;

    public SFSize aaa(SFPersistence sFPersistence, SFSize sFSize) {
        int n = sFPersistence.persist("W", sFSize == null ? 0 : sFSize.W);
        int n2 = sFPersistence.persist("H", sFSize == null ? 0 : sFSize.H);
        if (sFSize != null && sFSize.aju(n, n2)) {
            return sFSize;
        }
        if (!btwj && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new SFSize(n, n2);
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (SFSize)iPersistable);
    }

    static {
        btwj = !SFSize.class.desiredAssertionStatus();
    }
}

