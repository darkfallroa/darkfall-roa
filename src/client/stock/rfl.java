// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.List;
import java.util.Map;

class rfl
implements Comparator {
    final /* synthetic */ Map cmlm;
    final /* synthetic */ boolean cmln;
    final /* synthetic */ List cmlo;

    rfl(Map map2, boolean bl, List list) {
        this.cmlm = map2;
        this.cmln = bl;
        this.cmlo = list;
    }

    public int aam(String string, String string2) {
        int n = Float.compare(((Float)this.cmlm.get(string)).floatValue(), ((Float)this.cmlm.get(string2)).floatValue());
        if (n != 0) {
            return this.cmln ? n : -n;
        }
        return this.cmlo.indexOf(string) - this.cmlo.indexOf(string2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aam((String)object, (String)object2);
    }
}

