// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rpr
implements rro {
    public static final int cpnk = 0;
    public static final int cpnl = 4;
    public static final float cpnm = 0.5f;
    public static final float cpnn = 0.25f;
    public static final double cpno = 10.0;
    public static final double cpnp = 10.0;
    public static final int[] cpnq = new int[]{rpr.fii(0), rpr.fii(1), rpr.fii(2), 0};
    private static final String cpnr = "SFRuneAltarPresence";
    private final SFGUID cpns;
    private ekm MessageDelegator;
    final dfl[] cpnt = new dfl[4];
    final int[] cpnu = new int[4];
    final double[] cpnv = new double[4];
    final rrp cpnw = new rrp(4);
    private final Map cpnx = new HashMap();
    private final Map cpny = new HashMap();
    boolean cdpl;

    public rpr(SFGUID sFGUID) {
        this.cpns = sFGUID;
        for (int i = 0; i < 4; ++i) {
            this.cpnv[i] = Double.NaN;
        }
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public SFGUID xkg() {
        return this.cpns;
    }

    public static int fii(int n) {
        return n + 1;
    }

    public void aaz(SFVector3 sFVector3, float f) {
        this.aaa(0, 0.5f, f, sFVector3);
    }

    public void aaa(SFVector3[] sFVector3Array, float f) {
        if (sFVector3Array == null || sFVector3Array.length != 3) {
            nhv.aav(5, cpnr, "openAltarSensors() host " + String.valueOf(this.cpns) + " needs 3 positions");
            return;
        }
        for (int i = 0; i < sFVector3Array.length; ++i) {
            this.aaa(rpr.fii(i), 0.25f, f, sFVector3Array[i]);
        }
    }

    public void xkh() {
        for (int i = 0; i < 3; ++i) {
            this.fij(rpr.fii(i));
        }
    }

    public void close() {
        for (int i = 0; i < 4; ++i) {
            this.fij(i);
        }
        for (rrn rrn2 : new ArrayList(this.cpnx.values())) {
            this.aab(rrn2);
        }
        this.cpnx.clear();
        this.cpny.clear();
        this.cdpl = true;
    }

    private void aaa(int n, float f, float f2, SFVector3 sFVector3) {
        if (this.cpnt[n] != null) {
            return;
        }
        if (this.MessageDelegator == null || sFVector3 == null || !(f2 > 0.0f)) {
            nhv.aav(5, cpnr, "open(" + n + ") host " + String.valueOf(this.cpns) + ": no delegator, position or radius");
            return;
        }
        int n2 = n;
        this.cpnu[n2] = this.cpnu[n2] + 1;
        this.cpnw.fkh(n);
        dfl dfl2 = new dfl(f, f2, new SFVector3(sFVector3), new rps(this, n, this.cpnu[n]));
        dfl2.setGUID(this.MessageDelegator.kbu());
        this.cpnt[n] = dfl2;
        this.cpnv[n] = Double.NaN;
        this.MessageDelegator.aaa(dfl2);
        this.cdpl = true;
    }

    private void fij(int n) {
        dfl dfl2 = this.cpnt[n];
        if (dfl2 == null) {
            return;
        }
        int n2 = n;
        this.cpnu[n2] = this.cpnu[n2] + 1;
        this.cpnt[n] = null;
        this.cpnv[n] = Double.NaN;
        if (this.MessageDelegator != null && dfl2.getGUID() != null) {
            this.MessageDelegator.aoi(dfl2.getGUID());
        }
        for (SFGUID sFGUID : this.cpnw.fkh(n)) {
            this.bxb(sFGUID);
        }
        this.cdpl = true;
    }

    public boolean fik(int n) {
        return n >= 0 && n < 4 && this.cpnt[n] != null;
    }

    public boolean fil(int n) {
        return this.fik(n) && this.cpnt[n].jfz();
    }

    public boolean aan(int n, double d) {
        return this.fik(n) && !this.cpnt[n].jfz() && !Double.isNaN(this.cpnv[n]) && d - this.cpnv[n] >= 10.0;
    }

    public boolean xki() {
        for (int i = 0; i < 3; ++i) {
            if (this.fik(rpr.fii(i))) continue;
            return false;
        }
        return true;
    }

    public LinkedHashMap aaa(int n, rrr rrr2, boolean bl) {
        if (rrr2 == null) {
            return new LinkedHashMap();
        }
        ArrayList<rrk> arrayList = new ArrayList<rrk>();
        for (SFGUID sFGUID : this.cpnw.fki(n)) {
            rrn rrn2 = (rrn)this.cpnx.get(sFGUID);
            if (rrn2 == null) continue;
            arrayList.add(rrn2.xpz());
        }
        return rrr2.aaa(arrayList, bl);
    }

    public List xkj() {
        ArrayList arrayList = new ArrayList();
        for (int n : cpnq) {
            arrayList.addAll(this.cpnw.fki(n));
        }
        return arrayList;
    }

    public LinkedHashMap fim(int n) {
        LinkedHashMap<SFGUID, rrk> linkedHashMap = new LinkedHashMap<SFGUID, rrk>();
        for (SFGUID sFGUID : this.cpnw.fki(n)) {
            rrn rrn2 = (rrn)this.cpnx.get(sFGUID);
            if (rrn2 == null) continue;
            linkedHashMap.put(sFGUID, rrn2.xpz());
        }
        return linkedHashMap;
    }

    public Set xkk() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < 4; ++i) {
            linkedHashSet.addAll(this.cpnw.fki(i));
        }
        return linkedHashSet;
    }

    public rrk bxa(SFGUID sFGUID) {
        rrn rrn2 = sFGUID == null ? null : (rrn)this.cpnx.get(sFGUID);
        return rrn2 == null ? null : rrn2.xpz();
    }

    public Map xkl() {
        HashMap<SFGUID, rrk> hashMap = new HashMap<SFGUID, rrk>();
        for (Map.Entry entry : this.cpnx.entrySet()) {
            hashMap.put((SFGUID)entry.getKey(), ((rrn)entry.getValue()).xpz());
        }
        return hashMap;
    }

    public int fin(int n) {
        return this.cpnw.fkj(n);
    }

    public Set xkm() {
        LinkedHashSet<SFGUID> linkedHashSet = new LinkedHashSet<SFGUID>();
        for (rrn rrn2 : this.cpnx.values()) {
            rrk rrk2 = rrn2.xpz();
            if (!rrk2.cqhy || rrk2.hnr == null) continue;
            linkedHashSet.add(rrk2.hnr);
        }
        return linkedHashSet;
    }

    public boolean xkn() {
        boolean bl = this.cdpl;
        this.cdpl = false;
        return bl;
    }

    public int xko() {
        return this.cpnx.size();
    }

    public void aej(double d) {
        for (int i = 0; i < 4; ++i) {
            if (this.cpnt[i] == null || !Double.isNaN(this.cpnv[i])) continue;
            this.cpnv[i] = d;
        }
        if (!this.cpny.isEmpty()) {
            Iterator iterator = this.cpny.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = iterator.next();
                SFGUID sFGUID = (SFGUID)entry.getKey();
                if (this.cpnw.bxp(sFGUID)) {
                    iterator.remove();
                    continue;
                }
                double d2 = (Double)entry.getValue();
                if (Double.isNaN(d2)) {
                    entry.setValue(d + 10.0);
                    continue;
                }
                if (d < d2) continue;
                iterator.remove();
                rrn rrn2 = (rrn)this.cpnx.remove(sFGUID);
                if (rrn2 == null) continue;
                this.aab(rrn2);
                this.cdpl = true;
            }
        }
        for (Map.Entry entry : this.cpnx.values()) {
            ((rrn)((Object)entry)).aof(d);
        }
    }

    @Override
    public void aaa(rrn rrn2) {
        this.cdpl = true;
    }

    void abt(int n, SFGUID sFGUID) {
        int n2 = this.cpnw.abx(n, sFGUID);
        if (n2 <= 0) {
            return;
        }
        this.cpny.remove(sFGUID);
        rrn rrn2 = (rrn)this.cpnx.get(sFGUID);
        if (rrn2 == null) {
            if (this.MessageDelegator == null) {
                return;
            }
            rrn2 = new rrn(sFGUID, this);
            rrn2.setGUID(this.MessageDelegator.kbu());
            this.cpnx.put(sFGUID, rrn2);
            this.MessageDelegator.aaa(rrn2);
        } else if (rrp.fkg(n2)) {
            rrn2.xpz().cqid = false;
        }
        this.cdpl = true;
    }

    void abu(int n, SFGUID sFGUID) {
        if (this.cpnw.aby(n, sFGUID) != 0) {
            return;
        }
        this.bxb(sFGUID);
        this.cdpl = true;
    }

    void bxb(SFGUID sFGUID) {
        if (sFGUID == null || this.cpnw.bxp(sFGUID)) {
            return;
        }
        rrn rrn2 = (rrn)this.cpnx.get(sFGUID);
        if (rrn2 == null) {
            return;
        }
        rrn2.xpz().cqid = false;
        this.cpny.put(sFGUID, Double.NaN);
    }

    private void aab(rrn rrn2) {
        if (this.MessageDelegator != null && rrn2.getGUID() != null) {
            this.MessageDelegator.aoi(rrn2.getGUID());
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("presence[");
        for (int i = 0; i < 4; ++i) {
            if (i > 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(i == 0 ? "glyph" : String.valueOf((char)(65 + i - 1))).append('=');
            stringBuilder.append(!this.fik(i) ? "closed" : (this.fil(i) ? "up" : "pending"));
            stringBuilder.append('/').append(this.cpnw.fkj(i));
        }
        stringBuilder.append(" trackers=").append(this.cpnx.size()).append(']');
        return stringBuilder.toString();
    }
}

