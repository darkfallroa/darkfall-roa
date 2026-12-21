// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mbq
extends mbb {
    public int ldl = -1;
    public int[] ldm = null;
    public int[] ldn = null;
    public SFGUID ldo = null;
    public String fjk = null;
    public SFGUID[] bjbt = null;
    public SFGUID esz = null;
    public mcc bjbu = null;
    public mcc bjbv = null;
    public mcc bjbw = null;
    public mcc bjbx = null;
    public mcc bjby = null;
    public long ldq = 0L;
    public boolean bjbz = false;
    public int lat = 0;
    public int lau = 0;
    public long lds = 0L;
    public String hna = null;
    public SFGUID ldr = null;
    public int maa = 0;
    public int[] cewd = null;
    public SFGUID[] cglk = null;
    public int[] cgll = null;
    public int[] cglm = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClanGUID ");
        if (this.esz == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.esz);
        }
        stringBuilder.append(" ClanName ");
        if (this.fjk == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append("'" + this.fjk + "'");
        }
        stringBuilder.append(" ClanFounderGUID ");
        if (this.ldo == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.ldo);
        }
        stringBuilder.append(" ChallengeID ");
        stringBuilder.append(this.ldq);
        stringBuilder.append(" InvulnerableStartTime ");
        stringBuilder.append(this.lat);
        stringBuilder.append(" ActiveStartTime ");
        stringBuilder.append(this.lau);
        return stringBuilder.toString();
    }
}

