// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;

public class ab
extends frc {
    private int aF = -1;
    public int aG = -1;
    public int Sequence = -1;
    public dox aH;

    ab() {
        super(7191);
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

