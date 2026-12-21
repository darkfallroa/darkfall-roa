// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cfd
extends hfz {
    public int[] dCg = null;

    @Override
    public boolean equals(Object object) {
        if (object instanceof cfd) {
            cfd cfd2 = (cfd)object;
            if (super.equals(object)) {
                assert (this.dCg.length == cfd2.dCg.length);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" NumberOfEffects=");
        stringBuilder.append(this.dCg.length);
        return stringBuilder.toString();
    }
}

