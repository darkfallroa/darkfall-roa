// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;

public class aip
extends cgf {
    public static final int dqe = 0;
    public static final int dqf = 1;
    public static final int dqg = 2;
    public static final int dqh = 3;
    final aiq dqi;

    public aip(aiq aiq2) {
        this.dqi = aiq2;
    }

    public void auu() {
        String string = "Call handleExpiredCharacter(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dqi.getGUID().getObjectSpaceGUID() + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aah(man man2) {
        int n = man2.qrc().lrj();
        if (n == 0) {
            this.dqi.agc(0);
        } else {
            this.dqi.agc(1);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aah((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                nhv.aav(5, "SFPersistentSessionDBDeleteHandler", "receiveMiddlewareMessage() ERROR DELIVERING MESSAGE!");
                this.dqi.agc(2);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }
}

