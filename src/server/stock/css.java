// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class css
extends izo {
    public css(int n2) {
        super(n2, true);
    }

    public boolean ai(SFVector3 sFVector3) {
        assert (this.jqM != null);
        assert (sFVector3 != null);
        float f2 = Math.abs(this.jqM.distanceLength(sFVector3));
        return f2 > 6.5f;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4872: {
                this.a((leg)sFMessageBase);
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
        this.ajs();
    }

    private void ajs() {
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.jqN) {
            assert (this.aI != null);
            exn exn2 = this.aaZ().vK().eR();
            if (exn2 != null && exn2.rK() != null) {
                jua jua2 = (jua)exn2.rK();
                jua2.lt(this.aI);
            }
        }
        this.eO(this.aba());
        this.eO(this.drH);
        this.drH = null;
        this.jqM = null;
        this.jqN = false;
        this.aI = null;
        this.abc();
    }

    private void a(leg leg2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        if (leg2.drH == null) {
            return;
        }
        if (leg2.jqM == null) {
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.drH = leg2.drH;
        this.jqM = leg2.jqM;
        this.jqN = leg2.jqN;
        if (this.jqN) {
            this.aI = this.MessageDelegator.DT();
            jua jua2 = (jua)this.aaZ().vK().eR().rK();
            jua2.ls(this.aI);
        }
        leg2.l(this.GUID);
        leg2.hD(this.BN());
        leg2.hQ = this.hQ;
        leg2.aI = this.aI;
        this.MessageDelegator.w(leg2);
        this.ah(this.BN().getNodeID(), this.ry().getObjectSpaceGUID());
    }

    private void a(ady ady2) {
        SFGUID sFGUID = this.aba();
        if (!ady2.cC().equalsObjectSpace(sFGUID) && ady2.cC().getNodeID() > 1023) {
            return;
        }
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.ajs();
    }

    private void ah(int n2, int n3) {
        assert (this.drH != null);
        assert (n2 > 0);
        jeq jeq2 = (jeq)this.MessageDelegator.a(11777, this.GUID, this.drH);
        jeq2.ano = n2;
        this.MessageDelegator.w(jeq2);
    }

    private void eO(SFGUID sFGUID) {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        assert (sFGUID != null);
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, sFGUID);
        this.MessageDelegator.w(ixw2);
    }
}

