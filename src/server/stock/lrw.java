// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lrw
extends dyw {
    public int GU = -1;
    public int ahJ = 0;
    public int ahH = 0;
    public int ahI = 0;

    public final String bGf() {
        return hsj.bvJ().getName(this.ahJ);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" SlotNumber=");
        stringBuilder.append(this.GU);
        stringBuilder.append(" ItemResourceType='");
        stringBuilder.append(this.bGf());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public final boolean btC() {
        if (this.ahH < 1) {
            dkh.c(5, "SFTransactionItemWithQuantityAndSlotNumber", "validateTransferCheckData() DepthOfSubTree is invalid.");
            return false;
        }
        if (this.ahI < 1) {
            dkh.c(5, "SFTransactionItemWithQuantityAndSlotNumber", "validateTransferCheckData() ItemCountInSubTree is invalid.");
            return false;
        }
        return true;
    }
}

