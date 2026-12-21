// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;

public class gjh
extends gic {
    private int zhi = -1;
    public int fox = -1;
    public int Sequence = -1;
    public boolean agf;

    gjh() {
        super(7192);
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

