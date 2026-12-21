// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.TreeMap;
import spenefett.util.SFSize;

public class af {
    public final bcs aK;
    private final TreeMap aL = new TreeMap();
    private final HashMap aM = new HashMap();

    public af(bcs bcs2) {
        this.aK = bcs2;
    }

    public dhe a(String string, int n2, int n3, boolean bl2) {
        TreeMap treeMap = null;
        TreeMap treeMap2 = null;
        TreeMap<Boolean, dhe> treeMap3 = null;
        dhe dhe2 = null;
        treeMap = (TreeMap)this.aL.get(string);
        if (treeMap == null) {
            treeMap = new TreeMap();
            this.aL.put(string, treeMap);
        }
        if ((treeMap2 = (TreeMap)treeMap.get(n2)) == null) {
            treeMap2 = new TreeMap();
            treeMap.put(n2, treeMap2);
        }
        if ((treeMap3 = (TreeMap<Boolean, dhe>)treeMap2.get(n3)) == null) {
            treeMap3 = new TreeMap<Boolean, dhe>();
            treeMap2.put(n3, treeMap3);
        }
        if ((dhe2 = (dhe)treeMap3.get(bl2)) == null) {
            dhe2 = new dhe(string, n2, n3, bl2);
            treeMap3.put(bl2, dhe2);
        }
        return dhe2;
    }

    public SFSize a(dhe dhe2, char c2) {
        dzv dzv2 = (dzv)this.aM.get(dhe2);
        if (dzv2 == null) {
            dzv2 = new dzv(this, dhe2);
            this.aM.put(dhe2, dzv2);
        }
        return dzv2.b(c2);
    }

    public SFSize b(dhe dhe2, char c2) {
        dhe dhe3 = this.a(dhe2.era, dhe2.erb, dhe2.erc, dhe2.erd);
        return this.a(dhe3, c2);
    }

    public int a(dhe dhe2) {
        dzv dzv2 = (dzv)this.aM.get(dhe2);
        if (dzv2 == null) {
            dzv2 = new dzv(this, dhe2);
            this.aM.put(dhe2, dzv2);
        }
        return dzv2.eNE;
    }

    public int b(dhe dhe2) {
        dhe dhe3 = this.a(dhe2.era, dhe2.erb, dhe2.erc, dhe2.erd);
        return this.a(dhe3);
    }
}

