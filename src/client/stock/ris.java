// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGameTime;

public class ris
extends bte {
    private double nbm = 0.0;

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void initialize() {
        String string;
        Object object;
        super.initialize();
        this.Active = true;
        if (this.jqk.equalsIgnoreCase("eac_enforce_set")) {
            object = (String)this.naq.get("enabled");
            if ("true".equalsIgnoreCase((String)object)) {
                string = "on";
            } else {
                if (!"false".equalsIgnoreCase((String)object)) {
                    this.akq("Required parameter enabled missing or incorrect: must be true or false");
                    return;
                }
                string = "off";
            }
        } else {
            if (!this.jqk.equalsIgnoreCase("eac_enforce_query")) {
                this.akq("Unknown command " + this.jqk);
                return;
            }
            string = "query";
        }
        object = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), net.bovr);
        ((lzn)object).jqk = "eacenforce";
        ((lzn)object).acme = "";
        ((lzn)object).bitu = string;
        ((lzn)object).ajnu = true;
        this.MessageDelegator.aab((SFMiddlewareMessage)object);
    }

    private void aaa(lzo lzo2) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("NodeID", "" + lzo2.aej().getNodeID());
        treeMap.put("Status", lzo2.bitv);
        this.aal(treeMap);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 274: {
                this.aaa((lzo)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.nbm < 1.0) {
            this.nbm = sFGameTime.TotalTime + 3.0;
        } else if (sFGameTime.TotalTime > this.nbm) {
            this.ezk();
        }
    }
}

