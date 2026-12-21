// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class afr {
    public final int cbf;
    public final String cbg;
    public final int cbh;
    public final boolean cbi;
    public final boolean cbj;

    public afr(int n, String string, int n2, boolean bl, boolean bl2) {
        this.cbf = n;
        this.cbg = string;
        this.cbh = n2;
        this.cbi = bl;
        this.cbj = bl2;
    }

    public boolean equals(Object object) {
        if (object instanceof afr) {
            afr afr2 = (afr)object;
            return this.cbf == afr2.cbf;
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttributeTypeInfo: Type=");
        stringBuilder.append(this.cbf);
        stringBuilder.append(" Name='");
        stringBuilder.append(this.cbg);
        stringBuilder.append("' DataType=");
        stringBuilder.append(this.cbh);
        stringBuilder.append(" HasRelatedTypes=");
        stringBuilder.append(this.cbi);
        stringBuilder.append(" IsProtection=");
        stringBuilder.append(this.cbj);
        return stringBuilder.toString();
    }
}

