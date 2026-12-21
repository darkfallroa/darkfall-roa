// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;

public class nes
implements IPersistor {
    static final /* synthetic */ boolean boqg;

    public SFColorRGBA aaa(SFPersistence sFPersistence, SFColorRGBA sFColorRGBA) {
        float f = sFPersistence.persist("R", sFColorRGBA == null ? 0.0f : sFColorRGBA.r);
        float f2 = sFPersistence.persist("G", sFColorRGBA == null ? 0.0f : sFColorRGBA.g);
        float f3 = sFPersistence.persist("B", sFColorRGBA == null ? 0.0f : sFColorRGBA.b);
        float f4 = sFPersistence.persist("A", sFColorRGBA == null ? 0.0f : sFColorRGBA.a);
        if (sFColorRGBA != null && sFColorRGBA.equals(f, f2, f3, f4)) {
            return sFColorRGBA;
        }
        if (!boqg && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new SFColorRGBA(f, f2, f3, f4);
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (SFColorRGBA)iPersistable);
    }

    static {
        boqg = !SFColorRGBA.class.desiredAssertionStatus();
    }
}

