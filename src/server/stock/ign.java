// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;

public final class ign
implements IPersistor {
    static final /* synthetic */ boolean s;

    public SFColorRGBA a(SFPersistence sFPersistence, SFColorRGBA sFColorRGBA) {
        float f2 = sFPersistence.persist("R", sFColorRGBA == null ? 0.0f : sFColorRGBA.r);
        float f3 = sFPersistence.persist("G", sFColorRGBA == null ? 0.0f : sFColorRGBA.g);
        float f4 = sFPersistence.persist("B", sFColorRGBA == null ? 0.0f : sFColorRGBA.b);
        float f5 = sFPersistence.persist("A", sFColorRGBA == null ? 0.0f : sFColorRGBA.a);
        if (sFColorRGBA != null && sFColorRGBA.equals(f2, f3, f4, f5)) {
            return sFColorRGBA;
        }
        if (!s && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new SFColorRGBA(f2, f3, f4, f5);
    }

    static {
        s = !SFColorRGBA.class.desiredAssertionStatus();
    }
}

