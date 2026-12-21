// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nfm {
    public final int bsys;
    public final String bsyt;
    public final int bsyu;
    public final String clld;

    public nfm(int n, String string, int n2) {
        this(n, string, n2, "");
    }

    public nfm(int n, String string, int n2, String string2) {
        this.bsys = n;
        this.bsyt = string;
        this.bsyu = n2;
        this.clld = string2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEmoteCommand: CommandID=");
        stringBuilder.append(this.bsys);
        stringBuilder.append(" CommandName='");
        stringBuilder.append(this.bsyt);
        stringBuilder.append("' AnimationState='");
        stringBuilder.append(nnk.dzk(this.bsyu));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

