// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public abstract class gct {
    protected SFStateObjectConstants$StateObjectTypes hdM = null;
    protected kzn hdN = null;
    protected SFGUID GUID = null;
    private int ObjectType = -1;
    private int aJE = -1;
    protected kez aFA = null;
    private boolean hdO = false;
    private List hdP = null;
    private final int[] hdQ;
    public iqa[] hdR = null;
    public fxk hdS = null;
    protected int hdT = -1;
    private IdentityHashMap hdU = new IdentityHashMap();
    private List hdV = kvs.cgy();
    private static long hdW = 0L;
    private static long hdX = 0L;
    private static long hdY = 0L;
    private int hdZ = -1;
    private int hea = -1;
    private int heb = -1;

    public gct(int n2) {
        assert (n2 <= 159);
        assert (n2 >= 0);
        assert (n2 < 63);
        this.hdQ = new int[n2];
    }

    public final SFStateObjectConstants$StateObjectTypes baN() {
        return this.hdM;
    }

    public final kzn baO() {
        return this.hdN;
    }

    public final void b(kzn kzn2) {
        this.hdN = kzn2;
    }

    public final SFGUID getGUID() {
        return this.GUID;
    }

    public final void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final int getObjectType() {
        return this.ObjectType;
    }

    public final void setObjectType(int n2) {
        this.ObjectType = n2;
    }

    public final int Ae() {
        return this.aJE;
    }

    public final void er(int n2) {
        this.aJE = n2;
    }

    public final void a(kez kez2) {
        this.aFA = kez2;
    }

    public final boolean baP() {
        return this.hdO;
    }

    public final void jZ(boolean bl2) {
        this.hdO = bl2;
    }

    public final List baQ() {
        return this.hdP;
    }

    public final int[] baR() {
        return this.hdQ;
    }

    public final boolean vq(int n2) {
        assert (this.hdQ != null);
        if (n2 <= 0) {
            return false;
        }
        return this.hdQ.length > n2;
    }

    public void BL() {
        assert (this.hdQ != null);
        dkh.c(1, "", "StateObject " + this.GUID + " of type " + this.afP());
        int n2 = this.hdQ.length;
        for (int i2 = 1; i2 < n2; ++i2) {
            enm enm2 = this.h(i2, -1);
            dkh.c(0, "", "(" + i2 + ") " + this.av(i2) + " = " + enm2.dK());
        }
    }

    public final int baS() {
        if (this.aFA == null) {
            return 1;
        }
        return this.aFA.baS();
    }

    public String av(int n2) {
        switch (n2) {
            default: 
        }
        return null;
    }

    public final void e(int n2, List list) {
        if (this.heb > 0 && this.heb <= n2) {
            return;
        }
        assert (this.hdQ != null);
        if (n2 == this.hdZ && n2 != -1) {
            ++hdW;
            ++hdY;
            list.addAll(this.hdV);
            return;
        }
        if (SFStateObjectConstants$StateObjectTypes.containsNoFixedProperties(this.hdM)) {
            return;
        }
        if (this.hdQ.length == 0) {
            return;
        }
        boolean bl2 = this.vv(n2);
        enm enm2 = null;
        int n3 = this.hdQ.length;
        for (int i2 = 1; i2 < n3; ++i2) {
            if (!bl2 && this.vt(i2) || this.hdQ[i2] <= n2 || i2 == this.hdT || (enm2 = this.h(i2, n2)) == null) continue;
            list.add(enm2);
        }
        ++hdX;
        ++hdY;
        this.hdZ = n2;
        this.hdV.clear();
        this.hdV.addAll(list);
    }

    public abstract void a(int var1, int var2, List var3);

    public abstract void b(int var1, int var2, List var3);

    public final String afP() {
        return this.hdM.name();
    }

    public void a(cps cps2, int n2) {
    }

    public void initialize() {
    }

    public final boolean baT() {
        switch (this.hdM) {
            case ANIMATED_FRAME_RELATION: 
            case OBJECT_TO_OBJECT_RELATION: 
            case RELATION: 
            case TITLE_COLLECTION: {
                return true;
            }
        }
        return false;
    }

    public void nb(int n2) {
        dkh.c(5, "SFStateObject", "notifyEventPropertyTimerTimedOut() PropertyID " + n2 + " in stateobject " + this.GUID + " can be removed.");
    }

    public final void vr(int n2) {
        int n3 = this.hdQ.length;
        for (int i2 = 1; i2 < n3; ++i2) {
            this.hdQ[i2] = n2;
        }
        this.tJ(n2);
    }

    public final void vs(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.vt(n2)) {
            return;
        }
        if (this.hdP == null) {
            this.hdP = kvs.Il(1);
        }
        this.hdP.add(n2);
    }

    public final boolean vt(int n2) {
        if (this.hdP == null) {
            return false;
        }
        int n3 = this.hdP.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            Integer n4 = (Integer)this.hdP.get(i2);
            if (n4 != n2) continue;
            return true;
        }
        return false;
    }

    public final void vu(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (!this.vt(n2)) {
            return;
        }
        this.hdP.remove(new Integer(n2));
        if (this.hdP.isEmpty()) {
            this.hdP = null;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" Type='");
        stringBuilder.append(this.afP());
        if (this.hdQ.length > 0) {
            stringBuilder.append("' FixedPropertyCount=");
            stringBuilder.append(this.hdQ.length - 1);
        }
        return stringBuilder.toString();
    }

    protected enm h(int n2, int n3) {
        dkh.c(5, this.getClass().getSimpleName(), "getFixedPropertyUpdate() Invalid propertyID provided: " + n2);
        assert (false);
        return null;
    }

    protected final boolean vv(int n2) {
        return n2 == -1;
    }

    protected final void baU() {
        if (this.aFA == null || this.hdO) {
            return;
        }
        if (this.hea >= 0 && this.hea == this.aFA.baS()) {
            return;
        }
        this.aFA.j(this);
        this.hea = this.aFA.baS();
    }

    protected abstract void tJ(int var1);

    protected final void bg(int n2, int n3) {
        assert (n2 > 0);
        assert (n2 <= this.hdQ.length);
        this.hdQ[n2] = n3;
        this.heb = n3;
    }

    private void baV() {
        dkh.c(0, "SFStateObject", "writePropertyUpdateTimeSlices() " + this);
        int n2 = this.hdQ.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            dkh.c(0, "SFStateObject", "writePropertyUpdateTimeSlices() PropertyUpdateTimeSlices[" + i2 + "]=" + this.hdQ[i2]);
        }
    }

    public final void a(cyl cyl2) {
        assert (!this.hdU.containsKey(cyl2));
        this.hdU.put(cyl2, cyl2);
    }

    public final IdentityHashMap baW() {
        return this.hdU;
    }

    public final void b(cyl cyl2) {
        assert (this.hdU.containsKey(cyl2));
        this.hdU.remove(cyl2);
    }

    public final void o(long l2) {
        if (this.hdR != null) {
            for (int i2 = 0; i2 < this.hdR.length; ++i2) {
                if (this.hdR[i2].jdM != l2) continue;
                if (i2 < this.hdR.length - 1) {
                    this.hdR[i2] = this.hdR[this.hdR.length - 1];
                }
                this.hdR = Arrays.copyOf(this.hdR, this.hdR.length - 1);
                return;
            }
        }
        dkh.c(5, "SFStateObject", this + " removeMulticastGroup(): Couldn't find multicast group with propertyindexmask " + l2);
    }

    public final iqa a(SFGUID sFGUID, long l2) {
        assert (this.p(l2) == null);
        iqa iqa2 = new iqa(sFGUID, l2);
        if (this.hdR == null) {
            this.hdR = new iqa[]{iqa2};
            return iqa2;
        }
        this.hdR = Arrays.copyOf(this.hdR, this.hdR.length + 1);
        this.hdR[this.hdR.length - 1] = iqa2;
        return iqa2;
    }

    public final iqa p(long l2) {
        if (this.hdR != null) {
            for (int i2 = 0; i2 < this.hdR.length; ++i2) {
                if (this.hdR[i2].jdM != l2) continue;
                return this.hdR[i2];
            }
        }
        return null;
    }
}

