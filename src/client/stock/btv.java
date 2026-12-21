// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;

public class btv
extends bte {
    @Override
    public void initialize() {
        String string = (String)this.naq.get("type");
        if (string == null) {
            this.akq("Needs type param with value player,ai,spawn,mount,warhulk,ship,cannon,vendor");
            return;
        }
        string = string.toLowerCase();
        Map map2 = null;
        if (string.equals("player")) {
            map2 = this.nan.ash().ezb();
        } else if (string.equals("ai")) {
            map2 = this.nan.ash().ezc();
        } else if (string.equals("spawn")) {
            map2 = this.nan.ash().ezd();
        } else if (string.equals("mount")) {
            map2 = this.nan.ash().ezg();
        } else if (string.equals("warhulk")) {
            map2 = this.nan.ash().eze();
        } else if (string.equals("ship")) {
            map2 = this.nan.ash().ezf();
        } else if (string.equals("cannon")) {
            map2 = this.nan.ash().ezh();
        } else if (string.equals("vendor")) {
            map2 = this.nan.ash().ezi();
        } else {
            this.akq("Needs type param with value player,ai,spawn,mount,warhulk,ship,cannon,vendor");
            return;
        }
        if (map2 == null) {
            this.akq("Needs type param with value player,ai,spawn,mount,warhulk,ship,cannon,vendor");
            return;
        }
        TreeMap treeMap = ner.rzt();
        treeMap.put("NODETYPE", string);
        for (Map.Entry entry : map2.entrySet()) {
            treeMap.put("Node: " + String.valueOf(entry.getKey()) + " PersistentNodeCount: ", "" + ((btb)entry.getValue()).mxd);
            treeMap.put("Node: " + String.valueOf(entry.getKey()) + " CurrentNodeCount: ", "" + ((btb)entry.getValue()).mxe);
        }
        this.aal(treeMap);
        this.ezk();
    }
}

