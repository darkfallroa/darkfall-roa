// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bsd
extends bsg {
    public int[] mrx = null;

    @Override
    public boolean equals(Object object) {
        if (object instanceof bsd) {
            bsd bsd2 = (bsd)object;
            if (super.equals(object)) {
                assert (this.mrx.length == bsd2.mrx.length);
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
        stringBuilder.append(this.mrx.length);
        return stringBuilder.toString();
    }
}

