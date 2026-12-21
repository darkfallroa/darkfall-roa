// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;

public class eeu
extends awl {
    @Override
    public void initialize() {
        super.initialize();
        TreeMap treeMap = kvs.cgJ();
        int n2 = 1;
        for (String string : this.bmK.btJ()) {
            if (this.bmK.me(string).ordinal() > this.bmN.ordinal()) continue;
            treeMap.put("Command" + n2, string);
            ++n2;
        }
        this.c(treeMap);
        this.FS();
    }
}

