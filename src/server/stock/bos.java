// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bos
extends gkl {
    public SFGUID aNO = null;
    public SFGUID Mc = null;
    public lm cJf = null;
    public SFGUID my = null;
    public boolean aid = false;

    public bos() {
        super(5);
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
        stringBuilder.append(this.cJf);
        stringBuilder.append(" PersistentSessionObjectGUID=");
        stringBuilder.append(this.my);
        stringBuilder.append(" SaveItemInPSO=");
        stringBuilder.append(this.aid);
        return stringBuilder.toString();
    }

    @Override
    public boolean validate() {
        if (!super.validate()) {
            return false;
        }
        if (this.aNO == null) {
            dkh.c(5, "SFTransactionInfoRemove", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.Mc == null) {
            dkh.c(5, "SFTransactionInfoRemove", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.cJf == null) {
            dkh.c(5, "SFTransactionInfoRemove", "validate() Item is null.");
            return false;
        }
        if (!this.cJf.validate()) {
            dkh.c(5, "SFTransactionInfoRemove", "validate() Item is invalid.");
            return false;
        }
        if (this.bfj() && this.my == null) {
            dkh.c(5, "SFTransactionInfoRemove", "validate() PersistentSessionObjectGUID is null.");
            return false;
        }
        return true;
    }
}

