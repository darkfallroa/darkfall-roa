// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ajj {
    public int edw = 0;
    public int[] edx = null;

    public boolean bdr() {
        return this.edx.length == 1 && this.edx[0] == 5;
    }

    public boolean equals(Object object) {
        if (object instanceof ajj) {
            ajj ajj2 = (ajj)object;
            if (ajj2.edw == this.edw && ajj2.edx.length == this.edx.length) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        assert (this.edw >= 0);
        assert (this.edx != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Index='");
        stringBuilder.append(this.edw);
        stringBuilder.append(" KeyTypes=[");
        int n = this.edx.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(ahw.afr(this.edx[i]));
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

