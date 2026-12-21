// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dsc
extends drn {
    public SFGUID odg = null;
    public SFGUID zbe = null;
    public dsi zag = null;
    public SFGUID zbf = null;
    public boolean zbd = false;
    public dsd zax = null;

    public dsc() {
        super(13);
    }

    @Override
    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.jmz());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.odg);
        stringBuilder.append(" SourceContainerItemGUID=");
        stringBuilder.append(this.zbe);
        stringBuilder.append(" Item=");
        stringBuilder.append(this.zag);
        stringBuilder.append(" TargetContainerItemGUID=");
        stringBuilder.append(this.zbf);
        stringBuilder.append(" AutoStackItem=");
        stringBuilder.append(this.zbd);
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
        if (this.odg == null) {
            nhv.aav(5, "SFTransactionInfoTransferInternally", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.zbe == null) {
            nhv.aav(5, "SFTransactionInfoTransferInternally", "validate() SourceContainerItemGUID is null.");
            return false;
        }
        if (this.zag == null) {
            nhv.aav(5, "SFTransactionInfoTransferInternally", "validate() Item is null.");
            return false;
        }
        if (!this.zag.dwj()) {
            nhv.aav(5, "SFTransactionInfoTransferInternally", "validate() Item is invalid.");
            return false;
        }
        if (this.zbf == null) {
            nhv.aav(5, "SFTransactionInfoTransferInternally", "validate() TargetContainerItemGUID is null.");
            return false;
        }
        if (this.zbe.equals(this.zbf)) {
            nhv.aav(5, "SFTransactionInfoTransferInternally", "validate() SourceContainerItemGUID == TargetContainerItemGUID.");
            return false;
        }
        if (this.zbd) {
            if (this.zax == null) {
                nhv.aav(5, "SFTransactionInfoTransferInternally", "validate() MatchingItem is null.");
                return false;
            }
            if (!this.zax.dwj()) {
                nhv.aav(5, "SFTransactionInfoTransferInternally", "validate() MatchingItem is invalid.");
                return false;
            }
        }
        return true;
    }
}

