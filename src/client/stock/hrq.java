// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

class hrq
implements ndu {
    final /* synthetic */ hrn aoaz;

    hrq(hrn hrn2) {
        this.aoaz = hrn2;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.aoaz.aai(sFPersistence);
    }
}

