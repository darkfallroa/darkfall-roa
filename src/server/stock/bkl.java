// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bkl
extends gkl {
    public SFGUID aNO = null;
    public SFGUID Mc = null;
    public int GU = -1;
    public int cxE = -1;
    public float cxF = 0.0f;
    public ban[] cxG = null;

    public bkl() {
        super(14);
    }

    public String Ph() {
        return hsj.bvJ().getName(this.cxE);
    }

    @Override
    public String Pi() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.Pi());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.aNO);
        stringBuilder.append(" ContainerItemGUID=");
        stringBuilder.append(this.Mc);
        stringBuilder.append(" SlotNumber=");
        stringBuilder.append(this.GU);
        stringBuilder.append(" NewWeaponResourceType='");
        stringBuilder.append(this.Ph());
        stringBuilder.append("' WeaponCost=");
        stringBuilder.append(this.cxF);
        stringBuilder.append(" CurrencyItems=[");
        int n2 = this.cxG.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.cxG[i2]);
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
            dkh.c(5, "SFTransactionInfoAddStartingWeapon", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.Mc == null) {
            dkh.c(5, "SFTransactionInfoAddStartingWeapon", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.GU < 0) {
            dkh.c(5, "SFTransactionInfoAddStartingWeapon", "validate() SlotNumber is invalid.");
            return false;
        }
        if (!lft.Kg(this.cxE)) {
            dkh.c(5, "SFTransactionInfoAddStartingWeapon", "validate() NewWeaponResourceType is invalid.");
            return false;
        }
        if (this.cxF <= 0.0f) {
            dkh.c(5, "SFTransactionInfoAddStartingWeapon", "validate() WeaponCost is invalid.");
            return false;
        }
        if (this.cxG == null || this.cxG.length == 0) {
            dkh.c(5, "SFTransactionInfoAddStartingWeapon", "validate() CurrencyItems array is null or empty.");
            return false;
        }
        int n2 = this.cxG.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.cxG[i2] == null) {
                dkh.c(5, "SFTransactionInfoAddStartingWeapon", "validate() CurrencyItem " + i2 + " in array is null.");
                return false;
            }
            if (this.cxG[i2].validate()) continue;
            dkh.c(5, "SFTransactionInfoAddStartingWeapon", "validate() CurrencyItem " + i2 + " in array is invalid.");
            return false;
        }
        return true;
    }
}

