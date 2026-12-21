// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class jdt
extends esw {
    public static final int jwI = 0;
    public static final int jwJ = 1;
    public static final int jwK = 2;
    public static final int jwL = 3;
    final jis gT;

    public jdt(jis jis2) {
        this.gT = jis2;
    }

    public void bOL() {
        String string = "Call handleExpiredCharacter(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + ")";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void j(ekn ekn2) {
        int n2 = ekn2.aDP().getErrorCode();
        if (n2 == 0) {
            this.gT.Fk(0);
        } else {
            this.gT.Fk(1);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.j((ekn)sFMiddlewareMessage);
                break;
            }
            case 270: {
                dkh.c(5, "SFPersistentSessionDBDeleteHandler", "receiveMiddlewareMessage() ERROR DELIVERING MESSAGE!");
                this.gT.Fk(2);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }
}

