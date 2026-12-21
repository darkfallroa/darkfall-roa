// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class w
extends dox {
    public int ac = -1;
    public int[] ad = null;
    public int[] ae = null;
    public SFGUID af = null;
    public String K = null;
    public SFGUID[] ag = null;
    public SFGUID L = null;
    public lwx ah = null;
    public long ai = 0L;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClanGUID ");
        if (this.L == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.L);
        }
        stringBuilder.append(" ClanName ");
        if (this.K == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append("'" + this.K + "'");
        }
        stringBuilder.append(" ClanFounderGUID ");
        if (this.af == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.af);
        }
        stringBuilder.append(" ChallengeID ");
        stringBuilder.append(this.ai);
        return stringBuilder.toString();
    }
}

