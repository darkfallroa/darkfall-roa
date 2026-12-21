// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ddp
extends gkl {
    public SFGUID aNO = null;
    public SFGUID Mc = null;
    public dyw eoN = null;
    public SFGUID my = null;

    public ddp() {
        super(8);
    }

    @Override
    public String Pi() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.Pi());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.aNO);
        stringBuilder.append(" ContainerItemGUID=");
        stringBuilder.append(this.Mc);
        stringBuilder.append(" Item=");
        stringBuilder.append(this.eoN);
        stringBuilder.append(" PersistentSessionObjectGUID=");
        stringBuilder.append(this.my);
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.aNO == null) {
            dkh.c(5, "SFTransactionInfoSplitAndDrop", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.Mc == null) {
            dkh.c(5, "SFTransactionInfoSplitAndDrop", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.eoN == null) {
            dkh.c(5, "SFTransactionInfoSplitAndDrop", "validate() Item is null.");
            return false;
        }
        if (!this.eoN.validate()) {
            dkh.c(5, "SFTransactionInfoSplitAndDrop", "validate() Item is invalid.");
            return false;
        }
        if (this.bfj() && this.my == null) {
            dkh.c(5, "SFTransactionInfoSplitAndDrop", "validate() PersistentSessionObjectGUID is null.");
            return false;
        }
        return true;
    }
}

