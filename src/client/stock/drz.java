// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class drz
extends drn {
    public SFGUID zaj = null;
    public SFGUID zak = null;
    public dsh zat = null;
    public SFGUID zam = null;
    public SFGUID zan = null;
    public SFGUID zau = null;
    public boolean zav = false;
    public dsd zax = null;

    public drz(int n) {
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
        stringBuilder.append(this.zat);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.zam);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.zan);
        stringBuilder.append(" ObjectBItemGUID=");
        stringBuilder.append(this.zau);
        stringBuilder.append(" AutoStackSplit=");
        stringBuilder.append(this.zav);
        if (this.zax != null) {
            stringBuilder.append(" MatchingItem=");
            stringBuilder.append(this.zax);
        }
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.zaj == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.zak == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.zat == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.zat.dwj()) {
            nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.zam == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.zan == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.zau == null) {
            nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectBItemGUID is null.");
            return false;
        }
        if (this.zat.GUID.equals(this.zau)) {
            nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectAItem.GUID == ObjectBItemGUID.");
            return false;
        }
        if (this.zat.gdu <= 0) {
            nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectAItem.ItemResourceType is invalid.");
            return false;
        }
        if (!this.zaj.equals(this.zam)) {
            if (!this.zat.jnf()) {
                nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() ObjectAItem is invalid.");
                return false;
            }
        } else if (this.jmy() == 11 && this.zav) {
            if (this.zax == null) {
                nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() MatchingItem is null.");
                return false;
            }
            if (!this.zax.dwj()) {
                nhv.aav(5, "SFTransactionInfoSplitAndEquip", "validate() MatchingItem is invalid.");
                return false;
            }
        }
        return true;
    }
}

