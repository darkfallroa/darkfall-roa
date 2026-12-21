// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class but
extends gkl {
    public SFGUID cRI = null;
    public SFGUID cRJ = null;
    public dyw cRK = null;
    public SFGUID cRL = null;
    public SFGUID cRM = null;
    public lm cRN = null;

    public but(int n2) {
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
        stringBuilder.append(this.cRK);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.cRL);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.cRM);
        stringBuilder.append(" ObjectBItem=");
        stringBuilder.append(this.cRN);
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.cRI == null) {
            dkh.c(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.cRJ == null) {
            dkh.c(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.cRK == null) {
            dkh.c(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.cRK.validate()) {
            dkh.c(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.cRL == null) {
            dkh.c(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.cRM == null) {
            dkh.c(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.cRN == null) {
            dkh.c(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectBItem is null.");
            return false;
        }
        if (!this.cRN.validate()) {
            dkh.c(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectBItem is invalid.");
            return false;
        }
        if (this.cRK.GUID.equals(this.cRN.GUID)) {
            dkh.c(5, "SFTransactionInfoSplitAndMerge", "validate() ObjectAItem.GUID == ObjectBItem.GUID.");
            return false;
        }
        return true;
    }
}

