// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dsd {
    public SFGUID GUID = null;
    public ngg odl = null;

    public boolean dwj() {
        if (this.GUID == null) {
            nhv.aav(5, "SFTransactionItem", "validate() GUID is null.");
            return false;
        }
        if (this.odl == null) {
            nhv.aav(5, "SFTransactionItem", "validate() LockID is null.");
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
        stringBuilder.append(this.odl);
        return stringBuilder.toString();
    }
}

