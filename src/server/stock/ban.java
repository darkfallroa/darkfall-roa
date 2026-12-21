// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ban
extends lm {
    public int jW = 0;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" Quantity=");
        stringBuilder.append(this.jW);
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.jW <= 0) {
            dkh.c(5, "SFTransactionItemCurrency", "validate() Quantity is invalid.");
            return false;
        }
        return true;
    }
}

