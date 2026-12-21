// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class jcv
extends jcu {
    protected boolean atjy = true;

    public jcv() {
    }

    public jcv(boolean bl) {
        this.atjy = bl;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.atjy = sFPersistence.persist("IgnoreCastingTimeModifier", this.atjy);
        return sFPersistence.isReading();
    }

    public boolean ntf() {
        return this.atjy;
    }

    public void bdj(boolean bl) {
        this.atjy = bl;
    }
}

