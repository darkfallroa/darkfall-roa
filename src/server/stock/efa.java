// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class efa {
    public final int Type;
    public final String Name;
    final /* synthetic */ dzg fic;

    public efa(dzg dzg2, int n2, String string) {
        this.fic = dzg2;
        this.Type = n2;
        this.Name = string;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkillFunction: Name='");
        stringBuilder.append(this.Name);
        stringBuilder.append("' Type=");
        stringBuilder.append(this.Type);
        return stringBuilder.toString();
    }
}

