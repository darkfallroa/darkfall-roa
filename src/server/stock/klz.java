// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

final class klz
implements IPersistor {
    static final /* synthetic */ boolean s;

    klz() {
    }

    public lpy a(SFPersistence sFPersistence, lpy lpy2) {
        String string = sFPersistence.persist("Texture", lpy2 == null ? null : lpy2.TextureName);
        SFPoint sFPoint = (SFPoint)sFPersistence.persist("Hotspot", lpy2 == null ? null : lpy2.jja, SFPoint.Persistor);
        if (lpy2 != null && string.equals(lpy2.TextureName) && sFPoint.equals(lpy2.jja)) {
            return lpy2;
        }
        if (!s && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new lpy(sFPoint.X, sFPoint.Y, string);
    }

    static {
        s = !agd.class.desiredAssertionStatus();
    }
}

