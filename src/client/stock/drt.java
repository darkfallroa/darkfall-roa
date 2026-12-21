// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class drt
extends drn {
    public SFGUID zaj = null;
    public SFGUID zak = null;
    public dsd zal = null;
    public SFGUID zam = null;
    public SFGUID zan = null;
    public dsd zao = null;

    public drt(int n) {
        super(n);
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
        stringBuilder.append(this.zal);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.zam);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.zan);
        stringBuilder.append(" ObjectBItem=");
        stringBuilder.append(this.zao);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.zaj == null) {
            nhv.aav(5, "SFTransactionInfoMerge", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.zak == null) {
            nhv.aav(5, "SFTransactionInfoMerge", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.zal == null) {
            nhv.aav(5, "SFTransactionInfoMerge", "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.zal.dwj()) {
            nhv.aav(5, "SFTransactionInfoMerge", "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.zam == null) {
            nhv.aav(5, "SFTransactionInfoMerge", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.zan == null) {
            nhv.aav(5, "SFTransactionInfoMerge", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.zao == null) {
            nhv.aav(5, "SFTransactionInfoMerge", "validate() ObjectBItem is null.");
            return false;
        }
        if (!this.zao.dwj()) {
            nhv.aav(5, "SFTransactionInfoMerge", "validate() ObjectBItem is invalid.");
            return false;
        }
        if (this.zal.GUID.equals(this.zao.GUID)) {
            nhv.aav(5, "SFTransactionInfoMerge", "validate() ObjectAItem.GUID == ObjectBItem.GUID.");
            return false;
        }
        return true;
    }
}

