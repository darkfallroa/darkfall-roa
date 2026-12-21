// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class skx {
    public final String cwpl;
    public final nlg cwpm;
    public final List cwpn;

    public skx(String string, nlg nlg2, skz ... skzArray) {
        this.cwpl = string;
        this.cwpm = nlg2;
        this.cwpn = Collections.unmodifiableList(Arrays.asList(skzArray));
    }

    public int cqq(String string) {
        for (int i = 0; i < this.cwpn.size(); ++i) {
            if (!((skz)this.cwpn.get((int)i)).cwpo.equals(string)) continue;
            return i;
        }
        return -1;
    }
}

