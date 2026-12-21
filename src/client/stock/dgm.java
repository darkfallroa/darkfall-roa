// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dgm
extends dgk {
    private boolean vpx = false;
    private boolean vpy = false;

    public dgm(int n) {
        super(n, true);
    }

    public boolean afg(SFVector3 sFVector3) {
        assert (this.vsj != null);
        assert (sFVector3 != null);
        float f = Math.abs(this.vsj.distanceLength(sFVector3));
        return f > 6.5f;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4870: {
                this.aaa((gkg)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            case 9989: {
                this.aaa((gud)sFMessageBase);
                break;
            }
            case 9990: {
                this.aaa((gub)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void ceg() {
        assert (this.vsf == SFSessionHandler$States.SESSION_STARTED);
        this.ikr();
    }

    private void ikr() {
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.vpx) {
            this.bah(this.sjl);
        }
        if (this.vpy) {
            this.bah(this.ikl());
        }
        this.sjl = null;
        this.vsj = null;
        this.ikp();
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
        this.sjl = gkg2.sjl;
        this.vsj = gkg2.vsj;
        this.aat(this.ikj().getNodeID(), this.ikm());
    }

    private void aaa(gkp gkp2) {
        SFGUID sFGUID = this.ikl();
        if (!gkp2.aej().equalsObjectSpace(sFGUID)) {
            return;
        }
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.ikr();
    }

    private void aaa(gub gub2) {
        if (this.sjl == null) {
            return;
        }
        if (!this.sjl.equals(gub2.aej())) {
            return;
        }
        this.ikr();
    }

    private void aaa(gud gud2) {
        assert (this.sjl != null);
        assert (this.vsj != null);
        if (!gud2.airk) {
            this.ikr();
            return;
        }
        this.vpy = true;
        gkg gkg2 = (gkg)this.MessageDelegator.aap(4870, this.GUID, this.ikj());
        gkg2.hjo = this.vsd;
        gkg2.sjl = this.sjl;
        gkg2.vsj = this.vsj;
        this.MessageDelegator.abd(gkg2);
    }

    private void bah(SFGUID sFGUID) {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        assert (sFGUID != null);
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, sFGUID);
        this.MessageDelegator.abd(gko2);
    }

    private void aat(int n, SFGUID sFGUID) {
        assert (this.sjl != null);
        assert (n > 0);
        assert (sFGUID != null);
        guc guc2 = (guc)this.MessageDelegator.aap(9988, this.GUID, this.sjl);
        guc2.dcl = n;
        guc2.dgh = sFGUID;
        this.MessageDelegator.abd(guc2);
        this.vpx = true;
    }
}

