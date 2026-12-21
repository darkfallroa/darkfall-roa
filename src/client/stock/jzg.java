// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

class jzg
implements IPersistor {
    static final /* synthetic */ boolean awtg;

    jzg() {
    }

    public jzf aaa(SFPersistence sFPersistence, jzf jzf2) {
        String string = sFPersistence.persist("Texture", jzf2 == null ? null : jzf2.awte);
        SFPoint sFPoint = (SFPoint)sFPersistence.persist("Hotspot", jzf2 == null ? null : jzf2.awtf, SFPoint.Persistor);
        if (jzf2 != null && string.equals(jzf2.awte) && sFPoint.equals(jzf2.awtf)) {
            return jzf2;
        }
        if (!awtg && !sFPersistence.isReading()) {
            throw new AssertionError();
        }
        return new jzf(sFPoint.X, sFPoint.Y, string);
    }

    @Override
    public /* synthetic */ IPersistable persist(SFPersistence sFPersistence, IPersistable iPersistable) {
        return this.aaa(sFPersistence, (jzf)iPersistable);
    }

    static {
        awtg = !jze.class.desiredAssertionStatus();
    }
}

