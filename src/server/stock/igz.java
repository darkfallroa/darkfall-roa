// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class igz
extends gkl {
    public SFGUID cRI = null;
    public SFGUID cRJ = null;
    public bio iSb = null;
    public lm iSc = null;
    public SFGUID cRL = null;
    public SFGUID cRM = null;
    public ban[] iSd = null;

    public igz() {
        super(6);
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
        stringBuilder.append(this.iSb);
        stringBuilder.append(" ObjectACurrencyItem=");
        stringBuilder.append(this.iSc);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.cRL);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.cRM);
        stringBuilder.append(" ObjectBItems=[");
        int n2 = this.iSd.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.iSd[i2]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.cRI == null) {
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.cRJ == null) {
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.iSb == null) {
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.iSb.validate()) {
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.iSc == null) {
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectACurrencyItem is null.");
            return false;
        }
        if (!this.iSc.validate()) {
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectACurrencyItem is invalid.");
            return false;
        }
        if (this.cRL == null) {
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.cRM == null) {
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.iSd == null || this.iSd.length == 0) {
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBItems array is null or empty.");
            return false;
        }
        int n2 = this.iSd.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.iSd[i2] == null) {
                dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBItem " + i2 + " in array is null.");
                return false;
            }
            if (this.iSd[i2].validate()) continue;
            dkh.c(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBItem " + i2 + " in array is invalid.");
            return false;
        }
        return true;
    }
}

