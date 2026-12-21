// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ljf
extends izo
implements lct {
    private ifc llv = null;

    public ljf(int n2) {
        super(n2, false);
    }

    public final ifc cmC() {
        return this.llv;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.llv == null || this.llv.bhC() == null) {
            return;
        }
        if (!((lht)this.llv.bhC()).aOg()) {
            return;
        }
        lht lht2 = (lht)this.llv.bhC();
        if (this.jqN) {
            if (!this.aaZ().vK().eR().rK().ccW().fn(this.aI)) {
                return;
            }
            lht2.mH(this.aI);
        }
        if (((lht)this.llv.bhC()).clL()) {
            lht2.mG(this.GUID);
        } else {
            ady ady2 = (ady)this.MessageDelegator.a(4879, this.getGUID(), this.getGUID());
            this.receiveMessage(ady2);
        }
        this.Active = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4872: {
                this.a((leg)sFMessageBase);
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
        assert (this.drH.equals(sFGUID));
        this.llv = (ifc)this.br(sFGUID);
        this.Active = true;
    }

    private void a(leg leg2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        if (leg2.drH == null) {
            return;
        }
        if (leg2.jqM == null) {
            return;
        }
        if (leg2.jqN && leg2.aI == null) {
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.drH = bvd.i(leg2.drH, this.GUID.getNodeID());
        this.jqM = leg2.jqM;
        this.jqN = leg2.jqN;
        if (leg2.aI != null) {
            this.aI = bvd.i(leg2.aI, this.GUID.getNodeID());
        }
        this.dY(this.drH);
    }

    private void b(ixw ixw2) {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.abb();
        if (!ixw2.cC().equalsObjectSpace(sFGUID)) {
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.llv != null) {
            ixw2.l(this.GUID);
            ixw2.hD(this.drH);
            this.MessageDelegator.w(ixw2);
        }
        this.drH = null;
        this.jqM = null;
        this.jqN = false;
        this.aI = null;
        this.llv = null;
        this.abc();
    }

    private void a(ady ady2) {
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.dwf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        ady2.l(this.GUID);
        ady2.hD(this.abb());
        this.MessageDelegator.w(ady2);
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, this.drH);
        this.MessageDelegator.w(ixw2);
        this.llv = null;
    }
}

