// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class jdx
extends esw {
    protected List jwP = kvs.cgy();

    public final List bOM() {
        return this.jwP;
    }

    public abstract knc vK();

    public final boolean b(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes) {
        if (sFSessionConstants$SessionTypes == null) {
            dkh.c(5, "SFPlayerSessionManager", "canStartSession() SessionType is null.");
            return false;
        }
        int n2 = this.jwP.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cbg cbg2 = (cbg)this.jwP.get(i2);
            if (cbg2.aaX() != sFSessionConstants$SessionTypes) continue;
            return false;
        }
        return true;
    }

    public final boolean bON() {
        int n2 = this.jwP.size();
        block4: for (int i2 = 0; i2 < n2; ++i2) {
            cbg cbg2 = (cbg)this.jwP.get(i2);
            switch (cbg2.dwe) {
                case SESSION_BANK: 
                case SESSION_CONTEXT: 
                case SESSION_POST: 
                case SESSION_STORAGE: 
                case SESSION_TRADING: 
                case SESSION_VENDOR: {
                    continue block4;
                }
                case SESSION_CRAFTING: 
                case SESSION_ENCHANTING: {
                    return true;
                }
                default: {
                    dkh.c(5, "SFPlayerSessionManager", "containsSkillBlockingSessions() Unhandled sessionhandler found: " + (Object)((Object)cbg2.aaX()));
                    assert (false);
                    continue block4;
                }
            }
        }
        return false;
    }

    public final cbg c(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes) {
        if (sFSessionConstants$SessionTypes == null) {
            dkh.c(5, "SFPlayerSessionManager", "getSessionHandler() SessionType is null.");
            return null;
        }
        int n2 = this.jwP.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cbg cbg2 = (cbg)this.jwP.get(i2);
            if (cbg2.aaX() != sFSessionConstants$SessionTypes) continue;
            return cbg2;
        }
        return null;
    }

    public final void a(cbg cbg2) {
        assert (cbg2 != null);
        cbg cbg3 = this.kB(cbg2.getGUID());
        if (cbg3 == null) {
            dkh.c(5, "SFPlayerSessionManager", "notifySessionStopped() Could not find handler " + cbg2);
            return;
        }
        this.kE(cbg2.getGUID());
        this.MessageDelegator.bv(cbg2.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1028: {
                this.a((djh)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((lpv)sFMessageBase);
                break;
            }
            case 4865: {
                this.a((cmx)sFMessageBase);
                break;
            }
            case 4867: {
                this.a((adp)sFMessageBase);
                break;
            }
            case 4868: {
                this.a((dim)sFMessageBase);
                break;
            }
            case 4869: {
                break;
            }
            case 4870: {
                this.a((dnz)sFMessageBase);
                break;
            }
            case 4872: {
                this.a((leg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 1026: {
                this.a((bdj)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    protected final cbg EU(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFPlayerSessionManager", "getSessionHandler() SessionID is invalid.");
            return null;
        }
        int n3 = this.jwP.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            cbg cbg2 = (cbg)this.jwP.get(i2);
            if (cbg2.BO() != n2) continue;
            return cbg2;
        }
        return null;
    }

    protected final cbg kB(SFGUID sFGUID) {
        assert (sFGUID != null);
        int n2 = this.jwP.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cbg cbg2 = (cbg)this.jwP.get(i2);
            if (!cbg2.getGUID().equals(sFGUID)) continue;
            return cbg2;
        }
        return null;
    }

    protected abstract void z(SFGUID var1);

    protected abstract void y(SFVector3 var1);

    protected abstract void a(cmx var1);

    protected abstract void a(adp var1);

    protected abstract void a(dim var1);

    protected abstract void a(dnz var1);

    protected abstract void a(leg var1);

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        if (lpv2.lqR == null) {
            dkh.c(5, "SFPlayerSessionManager", "handleSystemMessageSendingErrorMessage() FailedToGUID is null: " + lpv2);
            return;
        }
        if (lpv2.lqO == 1028) {
            this.z(lpv2.lqR);
        } else {
            super.handleSystemMessageSendingErrorMessage(lpv2);
        }
    }

    protected final boolean MG(int n2) {
        keb keb2 = this.vK().cdd().LI();
        if (!keb2.bYe()) {
            if (n2 != mcj.lKu) {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_UNARMED);
            }
            return false;
        }
        if (keb2.aYH() == 6) {
            return true;
        }
        if (keb2.aYH() == 7) {
            return true;
        }
        if (n2 != mcj.lKu) {
            this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_SESSION_WRONG_POSTURE_MODE);
        } else {
            this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_STAND_STILL);
            this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_STAND_STILL);
        }
        return false;
    }

    protected final void kC(SFGUID sFGUID) {
        assert (sFGUID != null);
        djh djh2 = (djh)this.MessageDelegator.a(1028, this.GUID, sFGUID);
        djh2.mP(true);
        this.MessageDelegator.w(djh2);
    }

    protected final void kD(SFGUID sFGUID) {
        assert (sFGUID != null);
        bqd bqd2 = (bqd)this.MessageDelegator.ef(1027);
        bqd2.awP = true;
        bqd2.ada = this.GUID;
        bqd2.cLh = 1;
        bqd2.bT = sFGUID;
        this.MessageDelegator.a(bqd2);
    }

    private void a(djh djh2) {
        this.y(djh2.Position);
    }

    private void a(bdj bdj2) {
        if (bdj2.getResult() != 0) {
            if (bdj2.getResult() == -5) {
                dkh.c(5, "SFPlayerSessionManager", "handleObjectPositionInfoResponse() Could not find object.");
            } else {
                dkh.c(5, "SFPlayerSessionManager", "handleObjectPositionInfoResponse() Result=" + bdj2.getResult());
            }
        }
        this.y(bdj2.getPosition());
    }

    private void kE(SFGUID sFGUID) {
        assert (sFGUID != null);
        Iterator iterator = this.jwP.iterator();
        while (iterator.hasNext()) {
            cbg cbg2 = (cbg)iterator.next();
            if (!cbg2.getGUID().equals(sFGUID)) continue;
            iterator.remove();
            return;
        }
        dkh.c(5, "SFPlayerSessionManager", "removeSessionHandler() Could not find handler " + sFGUID);
    }

    private void e(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFChatConstants$ChatNotificationType != null);
        SFGUID sFGUID = bvd.cXO;
        if (this instanceof aqr) {
            int n2 = this.vK().atU().uD();
            sFGUID = bvd.i(sFGUID, n2);
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = null;
        this.MessageDelegator.w(heu2);
    }
}

