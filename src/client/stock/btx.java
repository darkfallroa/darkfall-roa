// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGameTime;

public class btx
extends bte {
    private double nbm = 0.0;

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
        if (this.jqk.equalsIgnoreCase("loginreq_set")) {
            String string = (String)this.naq.get("level");
            if (string == null) {
                this.akq("Required parameter level missing: must be player, gm, gm15 or admin");
                return;
            }
            if (string.equalsIgnoreCase("player")) {
                string = "player";
            } else if (string.equalsIgnoreCase("gm")) {
                string = "gm";
            } else if (string.equalsIgnoreCase("gm15")) {
                string = "gm15";
            } else if (string.equalsIgnoreCase("admin")) {
                string = "admin";
            } else {
                this.akq("Required parameter level incorrect: must be player, gm, gm15 or admin");
                return;
            }
            lzn lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), net.bovr);
            lzn2.jqk = "setloginreq";
            lzn2.acme = "";
            lzn2.bitu = string;
            lzn2.ajnu = true;
            this.MessageDelegator.aab(lzn2);
        } else if (this.jqk.equalsIgnoreCase("loginreq_query")) {
            lzn lzn3 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), net.bovr);
            lzn3.jqk = "queryloginreq";
            lzn3.acme = "";
            lzn3.bitu = "";
            lzn3.ajnu = true;
            this.MessageDelegator.aab(lzn3);
        }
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

