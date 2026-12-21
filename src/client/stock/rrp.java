// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import spenefett.util.SFGUID;

public final class rrp {
    private final List cqio;

    public rrp(int n) {
        int n2 = Math.max(0, n);
        this.cqio = new ArrayList(n2);
        for (int i = 0; i < n2; ++i) {
            this.cqio.add(new LinkedHashMap());
        }
    }

    public int xqd() {
        return this.cqio.size();
    }

    private LinkedHashMap fkf(int n) {
        return n >= 0 && n < this.cqio.size() ? (LinkedHashMap)this.cqio.get(n) : null;
    }

    public int abx(int n, SFGUID sFGUID) {
        LinkedHashMap linkedHashMap = this.fkf(n);
        if (linkedHashMap == null || sFGUID == null) {
            return 0;
        }
        Integer n2 = (Integer)linkedHashMap.get(sFGUID);
        int n3 = n2 == null ? 1 : n2 + 1;
        linkedHashMap.put(sFGUID, n3);
        return n3;
    }

    public static boolean fkg(int n) {
        return n >= 2;
    }

    public int aby(int n, SFGUID sFGUID) {
        LinkedHashMap linkedHashMap = this.fkf(n);
        if (linkedHashMap == null || sFGUID == null) {
            return -1;
        }
        Integer n2 = (Integer)linkedHashMap.get(sFGUID);
        if (n2 == null) {
            return -1;
        }
        int n3 = n2 - 1;
        if (n3 <= 0) {
            linkedHashMap.remove(sFGUID);
            return 0;
        }
        linkedHashMap.put(sFGUID, n3);
        return n3;
    }

    public List fkh(int n) {
        LinkedHashMap linkedHashMap = this.fkf(n);
        ArrayList arrayList = new ArrayList();
        if (linkedHashMap == null) {
            return arrayList;
        }
        arrayList.addAll(linkedHashMap.keySet());
        linkedHashMap.clear();
        return arrayList;
    }

    public int abz(int n, SFGUID sFGUID) {
        LinkedHashMap linkedHashMap = this.fkf(n);
        if (linkedHashMap == null || sFGUID == null) {
            return 0;
        }
        Integer n2 = (Integer)linkedHashMap.get(sFGUID);
        return n2 == null ? 0 : n2;
    }

    public boolean aca(int n, SFGUID sFGUID) {
        return this.abz(n, sFGUID) > 0;
    }

    public boolean bxp(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        for (LinkedHashMap linkedHashMap : this.cqio) {
            if (!linkedHashMap.containsKey(sFGUID)) continue;
            return true;
        }
        return false;
    }

    public List fki(int n) {
        LinkedHashMap linkedHashMap = this.fkf(n);
        return linkedHashMap == null ? new ArrayList() : new ArrayList(linkedHashMap.keySet());
    }

    public int fkj(int n) {
        LinkedHashMap linkedHashMap = this.fkf(n);
        return linkedHashMap == null ? 0 : linkedHashMap.size();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < this.cqio.size(); ++i) {
            if (i > 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(i).append(':').append(((LinkedHashMap)this.cqio.get(i)).size());
            int n = 0;
            for (Integer n2 : ((LinkedHashMap)this.cqio.get(i)).values()) {
                n += n2.intValue();
            }
            if (n == ((LinkedHashMap)this.cqio.get(i)).size()) continue;
            stringBuilder.append('(').append(n).append(')');
        }
        return stringBuilder.toString();
    }
}

