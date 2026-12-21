// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class lkp {
    int bcmo = 0;
    private Map bcmp = ner.rzk();

    public lkp(int n) {
        this.bcmo = n;
    }

    public void ajb(int n, int n2) {
        lkq lkq2 = (lkq)this.bcmp.get(n);
        if (lkq2 == null) {
            lkq2 = new lkq(this);
            this.bcmp.put(n, lkq2);
        }
        lkq2.djz(n2);
    }

    public float djy(int n) {
        lkq lkq2 = (lkq)this.bcmp.get(n);
        if (lkq2 == null) {
            return 0.0f;
        }
        return lkq2.qfg();
    }
}

