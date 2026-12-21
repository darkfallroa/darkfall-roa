// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class htg
extends gkl {
    public SFGUID aNO = null;
    public SFGUID Mc = null;
    public ng[] gZk = null;

    public htg() {
        super(1);
    }

    @Override
    public String Pi() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.Pi());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.aNO);
        stringBuilder.append(" ContainerItemGUID=");
        stringBuilder.append(this.Mc);
        stringBuilder.append(" ItemWrappers=[");
        int n2 = this.gZk.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.gZk[i2]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.aNO == null) {
            dkh.c(5, "SFTransactionInfoAdd", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.Mc == null) {
            dkh.c(5, "SFTransactionInfoAdd", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.gZk == null) {
            dkh.c(5, "SFTransactionInfoAdd", "validate() ItemWrappers array is null.");
            return false;
        }
        int n2 = this.gZk.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.gZk[i2].validate()) continue;
            dkh.c(5, "SFTransactionInfoAdd", "validate() ItemWrapper " + i2 + " in array is invalid.");
            return false;
        }
        return true;
    }
}

