// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;

public class gib
extends gic {
    private int zhi;
    public int fox;
    public int Sequence;
    public mbb fus;

    gib() {
        super(7196);
    }

    public void aae(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        this.zhi = sFPersistenceStorableCategory.ordinal();
    }

    public SFPersistenceStorableCategory bsi() {
        if (this.zhi >= 0 && this.zhi < SFPersistenceStorableCategory.VALUES.length) {
            return SFPersistenceStorableCategory.VALUES[this.zhi];
        }
        return null;
    }
}

