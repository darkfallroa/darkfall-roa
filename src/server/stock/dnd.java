// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dnd
extends gkl {
    public SFGUID cRI = null;
    public SFGUID cRJ = null;
    public lrw ewM = null;
    public SFGUID cRL = null;
    public SFGUID cRM = null;
    public SFGUID ewN = null;
    public boolean ewO = false;
    public lm ewP = null;

    public dnd(int n2) {
        super(n2);
    }

    @Override
    public String Pi() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.Pi());
        stringBuilder.append(" ObjectAInventoryGUID=");
        stringBuilder.append(this.cRI);
        stringBuilder.append(" ObjectAContainerItemGUID=");
        stringBuilder.append(this.cRJ);
        stringBuilder.append(" ObjectAItem=");
        stringBuilder.append(this.ewM);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.cRL);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.cRM);
        stringBuilder.append(" ObjectBItemGUID=");
        stringBuilder.append(this.ewN);
        stringBuilder.append(" AutoStackSplit=");
        stringBuilder.append(this.ewO);
        if (this.ewP != null) {
            stringBuilder.append(" MatchingItem=");
            stringBuilder.append(this.ewP);
        }
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.cRI == null) {
            dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.cRJ == null) {
            dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.ewM == null) {
            dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.ewM.validate()) {
            dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.cRL == null) {
            dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.cRM == null) {
            dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.ewN == null) {
            dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectBItemGUID is null.");
            return false;
        }
        if (this.ewM.GUID.equals(this.ewN)) {
            dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectAItem.GUID == ObjectBItemGUID.");
            return false;
        }
        if (this.ewM.ahJ <= 0) {
            dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectAItem.ItemResourceType is invalid.");
            return false;
        }
        if (!this.cRI.equals(this.cRL)) {
            if (!this.ewM.btC()) {
                dkh.c(5, "SFTransactionInfoSplit", "validate() ObjectAItem is invalid.");
                return false;
            }
        } else if (this.bfh() == 11 && this.ewO) {
            if (this.ewP == null) {
                dkh.c(5, "SFTransactionInfoSplit", "validate() MatchingItem is null.");
                return false;
            }
            if (!this.ewP.validate()) {
                dkh.c(5, "SFTransactionInfoSplit", "validate() MatchingItem is invalid.");
                return false;
            }
        }
        return true;
    }
}

