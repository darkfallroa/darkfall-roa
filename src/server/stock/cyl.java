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

public abstract class cyl {
    public final SFGUID GUID;
    public final jnw qY;
    public final boolean egR;
    public final boolean egS;
    private SFGUID my;
    private HashMap egT = (HashMap)kvs.cgz();
    private SFGUID egU;
    private List egV = kvs.Il(1);
    private glu cZU = new glu();
    private HashSet egW = (HashSet)kvs.cgA();
    private Map egX = kvs.cgz();
    private static Set egY = kvs.cgK();
    private static Set egZ = kvs.cgK();
    private List eha = null;
    private boolean[] ehb = new boolean[10];
    HashMap ehc = (HashMap)kvs.cgz();

    cyl(jnw jnw2, SFGUID sFGUID, boolean bl2, boolean bl3) {
        this.qY = jnw2;
        this.GUID = sFGUID;
        this.egR = bl2;
        this.egS = bl3;
    }

    void a(inw inw2) {
        if (this.eha == null) {
            this.eha = kvs.cgy();
        }
        this.eha.add(inw2);
    }

    inw eY(SFGUID sFGUID) {
        if (this.eha == null) {
            return null;
        }
        Iterator iterator = this.eha.iterator();
        while (iterator.hasNext()) {
            inw inw2 = (inw)iterator.next();
            if (!inw2.bT.equals(sFGUID)) continue;
            iterator.remove();
            if (this.eha.isEmpty()) {
                this.eha = null;
            }
            return inw2;
        }
        return null;
    }

    void cleanUp() {
        this.qY.c(this);
        Set set = (Set)this.egW.clone();
        for (SFGUID sFGUID : set) {
            this.fd(sFGUID);
        }
        assert (this.egT.isEmpty());
        assert (this.ehc.isEmpty());
    }

    public fxk eZ(SFGUID sFGUID) {
        return (fxk)this.egT.get(sFGUID);
    }

    public final boolean fa(SFGUID sFGUID) {
        return this.egT.containsKey(sFGUID);
    }

    public final void kV(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append("  ");
        }
        String string = stringBuilder.toString();
        dkh.c(3, "SUBS", string + "BEGIN UpdateTimeSliceList");
        for (int i3 = 0; i3 < this.ehb.length; ++i3) {
            dkh.c(3, "SUBS", i3 + "  " + this.ehb[i3]);
        }
        dkh.c(3, "SUBS", string + "BEGIN Keys");
        for (Object object : this.egV) {
            dkh.c(3, "SUBS", string + "  " + object);
        }
        dkh.c(3, "SUBS", string + "BEGIN ObjectSpaces");
        for (Object object : this.egW) {
            dkh.c(3, "SUBS", string + "  " + object);
        }
        dkh.c(3, "SUBS", string + "BEGIN SubscriptionMap");
        for (Object object : this.egT.keySet()) {
            dkh.c(3, "SUBS", string + "  " + object + ": " + this.egT.get(object));
        }
        dkh.c(3, "SUBS", string + "BEGIN SubscriberInfoByOSGUID");
        for (Object object : this.ehc.keySet()) {
            dkh.c(3, "SUBS", string + "  " + object + ": " + this.ehc.get(object));
        }
    }

    final boolean a(gct gct2, hmo hmo2, boolean bl2) {
        assert (gct2 != null);
        fxk fxk2 = this.eZ(gct2.getGUID());
        if (fxk2 != null) {
            if (!gct2.getGUID().equalsObjectSpace(bvd.cVv)) {
                dkh.c(5, "SFSubscriber", this + " createSubscription() Subscriber already contains subscription of " + gct2);
            }
            return false;
        }
        SFGUID sFGUID = gct2.getGUID().getOSGUID();
        if (hmo2 == null) {
            hmo2 = this.qY.qZ.a(this, sFGUID, SFObjectSpaceInfoManager$SFObjectSpaceConfigType.SUBSCRIBE);
        }
        hmo2.je(gct2.getGUID());
        boolean bl3 = false;
        if (gct2.baN() == SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER && gct2.getGUID().equalsObjectSpace(bvd.cUH) && !this.qY.jLJ.d(this, gct2)) {
            bl3 = true;
        }
        this.a(gct2, egY, egZ);
        long l2 = this.a(bl3, egY, egZ, null);
        fxk2 = new fxk(gct2, this, bl3, egY, egZ, l2);
        gct2.a(this);
        this.egT.put(gct2.getGUID(), fxk2);
        this.qY.a(fxk2, hmo2, bl2);
        return true;
    }

    public void a(fxk fxk2) {
        this.a(fxk2.eqI, egY, egZ);
        fxk2.gYq = this.a(fxk2.aYg(), egY, egZ, fxk2.gYt);
    }

    private void a(gct gct2, Set set, Set set2) {
        set.clear();
        set2.clear();
        if (gct2 instanceof gmv) {
            ejp ejp2;
            int n2;
            int n3;
            List list;
            gmv gmv2 = (gmv)gct2;
            if (!gmv2.bgl().isEmpty()) {
                list = gmv2.bgl();
                n3 = list.size();
                for (n2 = 0; n2 < n3; ++n2) {
                    ejp2 = (ejp)list.get(n2);
                    if (!ejp2.cZU.a(this.alU())) continue;
                    set.add(n2);
                }
            }
            if (!gmv2.bgm().isEmpty()) {
                list = gmv2.bgm();
                n3 = list.size();
                for (n2 = 0; n2 < n3; ++n2) {
                    ejp2 = (ejp)list.get(n2);
                    if (!ejp2.cZU.a(this.alU())) continue;
                    set2.add(n2);
                }
            }
        }
    }

    private long a(boolean bl2, Set set, Set set2, int[] nArray) {
        int[] nArray2 = new int[set.size()];
        int[] nArray3 = new int[set2.size()];
        int n2 = 0;
        for (Integer n3 : set) {
            nArray2[n2] = n3;
            ++n2;
        }
        n2 = 0;
        for (Integer n3 : set2) {
            nArray3[n2] = n3;
            ++n2;
        }
        long l2 = aev.a(nArray2, nArray3, bl2, nArray);
        return l2;
    }

    final boolean a(fxk fxk2, boolean bl2) {
        gct gct2 = fxk2.eqI;
        fxk fxk3 = this.eZ(gct2.getGUID());
        assert (fxk3 == fxk2);
        SFGUID sFGUID = gct2.getGUID().getOSGUID();
        hmo hmo2 = this.qY.qZ.a(this, sFGUID);
        assert (hmo2 != null);
        gct2.b(this);
        this.egT.remove(gct2.getGUID());
        SFGUID sFGUID2 = (SFGUID)this.egX.get(gct2.getGUID());
        if (sFGUID2 != null) {
            hpd hpd2 = (hpd)this.qY.getMessageDelegator().a(21768, this.GUID, sFGUID2);
            hpd2.bT = gct2.getGUID();
            this.qY.getMessageDelegator().w(hpd2);
        }
        this.qY.b(fxk2, hmo2, bl2);
        if (hmo2 != null) {
            hmo2.jf(gct2.getGUID());
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[GUID=");
        stringBuilder.append(this.GUID);
        if (this.egR) {
            stringBuilder.append(", AINode");
        }
        if (this.egS) {
            stringBuilder.append(", AnotherNode");
        }
        stringBuilder.append(", CreatureObjectGUID=");
        if (this.egU == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.egU);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public SFGUID CC() {
        return this.egU;
    }

    public void fb(SFGUID sFGUID) {
        this.egU = sFGUID;
    }

    public void fc(SFGUID sFGUID) {
        this.egW.add(sFGUID);
        this.qY.ra.a(sFGUID, this);
    }

    public void fd(SFGUID sFGUID) {
        this.egW.remove(sFGUID);
        this.qY.ra.b(sFGUID, this);
    }

    public final boolean a(aer aer2) {
        if (aer2 == null) {
            dkh.c(5, "SFSubscriberNew", this + " addKey(): Key is null.");
            return false;
        }
        if (this.egV.contains(aer2)) {
            dkh.c(5, "SFSubscriberNew", this + " addKey(): Key " + aer2 + " already exists.");
            return false;
        }
        this.egV.add(aer2);
        return true;
    }

    public final boolean b(aer aer2) {
        if (aer2 == null) {
            dkh.c(5, "SFSubscriber", this + " removeKey(): Key is null.");
            return false;
        }
        if (!this.egV.remove(aer2)) {
            dkh.c(5, "SFSubscriber", this + " removeKey(): Key " + aer2 + " was not found.");
            return false;
        }
        return true;
    }

    public final boolean mU(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSubscriber", this + " containsKey(): KeyType is invalid.");
            return false;
        }
        int n3 = this.egV.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            aer aer2 = (aer)this.egV.get(i2);
            if (aer2.Type != n2) continue;
            return true;
        }
        return false;
    }

    public final boolean c(aer aer2) {
        if (aer2 == null) {
            dkh.c(5, "SFSubscriber", this + " containsKey(): Key is null.");
            return false;
        }
        int n2 = this.egV.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            aer aer3 = (aer)this.egV.get(i2);
            if (!aer3.equals(aer2)) continue;
            return true;
        }
        return false;
    }

    public final void alT() {
        aer[] aerArray = new aer[this.egV.size()];
        this.cZU = new glu(this.egV.toArray(aerArray));
    }

    public glu alU() {
        return this.cZU;
    }

    public final aer mV(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSubscriber", this.GUID + " getKey() KeyType is invalid.");
            return null;
        }
        int n3 = this.egV.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            aer aer2 = (aer)this.egV.get(i2);
            if (aer2.Type != n2) continue;
            return aer2;
        }
        return null;
    }

    public SFGUID ry() {
        return this.my;
    }

    public void aD(SFGUID sFGUID) {
        this.my = sFGUID;
    }

    protected void a(SFGUID sFGUID, SFObjectSpaceInfoManager$SFObjectSpaceConfigType sFObjectSpaceInfoManager$SFObjectSpaceConfigType) {
        this.qY.qZ.a(this, sFGUID, sFObjectSpaceInfoManager$SFObjectSpaceConfigType).je(null);
    }

    protected void fe(SFGUID sFGUID) {
        hmo hmo2 = this.qY.qZ.a(this, sFGUID);
        if (hmo2 == null) {
            assert (false);
            return;
        }
        hmo2.jf(null);
    }

    public HashMap alV() {
        return this.egT;
    }

    public final void t(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (this.egX.containsKey(sFGUID)) {
            dkh.c(5, "SFSubscriberNew", this + " addSubscriptionListener(): Listener for " + sFGUID + " already exists.");
            return;
        }
        this.egX.put(sFGUID, sFGUID2);
    }

    public final void u(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        SFGUID sFGUID3 = (SFGUID)this.egX.remove(sFGUID);
        if (sFGUID3 == null) {
            dkh.c(5, "SFSubscriberNew", this + " removeSubscriptionListener(): Listener for object " + sFGUID + " was not found.");
            return;
        }
        if (!sFGUID3.equals(sFGUID2)) {
            dkh.c(5, "SFSubscriberNew", this + " removeSubscriptionListener(): NotifyObjectGUID=" + sFGUID2 + ", OtherNotifyObjectGUID=" + sFGUID3);
            return;
        }
    }
}

