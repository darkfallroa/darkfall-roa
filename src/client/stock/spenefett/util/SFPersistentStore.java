// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public abstract class SFPersistentStore
implements ndu {
    public final SFPersistence aae(SFPersistentStore$Direction sFPersistentStore$Direction) {
        return this.aaf(sFPersistentStore$Direction);
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        return this.aac(sFPersistence);
    }

    protected abstract SFPersistence aaf(SFPersistentStore$Direction var1);

    protected abstract boolean aac(SFPersistence var1);
}

