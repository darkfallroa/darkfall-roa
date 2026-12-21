// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dsi
extends dsd {
    public int ork = -1;
    public int zbj = 0;
    public int zbk = 0;
    public int gdu = 0;
    public int orh = 0;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" SlotNumber=");
        stringBuilder.append(this.ork);
        return stringBuilder.toString();
    }

    public final boolean jng() {
        if (this.zbj < 1) {
            nhv.aav(5, "SFTransactionItemWithSlotNumber", "validateTransferCheckData() DepthOfSubTree is invalid.");
            return false;
        }
        if (this.zbk < 1) {
            nhv.aav(5, "SFTransactionItemWithSlotNumber", "validateTransferCheckData() ItemCountInSubTree is invalid.");
            return false;
        }
        if (this.gdu <= 0) {
            nhv.aav(5, "SFTransactionItemWithSlotNumber", "validateTransferCheckData() ItemResourceType is invalid.");
            return false;
        }
        return true;
    }
}

