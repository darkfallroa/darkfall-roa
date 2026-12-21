// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hnk
extends lm {
    public int GU = -1;
    public int ahH = 0;
    public int ahI = 0;
    public int ahJ = 0;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" SlotNumber=");
        stringBuilder.append(this.GU);
        return stringBuilder.toString();
    }

    public final boolean btC() {
        if (this.ahH < 1) {
            dkh.c(5, "SFTransactionItemWithSlotNumber", "validateTransferCheckData() DepthOfSubTree is invalid.");
            return false;
        }
        if (this.ahI < 1) {
            dkh.c(5, "SFTransactionItemWithSlotNumber", "validateTransferCheckData() ItemCountInSubTree is invalid.");
            return false;
        }
        if (this.ahJ <= 0) {
            dkh.c(5, "SFTransactionItemWithSlotNumber", "validateTransferCheckData() ItemResourceType is invalid.");
            return false;
        }
        return true;
    }
}

