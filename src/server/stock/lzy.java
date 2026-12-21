// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lzy
extends avo {
    private boolean gXe = false;
    private boolean gXf = false;

    public lzy(int n2) {
        super(n2, true);
    }

    public boolean ai(SFVector3 sFVector3) {
        assert (this.bkT != null);
        assert (sFVector3 != null);
        float f2 = Math.abs(this.bkT.distanceLength(sFVector3));
        return f2 > 6.5f;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4870: {
                this.a((dnz)sFMessageBase);
                break;
            }
            case 4879: {
                this.a((ady)sFMessageBase);
                break;
            }
            case 9989: {
                this.a((akt)sFMessageBase);
                break;
            }
            case 9990: {
                this.a((aij)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void nA() {
        assert (this.dwf == SFSessionHandler$States.SESSION_STARTED);
        this.cuy();
    }

    private void cuy() {
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.gXe) {
            this.eO(this.bkS);
        }
        if (this.gXf) {
            this.eO(this.aba());
        }
        this.bkS = null;
        this.bkT = null;
        this.abc();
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
        this.bkS = dnz2.bkS;
        this.bkT = dnz2.bkT;
        this.i(this.BN().getNodeID(), this.ry());
    }

    private void a(ady ady2) {
        SFGUID sFGUID = this.aba();
        if (!ady2.cC().equalsObjectSpace(sFGUID)) {
            return;
        }
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.cuy();
    }

    private void a(aij aij2) {
        if (this.bkS == null) {
            return;
        }
        if (!this.bkS.equals(aij2.cC())) {
            return;
        }
        this.cuy();
    }

    private void a(akt akt2) {
        assert (this.bkS != null);
        assert (this.bkT != null);
        if (!akt2.aEY) {
            this.cuy();
            return;
        }
        this.gXf = true;
        dnz dnz2 = (dnz)this.MessageDelegator.a(4870, this.GUID, this.BN());
        dnz2.hQ = this.hQ;
        dnz2.bkS = this.bkS;
        dnz2.bkT = this.bkT;
        this.MessageDelegator.w(dnz2);
    }

    private void eO(SFGUID sFGUID) {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        assert (sFGUID != null);
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, sFGUID);
        this.MessageDelegator.w(ixw2);
    }

    private void i(int n2, SFGUID sFGUID) {
        assert (this.bkS != null);
        assert (n2 > 0);
        assert (sFGUID != null);
        hxd hxd2 = (hxd)this.MessageDelegator.a(9988, this.GUID, this.bkS);
        hxd2.ano = n2;
        hxd2.my = sFGUID;
        this.MessageDelegator.w(hxd2);
        this.gXe = true;
    }
}

