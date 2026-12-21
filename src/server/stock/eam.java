// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class eam
extends awl {
    public static final String qq = "print_objects";
    DecimalFormat fbS;

    @Override
    public void initialize() {
        super.initialize();
        if (!this.bmM.equalsIgnoreCase(qq)) {
            this.cU("Command [" + this.bmM + "] not valid. Should be: " + qq);
            return;
        }
        String string = (String)this.bmO.get("node");
        if (string == null) {
            this.cU("Required parameters: node");
            return;
        }
        int n2 = 0;
        try {
            n2 = Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("Node'" + string + "' is not valid.");
            return;
        }
        if (n2 < 300 && n2 > 399) {
            this.cU("Node'" + string + "' is not a valid GameLogicServerNode.");
            return;
        }
        SFGUID sFGUID = bvd.i(bvd.cVV, n2);
        kai kai2 = (kai)this.MessageDelegator.a(11083, this.GUID, sFGUID);
        this.MessageDelegator.d(kai2);
        this.fbS = new DecimalFormat("####");
        this.fbS.setMinimumIntegerDigits(4);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.cU("Could not reach the LoginManager");
                break;
            }
            case 11084: {
                jlk jlk2 = (jlk)sFMessageBase;
                Map map2 = kvs.cgz();
                map2.put("NodeID", "" + sFMessageBase.cC().getNodeID());
                map2.put(jlk2.jJO, jlk2.Te + " :: " + jlk2.jJP);
                this.c(map2);
                if (!jlk2.jJN) break;
                this.FS();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.getMessageType() == 270) {
            int n2 = ((dky)sFMiddlewareMessage).euc.getNodeID();
            this.cU("Node [" + n2 + "] is not a valid GameLogicServerNode.");
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }
}

