// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dsb
extends drn {
    public SFGUID zaj = null;
    public SFGUID zak = null;
    public dsi zbc = null;
    public SFGUID zam = null;
    public SFGUID zan = null;
    public boolean zbd = false;

    public dsb() {
        super(12);
    }

    @Override
    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.jmz());
        stringBuilder.append(" ObjectAInventoryGUID=");
        stringBuilder.append(this.zaj);
        stringBuilder.append(" ObjectAContainerItemGUID=");
        stringBuilder.append(this.zak);
        stringBuilder.append(" ObjectAItem=");
        stringBuilder.append(this.zbc);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.zam);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.zan);
        stringBuilder.append(" AutoStackItem=");
        stringBuilder.append(this.zbd);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.zaj == null) {
            nhv.aav(5, "SFTransactionInfoTransfer", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.zak == null) {
            nhv.aav(5, "SFTransactionInfoTransfer", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.zbc == null) {
            nhv.aav(5, "SFTransactionInfoTransfer", "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.zbc.dwj()) {
            nhv.aav(5, "SFTransactionInfoTransfer", "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.zam == null) {
            nhv.aav(5, "SFTransactionInfoTransfer", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.zan == null) {
            nhv.aav(5, "SFTransactionInfoTransfer", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.zak.equals(this.zan)) {
            nhv.aav(5, "SFTransactionInfoTransfer", "validate() ObjectAContainerItemGUID == ObjectBContainerItemGUID.");
            return false;
        }
        if (!this.zbc.jng()) {
            nhv.aav(5, "SFTransactionInfoTransfer", "validate() ObjectAItem is invalid.");
            return false;
        }
        return true;
    }
}

