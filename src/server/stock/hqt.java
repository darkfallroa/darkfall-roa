// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;

public class hqt
extends frc {
    private int aF;
    public int aG;
    public int Sequence;

    hqt() {
        super(7195);
    }

    public void a(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        this.aF = sFPersistenceStorableCategory.ordinal();
    }

    public SFPersistenceStorableCategory p() {
        if (this.aF >= 0 && this.aF < SFPersistenceStorableCategory.VALUES.length) {
            return SFPersistenceStorableCategory.VALUES[this.aF];
        }
        return null;
    }
}

