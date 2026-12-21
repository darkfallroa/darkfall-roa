// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.util.SFGUID;

public class gyd
extends awl {
    public static final String hNt = "alloc_stats";
    public static final String hNu = "alloc_dump";

    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.bmO.get("nodeid");
        int n2 = 0;
        if (string != null) {
            try {
                n2 = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (n2 == 0) {
            this.cU("Required parameter nodeid missing or invalid");
            return;
        }
        SFGUID sFGUID = new SFGUID(n2, 1800, 2);
        dsw dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), sFGUID);
        dsw2.bmM = this.bmM;
        dsw2.ID = "";
        dsw2.eyn = "";
        dsw2.awP = false;
        this.MessageDelegator.b(dsw2);
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("NodeID", "" + n2);
        treeMap.put("Command", this.bmM);
        treeMap.put("Message", "Sent alloc request");
        this.c(treeMap);
        this.FS();
    }
}

