// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ajn {
    public SFGUID eeq = null;
    public SFGUID dgh = null;
    public SFGUID eer = null;
    public SFGUID ees = null;
    public boolean eet = false;
    public boolean eeu = false;
    public ahy eev = null;
    public boolean eew = false;
    public boolean eex = false;
    public int eey = 0;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFQueuedSubscription: SubscriberGUID=");
        stringBuilder.append(this.eeq);
        stringBuilder.append(" PersistentSessionObjectGUID=");
        stringBuilder.append(this.dgh);
        stringBuilder.append(" ObjectGUID=");
        stringBuilder.append(this.eer);
        if (this.ees != null) {
            stringBuilder.append(" CreateEndPointRelationForObjectGUID=");
            stringBuilder.append(this.ees);
        }
        stringBuilder.append(" AutoTimer=");
        stringBuilder.append(this.eet);
        stringBuilder.append(" SubscriberForSpawnPoint=");
        stringBuilder.append(this.eeu);
        stringBuilder.append(" RequestedByAOI=");
        stringBuilder.append(this.eew);
        stringBuilder.append(" DelayTime=");
        stringBuilder.append(this.eey);
        return stringBuilder.toString();
    }
}

