// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dev
extends gkl {
    public SFGUID aNO = null;
    public hnk epJ = null;

    public dev() {
        super(2);
    }

    @Override
    public String Pi() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.Pi());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.aNO);
        stringBuilder.append(" Item=");
        stringBuilder.append(this.epJ);
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.aNO == null) {
            dkh.c(5, "SFTransactionInfoChangeSlot", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.epJ == null) {
            dkh.c(5, "SFTransactionInfoChangeSlot", "validate() Item is null.");
            return false;
        }
        if (!this.epJ.validate()) {
            dkh.c(5, "SFTransactionInfoChangeSlot", "validate() Item is invalid.");
            return false;
        }
        return true;
    }
}

