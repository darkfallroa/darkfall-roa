// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;

public class lhr {
    public static final hhq bcag = hhq.akxy;
    private final lhy bcah;
    private final HashMap bcai = new HashMap();
    private final int bcaj;

    public lhr(lhy lhy2, int n) {
        this.bcah = lhy2;
        this.bcaj = n;
    }

    public void dispose() {
        for (lhn lhn2 : this.bcai.values()) {
            lhn2.pxj();
        }
    }

    public final lhn aae(kbp kbp2) {
        lhn lhn2 = (lhn)this.bcai.get(kbp2);
        if (lhn2 == null) {
            if (this.bcai.size() >= this.bcaj) {
                // empty if block
            }
            lhn2 = new lhn(this.bcah.bcbx, null);
            lhn2.bei(kbp2.axka);
            lhn2.djg(kbp2.axkb);
            lhn2.djh(kbp2.axkc);
            lhn2.bhe(kbp2.axkd);
            this.bcai.put(kbp2, lhn2);
        }
        return lhn2;
    }
}

