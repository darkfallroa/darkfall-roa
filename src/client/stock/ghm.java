// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.util.SFGUID;

public class ghm
extends gic {
    public SFGUID ajcs;
    private int zhi;
    public SFGUID[] fux;

    ghm() {
        super(7190);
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

