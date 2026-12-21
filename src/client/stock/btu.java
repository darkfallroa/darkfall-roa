// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;

public class btu
extends bte {
    @Override
    public void initialize() {
        super.initialize();
        TreeMap treeMap = ner.rzt();
        int n = 1;
        for (String string : this.nan.ezw()) {
            if (this.nan.akv(string).ordinal() > this.nap.ordinal()) continue;
            treeMap.put("Command" + n, string);
            ++n;
        }
        this.aal(treeMap);
        this.ezk();
    }
}

