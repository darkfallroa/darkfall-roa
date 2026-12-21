// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public abstract class dmn
implements djv {
    public final SFPersistence c(SFPersistentStore$Direction sFPersistentStore$Direction) {
        return this.d(sFPersistentStore$Direction);
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        return this.a(sFPersistence);
    }

    protected abstract SFPersistence d(SFPersistentStore$Direction var1);

    protected abstract boolean a(SFPersistence var1);
}

