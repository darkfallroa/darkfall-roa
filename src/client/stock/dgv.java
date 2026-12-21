// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dgv
extends dgt {
    public dgv(int n) {
        super(n, true);
    }

    public boolean afg(SFVector3 sFVector3) {
        assert (this.gkx != null);
        assert (sFVector3 != null);
        float f = Math.abs(this.gkx.distanceLength(sFVector3));
        return f > 6.5f;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4872: {
                this.aaa((gki)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            case 11781: {
                this.aab((fun)sFMessageBase);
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
        this.ilk();
    }

    private void ilk() {
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.vtn) {
            assert (this.nwj != null);
            cdl cdl2 = this.iki().gpr().hag();
            if (cdl2 != null && cdl2.fgb() != null) {
                cdx cdx2 = (cdx)cdl2.fgb();
                cdx2.asz(this.nwj);
            }
        }
        this.bah(this.ikl());
        this.bah(this.vtm);
        this.vtm = null;
        this.gkx = null;
        this.vtn = false;
        this.nwj = null;
        this.ikp();
    }

    private void aaa(gki gki2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        if (gki2.vtm == null) {
            return;
        }
        if (gki2.gkx == null) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vtm = gki2.vtm;
        this.gkx = gki2.gkx;
        this.vtn = gki2.vtn;
        if (this.vtn) {
            this.nwj = this.MessageDelegator.kbu();
            cdx cdx2 = (cdx)this.iki().gpr().hag().fgb();
            cdx2.asy(this.nwj);
        }
        gki2.aal(this.GUID);
        gki2.bfa(this.ikj());
        gki2.hjo = this.vsd;
        gki2.nwj = this.nwj;
        this.MessageDelegator.abd(gki2);
        this.aea(this.ikj().getNodeID(), this.ikm().getObjectSpaceGUID());
    }

    private void aaa(gkp gkp2) {
        SFGUID sFGUID = this.ikl();
        if (!gkp2.aej().equalsObjectSpace(sFGUID) && gkp2.aej().getNodeID() > 1023) {
            return;
        }
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.ilk();
    }

    private void aab(fun fun2) {
        if (!roc.fgs(fun2.yzq)) {
            nhv.aav(5, "SFVendorSessionHandlerServer", "handleSlayerNpcRequest() transaction " + fun2.yzq + " from " + String.valueOf(fun2.aej()) + " is not one this handler runs.");
            return;
        }
        if (this.vsf != SFSessionHandler$States.SESSION_STARTED) {
            nhv.aav(3, "SFVendorSessionHandlerServer", "handleSlayerNpcRequest() transaction " + fun2.yzq + " arrived after the vendor session closed - dropped.");
            return;
        }
        roc.aaa(((cux)this.iki().gpr()).bes(), fun2);
    }

    private void aea(int n, int n2) {
        assert (this.vtm != null);
        assert (n > 0);
        ftk ftk2 = (ftk)this.MessageDelegator.aap(11777, this.GUID, this.vtm);
        ftk2.dcl = n;
        this.MessageDelegator.abd(ftk2);
    }

    private void bah(SFGUID sFGUID) {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        assert (sFGUID != null);
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, sFGUID);
        this.MessageDelegator.abd(gko2);
    }
}

