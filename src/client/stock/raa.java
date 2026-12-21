// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.Map;
import spenefett.util.SFGUID;

class raa
implements Comparator {
    raa(cqn cqn2) {
    }

    public int aaa(Map.Entry entry, Map.Entry entry2) {
        String string;
        String string2 = ((qoz)entry.getValue()).cezd == null ? "" : ((qoz)entry.getValue()).cezd;
        int n = string2.compareToIgnoreCase(string = ((qoz)entry2.getValue()).cezd == null ? "" : ((qoz)entry2.getValue()).cezd);
        if (n != 0) {
            return n;
        }
        long l = entry.getKey() == null ? 0L : ((SFGUID)entry.getKey()).getGUID();
        long l2 = entry2.getKey() == null ? 0L : ((SFGUID)entry2.getKey()).getGUID();
        return Long.compare(l, l2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((Map.Entry)object, (Map.Entry)object2);
    }
}

