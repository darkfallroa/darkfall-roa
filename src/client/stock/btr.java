// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGameTime;

public class btr
extends bte {
    private double nbm = 0.0;

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
        String string = (String)this.naq.get("message");
        if (string == null) {
            this.akq("Required parameter 'message' missing");
            return;
        }
        lzn lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), net.bovr);
        lzn2.jqk = "disconnectclients";
        lzn2.acme = "";
        lzn2.bitu = string;
        lzn2.ajnu = true;
        this.MessageDelegator.aab(lzn2);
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

    private void aaa(lzo lzo2) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("Success", "All non-admin clients disconnected");
        this.aal(treeMap);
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

