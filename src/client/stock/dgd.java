// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dgd
extends dgb {
    dgd(int n) {
        super(n, true);
    }

    public boolean afg(SFVector3 sFVector3) {
        if (this.vre == null || sFVector3 == null) {
            nhv.aav(5, "SFMarketSessionHandlerServer", "isTooFarAway() MarketPosition=" + String.valueOf(this.vre) + " position=" + String.valueOf(sFVector3));
            return true;
        }
        float f = Math.abs(this.vre.distanceLength(sFVector3));
        float f2 = 6.5f;
        dmn dmn2 = (dmn)SFGamelogicInfo.seg().get(SFResourceConstants.utl);
        if (dmn2 != null) {
            f2 = dmn2.xov;
        }
        return f > f2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4881: {
                this.aaa((gkd)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void ceg() {
        this.ijn();
    }

    private void ijn() {
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        this.ijg();
        this.vre = null;
        this.vrc = null;
        this.vrd = null;
        this.ikp();
    }

    private void aaa(gkd gkd2) {
        if (gkd2.vre == null) {
            nhv.aav(5, "SFMarketSessionHandlerServer", "handleSessionBeginMarketMessage() Market position is null");
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vre = gkd2.vre;
        gkd2.aal(this.GUID);
        gkd2.bfa(this.ikj());
        gkd2.hjo = this.vsd;
        this.MessageDelegator.abd(gkd2);
    }

    private void aaa(gkp gkp2) {
        SFGUID sFGUID = this.ikl();
        if (!gkp2.aej().equals(sFGUID)) {
            return;
        }
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.ijn();
    }

    private void ijg() {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, this.ikl());
        this.MessageDelegator.abd(gko2);
    }
}

