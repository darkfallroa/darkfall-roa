// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jpl
extends gkl {
    public SFGUID cRI = null;
    public SFGUID cRJ = null;
    public hnk jNl = null;
    public SFGUID cRL = null;
    public SFGUID cRM = null;
    public boolean jNm = false;

    public jpl() {
        super(12);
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
        stringBuilder.append(this.jNl);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.cRL);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.cRM);
        stringBuilder.append(" AutoStackItem=");
        stringBuilder.append(this.jNm);
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.cRI == null) {
            dkh.c(5, "SFTransactionInfoTransfer", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.cRJ == null) {
            dkh.c(5, "SFTransactionInfoTransfer", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.jNl == null) {
            dkh.c(5, "SFTransactionInfoTransfer", "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.jNl.validate()) {
            dkh.c(5, "SFTransactionInfoTransfer", "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.cRL == null) {
            dkh.c(5, "SFTransactionInfoTransfer", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.cRM == null) {
            dkh.c(5, "SFTransactionInfoTransfer", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.cRJ.equals(this.cRM)) {
            dkh.c(5, "SFTransactionInfoTransfer", "validate() ObjectAContainerItemGUID == ObjectBContainerItemGUID.");
            return false;
        }
        if (!this.jNl.btC()) {
            dkh.c(5, "SFTransactionInfoTransfer", "validate() ObjectAItem is invalid.");
            return false;
        }
        return true;
    }
}

