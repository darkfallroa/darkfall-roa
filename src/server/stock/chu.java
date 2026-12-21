// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class chu
extends dxg {
    private boolean dFv = false;

    public chu(int n2) {
        super(n2, true);
    }

    public boolean ai(SFVector3 sFVector3) {
        assert (this.ako != null);
        assert (sFVector3 != null);
        if (this.dFv && !this.aaZ().vK().aty().Gq(this.eso)) {
            return true;
        }
        float f2 = Math.abs(this.ako.distanceLength(sFVector3));
        return f2 > 6.5f;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4868: {
                this.a((dim)sFMessageBase);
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
    public void nA() {
        assert (this.dwf == SFSessionHandler$States.SESSION_STARTED);
        this.aee();
    }

    private void aee() {
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        exn exn2 = this.aaZ().vK().eR();
        if (exn2 != null && exn2.rK() != null) {
            ((gxu)exn2.rK()).blx();
        }
        if (!this.dFv) {
            this.aef();
        }
        this.eso = 0;
        this.esp = null;
        this.ako = null;
        this.dFv = false;
        this.abc();
    }

    private void a(dim dim2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        if (dim2.eso <= 0) {
            return;
        }
        if (dim2.esp == null) {
            return;
        }
        if (dim2.ako == null) {
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.eso = dim2.eso;
        this.esp = dim2.esp;
        this.ako = dim2.ako;
        dim2.l(this.GUID);
        dim2.hD(this.BN());
        dim2.hQ = this.hQ;
        this.MessageDelegator.w(dim2);
    }

    private void a(ady ady2) {
        SFGUID sFGUID = this.aba();
        if (!ady2.cC().equalsObjectSpace(sFGUID)) {
            return;
        }
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        if (this.aaZ().vK().aty().Gq(this.eso)) {
            this.aef();
            this.dFv = true;
        } else {
            this.aee();
        }
    }

    private void aef() {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, this.aba());
        this.MessageDelegator.w(ixw2);
    }
}

