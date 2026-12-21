// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public final class rif {
    final Map cmyj = new HashMap();
    final Map cmyk = new HashMap();
    final Map cmyl = new HashMap();

    public float exi(int n) {
        String string;
        HashSet<Integer> hashSet = new HashSet<Integer>();
        Integer n2 = n;
        if (this.cmyj.containsKey(n2)) {
            hashSet.add(n2);
        }
        if ((string = rid.exh(n)) != null && this.cmyk.containsKey(string)) {
            hashSet.addAll((Collection)this.cmyk.get(string));
        }
        if (this.cmyl.containsKey(n2)) {
            hashSet.addAll((Collection)this.cmyl.get(n2));
        }
        float f = 0.0f;
        for (Integer n3 : hashSet) {
            f += ((Float)this.cmyj.get(n3)).floatValue();
        }
        return f;
    }
}

