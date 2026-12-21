// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kgp {
    public final int fdK;
    public final String gUW;
    public final int UL;

    public kgp(int n2, String string, int n3) {
        this.fdK = n2;
        this.gUW = string;
        this.UL = n3;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEmoteCommand: CommandID=");
        stringBuilder.append(this.fdK);
        stringBuilder.append(" CommandName='");
        stringBuilder.append(this.gUW);
        stringBuilder.append("' AnimationState='");
        stringBuilder.append(byg.ku(this.UL));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

