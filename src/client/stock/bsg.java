// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bsg {
    public SFGUID GUID = null;
    public int[] msu = null;

    public boolean equals(Object object) {
        assert (this.msu != null);
        if (object instanceof bsg) {
            bsg bsg2 = (bsg)object;
            if (bsg2.GUID.equals(this.GUID)) {
                assert (this.msu.length == bsg2.msu.length);
                return true;
            }
        }
        return false;
    }

    public String toString() {
        assert (this.msu != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" NumberOfEvents=");
        stringBuilder.append(this.msu.length);
        return stringBuilder.toString();
    }
}

