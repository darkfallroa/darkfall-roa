// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dsa
extends drn {
    public SFGUID zaj = null;
    public SFGUID zak = null;
    public dsg zbb = null;
    public SFGUID zam = null;
    public SFGUID zan = null;
    public dsd zao = null;

    public dsa(int n) {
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
        stringBuilder.append(this.zbb);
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
            nhv.aav(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.zak == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.zbb == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.zbb.dwj()) {
            nhv.aav(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.zam == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.zan == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.zao == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectBItem is null.");
            return false;
        }
        if (!this.zao.dwj()) {
            nhv.aav(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectBItem is invalid.");
            return false;
        }
        if (this.zbb.GUID.equals(this.zao.GUID)) {
            nhv.aav(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAItem.GUID == ObjectBItem.GUID.");
            return false;
        }
        return true;
    }
}

