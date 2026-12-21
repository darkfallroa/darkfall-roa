// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dsf
extends dsd {
    public int ResourceType = 0;
    public int gjm = 0;
    public float gpi = 0.0f;
    public float zbg = -1.0f;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceType));
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.gjm);
        stringBuilder.append(" Cost=");
        stringBuilder.append(this.gpi);
        stringBuilder.append(" UnitWeight=");
        stringBuilder.append(this.zbg);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.ResourceType <= 0) {
            nhv.aav(5, "SFTransactionItemCurrency", "validate() ResourceType is invalid.");
            return false;
        }
        if (this.gjm <= 0) {
            nhv.aav(5, "SFTransactionItemCurrency", "validate() Quantity is invalid.");
            return false;
        }
        if (this.gpi <= 0.0f) {
            nhv.aav(5, "SFTransactionItemCurrency", "validate() Cost is invalid.");
            return false;
        }
        if (this.zbg < 0.0f) {
            nhv.aav(5, "SFTransactionItemCurrency", "validate() UnitWeight is invalid.");
            return false;
        }
        return true;
    }
}

