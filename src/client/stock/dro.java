// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dro
extends drn {
    public SFGUID odg = null;
    public SFGUID gpb = null;
    public ceo[] yzv = null;

    public dro() {
        super(1);
    }

    @Override
    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.jmz());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.odg);
        stringBuilder.append(" ContainerItemGUID=");
        stringBuilder.append(this.gpb);
        stringBuilder.append(" ItemWrappers=[");
        int n = this.yzv.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.yzv[i]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.odg == null) {
            nhv.aav(5, "SFTransactionInfoAdd", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.gpb == null) {
            nhv.aav(5, "SFTransactionInfoAdd", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.yzv == null) {
            nhv.aav(5, "SFTransactionInfoAdd", "validate() ItemWrappers array is null.");
            return false;
        }
        int n = this.yzv.length;
        for (int i = 0; i < n; ++i) {
            if (this.yzv[i].dwj()) continue;
            nhv.aav(5, "SFTransactionInfoAdd", "validate() ItemWrapper " + i + " in array is invalid.");
            return false;
        }
        return true;
    }
}

