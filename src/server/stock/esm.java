// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.util.SFGUID;

public class esm
extends frc {
    public SFGUID fzX;
    private int aF;
    public SFGUID[] aCu;

    esm() {
        super(7190);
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

