// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dyw
extends lm {
    public int eKN = 0;
    public int eKO = 0;
    public float cuJ = -1.0f;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" NewQuantity=");
        stringBuilder.append(this.eKN);
        stringBuilder.append(" SplitQuantity=");
        stringBuilder.append(this.eKO);
        stringBuilder.append(" UnitWeight=");
        stringBuilder.append(this.cuJ);
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.eKN <= 0) {
            dkh.c(5, "SFTransactionItemWithQuantity", "validate() NewQuantity is invalid.");
            return false;
        }
        if (this.eKO <= 0) {
            dkh.c(5, "SFTransactionItemWithQuantity", "validate() SplitQuantity is invalid.");
            return false;
        }
        if (this.cuJ < 0.0f) {
            dkh.c(5, "SFTransactionItemWithQuantity", "validate() UnitWeight is invalid.");
            return false;
        }
        return true;
    }
}

