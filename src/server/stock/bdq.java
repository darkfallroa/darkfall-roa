// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;

public class bdq
extends fxn {
    public bdq() {
        super(0);
    }

    @Override
    protected final void c(enm[] enmArray) {
        int n2;
        assert (enmArray != null);
        List list = null;
        int n3 = enmArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            if (enmArray[n2] == null) continue;
            if (enmArray[n2].tj < 160) {
                super.b(enmArray[n2]);
                continue;
            }
            if (enmArray[n2] instanceof gpo) {
                gpo gpo2 = (gpo)enmArray[n2];
                if ((gpo2.aGI & 4) > 0) {
                    if (list == null) {
                        list = kvs.Il(5);
                    }
                    list.add(gpo2);
                    continue;
                }
                this.b(enmArray[n2]);
                continue;
            }
            this.b(enmArray[n2]);
        }
        if (list != null) {
            Collections.reverse(list);
            n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                this.b((enm)list.get(n2));
            }
        }
    }
}

