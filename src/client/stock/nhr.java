// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class nhr {
    protected Map alkl = ner.rzk();
    protected nhv ajf = nhv.sgx();

    protected void initialize() {
    }

    public void aaa(Integer n, Object object) {
        if (object != null) {
            if (this.alkl.containsKey(n)) {
                List list = (List)this.alkl.get(n);
                list.add(object);
            } else {
                ArrayList arrayList = ner.rzj();
                arrayList.add(object);
                this.alkl.put(n, arrayList);
            }
        }
    }

    public Object aaz(Integer n) {
        Object var2_2 = null;
        List list = (List)this.alkl.get(n);
        if (list != null && list.size() > 0) {
            var2_2 = list.get(0);
        }
        return var2_2;
    }

    protected void bri(String string) {
    }
}

