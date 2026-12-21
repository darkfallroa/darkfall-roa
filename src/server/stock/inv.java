// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;

public class inv
extends frc {
    private int aF = -1;
    public int aG = -1;
    public int Sequence = -1;
    public boolean fm;

    inv() {
        super(7192);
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

