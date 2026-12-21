// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lm {
    public SFGUID GUID = null;
    public ajo rZ = null;

    public boolean validate() {
        if (this.GUID == null) {
            dkh.c(5, "SFTransactionItem", "validate() GUID is null.");
            return false;
        }
        if (this.rZ == null) {
            dkh.c(5, "SFTransactionItem", "validate() LockID is null.");
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" LockID=");
        stringBuilder.append(this.rZ);
        return stringBuilder.toString();
    }
}

