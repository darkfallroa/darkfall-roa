// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ajl
extends ajj {
    public ahj[] eea = null;

    @Override
    public boolean equals(Object object) {
        if (object instanceof ajl) {
            ajl ajl2 = (ajl)object;
            if (!super.equals(object)) {
                return false;
            }
            if (this.eea.length != ajl2.eea.length) {
                return false;
            }
            int n = this.eea.length;
            for (int i = 0; i < n; ++i) {
                if (this.eea[i].equals(ajl2.eea[i])) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        assert (this.eea != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPropertyDefinitionSpecific: ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" EventPropertySets=[");
        int n = this.eea.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.eea[i]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

