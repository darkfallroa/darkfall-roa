// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dru
extends drn {
    public SFGUID odg = null;
    public SFGUID gpb = null;
    public dsd zap = null;
    public SFGUID dgh = null;
    public boolean yzp = false;

    public dru() {
        super(5);
    }

    @Override
    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.jmz());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.odg);
        stringBuilder.append(" ContainerItemGUID=");
        stringBuilder.append(this.gpb);
        stringBuilder.append(" Item=");
        stringBuilder.append(this.zap);
        stringBuilder.append(" PersistentSessionObjectGUID=");
        stringBuilder.append(this.dgh);
        stringBuilder.append(" SaveItemInPSO=");
        stringBuilder.append(this.yzp);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.odg == null) {
            nhv.aav(5, "SFTransactionInfoRemove", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.gpb == null) {
            nhv.aav(5, "SFTransactionInfoRemove", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.zap == null) {
            nhv.aav(5, "SFTransactionInfoRemove", "validate() Item is null.");
            return false;
        }
        if (!this.zap.dwj()) {
            nhv.aav(5, "SFTransactionInfoRemove", "validate() Item is invalid.");
            return false;
        }
        if (this.jnb() && this.dgh == null) {
            nhv.aav(5, "SFTransactionInfoRemove", "validate() PersistentSessionObjectGUID is null.");
            return false;
        }
        return true;
    }
}

