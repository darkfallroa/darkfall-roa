// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dga
extends dfy {
    private boolean vra = false;

    public dga(int n) {
        super(n, true);
    }

    public boolean afg(SFVector3 sFVector3) {
        assert (this.hdd != null);
        assert (sFVector3 != null);
        if (this.vra && !this.iki().gpr().had().bzl(this.vqx)) {
            return true;
        }
        float f = Math.abs(this.hdd.distanceLength(sFVector3));
        return f > 6.5f;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4868: {
                this.aaa((gkc)sFMessageBase);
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
        assert (this.vsf == SFSessionHandler$States.SESSION_STARTED);
        this.ijj();
    }

    private void ijj() {
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        cdl cdl2 = this.iki().gpr().hag();
        if (cdl2 != null && cdl2.fgb() != null) {
            ((cec)cdl2.fgb()).fqk();
        }
        if (!this.vra) {
            this.ijg();
        }
        this.vqx = 0;
        this.vqy = null;
        this.hdd = null;
        this.vra = false;
        this.ikp();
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
        gkc2.aal(this.GUID);
        gkc2.bfa(this.ikj());
        gkc2.hjo = this.vsd;
        this.MessageDelegator.abd(gkc2);
    }

    private void aaa(gkp gkp2) {
        SFGUID sFGUID = this.ikl();
        if (!gkp2.aej().equalsObjectSpace(sFGUID)) {
            return;
        }
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        if (this.iki().gpr().had().bzl(this.vqx)) {
            this.ijg();
            this.vra = true;
        } else {
            this.ijj();
        }
    }

    private void ijg() {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, this.ikl());
        this.MessageDelegator.abd(gko2);
    }
}

