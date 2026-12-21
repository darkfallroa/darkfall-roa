// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class drm
extends drn {
    public SFGUID odg;
    public SFGUID gpb;
    public drl yzo;
    public SFGUID dgh;
    public boolean yzp = false;

    public drm() {
        super(18);
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.odg == null) {
            nhv.aav(5, "SFTransactionBatchInfoRemove", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.gpb == null) {
            nhv.aav(5, "SFTransactionBatchInfoRemove", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.yzo == null) {
            nhv.aav(5, "SFTransactionBatchInfoRemove", "validate() Item is null.");
            return false;
        }
        if (!this.yzo.dwj()) {
            nhv.aav(5, "SFTransactionBatchInfoRemove", "validate() Item is invalid.");
            return false;
        }
        if (this.jnb() && this.dgh == null) {
            nhv.aav(5, "SFTransactionBatchInfoRemove", "validate() PersistentSessionObjectGUID is null.");
            return false;
        }
        return true;
    }
}

