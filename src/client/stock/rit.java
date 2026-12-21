// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.worldevent.SFWorldEventTier;

public class rit
extends bte {
    @Override
    public void initialize() {
        super.initialize();
        TreeMap treeMap = ner.rzt();
        String string = (String)this.naq.get("name");
        String string2 = (String)this.naq.get("enabled");
        if (string == null || string2 == null) {
            treeMap.put("Error", "Required params: name (LESSER|STANDARD|COLOSSAL), enabled (true|false)");
            this.aal(treeMap);
            this.ezk();
            return;
        }
        SFWorldEventTier sFWorldEventTier = SFWorldEventTier.fromString(string.trim());
        if (sFWorldEventTier == null) {
            treeMap.put("Error", "Unknown tier '" + string + "' (expected LESSER, STANDARD or COLOSSAL)");
            this.aal(treeMap);
            this.ezk();
            return;
        }
        String string3 = string2.trim();
        if (!string3.equalsIgnoreCase("true") && !string3.equalsIgnoreCase("false")) {
            treeMap.put("Error", "enabled must be true or false, got '" + string2 + "'");
            this.aal(treeMap);
            this.ezk();
            return;
        }
        boolean bl = string3.equalsIgnoreCase("true");
        got got2 = (got)this.MessageDelegator.aap(6170, this.getGUID(), net.bozo);
        got2.ziw = sFWorldEventTier.ordinal();
        got2.cqyn = bl ? 1 : 0;
        this.MessageDelegator.abc(got2);
        treeMap.put("Tier", sFWorldEventTier.name());
        treeMap.put("Enabled", Boolean.toString(bl));
        this.aal(treeMap);
        this.ezk();
    }
}

