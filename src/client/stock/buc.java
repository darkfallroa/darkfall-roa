// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class buc
extends bte {
    public static final String ncd = "print_objects";
    DecimalFormat nce;

    @Override
    public void initialize() {
        super.initialize();
        if (!this.jqk.equalsIgnoreCase(ncd)) {
            this.akq("Command [" + this.jqk + "] not valid. Should be: print_objects");
            return;
        }
        String string = (String)this.naq.get("node");
        if (string == null) {
            this.akq("Required parameters: node");
            return;
        }
        int n = 0;
        try {
            n = Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("Node'" + string + "' is not valid.");
            return;
        }
        if (n < 300 && n > 399) {
            this.akq("Node'" + string + "' is not a valid GameLogicServerNode.");
            return;
        }
        SFGUID sFGUID = net.acu(net.dlr, n);
        gxi gxi2 = (gxi)this.MessageDelegator.aap(11083, this.GUID, sFGUID);
        this.MessageDelegator.abc(gxi2);
        this.nce = new DecimalFormat("####");
        this.nce.setMinimumIntegerDigits(4);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.akq("Could not reach the LoginManager");
                break;
            }
            case 11084: {
                gxj gxj2 = (gxj)sFMessageBase;
                Map map2 = ner.rzk();
                map2.put("NodeID", "" + sFMessageBase.aej().getNodeID());
                map2.put(gxj2.akay, gxj2.aaob + " :: " + gxj2.ajcn);
                this.aal(map2);
                if (!gxj2.akax) break;
                this.ezk();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.log() == 270) {
            int n = ((lzy)sFMiddlewareMessage).acon.getNodeID();
            this.akq("Node [" + n + "] is not a valid GameLogicServerNode.");
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }
}

