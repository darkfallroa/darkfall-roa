// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cvc {
    public SFGUID mv = null;
    public SFGUID my = null;
    public SFGUID bT = null;
    public SFGUID dHH = null;
    public boolean cZT = false;
    public boolean Ob = false;
    public glu cZU = null;
    public boolean eaD = false;
    public boolean dHI = false;
    public int eaE = 0;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFQueuedSubscription: SubscriberGUID=");
        stringBuilder.append(this.mv);
        stringBuilder.append(" PersistentSessionObjectGUID=");
        stringBuilder.append(this.my);
        stringBuilder.append(" ObjectGUID=");
        stringBuilder.append(this.bT);
        if (this.dHH != null) {
            stringBuilder.append(" CreateEndPointRelationForObjectGUID=");
            stringBuilder.append(this.dHH);
        }
        stringBuilder.append(" AutoTimer=");
        stringBuilder.append(this.cZT);
        stringBuilder.append(" SubscriberForSpawnPoint=");
        stringBuilder.append(this.Ob);
        stringBuilder.append(" RequestedByAOI=");
        stringBuilder.append(this.eaD);
        stringBuilder.append(" DelayTime=");
        stringBuilder.append(this.eaE);
        return stringBuilder.toString();
    }
}

