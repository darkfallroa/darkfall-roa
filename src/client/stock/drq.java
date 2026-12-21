// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class drq
extends drn {
    public SFGUID zaa = null;
    public SFGUID zab = null;
    public drl zac = null;
    public SFGUID zad = null;
    public SFGUID zae = null;
    public dsd zaf = null;

    public drq() {
        super(20);
    }

    @Override
    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.jmz());
        stringBuilder.append(" ObjectAInventoryGUID=");
        stringBuilder.append(this.zaa);
        stringBuilder.append(" ObjectAContainerItemGUID=");
        stringBuilder.append(this.zab);
        stringBuilder.append(" ObjectAItem length=");
        stringBuilder.append(this.zac);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.zad);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.zae);
        stringBuilder.append(" ObjectBItem=");
        stringBuilder.append(this.zaf);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.zaa == null) {
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.zab == null) {
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.zac == null) {
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectAItem is null.");
            return false;
        }
        for (SFGUID object : this.zac.fux) {
            if (object != null) continue;
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectAItem is invalid.");
            return false;
        }
        for (ngg ngg2 : this.zac.yzn) {
            if (ngg2 != null) continue;
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectAItem is invalid (LockID).");
            return false;
        }
        if (this.zad == null) {
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.zae == null) {
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.zaf == null) {
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectBItem is null.");
            return false;
        }
        if (!this.zaf.dwj()) {
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectBItem is invalid.");
            return false;
        }
        for (SFGUID sFGUID : this.zac.fux) {
            if (!sFGUID.equals(this.zaf.GUID)) continue;
            nhv.aav(5, "SFTransactionInfoMergeAll", "validate() ObjectAItem is invalid.");
            return false;
        }
        return true;
    }
}

