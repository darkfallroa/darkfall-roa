// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGamelogicInfo;

class iiz
implements jul {
    private final Map cfiz = ner.rzk();

    iiz() {
    }

    @Override
    public boolean adz(int n, int n2) {
        Boolean bl = (Boolean)this.cfiz.get(n);
        if (bl == null) {
            bl = SFGamelogicInfo.sby().adz(n, n2);
            this.cfiz.put(n, bl);
        }
        return bl;
    }
}

