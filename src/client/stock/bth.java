// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.util.SFGUID;

public class bth
extends bte {
    public static final String nat = "alloc_stats";
    public static final String nau = "alloc_dump";

    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.naq.get("nodeid");
        int n = 0;
        if (string != null) {
            try {
                n = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (n == 0) {
            this.akq("Required parameter nodeid missing or invalid");
            return;
        }
        SFGUID sFGUID = new SFGUID(n, 1800, 2);
        lzn lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), sFGUID);
        lzn2.jqk = this.jqk;
        lzn2.acme = "";
        lzn2.bitu = "";
        lzn2.ajnu = false;
        this.MessageDelegator.aab(lzn2);
        TreeMap treeMap = ner.rzt();
        treeMap.put("NodeID", "" + n);
        treeMap.put("Command", this.jqk);
        treeMap.put("Message", "Sent alloc request");
        this.aal(treeMap);
        this.ezk();
    }
}

