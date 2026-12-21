// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public final class smq {
    final String cxhp;
    final String cxhq;
    final smq cxhr;
    final List cxhs = new ArrayList();

    public smq(String string, String string2, smq smq2) {
        this.cxhp = string;
        this.cxhq = string2;
        this.cxhr = smq2;
    }

    boolean crx(String string) {
        smq smq2 = this;
        while (smq2 != null) {
            if (smq2.cxhp.equalsIgnoreCase(string)) {
                return true;
            }
            smq2 = smq2.cxhr;
        }
        return false;
    }
}

