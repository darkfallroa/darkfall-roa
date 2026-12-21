// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGameTime;

public class lhf
extends awl {
    private double brB = 0.0;

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
        String string = (String)this.bmO.get("message");
        if (string == null) {
            this.cU("Required parameter 'message' missing");
            return;
        }
        dsw dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), bvd.cUB);
        dsw2.bmM = "disconnectclients";
        dsw2.ID = "";
        dsw2.eyn = string;
        dsw2.awP = true;
        this.MessageDelegator.b(dsw2);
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

    private void a(dpc dpc2) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("Success", "All non-admin clients disconnected");
        this.c(treeMap);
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

