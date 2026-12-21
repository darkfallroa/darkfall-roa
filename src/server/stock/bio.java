// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bio
extends lm {
    public int ResourceType = 0;
    public int jW = 0;
    public float oM = 0.0f;
    public float cuJ = -1.0f;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        stringBuilder.append(" Cost=");
        stringBuilder.append(this.oM);
        stringBuilder.append(" UnitWeight=");
        stringBuilder.append(this.cuJ);
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.ResourceType <= 0) {
            dkh.c(5, "SFTransactionItemCurrency", "validate() ResourceType is invalid.");
            return false;
        }
        if (this.jW <= 0) {
            dkh.c(5, "SFTransactionItemCurrency", "validate() Quantity is invalid.");
            return false;
        }
        if (this.oM <= 0.0f) {
            dkh.c(5, "SFTransactionItemCurrency", "validate() Cost is invalid.");
            return false;
        }
        if (this.cuJ < 0.0f) {
            dkh.c(5, "SFTransactionItemCurrency", "validate() UnitWeight is invalid.");
            return false;
        }
        return true;
    }
}

