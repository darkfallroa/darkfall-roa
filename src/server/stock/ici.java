// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ici
extends cgf {
    public ici(int n2) {
        super(n2, true);
    }

    public boolean ai(SFVector3 sFVector3) {
        if (!this.akj) {
            return false;
        }
        assert (this.ako != null);
        assert (sFVector3 != null);
        float f2 = Math.abs(this.ako.distanceLength(sFVector3));
        return f2 > 6.5f;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4867: {
                this.a((adp)sFMessageBase);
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
        this.bBl();
    }

    private void bBl() {
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        this.aef();
        this.akj = false;
        this.akk = null;
        this.akl = 0;
        this.akm = null;
        this.akn = null;
        this.ako = null;
        this.abc();
    }

    private void a(adp adp2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        if (adp2.akk == null) {
            dkh.c(5, "SFCraftingSessionHandlerServer", "handleSessionBeginCraftingMessage() CraftingSkillTypes array is null.");
            return;
        }
        if (adp2.akl <= 0) {
            dkh.c(5, "SFCraftingSessionHandlerServer", "handleSessionBeginCraftingMessage() WorkStationResourceType is invalid.");
            return;
        }
        if (adp2.akj) {
            if (adp2.akm == null) {
                dkh.c(5, "SFCraftingSessionHandlerServer", "handleSessionBeginCraftingMessage() WorkStationMeshObjectGUID is null.");
                return;
            }
            if (adp2.ako == null) {
                dkh.c(5, "SFCraftingSessionHandlerServer", "handleSessionBeginCraftingMessage() WorkStationPosition is null.");
                return;
            }
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.akj = adp2.akj;
        this.akk = adp2.akk;
        this.akl = adp2.akl;
        ArrayList<Integer> arrayList = new ArrayList<Integer>(this.akk.length);
        kcf kcf2 = this.aaZ().vK().aty();
        int n2 = this.akk.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!kcf2.oG(this.akk[i2])) continue;
            arrayList.add(this.akk[i2]);
        }
        if (arrayList.isEmpty()) {
            SFGUID sFGUID = bvd.i(bvd.cXO, this.uD());
            this.d(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CRAFTING_SKILLS_NOT_FOUND, new hbe[0]);
            this.abc();
            return;
        }
        if (this.akj) {
            this.akm = adp2.akm;
            this.akn = adp2.akn;
            this.ako = adp2.ako;
        }
        adp2.l(this.GUID);
        adp2.hD(this.BN());
        adp2.hQ = this.hQ;
        this.MessageDelegator.w(adp2);
    }

    private void a(ady ady2) {
        SFGUID sFGUID = this.aba();
        if (!ady2.cC().equalsObjectSpace(sFGUID)) {
            return;
        }
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.bBl();
    }

    private void aef() {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, this.aba());
        this.MessageDelegator.w(ixw2);
    }
}

