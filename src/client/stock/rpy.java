// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.SFClanActivitySchedule;
import spenefett.util.SFGUID;

public final class rpy {
    public static final int cppr = 1;
    public static final int cpps = 2;
    public static final double cppt = 10.0;
    public static final int cppu = 2;
    public static final double cppv = 600.0;
    public static final double cppw = 60.0;
    private final double cppx;
    private final Map cppy = new LinkedHashMap();
    private final Map cppz = new HashMap();
    private int def = 1;

    public rpy(double d) {
        this.cppx = d > 0.0 && !Double.isInfinite(d) ? d : 60.0;
    }

    public double xla() {
        return this.cppx;
    }

    public void aak(SFGUID sFGUID, double d) {
        if (sFGUID == null) {
            return;
        }
        rpz rpz2 = (rpz)this.cppy.get(sFGUID);
        if (rpz2 == null) {
            rpz2 = new rpz();
            rpz2.cpqb = d;
            this.cppy.put(sFGUID, rpz2);
        }
        rpz2.cpqc = d;
    }

    public List anh(double d) {
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        for (Map.Entry entry : this.cppy.entrySet()) {
            rpz rpz2 = (rpz)entry.getValue();
            if (rpz2.cpqg || rpz2.cmka > 0 || d < rpz2.cpqb) continue;
            ++rpz2.cpqd;
            rpz2.cpqb = d + this.cppx;
            arrayList.add((SFGUID)entry.getKey());
        }
        return arrayList;
    }

    public int aac(SFGUID sFGUID, int n, double d) {
        rpz rpz2;
        rpz rpz3 = rpz2 = sFGUID == null ? null : (rpz)this.cppy.get(sFGUID);
        if (rpz2 == null || n != 1 && n != 2) {
            return -1;
        }
        int n2 = this.def;
        while (n2 <= 0 || this.cppz.containsKey(n2)) {
            n2 = n2 <= 0 || n2 == Integer.MAX_VALUE ? 1 : n2 + 1;
        }
        this.def = n2 == Integer.MAX_VALUE ? 1 : n2 + 1;
        this.cppz.put(n2, new rqa(sFGUID, n, d + 10.0, rpz2.cpqd));
        ++rpz2.cmka;
        return n2;
    }

    private rqa fiq(int n) {
        rqa rqa2 = (rqa)this.cppz.remove(n);
        if (rqa2 == null) {
            return null;
        }
        rpz rpz2 = (rpz)this.cppy.get(rqa2.cpqi);
        if (rpz2 != null && rpz2.cmka > 0) {
            --rpz2.cmka;
        }
        return rqa2;
    }

    public SFGUID aaa(int n, SFGUID[] sFGUIDArray) {
        rqa rqa2 = (rqa)this.cppz.get(n);
        if (rqa2 == null || rqa2.cpqj != 1) {
            return null;
        }
        this.fiq(n);
        rpz rpz2 = (rpz)this.cppy.get(rqa2.cpqi);
        if (rpz2 == null) {
            return rqa2.cpqi;
        }
        HashSet<SFGUID> hashSet = new HashSet<SFGUID>();
        if (sFGUIDArray != null) {
            for (SFGUID sFGUID : sFGUIDArray) {
                if (sFGUID == null || sFGUID.equals(rqa2.cpqi)) continue;
                hashSet.add(sFGUID);
            }
        }
        rpz2.cpqa = Collections.unmodifiableSet(hashSet);
        rpz2.cpqf = 0;
        return rqa2.cpqi;
    }

    public SFGUID adc(int n, String string) {
        rqa rqa2 = (rqa)this.cppz.get(n);
        if (rqa2 == null || rqa2.cpqj != 2) {
            return null;
        }
        this.fiq(n);
        rpz rpz2 = (rpz)this.cppy.get(rqa2.cpqi);
        if (rpz2 == null) {
            return rqa2.cpqi;
        }
        if (string != null) {
            rpz2.Name = string.trim();
        }
        rpz2.cpqf = 0;
        return rqa2.cpqi;
    }

    public SFGUID aaa(int n, String string, int n2, int n3) {
        rpz rpz2;
        SFGUID sFGUID = this.adc(n, string);
        rpz rpz3 = rpz2 = sFGUID == null ? null : (rpz)this.cppy.get(sFGUID);
        if (rpz2 != null) {
            rpz2.cmwn = n2;
            rpz2.cmwo = n3;
            rpz2.cpqh = true;
        }
        return sFGUID;
    }

    public boolean abv(int n, SFGUID sFGUID) {
        int n2;
        rpz rpz2;
        rqa rqa2 = this.fiq(n);
        SFGUID sFGUID2 = rqa2 != null ? rqa2.cpqi : sFGUID;
        rpz rpz3 = rpz2 = sFGUID2 == null ? null : (rpz)this.cppy.get(sFGUID2);
        if (rpz2 == null || rpz2.cpqg) {
            return false;
        }
        int n3 = n2 = rqa2 != null ? rqa2.cpql : rpz2.cpqd;
        if (n2 != rpz2.cpqe) {
            rpz2.cpqe = n2;
            ++rpz2.cpqf;
        }
        if (rpz2.cpqf >= 2) {
            rpz2.cpqg = true;
            return true;
        }
        return false;
    }

    public SFGUID fir(int n) {
        rqa rqa2 = this.fiq(n);
        return rqa2 == null ? null : rqa2.cpqi;
    }

    public SFGUID fis(int n) {
        rqa rqa2 = (rqa)this.cppz.get(n);
        return rqa2 == null ? null : rqa2.cpqi;
    }

    public List ani(double d) {
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        for (Map.Entry object : this.cppz.entrySet()) {
            if (!(d >= ((rqa)object.getValue()).cpqk)) continue;
            arrayList2.add((Integer)object.getKey());
        }
        Collections.sort(arrayList2);
        for (Integer n : arrayList2) {
            rqa rqa2 = this.fiq(n);
            arrayList.add(rqa2.cpqi);
            rpz rpz2 = (rpz)this.cppy.get(rqa2.cpqi);
            if (rpz2 == null || rpz2.cpqa != null) continue;
            rpz2.cpqb = Math.min(rpz2.cpqb, d);
        }
        return arrayList;
    }

    public List anj(double d) {
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        Iterator iterator = this.cppy.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            rpz rpz2 = (rpz)entry.getValue();
            if (rpz2.cmka != 0 || !(d - rpz2.cpqc >= 600.0)) continue;
            arrayList.add((SFGUID)entry.getKey());
            iterator.remove();
        }
        return arrayList;
    }

    public boolean bxd(SFGUID sFGUID) {
        return sFGUID != null && this.cppy.containsKey(sFGUID);
    }

    public boolean bxe(SFGUID sFGUID) {
        rpz rpz2 = sFGUID == null ? null : (rpz)this.cppy.get(sFGUID);
        return rpz2 != null && rpz2.cpqa != null;
    }

    public boolean bxf(SFGUID sFGUID) {
        rpz rpz2 = sFGUID == null ? null : (rpz)this.cppy.get(sFGUID);
        return rpz2 != null && rpz2.cpqg;
    }

    public Set bxg(SFGUID sFGUID) {
        rpz rpz2;
        rpz rpz3 = rpz2 = sFGUID == null ? null : (rpz)this.cppy.get(sFGUID);
        if (rpz2 == null || rpz2.cpqa == null) {
            return Collections.emptySet();
        }
        return rpz2.cpqa;
    }

    public String bxh(SFGUID sFGUID) {
        rpz rpz2 = sFGUID == null ? null : (rpz)this.cppy.get(sFGUID);
        return rpz2 == null ? null : rpz2.Name;
    }

    public boolean bxi(SFGUID sFGUID) {
        rpz rpz2 = sFGUID == null ? null : (rpz)this.cppy.get(sFGUID);
        return rpz2 != null && rpz2.cpqh;
    }

    public boolean aaa(SFGUID sFGUID, Date date) {
        rpz rpz2 = sFGUID == null ? null : (rpz)this.cppy.get(sFGUID);
        return rpz2 != null && rpz2.cpqh && !rpz2.cpqg && rpy.aaa(rpz2.cmwn, rpz2.cmwo, date);
    }

    public static boolean aaa(int n, int n2, Date date) {
        if (date == null || n == n2) {
            return false;
        }
        return SFClanActivitySchedule.aaa(date, n, 6);
    }

    public int bxj(SFGUID sFGUID) {
        rpz rpz2 = sFGUID == null ? null : (rpz)this.cppy.get(sFGUID);
        return rpz2 == null ? 0 : rpz2.cpqf;
    }

    public int xlb() {
        return this.cppz.size();
    }

    public int xlc() {
        return this.cppy.size();
    }

    public String toString() {
        int n = 0;
        int n2 = 0;
        for (rpz rpz2 : this.cppy.values()) {
            if (rpz2.cpqa != null) {
                ++n;
            }
            if (!rpz2.cpqg) continue;
            ++n2;
        }
        return "clans=" + this.cppy.size() + " known=" + n + " gone=" + n2 + " pending=" + this.cppz.size();
    }
}

