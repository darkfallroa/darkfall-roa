// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public abstract class npq
extends nrq {
    public npq(npr npr2, List list) {
        super(npr2, list);
        assert (this.afo(list));
    }

    public final npr srx() {
        return (npr)this.sqv();
    }

    @Override
    protected String dzu(int n) {
        return "[" + n + "]";
    }

    @Override
    protected nov dzv(int n) {
        assert (nfe.dwt(n));
        return this.srx().bvfw;
    }

    private boolean afo(List list) {
        nov nov2 = this.srx().bvfw;
        for (int i = 0; i < list.size(); ++i) {
            now now2 = (now)list.get(i);
            if (now2 != null) assert (now2.aac(nov2));
        }
        return true;
    }
}

