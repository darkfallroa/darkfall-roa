// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;

public class buy
extends bte {
    @Override
    public void initialize() {
        super.initialize();
        int n = -1;
        String string = (String)this.naq.get("tier");
        if (string != null) {
            try {
                int n2 = Integer.parseInt(string.trim());
                if (n2 >= 0 && n2 <= 2) {
                    n = n2;
                }
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        got got2 = (got)this.MessageDelegator.aap(6170, this.getGUID(), net.bozo);
        got2.ziw = n;
        this.MessageDelegator.abc(got2);
        TreeMap treeMap = ner.rzt();
        treeMap.put("Triggered", n >= 0 ? "tier " + n : "random");
        this.aal(treeMap);
        this.ezk();
    }
}

