// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class jdz {
    protected Map eNF = kvs.cgz();
    protected dkh Ua = dkh.aqz();

    protected void initialize() {
    }

    public void a(Integer n2, Object object) {
        if (object != null) {
            if (this.eNF.containsKey(n2)) {
                List list = (List)this.eNF.get(n2);
                list.add(object);
            } else {
                ArrayList arrayList = kvs.cgy();
                arrayList.add(object);
                this.eNF.put(n2, arrayList);
            }
        }
    }

    public Object k(Integer n2) {
        Object var2_2 = null;
        List list = (List)this.eNF.get(n2);
        if (list != null && list.size() > 0) {
            var2_2 = list.get(0);
        }
        return var2_2;
    }

    protected void pn(String string) {
    }
}

