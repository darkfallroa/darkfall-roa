// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dse
extends dsd {
    public int gjm = 0;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" Quantity=");
        stringBuilder.append(this.gjm);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.gjm <= 0) {
            nhv.aav(5, "SFTransactionItemCurrency", "validate() Quantity is invalid.");
            return false;
        }
        return true;
    }
}

