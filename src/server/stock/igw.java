// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class igw
extends gkl {
    public SFGUID aNO = null;
    public SFGUID Mc = null;
    public int GU = -1;
    public int hnF = -1;
    public int cxE = -1;
    public float cxF = 0.0f;
    public ban[] cxG = null;
    public lm iRZ = null;

    public igw() {
        super(15);
    }

    public String Ph() {
        return hsj.bvJ().getName(this.cxE);
    }

    public String bEE() {
        return hsj.bvJ().getName(this.hnF);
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
        stringBuilder.append(" OldWeaponResourceType='");
        stringBuilder.append(this.bEE());
        stringBuilder.append("' NewWeaponResourceType='");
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
        stringBuilder.append("] OldWeaponItem=");
        stringBuilder.append(this.iRZ);
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.aNO == null) {
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.Mc == null) {
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.GU < 0) {
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() SlotNumber is invalid.");
            return false;
        }
        if (!lft.Kg(this.hnF)) {
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() OldWeaponResourceType is invalid.");
            return false;
        }
        if (!lft.Kg(this.cxE)) {
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() NewWeaponResourceType is invalid.");
            return false;
        }
        if (this.cxF <= 0.0f) {
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() WeaponCost is invalid.");
            return false;
        }
        if (this.cxG == null || this.cxG.length == 0) {
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() CurrencyItems array is null or empty.");
            return false;
        }
        if (this.iRZ == null) {
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() OldWeaponItem is null.");
            return false;
        }
        if (!this.iRZ.validate()) {
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() OldWeaponItem is invalid.");
            return false;
        }
        int n2 = this.cxG.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.cxG[i2] == null) {
                dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() CurrencyItem " + i2 + " in array is null.");
                return false;
            }
            if (this.cxG[i2].validate()) continue;
            dkh.c(5, "SFTransactionInfoChangeStartingWeapon", "validate() CurrencyItem " + i2 + " in array is invalid.");
            return false;
        }
        return true;
    }
}

