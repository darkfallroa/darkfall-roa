// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;

public class jil
extends awl {
    @Override
    public void initialize() {
        String string = (String)this.bmO.get("type");
        if (string == null) {
            this.cU("Needs type param with value player,ai,spawn,mount,warhulk,ship,cannon,vendor");
            return;
        }
        string = string.toLowerCase();
        Map map2 = null;
        if (string.equals("player")) {
            map2 = this.bmK.agj().cfe();
        } else if (string.equals("ai")) {
            map2 = this.bmK.agj().cff();
        } else if (string.equals("spawn")) {
            map2 = this.bmK.agj().cfg();
        } else if (string.equals("mount")) {
            map2 = this.bmK.agj().cfj();
        } else if (string.equals("warhulk")) {
            map2 = this.bmK.agj().cfh();
        } else if (string.equals("ship")) {
            map2 = this.bmK.agj().cfi();
        } else if (string.equals("cannon")) {
            map2 = this.bmK.agj().cfk();
        } else if (string.equals("vendor")) {
            map2 = this.bmK.agj().cfl();
        } else {
            this.cU("Needs type param with value player,ai,spawn,mount,warhulk,ship,cannon,vendor");
            return;
        }
        if (map2 == null) {
            this.cU("Needs type param with value player,ai,spawn,mount,warhulk,ship,cannon,vendor");
            return;
        }
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("NODETYPE", string);
        for (Map.Entry entry : map2.entrySet()) {
            treeMap.put("Node: " + entry.getKey() + " PersistentNodeCount: ", "" + ((hra)entry.getValue()).ivi);
            treeMap.put("Node: " + entry.getKey() + " CurrentNodeCount: ", "" + ((hra)entry.getValue()).ivj);
        }
        this.c(treeMap);
        this.FS();
    }
}

