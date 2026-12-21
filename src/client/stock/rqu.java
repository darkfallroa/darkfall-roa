// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.bson.Document;

class rqu
implements ntl {
    final /* synthetic */ String cqbl;
    final /* synthetic */ ConcurrentLinkedQueue cqbm;
    final /* synthetic */ rqw cqbn;

    rqu(rqs rqs2, String string, ConcurrentLinkedQueue concurrentLinkedQueue, rqw rqw2) {
        this.cqbl = string;
        this.cqbm = concurrentLinkedQueue;
        this.cqbn = rqw2;
    }

    public void aaa(List list, Throwable throwable) {
        if (throwable != null) {
            nhv.aav(5, "SFRuneConquestStore", "load(" + this.cqbl + ") failed: " + String.valueOf(throwable));
            this.cqbm.add(rqs.aaa(this.cqbn, false, null));
            return;
        }
        Document document = list == null || list.isEmpty() ? null : (Document)list.get(0);
        this.cqbm.add(rqs.aaa(this.cqbn, true, document == null ? null : rqo.abr(document)));
    }
}

