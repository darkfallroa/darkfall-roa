// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public final class rky {
    public static final double cnol = 2.0;
    public static final double cnom = 5.0;
    public static final double cnon = 60.0;
    public static final int cnoo = -1;
    public static final int cnop = -2;
    public static final int cnoq = 0;
    public static final int cnor = 1;
    public static final int cnos = 2;
    public static final int cnot = 3;
    public static final int cnou = 0;
    public static final int cnov = 1;
    public static final int cnow = 2;
    public static final int cnox = 3;
    private final Map cnoy = new HashMap();
    private final Map cnoz = new HashMap();
    private final Map cnpa = new HashMap();
    private final Map cnpb = new HashMap();
    private final Map cnpc = new HashMap();
    private final Map cnpd = new HashMap();
    private final Map cnpe = new HashMap();
    private static final double cnpf = 1.0;
    private double cnpg = 0.0;

    public int aaa(long l, Object object, double d) {
        Long l2 = l;
        if (rky.aaa(this.cnpa, l2, d) || this.cnoy.containsKey(l2)) {
            return -2;
        }
        rkz rkz2 = (rkz)this.cnoz.remove(l2);
        if (rkz2 != null && rkz2.cnpi >= d) {
            this.cnpa.put(l2, d + 60.0);
            return rkz2.cnph;
        }
        this.cnoy.put(l2, new rlc(object, d + 2.0));
        return -1;
    }

    public rla aaa(long l, int n, double d) {
        Long l2 = l;
        if (rky.aaa(this.cnpa, l2, d)) {
            return new rla(2, null);
        }
        rkz rkz2 = (rkz)this.cnoz.get(l2);
        if (rkz2 != null && rkz2.cnpi >= d) {
            return new rla(3, null);
        }
        this.cnoz.put(l2, new rkz(Math.max(0, n), d + 60.0));
        rlc rlc2 = (rlc)this.cnoy.remove(l2);
        if (rlc2 == null) {
            return new rla(0, null);
        }
        return new rla(1, rlc2.bayu);
    }

    public boolean aab(long l, Object object, double d) {
        Long l2 = l;
        if (rky.aaa(this.cnpc, l2, d) || rky.aaa(this.cnpd, l2, d) || rky.aaa(this.cnpe, l2, d) || this.cnpb.containsKey(l2)) {
            return false;
        }
        this.cnpb.put(l2, new rlc(object, d + 5.0));
        return true;
    }

    public boolean aaa(long l, double d) {
        Long l2 = l;
        if (rky.aaa(this.cnpc, l2, d) || rky.aaa(this.cnpd, l2, d) || rky.aaa(this.cnpe, l2, d) || this.cnpb.containsKey(l2)) {
            return false;
        }
        this.cnpe.put(l2, d + 60.0);
        return true;
    }

    public int aab(long l, double d) {
        Long l2 = l;
        if (rky.aaa(this.cnpd, l2, d)) {
            return 1;
        }
        if (rky.aaa(this.cnpe, l2, d)) {
            return 3;
        }
        if (rky.aaa(this.cnpc, l2, d)) {
            return 2;
        }
        this.cnpc.put(l2, d + 60.0);
        this.cnpb.remove(l2);
        return 0;
    }

    public rlb amf(double d) {
        Map.Entry entry;
        rlb rlb2 = null;
        Iterator iterator = this.cnoy.entrySet().iterator();
        while (iterator.hasNext()) {
            entry = iterator.next();
            if (d < ((rlc)entry.getValue()).cnpn) continue;
            iterator.remove();
            this.cnoz.put((Long)entry.getKey(), new rkz(0, d + 60.0));
            if (rlb2 == null) {
                rlb2 = new rlb();
            }
            rlb2.cnpl.add(((rlc)entry.getValue()).bayu);
        }
        iterator = this.cnpb.entrySet().iterator();
        while (iterator.hasNext()) {
            entry = iterator.next();
            if (d < ((rlc)entry.getValue()).cnpn) continue;
            iterator.remove();
            this.cnpd.put((Long)entry.getKey(), d + 60.0);
            if (rlb2 == null) {
                rlb2 = new rlb();
            }
            rlb2.cnpm.add(((rlc)entry.getValue()).bayu);
        }
        if (d >= this.cnpg || d < this.cnpg - 1.0) {
            this.cnpg = d + 1.0;
            iterator = this.cnoz.values().iterator();
            while (iterator.hasNext()) {
                if (!(((rkz)((Object)iterator.next())).cnpi < d)) continue;
                iterator.remove();
            }
            rky.aab(this.cnpa, d);
            rky.aab(this.cnpc, d);
            rky.aab(this.cnpd, d);
            rky.aab(this.cnpe, d);
        }
        return rlb2;
    }

    public boolean isEmpty() {
        return this.cnoy.isEmpty() && this.cnoz.isEmpty() && this.cnpa.isEmpty() && this.cnpb.isEmpty() && this.cnpc.isEmpty() && this.cnpd.isEmpty() && this.cnpe.isEmpty();
    }

    public int size() {
        return this.cnoy.size() + this.cnoz.size() + this.cnpa.size() + this.cnpb.size() + this.cnpc.size() + this.cnpd.size() + this.cnpe.size();
    }

    private static boolean aaa(Map map2, Long l, double d) {
        Double d2 = (Double)map2.get(l);
        return d2 != null && d2 >= d;
    }

    private static void aab(Map map2, double d) {
        Iterator iterator = map2.values().iterator();
        while (iterator.hasNext()) {
            if (!((Double)iterator.next() < d)) continue;
            iterator.remove();
        }
    }

    public static int aab(boolean bl, int n, int n2, int n3) {
        int n4 = Math.max(0, n2);
        if (bl) {
            return n4;
        }
        return Math.max(0, Math.max(1, n) + n4 - Math.max(0, n3));
    }

    public static int[] aaa(SFGUID[] sFGUIDArray, SFGUID[] sFGUIDArray2, Float[] floatArray, SFGUID sFGUID, float f) {
        int[] nArray;
        int n;
        int n2 = sFGUIDArray == null ? 0 : sFGUIDArray.length;
        SFGUID[] sFGUIDArray3 = new SFGUID[n2];
        ArrayList<rmx> arrayList = new ArrayList<rmx>();
        HashMap<SFGUID, ArrayList<rmx>> hashMap = new HashMap<SFGUID, ArrayList<rmx>>();
        int n3 = 0;
        for (n = 0; n < n2; ++n) {
            SFGUID sFGUID2 = sFGUIDArray3[n] = sFGUIDArray2 != null && n < sFGUIDArray2.length && sFGUIDArray2[n] != null ? sFGUIDArray2[n] : sFGUIDArray[n];
            if (sFGUIDArray3[n] != null && sFGUIDArray3[n].equals(sFGUID)) {
                ++n3;
            }
            Object object = nArray = floatArray != null && n < floatArray.length ? floatArray[n] : null;
            if (sFGUIDArray[n] == null || sFGUIDArray3[n] == null || nArray == null) continue;
            rmx rmx2 = new rmx(sFGUIDArray[n], sFGUIDArray3[n], nArray.floatValue());
            arrayList.add(rmx2);
            ArrayList<rmx> arrayList2 = (ArrayList<rmx>)hashMap.get(sFGUIDArray3[n]);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<rmx>();
                hashMap.put(sFGUIDArray3[n], arrayList2);
            }
            arrayList2.add(rmx2);
        }
        n = rmw.aaa(arrayList, f, sFGUID);
        nArray = new int[n2];
        for (int i = 0; i < n2; ++i) {
            boolean bl = sFGUIDArray3[i] != null && sFGUIDArray3[i].equals(sFGUID);
            List list = sFGUIDArray3[i] == null ? null : (List)hashMap.get(sFGUIDArray3[i]);
            int n4 = bl || list == null ? 0 : rmw.aaa(list, f, sFGUID);
            nArray[i] = rky.aab(bl, n3, n, n4);
        }
        return nArray;
    }
}

