// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gff
extends cgf {
    public gff(int n2) {
        super(n2, false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4867: {
                this.a((adp)sFMessageBase);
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

    private void a(adp adp2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        if (adp2.akk == null) {
            dkh.c(5, "SFCraftingSessionHandlerClient", "handleSessionBeginCraftingMessage() CraftingSkillTypes array is null.");
            return;
        }
        if (adp2.akl <= 0) {
            dkh.c(5, "SFCraftingSessionHandlerClient", "handleSessionBeginCraftingMessage() WorkStationResourceType is invalid.");
            return;
        }
        if (adp2.akj) {
            if (adp2.akm == null) {
                dkh.c(5, "SFCraftingSessionHandlerClient", "handleSessionBeginCraftingMessage() WorkStationMeshObjectGUID is null.");
                return;
            }
            if (adp2.ako == null) {
                dkh.c(5, "SFCraftingSessionHandlerClient", "handleSessionBeginCraftingMessage() WorkStationPosition is null.");
                return;
            }
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.akj = adp2.akj;
        this.akk = adp2.akk;
        this.akl = adp2.akl;
        if (this.akj) {
            this.akm = adp2.akm;
            this.ako = adp2.ako;
        }
        this.bcG();
    }

    private void b(ixw ixw2) {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.abb();
        if (!ixw2.cC().equalsObjectSpace(sFGUID)) {
            dkh.c(5, "SFCraftingSessionHandlerClient", "handleSessionEndMessage() Message received from unknown object.");
            dkh.c(5, "SFCraftingSessionHandlerClient", "handleSessionEndMessage() FromGUID=" + ixw2.cC() + " ServerSessionHandlerGUID=" + sFGUID);
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        this.akj = false;
        this.akk = null;
        this.akl = 0;
        this.akm = null;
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

    private void bcG() {
        assert (this.dwf == SFSessionHandler$States.SESSION_STARTED);
        assert (this.akk != null);
        assert (this.akl > 0);
        adp adp2 = (adp)this.MessageDelegator.a(4867, this.GUID, bvd.cXH);
        adp2.akk = this.akk;
        adp2.akl = this.akl;
        this.MessageDelegator.w(adp2);
    }
}

