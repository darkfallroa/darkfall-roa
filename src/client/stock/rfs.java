// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class rfs {
    private final rfu cmmp;
    private final Map cmmq = new HashMap();
    private final Map cmmr = new HashMap();
    private boolean cmms = false;

    public rfs(rfu rfu2) {
        this.cmmp = rfu2;
    }

    private static String civ(String string) {
        return string == null ? "" : string.toLowerCase(Locale.ROOT);
    }

    public boolean wpp() {
        return this.cmms;
    }

    public int cja(String string) {
        Integer n = (Integer)this.cmmq.get(rfs.civ(string));
        return n == null ? 0 : n;
    }

    public Iterable wpq() {
        return this.cmmq.keySet();
    }

    public List ace(Map map2) {
        Object object;
        ArrayList<rft> arrayList = new ArrayList<rft>();
        if (this.cmms) {
            return arrayList;
        }
        this.cmms = true;
        for (Map.Entry entry : map2.entrySet()) {
            object = rfs.civ((String)entry.getKey());
            if (this.cmmp.cid((String)object) == null || entry.getValue() == null || (Integer)entry.getValue() <= 0) continue;
            this.cmmq.put(object, (Integer)entry.getValue());
        }
        for (Map.Entry entry : this.cmmr.entrySet()) {
            object = this.cmmp.cid((String)entry.getKey());
            int n = this.cja((String)entry.getKey());
            int n2 = n + (Integer)entry.getValue();
            this.cmmq.put((String)entry.getKey(), n2);
            int n3 = rgb.aal(n, (int[])object);
            int n4 = rgb.aal(n2, (int[])object);
            if (n4 <= n3) continue;
            arrayList.add(new rft((String)entry.getKey(), n3, n4));
        }
        this.cmmr.clear();
        return arrayList;
    }

    public rft cjb(String string) {
        String string2 = rfs.civ(string);
        int[] nArray = this.cmmp.cid(string2);
        if (nArray == null) {
            return null;
        }
        if (!this.cmms) {
            Integer n = (Integer)this.cmmr.get(string2);
            this.cmmr.put(string2, n == null ? 1 : n + 1);
            return null;
        }
        int n = this.cja(string2);
        this.cmmq.put(string2, n + 1);
        int n2 = rgb.aal(n, nArray);
        int n3 = rgb.aal(n + 1, nArray);
        return n3 > n2 ? new rft(string2, n2, n3) : null;
    }
}

