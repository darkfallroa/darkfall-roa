// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Map;
import spenefett.util.SFVector3;

class rev
implements Comparator {
    final /* synthetic */ boolean cmfr;
    final /* synthetic */ Map cmfs;
    final /* synthetic */ SFVector3 cmft;
    final /* synthetic */ String cmfu;

    rev(boolean bl, Map map2, SFVector3 sFVector3, String string) {
        this.cmfr = bl;
        this.cmfs = map2;
        this.cmft = sFVector3;
        this.cmfu = string;
    }

    public int aaa(azu azu2, azu azu3) {
        BigDecimal bigDecimal = this.aac(azu2);
        BigDecimal bigDecimal2 = this.aac(azu3);
        if (bigDecimal == null || bigDecimal2 == null) {
            return bigDecimal == null ? (bigDecimal2 == null ? 0 : 1) : -1;
        }
        return this.cmfr ? bigDecimal.compareTo(bigDecimal2) : bigDecimal2.compareTo(bigDecimal);
    }

    private BigDecimal aac(azu azu2) {
        if (!this.cmfs.containsKey(azu2)) {
            this.cmfs.put(azu2, reu.aaa(azu2, this.cmfr, this.cmft, this.cmfu));
        }
        return (BigDecimal)this.cmfs.get(azu2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((azu)object, (azu)object2);
    }
}

