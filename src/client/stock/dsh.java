// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dsh
extends dsg {
    public int ork = -1;
    public int gdu = 0;
    public int zbj = 0;
    public int zbk = 0;

    public final String jne() {
        return SFGamelogicInfo.sby().dww(this.gdu);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" SlotNumber=");
        stringBuilder.append(this.ork);
        stringBuilder.append(" ItemResourceType='");
        stringBuilder.append(this.jne());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public final boolean jnf() {
        if (this.zbj < 1) {
            nhv.aav(5, "SFTransactionItemWithQuantityAndSlotNumber", "validateTransferCheckData() DepthOfSubTree is invalid.");
            return false;
        }
        if (this.zbk < 1) {
            nhv.aav(5, "SFTransactionItemWithQuantityAndSlotNumber", "validateTransferCheckData() ItemCountInSubTree is invalid.");
            return false;
        }
        return true;
    }
}

