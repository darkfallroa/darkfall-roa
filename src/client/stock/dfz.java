// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dfz
extends dfy {
    public dfz(int n) {
        super(n, false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4868: {
                this.aaa((gkc)sFMessageBase);
                break;
            }
            case 4878: {
                this.aab((gko)sFMessageBase);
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

    private void aaa(gkc gkc2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        if (gkc2.vqx <= 0) {
            return;
        }
        if (gkc2.vqy == null) {
            return;
        }
        if (gkc2.hdd == null) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vqx = gkc2.vqx;
        this.vqy = gkc2.vqy;
        this.hdd = gkc2.hdd;
        this.iji();
    }

    private void aab(gko gko2) {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.iko();
        if (!gko2.aej().equalsObjectSpace(sFGUID)) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        this.vqx = 0;
        this.vqy = null;
        this.hdd = null;
        gko2.aal(this.GUID);
        gko2.bfa(net.bpct);
        this.MessageDelegator.abd(gko2);
        this.ikp();
    }

    private void aaa(gkp gkp2) {
        if (!gkp2.aej().equals(net.bpct)) {
            return;
        }
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.vsf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        gkp2.aal(this.GUID);
        gkp2.bfa(this.iko());
        this.MessageDelegator.abd(gkp2);
    }

    private void iji() {
        assert (this.vsf == SFSessionHandler$States.SESSION_STARTED);
        assert (this.vqx > 0);
        gkc gkc2 = (gkc)this.MessageDelegator.aap(4868, this.GUID, net.bpct);
        gkc2.vqx = this.vqx;
        this.MessageDelegator.abd(gkc2);
    }
}

