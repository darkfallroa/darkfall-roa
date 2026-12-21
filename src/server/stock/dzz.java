// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class dzz {
    public final SFGUID mv;
    public biw eNO = null;
    public double eNP = 0.0;
    final /* synthetic */ kjm eNQ;

    public dzz(kjm kjm2, SFGUID sFGUID) {
        this.eNQ = kjm2;
        this.mv = sFGUID;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSubscriberInfo: SubscriberGUID");
        stringBuilder.append(this.mv);
        return stringBuilder.toString();
    }
}

