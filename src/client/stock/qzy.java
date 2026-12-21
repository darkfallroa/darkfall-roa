// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import spenefett.util.SFGUID;

public final class qzy {
    public static final int cidu = 0;
    public static final int cihj = -1;

    private qzy() {
    }

    public static qzz aaa(List list, SFGUID sFGUID, Collection collection) {
        int n;
        ArrayList arrayList = ner.rzj();
        if (list == null || list.isEmpty()) {
            return new qzz(arrayList, null);
        }
        int n2 = 0;
        if (sFGUID != null && (n = list.indexOf(sFGUID)) >= 0) {
            n2 = n;
        }
        n = list.size();
        int n3 = -1;
        for (int i = 0; i < n; ++i) {
            int n4 = (n2 + i) % n;
            SFGUID sFGUID2 = (SFGUID)list.get(n4);
            if (collection == null || !collection.contains(sFGUID2)) continue;
            if (n3 < 0) {
                n3 = n4;
            }
            arrayList.add(sFGUID2);
        }
        if (n3 < 0) {
            return new qzz(arrayList, (SFGUID)list.get(n2));
        }
        return new qzz(arrayList, (SFGUID)list.get((n3 + 1) % n));
    }

    public static SFGUID aac(List list, SFGUID sFGUID) {
        if (list == null || sFGUID == null) {
            return null;
        }
        int n = list.indexOf(sFGUID);
        if (n < 0 || list.size() < 2) {
            return null;
        }
        return (SFGUID)list.get((n + 1) % list.size());
    }

    public static boolean amc(int n, int n2) {
        if (n < 0) {
            return false;
        }
        if (n2 == -1) {
            return true;
        }
        if (n2 <= 0) {
            return n == 0;
        }
        return n < n2;
    }
}

