// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager$SFObjectSpaceConfigType;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public abstract class akh {
    public final SFGUID eja;
    public final ako ejb;
    public final boolean ejc;
    public final boolean ejd;
    private SFGUID dgh;
    private HashMap eje = (HashMap)ner.rzk();
    private SFGUID ejf;
    private List ejg = ner.dwb(1);
    private ahy eev = new ahy();
    private HashSet ejh = (HashSet)ner.rzl();
    private Map eji = ner.rzk();
    private static Set ejj = ner.rzu();
    private static Set ejk = ner.rzu();
    private List ejl = null;
    private boolean[] ejm = new boolean[10];
    public HashMap ejn = (HashMap)ner.rzk();

    akh(ako ako2, SFGUID sFGUID, boolean bl, boolean bl2) {
        this.ejb = ako2;
        this.eja = sFGUID;
        this.ejc = bl;
        this.ejd = bl2;
    }

    void aaa(gvi gvi2) {
        if (this.ejl == null) {
            this.ejl = ner.rzj();
        }
        this.ejl.add(gvi2);
    }

    gvi afg(SFGUID sFGUID) {
        if (this.ejl == null) {
            return null;
        }
        Iterator iterator = this.ejl.iterator();
        while (iterator.hasNext()) {
            gvi gvi2 = (gvi)iterator.next();
            if (!gvi2.eer.equals(sFGUID)) continue;
            iterator.remove();
            if (this.ejl.isEmpty()) {
                this.ejl = null;
            }
            return gvi2;
        }
        return null;
    }

    void cleanUp() {
        this.ejb.aaa(this);
        Set set2 = (Set)this.ejh.clone();
        for (SFGUID sFGUID : set2) {
            this.afl(sFGUID);
        }
        assert (this.eje.isEmpty());
        assert (this.ejn.isEmpty());
    }

    public akq afh(SFGUID sFGUID) {
        return (akq)this.eje.get(sFGUID);
    }

    public final boolean afi(SFGUID sFGUID) {
        return this.eje.containsKey(sFGUID);
    }

    public final void ahs(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("  ");
        }
        String string = stringBuilder.toString();
        nhv.aav(3, "SUBS", string + "BEGIN UpdateTimeSliceList");
        for (int i = 0; i < this.ejm.length; ++i) {
            nhv.aav(3, "SUBS", i + "  " + this.ejm[i]);
        }
        nhv.aav(3, "SUBS", string + "BEGIN Keys");
        for (Object object : this.ejg) {
            nhv.aav(3, "SUBS", string + "  " + String.valueOf(object));
        }
        nhv.aav(3, "SUBS", string + "BEGIN ObjectSpaces");
        for (Object object : this.ejh) {
            nhv.aav(3, "SUBS", string + "  " + String.valueOf(object));
        }
        nhv.aav(3, "SUBS", string + "BEGIN SubscriptionMap");
        for (Object object : this.eje.keySet()) {
            nhv.aav(3, "SUBS", string + "  " + String.valueOf(object) + ": " + String.valueOf(this.eje.get(object)));
        }
        nhv.aav(3, "SUBS", string + "BEGIN SubscriberInfoByOSGUID");
        for (Object object : this.ejn.keySet()) {
            nhv.aav(3, "SUBS", string + "  " + String.valueOf(object) + ": " + String.valueOf(this.ejn.get(object)));
        }
    }

    final boolean aaa(awk awk2, aki aki2, boolean bl) {
        assert (awk2 != null);
        akq akq2 = this.afh(awk2.cci());
        if (akq2 != null) {
            if (!awk2.cci().equalsObjectSpace(net.boxo)) {
                nhv.aav(5, "SFSubscriber", String.valueOf(this) + " createSubscription() Subscriber already contains subscription of " + String.valueOf(awk2));
            }
            return false;
        }
        SFGUID sFGUID = awk2.cci().getOSGUID();
        if (aki2 == null) {
            aki2 = this.ejb.ekw.aaa(this, sFGUID, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        }
        aki2.afn(awk2.cci());
        boolean bl2 = false;
        if (awk2.ccg() == SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER && awk2.cci().equalsObjectSpace(net.bovy) && !this.ejb.ekx.aad(this, awk2)) {
            bl2 = true;
        }
        this.aaa(awk2, ejj, ejk);
        long l = this.aaa(bl2, ejj, ejk, null);
        akq2 = new akq(awk2, this, bl2, ejj, ejk, l);
        awk2.aab(this);
        this.eje.put(awk2.cci(), akq2);
        this.ejb.aaa(akq2, aki2, bl);
        return true;
    }

    public void aaa(akq akq2) {
        this.aaa(akq2.ema, ejj, ejk);
        akq2.emc = this.aaa(akq2.bgt(), ejj, ejk, akq2.emf);
    }

    private void aaa(awk awk2, Set set2, Set set3) {
        set2.clear();
        set3.clear();
        if (awk2 instanceof aws) {
            avn avn2;
            int n;
            int n2;
            List list;
            aws aws2 = (aws)awk2;
            if (!aws2.ccz().isEmpty()) {
                list = aws2.ccz();
                n2 = list.size();
                for (n = 0; n < n2; ++n) {
                    avn2 = (avn)list.get(n);
                    if (!avn2.eev.aaa(this.bgh())) continue;
                    set2.add(n);
                }
            }
            if (!aws2.cda().isEmpty()) {
                list = aws2.cda();
                n2 = list.size();
                for (n = 0; n < n2; ++n) {
                    avn2 = (avn)list.get(n);
                    if (!avn2.eev.aaa(this.bgh())) continue;
                    set3.add(n);
                }
            }
        }
    }

    private long aaa(boolean bl, Set set2, Set set3, int[] nArray) {
        int[] nArray2 = new int[set2.size()];
        int[] nArray3 = new int[set3.size()];
        int n = 0;
        for (Integer n2 : set2) {
            nArray2[n] = n2;
            ++n;
        }
        n = 0;
        for (Integer n2 : set3) {
            nArray3[n] = n2;
            ++n;
        }
        long l = ajm.aaa(nArray2, nArray3, bl, nArray);
        return l;
    }

    final boolean aaa(akq akq2, boolean bl) {
        awk awk2 = akq2.ema;
        akq akq3 = this.afh(awk2.cci());
        assert (akq3 == akq2);
        SFGUID sFGUID = awk2.cci().getOSGUID();
        aki aki2 = this.ejb.ekw.aaa(this, sFGUID);
        assert (aki2 != null);
        awk2.aac(this);
        this.eje.remove(awk2.cci());
        SFGUID sFGUID2 = (SFGUID)this.eji.get(awk2.cci());
        if (sFGUID2 != null) {
            guy guy2 = (guy)this.ejb.getMessageDelegator().aap(21768, this.eja, sFGUID2);
            guy2.eer = awk2.cci();
            this.ejb.getMessageDelegator().abd(guy2);
        }
        this.ejb.aab(akq2, aki2, bl);
        if (aki2 != null) {
            aki2.afo(awk2.cci());
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[GUID=");
        stringBuilder.append(this.eja);
        if (this.ejc) {
            stringBuilder.append(", AINode");
        }
        if (this.ejd) {
            stringBuilder.append(", AnotherNode");
        }
        stringBuilder.append(", CreatureObjectGUID=");
        if (this.ejf == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.ejf);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public SFGUID bdz() {
        return this.ejf;
    }

    public void afj(SFGUID sFGUID) {
        this.ejf = sFGUID;
    }

    public void afk(SFGUID sFGUID) {
        this.ejh.add(sFGUID);
        this.ejb.ekv.aaa(sFGUID, this);
    }

    public void afl(SFGUID sFGUID) {
        this.ejh.remove(sFGUID);
        this.ejb.ekv.aab(sFGUID, this);
    }

    public final boolean aad(ahv ahv2) {
        if (ahv2 == null) {
            nhv.aav(5, "SFSubscriberNew", String.valueOf(this) + " addKey(): Key is null.");
            return false;
        }
        if (this.ejg.contains(ahv2)) {
            nhv.aav(5, "SFSubscriberNew", String.valueOf(this) + " addKey(): Key " + String.valueOf(ahv2) + " already exists.");
            return false;
        }
        this.ejg.add(ahv2);
        return true;
    }

    public final boolean aae(ahv ahv2) {
        if (ahv2 == null) {
            nhv.aav(5, "SFSubscriber", String.valueOf(this) + " removeKey(): Key is null.");
            return false;
        }
        if (!this.ejg.remove(ahv2)) {
            nhv.aav(5, "SFSubscriber", String.valueOf(this) + " removeKey(): Key " + String.valueOf(ahv2) + " was not found.");
            return false;
        }
        return true;
    }

    public final boolean aht(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSubscriber", String.valueOf(this) + " containsKey(): KeyType is invalid.");
            return false;
        }
        int n2 = this.ejg.size();
        for (int i = 0; i < n2; ++i) {
            ahv ahv2 = (ahv)this.ejg.get(i);
            if (ahv2.dmd != n) continue;
            return true;
        }
        return false;
    }

    public final boolean aaf(ahv ahv2) {
        if (ahv2 == null) {
            nhv.aav(5, "SFSubscriber", String.valueOf(this) + " containsKey(): Key is null.");
            return false;
        }
        int n = this.ejg.size();
        for (int i = 0; i < n; ++i) {
            ahv ahv3 = (ahv)this.ejg.get(i);
            if (!ahv3.equals(ahv2)) continue;
            return true;
        }
        return false;
    }

    public final void bgg() {
        ahv[] ahvArray = new ahv[this.ejg.size()];
        this.eev = new ahy(this.ejg.toArray(ahvArray));
    }

    public ahy bgh() {
        return this.eev;
    }

    public final ahv ahu(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSubscriber", String.valueOf(this.eja) + " getKey() KeyType is invalid.");
            return null;
        }
        int n2 = this.ejg.size();
        for (int i = 0; i < n2; ++i) {
            ahv ahv2 = (ahv)this.ejg.get(i);
            if (ahv2.dmd != n) continue;
            return ahv2;
        }
        return null;
    }

    public SFGUID ari() {
        return this.dgh;
    }

    public void act(SFGUID sFGUID) {
        this.dgh = sFGUID;
    }

    protected void aaa(SFGUID sFGUID, SFObjectSpaceInfoManager$SFObjectSpaceConfigType sFObjectSpaceInfoManager$SFObjectSpaceConfigType) {
        this.ejb.ekw.aaa(this, sFGUID, sFObjectSpaceInfoManager$SFObjectSpaceConfigType).afn(null);
    }

    protected void afm(SFGUID sFGUID) {
        aki aki2 = this.ejb.ekw.aaa(this, sFGUID);
        if (aki2 == null) {
            assert (false);
            return;
        }
        aki2.afo(null);
    }

    public HashMap bgi() {
        return this.eje;
    }

    public final void aaf(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (this.eji.containsKey(sFGUID)) {
            nhv.aav(5, "SFSubscriberNew", String.valueOf(this) + " addSubscriptionListener(): Listener for " + String.valueOf(sFGUID) + " already exists.");
            return;
        }
        this.eji.put(sFGUID, sFGUID2);
    }

    public final void aag(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        SFGUID sFGUID3 = (SFGUID)this.eji.remove(sFGUID);
        if (sFGUID3 == null) {
            nhv.aav(5, "SFSubscriberNew", String.valueOf(this) + " removeSubscriptionListener(): Listener for object " + String.valueOf(sFGUID) + " was not found.");
            return;
        }
        if (!sFGUID3.equals(sFGUID2)) {
            nhv.aav(5, "SFSubscriberNew", String.valueOf(this) + " removeSubscriptionListener(): NotifyObjectGUID=" + String.valueOf(sFGUID2) + ", OtherNotifyObjectGUID=" + String.valueOf(sFGUID3));
            return;
        }
    }
}

