// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGameTime;

public class cix
extends awl {
    private double brB = 0.0;

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
        if (this.bmM.equalsIgnoreCase("loginreq_set")) {
            String string = (String)this.bmO.get("level");
            if (string == null) {
                this.cU("Required parameter level missing: must be player, gm, gm15 or admin");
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
                this.cU("Required parameter level incorrect: must be player, gm, gm15 or admin");
                return;
            }
            dsw dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), bvd.cUB);
            dsw2.bmM = "setloginreq";
            dsw2.ID = "";
            dsw2.eyn = string;
            dsw2.awP = true;
            this.MessageDelegator.b(dsw2);
        } else if (this.bmM.equalsIgnoreCase("loginreq_query")) {
            dsw dsw3 = (dsw)this.MessageDelegator.b(273, this.getGUID(), bvd.cUB);
            dsw3.bmM = "queryloginreq";
            dsw3.ID = "";
            dsw3.eyn = "";
            dsw3.awP = true;
            this.MessageDelegator.b(dsw3);
        }
    }

    private void a(dpc dpc2) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("NodeID", "" + dpc2.cC().getNodeID());
        treeMap.put("Status", dpc2.eyo);
        this.c(treeMap);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 274: {
                this.a((dpc)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.brB < 1.0) {
            this.brB = sFGameTime.TotalTime + 3.0;
        } else if (sFGameTime.TotalTime > this.brB) {
            this.FS();
        }
    }
}

