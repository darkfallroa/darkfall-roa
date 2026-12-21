// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class drv
extends drn {
    public SFGUID zaj = null;
    public SFGUID zak = null;
    public dsf zaq = null;
    public dsd zar = null;
    public SFGUID zam = null;
    public SFGUID zan = null;
    public dse[] zas = null;

    public drv() {
        super(6);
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
        stringBuilder.append(this.zaq);
        stringBuilder.append(" ObjectACurrencyItem=");
        stringBuilder.append(this.zar);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.zam);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.zan);
        stringBuilder.append(" ObjectBItems=[");
        int n = this.zas.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.zas[i]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.zaj == null) {
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.zak == null) {
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.zaq == null) {
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.zaq.dwj()) {
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.zar == null) {
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectACurrencyItem is null.");
            return false;
        }
        if (!this.zar.dwj()) {
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectACurrencyItem is invalid.");
            return false;
        }
        if (this.zam == null) {
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.zan == null) {
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.zas == null || this.zas.length == 0) {
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBItems array is null or empty.");
            return false;
        }
        int n = this.zas.length;
        for (int i = 0; i < n; ++i) {
            if (this.zas[i] == null) {
                nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBItem " + i + " in array is null.");
                return false;
            }
            if (this.zas[i].dwj()) continue;
            nhv.aav(5, "SFTransactionInfoSellToPlayer", "validate() ObjectBItem " + i + " in array is invalid.");
            return false;
        }
        return true;
    }
}

