// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class emx {
    public final int Type;
    public final String Name;
    public final int eDf;
    public final boolean fsM;
    public final boolean fsN;

    public emx(int n2, String string, int n3, boolean bl2, boolean bl3) {
        this.Type = n2;
        this.Name = string;
        this.eDf = n3;
        this.fsM = bl2;
        this.fsN = bl3;
    }

    public boolean equals(Object object) {
        if (object instanceof emx) {
            emx emx2 = (emx)object;
            return this.Type == emx2.Type;
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttributeTypeInfo: Type=");
        stringBuilder.append(this.Type);
        stringBuilder.append(" Name='");
        stringBuilder.append(this.Name);
        stringBuilder.append("' DataType=");
        stringBuilder.append(this.eDf);
        stringBuilder.append(" HasRelatedTypes=");
        stringBuilder.append(this.fsM);
        stringBuilder.append(" IsProtection=");
        stringBuilder.append(this.fsN);
        return stringBuilder.toString();
    }
}

