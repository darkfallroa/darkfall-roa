// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hfz {
    public SFGUID GUID = null;
    public int[] NQ = null;

    public boolean equals(Object object) {
        assert (this.NQ != null);
        if (object instanceof hfz) {
            hfz hfz2 = (hfz)object;
            if (hfz2.GUID.equals(this.GUID)) {
                assert (this.NQ.length == hfz2.NQ.length);
                return true;
            }
        }
        return false;
    }

    public String toString() {
        assert (this.NQ != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" NumberOfEvents=");
        stringBuilder.append(this.NQ.length);
        return stringBuilder.toString();
    }
}

