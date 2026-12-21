// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;

public final class rmw {
    public static final float colr = 0.1f;
    public static final int cols = 15;
    public static final int colt = 256;

    private rmw() {
    }

    public static boolean acs(float f, float f2) {
        if (f2 <= 0.0f || f <= 0.0f) {
            return false;
        }
        return f >= f2 * 0.1f;
    }

    public static int aaa(List list, float f, SFGUID sFGUID) {
        int n;
        if (list == null || f <= 0.0f) {
            return 0;
        }
        HashMap<SFGUID, Float> hashMap = new HashMap<SFGUID, Float>();
        HashMap<SFGUID, HashSet<SFGUID>> hashMap2 = new HashMap<SFGUID, HashSet<SFGUID>>();
        for (n = 0; n < list.size(); ++n) {
            SFGUID object;
            rmx rmx2 = (rmx)list.get(n);
            if (rmx2 == null || rmx2.colu == null) continue;
            SFGUID sFGUID2 = object = rmx2.colv != null ? rmx2.colv : rmx2.colu;
            if (sFGUID != null && sFGUID.equals(object)) continue;
            Float f2 = (Float)hashMap.get(object);
            hashMap.put(object, Float.valueOf((f2 == null ? 0.0f : f2.floatValue()) + (rmx2.colw > 0.0f ? rmx2.colw : 0.0f)));
            HashSet<SFGUID> hashSet = (HashSet<SFGUID>)hashMap2.get(object);
            if (hashSet == null) {
                hashSet = new HashSet<SFGUID>();
                hashMap2.put(object, hashSet);
            }
            hashSet.add(rmx2.colu);
        }
        n = 0;
        for (Map.Entry entry : hashMap.entrySet()) {
            if (!rmw.acs(((Float)entry.getValue()).floatValue(), f)) continue;
            n += ((Set)hashMap2.get(entry.getKey())).size();
        }
        return n;
    }

    public static int aoi(int n, int n2) {
        int n3 = (n > 0 ? n : 1) + (n2 > 0 ? n2 : 0);
        if (n3 > 15) {
            n3 = 15;
        }
        return n3 > 0 ? n3 : 1;
    }

    public static int aoj(int n, int n2) {
        int n3 = Math.max(0, Math.min(255, n));
        int n4 = Math.max(0, Math.min(15, n2));
        return n3 + n4 * 256;
    }

    public static int fcv(int n) {
        return n < 0 ? 0 : n % 256;
    }

    public static int fcw(int n) {
        return n < 0 ? 0 : n / 256;
    }

    public static int aok(int n, int n2) {
        int n3 = n > 0 ? n : 1;
        return n2 > 0 ? Math.min(n3, n2) : n3;
    }

    public static int aaa(List list, float f, SFGUID sFGUID, int n) {
        return rmw.aoi(n, rmw.aaa(list, f, sFGUID));
    }

    public static long bwl(SFGUID sFGUID) {
        if (sFGUID == null) {
            return 0L;
        }
        return (long)sFGUID.getObjectSpaceGUID() << 32 | (long)sFGUID.getObjectGUID() & 0xFFFFFFFFL;
    }

    public static float fcx(int n) {
        if (n <= 1) {
            return 1.0f;
        }
        return 1.0f / (float)n;
    }
}

