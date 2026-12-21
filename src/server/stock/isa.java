// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class isa
extends dxg {
    public isa(int n2) {
        super(n2, false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4868: {
                this.a((dim)sFMessageBase);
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
        this.bIK();
    }

    private void b(ixw ixw2) {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.abb();
        if (!ixw2.cC().equalsObjectSpace(sFGUID)) {
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        this.eso = 0;
        this.esp = null;
        this.ako = null;
        ixw2.l(this.GUID);
        ixw2.hD(bvd.cXH);
        this.MessageDelegator.w(ixw2);
        this.abc();
    }

    private void a(ady ady2) {
        if (!ady2.cC().equals(bvd.cXH)) {
            return;
        }
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.dwf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        ady2.l(this.GUID);
        ady2.hD(this.abb());
        this.MessageDelegator.w(ady2);
    }

    private void bIK() {
        assert (this.dwf == SFSessionHandler$States.SESSION_STARTED);
        assert (this.eso > 0);
        dim dim2 = (dim)this.MessageDelegator.a(4868, this.GUID, bvd.cXH);
        dim2.eso = this.eso;
        this.MessageDelegator.w(dim2);
    }
}

