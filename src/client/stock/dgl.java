// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dgl
extends dgk
implements cgj {
    private cxe vsk = null;

    public dgl(int n) {
        super(n, false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vsk != null) {
            if (this.vsk.hni()) {
                this.vsk.hnj();
            }
            if (this.vsk.ffv()) {
                this.vsk.axw(this.GUID);
                this.Active = false;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4870: {
                this.aaa((gkg)sFMessageBase);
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

    @Override
    public void bag(SFGUID sFGUID) {
        assert (this.sjl.equals(sFGUID));
        this.vsk = (cxe)this.bap(sFGUID);
        this.Active = true;
    }

    private void aaa(gkg gkg2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        if (gkg2.sjl == null) {
            return;
        }
        if (gkg2.vsj == null) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.sjl = net.acu(gkg2.sjl, this.GUID.getNodeID());
        this.vsj = gkg2.vsj;
        this.baq(this.sjl);
    }

    private void aab(gko gko2) {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.iko();
        if (!gko2.aej().equalsObjectSpace(sFGUID)) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.vsk != null) {
            gko2.aal(this.GUID);
            gko2.bfa(this.sjl);
            this.MessageDelegator.abd(gko2);
        }
        this.sjl = null;
        this.vsj = null;
        this.vsk = null;
        this.ikp();
    }

    private void aaa(gkp gkp2) {
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        if (!gkp2.aej().equals(this.sjl)) {
            return;
        }
        this.vsf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        gkp2.aal(this.GUID);
        gkp2.bfa(this.iko());
        this.MessageDelegator.abd(gkp2);
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, this.sjl);
        this.MessageDelegator.abd(gko2);
        this.vsk = null;
    }
}

