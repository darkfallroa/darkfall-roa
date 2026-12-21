// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class drr
extends drn {
    public SFGUID odg = null;
    public dsi zag = null;

    public drr() {
        super(2);
    }

    @Override
    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.jmz());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.odg);
        stringBuilder.append(" Item=");
        stringBuilder.append(this.zag);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.odg == null) {
            nhv.aav(5, "SFTransactionInfoChangeSlot", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.zag == null) {
            nhv.aav(5, "SFTransactionInfoChangeSlot", "validate() Item is null.");
            return false;
        }
        if (!this.zag.dwj()) {
            nhv.aav(5, "SFTransactionInfoChangeSlot", "validate() Item is invalid.");
            return false;
        }
        return true;
    }
}

