// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gfa
extends aat {
    public se[] hhp = null;

    @Override
    public boolean equals(Object object) {
        if (object instanceof gfa) {
            gfa gfa2 = (gfa)object;
            if (!super.equals(object)) {
                return false;
            }
            if (this.hhp.length != gfa2.hhp.length) {
                return false;
            }
            int n2 = this.hhp.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (this.hhp[i2].equals(gfa2.hhp[i2])) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        assert (this.hhp != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPropertyDefinitionSpecific: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" EventPropertySets=[");
        int n2 = this.hhp.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.hhp[i2]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

