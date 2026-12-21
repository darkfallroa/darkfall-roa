// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;

public class cee
extends cdc {
    public cee() {
        super(0);
    }

    @Override
    protected final void aab(asq[] asqArray) {
        int n;
        assert (asqArray != null);
        List list = null;
        int n2 = asqArray.length;
        for (n = 0; n < n2; ++n) {
            if (asqArray[n] == null) continue;
            if (asqArray[n].dhv < 160) {
                super.aaa(asqArray[n]);
                continue;
            }
            if (asqArray[n] instanceof ato) {
                ato ato2 = (ato)asqArray[n];
                if ((ato2.goz & 4) > 0) {
                    if (list == null) {
                        list = ner.dwb(5);
                    }
                    list.add(ato2);
                    continue;
                }
                this.aaa(asqArray[n]);
                continue;
            }
            this.aaa(asqArray[n]);
        }
        if (list != null) {
            Collections.reverse(list);
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                this.aaa((asq)list.get(n));
            }
        }
    }
}

