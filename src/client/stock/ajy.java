// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class ajy {
    public final SFGUID ehq;
    public cjt ehr = null;
    public double ehs = 0.0;

    public ajy(ajx ajx2, SFGUID sFGUID) {
        this.ehq = sFGUID;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSubscriberInfo: SubscriberGUID");
        stringBuilder.append(this.ehq);
        return stringBuilder.toString();
    }
}

