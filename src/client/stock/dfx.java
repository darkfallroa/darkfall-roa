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

public class dfx
extends dfv {
    public dfx(int n) {
        super(n, true);
    }

    public boolean afg(SFVector3 sFVector3) {
        if (!this.vqp) {
            return false;
        }
        assert (this.hdd != null);
        assert (sFVector3 != null);
        float f = Math.abs(this.hdd.distanceLength(sFVector3));
        return f > 6.5f;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4867: {
                this.aaa((gkb)sFMessageBase);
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
        this.ijf();
    }

    private void ijf() {
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        assert (this.nwj != null);
        cdl cdl2 = this.iki().gpr().hag();
        if (cdl2 != null && cdl2.fgb() != null) {
            cdx cdx2 = (cdx)cdl2.fgb();
            cdx2.asz(this.nwj);
        }
        this.ijg();
        this.vqp = false;
        this.vqq = null;
        this.vkw = 0;
        this.vqs = null;
        this.vqt = null;
        this.hdd = null;
        this.nwj = null;
        this.ikp();
    }

    private void aaa(gkb gkb2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        if (gkb2.vqq == null) {
            nhv.aav(5, "SFCraftingSessionHandlerServer", "handleSessionBeginCraftingMessage() CraftingSkillTypes array is null.");
            return;
        }
        if (gkb2.vkw <= 0) {
            nhv.aav(5, "SFCraftingSessionHandlerServer", "handleSessionBeginCraftingMessage() WorkStationResourceType is invalid.");
            return;
        }
        if (gkb2.vqp) {
            if (gkb2.vqs == null) {
                nhv.aav(5, "SFCraftingSessionHandlerServer", "handleSessionBeginCraftingMessage() WorkStationMeshObjectGUID is null.");
                return;
            }
            if (gkb2.hdd == null) {
                nhv.aav(5, "SFCraftingSessionHandlerServer", "handleSessionBeginCraftingMessage() WorkStationPosition is null.");
                return;
            }
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vqp = gkb2.vqp;
        this.vqq = gkb2.vqq;
        this.vkw = gkb2.vkw;
        ArrayList<Integer> arrayList = new ArrayList<Integer>(this.vqq.length);
        diz diz2 = this.iki().gpr().had();
        int n = this.vqq.length;
        for (int i = 0; i < n; ++i) {
            if (!diz2.bzh(this.vqq[i])) continue;
            arrayList.add(this.vqq[i]);
        }
        if (arrayList.isEmpty()) {
            SFGUID sFGUID = net.acu(net.bpdb, this.ikk());
            this.aaj(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CRAFTING_SKILLS_NOT_FOUND, new nlg[0]);
            this.ikp();
            return;
        }
        if (this.iki().gpr().hbg() != null) {
            this.iki().gpr().hbg().waa();
        }
        if (this.vqp) {
            this.vqs = gkb2.vqs;
            this.vqt = gkb2.vqt;
            this.hdd = gkb2.hdd;
        }
        this.nwj = this.MessageDelegator.kbu();
        cdx cdx2 = (cdx)this.iki().gpr().hag().fgb();
        cdx2.asy(this.nwj);
        gkb2.aal(this.GUID);
        gkb2.bfa(this.ikj());
        gkb2.hjo = this.vsd;
        gkb2.nwj = this.nwj;
        if (this.iki().gpr().bes() != null) {
            gkb2.vqr = this.iki().gpr().bes().azn();
        }
        this.MessageDelegator.abd(gkb2);
    }

    private void aaa(gkp gkp2) {
        SFGUID sFGUID = this.ikl();
        if (!gkp2.aej().equalsObjectSpace(sFGUID)) {
            return;
        }
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.ijf();
    }

    private void ijg() {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, this.ikl());
        this.MessageDelegator.abd(gko2);
    }
}

