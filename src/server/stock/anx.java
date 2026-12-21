// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class anx {
    public final int Type;
    public final String Name;
    final /* synthetic */ jlo aLJ;

    public anx(jlo jlo2, int n2, String string) {
        this.aLJ = jlo2;
        this.Type = n2;
        this.Name = string;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayerFunction: Name='");
        stringBuilder.append(this.Name);
        stringBuilder.append("' Type=");
        stringBuilder.append(this.Type);
        return stringBuilder.toString();
    }
}

