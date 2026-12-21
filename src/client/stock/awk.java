// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public abstract class awk {
    protected SFStateObjectConstants$StateObjectTypes gyt = null;
    protected aka gyu = null;
    protected SFGUID GUID = null;
    private int ObjectType = -1;
    private int gyv = -1;
    protected alg dfl = null;
    private boolean gyw = false;
    private List gyx = null;
    private final int[] gyy;
    public aih[] gyz = null;
    public akq gza = null;
    protected int gzb = -1;
    private IdentityHashMap gzc = new IdentityHashMap();
    private List gzd = ner.rzj();
    private static long gze = 0L;
    private static long gzf = 0L;
    private static long gzg = 0L;
    private int gzh = -1;
    private int gzi = -1;
    private int gzj = -1;

    public awk(int n) {
        assert (n <= 159);
        assert (n >= 0);
        assert (n < 63);
        this.gyy = new int[n];
    }

    public final SFStateObjectConstants$StateObjectTypes ccg() {
        return this.gyt;
    }

    public final aka cch() {
        return this.gyu;
    }

    public final void aab(aka aka2) {
        this.gyu = aka2;
    }

    public final SFGUID cci() {
        return this.GUID;
    }

    public final void ait(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final int ccj() {
        return this.ObjectType;
    }

    public final void amu(int n) {
        this.ObjectType = n;
    }

    public final int cck() {
        return this.gyv;
    }

    public final void amv(int n) {
        this.gyv = n;
    }

    public final void aab(alg alg2) {
        this.dfl = alg2;
    }

    public final boolean ccl() {
        return this.gyw;
    }

    public final void afe(boolean bl) {
        this.gyw = bl;
    }

    public final List ccm() {
        return this.gyx;
    }

    public final int[] ccn() {
        return this.gyy;
    }

    public final boolean amw(int n) {
        assert (this.gyy != null);
        if (n <= 0) {
            return false;
        }
        return this.gyy.length > n;
    }

    public void apu() {
        assert (this.gyy != null);
        nhv.aav(1, "", "StateObject " + String.valueOf(this.GUID) + " of type " + this.ccp());
        int n = this.gyy.length;
        for (int i = 1; i < n; ++i) {
            asq asq2 = this.abi(i, -1);
            nhv.aav(0, "", "(" + i + ") " + this.ald(i) + " = " + String.valueOf(asq2.bzj()));
        }
    }

    public final int cco() {
        if (this.dfl == null) {
            return 1;
        }
        return this.dfl.bin();
    }

    public String ald(int n) {
        switch (n) {
            default: 
        }
        return null;
    }

    public final void aab(int n, List list) {
        if (this.gzj > 0 && this.gzj <= n) {
            return;
        }
        assert (this.gyy != null);
        if (n == this.gzh && n != -1) {
            ++gze;
            ++gzg;
            list.addAll(this.gzd);
            return;
        }
        if (SFStateObjectConstants$StateObjectTypes.containsNoFixedProperties(this.gyt)) {
            return;
        }
        if (this.gyy.length == 0) {
            return;
        }
        boolean bl = this.anb(n);
        asq asq2 = null;
        int n2 = this.gyy.length;
        for (int i = 1; i < n2; ++i) {
            if (!bl && this.amz(i) || this.gyy[i] <= n || i == this.gzb || (asq2 = this.abi(i, n)) == null) continue;
            list.add(asq2);
        }
        ++gzf;
        ++gzg;
        this.gzh = n;
        this.gzd.clear();
        this.gzd.addAll(list);
    }

    public abstract void aaa(int var1, int var2, List var3);

    public abstract void aab(int var1, int var2, List var3);

    public final String ccp() {
        return this.gyt.name();
    }

    public void aaa(hec hec2, int n) {
    }

    public void initialize() {
    }

    public final boolean ccq() {
        switch (this.gyt) {
            case ANIMATED_FRAME_RELATION: 
            case OBJECT_TO_OBJECT_RELATION: 
            case RELATION: 
            case TITLE_COLLECTION: {
                return true;
            }
        }
        return false;
    }

    public void alg(int n) {
        nhv.aav(5, "SFStateObject", "notifyEventPropertyTimerTimedOut() PropertyID " + n + " in stateobject " + String.valueOf(this.GUID) + " can be removed.");
    }

    public final void amx(int n) {
        int n2 = this.gyy.length;
        for (int i = 1; i < n2; ++i) {
            this.gyy[i] = n;
        }
        this.anc(n);
    }

    public final void amy(int n) {
        if (n <= 0) {
            return;
        }
        if (this.amz(n)) {
            return;
        }
        if (this.gyx == null) {
            this.gyx = ner.dwb(1);
        }
        this.gyx.add(n);
    }

    public final boolean amz(int n) {
        if (this.gyx == null) {
            return false;
        }
        int n2 = this.gyx.size();
        for (int i = 0; i < n2; ++i) {
            Integer n3 = (Integer)this.gyx.get(i);
            if (n3 != n) continue;
            return true;
        }
        return false;
    }

    public final void ana(int n) {
        if (n <= 0) {
            return;
        }
        if (!this.amz(n)) {
            return;
        }
        this.gyx.remove(new Integer(n));
        if (this.gyx.isEmpty()) {
            this.gyx = null;
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" Type='");
        stringBuilder.append(this.ccp());
        if (this.gyy.length > 0) {
            stringBuilder.append("' FixedPropertyCount=");
            stringBuilder.append(this.gyy.length - 1);
        }
        return stringBuilder.toString();
    }

    protected asq abi(int n, int n2) {
        nhv.aav(5, this.getClass().getSimpleName(), "getFixedPropertyUpdate() Invalid propertyID provided: " + n);
        assert (false);
        return null;
    }

    protected final boolean anb(int n) {
        return n == -1;
    }

    protected final void ccr() {
        if (this.dfl == null || this.gyw) {
            return;
        }
        if (this.gzi >= 0 && this.gzi == this.dfl.bin()) {
            return;
        }
        this.dfl.aai(this);
        this.gzi = this.dfl.bin();
    }

    protected abstract void anc(int var1);

    protected final void abo(int n, int n2) {
        assert (n > 0);
        assert (n <= this.gyy.length);
        this.gyy[n] = n2;
        this.gzj = n2;
    }

    private void ccs() {
        nhv.aav(0, "SFStateObject", "writePropertyUpdateTimeSlices() " + String.valueOf(this));
        int n = this.gyy.length;
        for (int i = 0; i < n; ++i) {
            nhv.aav(0, "SFStateObject", "writePropertyUpdateTimeSlices() PropertyUpdateTimeSlices[" + i + "]=" + this.gyy[i]);
        }
    }

    public final void aab(akh akh2) {
        assert (!this.gzc.containsKey(akh2));
        this.gzc.put(akh2, akh2);
    }

    public final IdentityHashMap cct() {
        return this.gzc;
    }

    public final void aac(akh akh2) {
        assert (this.gzc.containsKey(akh2));
        this.gzc.remove(akh2);
    }

    public final void aaq(long l) {
        if (this.gyz != null) {
            for (int i = 0; i < this.gyz.length; ++i) {
                if (this.gyz[i].doa != l) continue;
                if (i < this.gyz.length - 1) {
                    this.gyz[i] = this.gyz[this.gyz.length - 1];
                }
                this.gyz = Arrays.copyOf(this.gyz, this.gyz.length - 1);
                return;
            }
        }
        nhv.aav(5, "SFStateObject", String.valueOf(this) + " removeMulticastGroup(): Couldn't find multicast group with propertyindexmask " + l);
    }

    public final aih aab(SFGUID sFGUID, long l) {
        assert (this.aar(l) == null);
        aih aih2 = new aih(sFGUID, l);
        if (this.gyz == null) {
            this.gyz = new aih[]{aih2};
            return aih2;
        }
        this.gyz = Arrays.copyOf(this.gyz, this.gyz.length + 1);
        this.gyz[this.gyz.length - 1] = aih2;
        return aih2;
    }

    public final aih aar(long l) {
        if (this.gyz != null) {
            for (int i = 0; i < this.gyz.length; ++i) {
                if (this.gyz[i].doa != l) continue;
                return this.gyz[i];
            }
        }
        return null;
    }
}

