// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class gkp
extends avo
implements lct {
    private glc hqG = null;

    public gkp(int n2) {
        super(n2, false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.hqG != null) {
            if (this.hqG.bfz()) {
                this.hqG.bfA();
            }
            if (this.hqG.aOg()) {
                this.hqG.hT(this.GUID);
                this.Active = false;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4870: {
                this.a((dnz)sFMessageBase);
                break;
            }
            case 4878: {
                this.b((ixw)sFMessageBase);
                break;
            }
            case 4879: {
                this.a((ady)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void dX(SFGUID sFGUID) {
        assert (this.bkS.equals(sFGUID));
        this.hqG = (glc)this.br(sFGUID);
        this.Active = true;
    }

    private void a(dnz dnz2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        if (dnz2.bkS == null) {
            return;
        }
        if (dnz2.bkT == null) {
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.bkS = bvd.i(dnz2.bkS, this.GUID.getNodeID());
        this.bkT = dnz2.bkT;
        this.dY(this.bkS);
    }

    private void b(ixw ixw2) {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.abb();
        if (!ixw2.cC().equalsObjectSpace(sFGUID)) {
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.hqG != null) {
            ixw2.l(this.GUID);
            ixw2.hD(this.bkS);
            this.MessageDelegator.w(ixw2);
        }
        this.bkS = null;
        this.bkT = null;
        this.hqG = null;
        this.abc();
    }

    private void a(ady ady2) {
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        if (!ady2.cC().equals(this.bkS)) {
            return;
        }
        this.dwf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        ady2.l(this.GUID);
        ady2.hD(this.abb());
        this.MessageDelegator.w(ady2);
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, this.bkS);
        this.MessageDelegator.w(ixw2);
        this.hqG = null;
    }
}

