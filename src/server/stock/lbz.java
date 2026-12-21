// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lbz
extends gkl {
    public SFGUID aNO = null;
    public SFGUID dZf = null;
    public hnk epJ = null;
    public SFGUID dZi = null;
    public boolean jNm = false;
    public lm ewP = null;

    public lbz() {
        super(13);
    }

    @Override
    public String Pi() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.Pi());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.aNO);
        stringBuilder.append(" SourceContainerItemGUID=");
        stringBuilder.append(this.dZf);
        stringBuilder.append(" Item=");
        stringBuilder.append(this.epJ);
        stringBuilder.append(" TargetContainerItemGUID=");
        stringBuilder.append(this.dZi);
        stringBuilder.append(" AutoStackItem=");
        stringBuilder.append(this.jNm);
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
        if (this.aNO == null) {
            dkh.c(5, "SFTransactionInfoTransferInternally", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.dZf == null) {
            dkh.c(5, "SFTransactionInfoTransferInternally", "validate() SourceContainerItemGUID is null.");
            return false;
        }
        if (this.epJ == null) {
            dkh.c(5, "SFTransactionInfoTransferInternally", "validate() Item is null.");
            return false;
        }
        if (!this.epJ.validate()) {
            dkh.c(5, "SFTransactionInfoTransferInternally", "validate() Item is invalid.");
            return false;
        }
        if (this.dZi == null) {
            dkh.c(5, "SFTransactionInfoTransferInternally", "validate() TargetContainerItemGUID is null.");
            return false;
        }
        if (this.dZf.equals(this.dZi)) {
            dkh.c(5, "SFTransactionInfoTransferInternally", "validate() SourceContainerItemGUID == TargetContainerItemGUID.");
            return false;
        }
        if (this.jNm) {
            if (this.ewP == null) {
                dkh.c(5, "SFTransactionInfoTransferInternally", "validate() MatchingItem is null.");
                return false;
            }
            if (!this.ewP.validate()) {
                dkh.c(5, "SFTransactionInfoTransferInternally", "validate() MatchingItem is invalid.");
                return false;
            }
        }
        return true;
    }
}

