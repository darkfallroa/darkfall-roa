// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dsg
extends dsd {
    public int zbh = 0;
    public int zbi = 0;
    public float zbg = -1.0f;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" NewQuantity=");
        stringBuilder.append(this.zbh);
        stringBuilder.append(" SplitQuantity=");
        stringBuilder.append(this.zbi);
        stringBuilder.append(" UnitWeight=");
        stringBuilder.append(this.zbg);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.zbh <= 0) {
            nhv.aav(5, "SFTransactionItemWithQuantity", "validate() NewQuantity is invalid.");
            return false;
        }
        if (this.zbi <= 0) {
            nhv.aav(5, "SFTransactionItemWithQuantity", "validate() SplitQuantity is invalid.");
            return false;
        }
        if (this.zbg < 0.0f) {
            nhv.aav(5, "SFTransactionItemWithQuantity", "validate() UnitWeight is invalid.");
            return false;
        }
        return true;
    }
}

