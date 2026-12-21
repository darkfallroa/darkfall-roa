// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.bson.Document;

class rhq
implements ntl {
    final /* synthetic */ String cmwg;
    final /* synthetic */ ConcurrentLinkedQueue cmwh;
    final /* synthetic */ rhs cmwi;

    rhq(String string, ConcurrentLinkedQueue concurrentLinkedQueue, rhs rhs2) {
        this.cmwg = string;
        this.cmwh = concurrentLinkedQueue;
        this.cmwi = rhs2;
    }

    public void aaa(List list, Throwable throwable) {
        if (throwable != null) {
            nhv.aav(5, "SFFactionSiegeStore", "load(" + this.cmwg + ") failed: " + String.valueOf(throwable));
            this.cmwh.add(rho.aaa(this.cmwi, new rhm(), false));
            return;
        }
        Document document = list == null || list.isEmpty() ? null : (Document)list.get(0);
        this.cmwh.add(rho.aaa(this.cmwi, rhm.abq(document), true));
    }
}

