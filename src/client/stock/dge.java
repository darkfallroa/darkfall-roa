// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dge
extends cgf {
    protected List vrh = ner.rzj();
    protected boolean vqp = true;

    public final List ijo() {
        return this.vrh;
    }

    public abstract cuu gpr();

    public final boolean aaa(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes) {
        if (sFSessionConstants$SessionTypes == null) {
            nhv.aav(5, "SFPlayerSessionManager", "canStartSession() SessionType is null.");
            return false;
        }
        for (SFSessionHandler sFSessionHandler : this.vrh) {
            if (sFSessionHandler.ikf() != sFSessionConstants$SessionTypes) continue;
            return false;
        }
        return true;
    }

    public final boolean ijp() {
        int n = this.vrh.size();
        block6: for (int i = 0; i < n; ++i) {
            SFSessionHandler sFSessionHandler = (SFSessionHandler)this.vrh.get(i);
            switch (sFSessionHandler.vsc) {
                case SESSION_BANK: 
                case SESSION_CONTEXT: 
                case SESSION_POST: 
                case SESSION_STORAGE: 
                case SESSION_TRADING: 
                case SESSION_VENDOR: {
                    continue block6;
                }
                case SESSION_CRAFTING: {
                    if (!((dfv)sFSessionHandler).ijd()) {
                        return false;
                    }
                }
                case SESSION_MARKET: {
                    return true;
                }
                case SESSION_ENCHANTING: {
                    return true;
                }
                default: {
                    nhv.aav(5, "SFPlayerSessionManager", "containsSkillBlockingSessions() Unhandled sessionhandler found: " + String.valueOf((Object)sFSessionHandler.ikf()));
                    assert (false);
                    continue block6;
                }
            }
        }
        return false;
    }

    public final SFSessionHandler aab(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes) {
        if (sFSessionConstants$SessionTypes == null) {
            nhv.aav(5, "SFPlayerSessionManager", "getSessionHandler() SessionType is null.");
            return null;
        }
        int n = this.vrh.size();
        for (int i = 0; i < n; ++i) {
            SFSessionHandler sFSessionHandler = (SFSessionHandler)this.vrh.get(i);
            if (sFSessionHandler.ikf() != sFSessionConstants$SessionTypes) continue;
            return sFSessionHandler;
        }
        return null;
    }

    public final void aaa(SFSessionHandler sFSessionHandler) {
        assert (sFSessionHandler != null);
        SFSessionHandler sFSessionHandler2 = this.bai(sFSessionHandler.getGUID());
        if (sFSessionHandler2 == null) {
            nhv.aav(5, "SFPlayerSessionManager", "notifySessionStopped() Could not find handler " + String.valueOf(sFSessionHandler));
            return;
        }
        this.bam(sFSessionHandler.getGUID());
        this.MessageDelegator.aoi(sFSessionHandler.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1028: {
                this.aaa((gde)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                break;
            }
            case 4865: {
                this.aaa((gjz)sFMessageBase);
                break;
            }
            case 4867: {
                this.aaa((gkb)sFMessageBase);
                break;
            }
            case 4881: {
                this.aaa((gkd)sFMessageBase);
                break;
            }
            case 4868: {
                this.aaa((gkc)sFMessageBase);
                break;
            }
            case 4869: {
                break;
            }
            case 4870: {
                this.aaa((gkg)sFMessageBase);
                break;
            }
            case 4872: {
                this.aaa((gki)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 1026: {
                this.aaa((mrx)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    protected final SFSessionHandler bvv(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFPlayerSessionManager", "getSessionHandler() SessionID is invalid.");
            return null;
        }
        int n2 = this.vrh.size();
        for (int i = 0; i < n2; ++i) {
            SFSessionHandler sFSessionHandler = (SFSessionHandler)this.vrh.get(i);
            if (sFSessionHandler.ikg() != n) continue;
            return sFSessionHandler;
        }
        return null;
    }

    protected final SFSessionHandler bai(SFGUID sFGUID) {
        assert (sFGUID != null);
        int n = this.vrh.size();
        for (int i = 0; i < n; ++i) {
            SFSessionHandler sFSessionHandler = (SFSessionHandler)this.vrh.get(i);
            if (!sFSessionHandler.getGUID().equals(sFGUID)) continue;
            return sFSessionHandler;
        }
        return null;
    }

    protected abstract void baj(SFGUID var1);

    protected abstract void aau(SFVector3 var1, nir var2);

    protected abstract void aaa(gjz var1);

    protected abstract void aaa(gkb var1);

    protected abstract void aaa(gkd var1);

    protected abstract void aaa(gkc var1);

    protected abstract void aaa(gkg var1);

    protected abstract void aaa(gki var1);

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        if (gxy2.akcl == null) {
            nhv.aav(5, "SFPlayerSessionManager", "handleSystemMessageSendingErrorMessage() FailedToGUID is null: " + String.valueOf(gxy2));
            return;
        }
        if (gxy2.akci == 1028) {
            this.baj(gxy2.akcl);
        } else {
            super.handleSystemMessageSendingErrorMessage(gxy2);
        }
    }

    protected final boolean bvw(int n) {
        cnw cnw2 = this.gpr().hfk().goy();
        if (!cnw2.gok()) {
            if (n != aks.emy && !aks.aib(n)) {
                this.aah(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_UNARMED);
            }
            return false;
        }
        if (cnw2.gnm() == 6) {
            return true;
        }
        if (cnw2.gnm() == 7) {
            return true;
        }
        if (n != aks.emy && !aks.aib(n)) {
            this.aah(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_SESSION_WRONG_POSTURE_MODE);
        } else {
            this.aah(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_STAND_STILL);
            this.aah(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_STAND_STILL);
        }
        return false;
    }

    protected final void bak(SFGUID sFGUID) {
        assert (sFGUID != null);
        gde gde2 = (gde)this.MessageDelegator.aap(1028, this.GUID, sFGUID);
        gde2.avf(true);
        this.MessageDelegator.abd(gde2);
    }

    protected final void bal(SFGUID sFGUID) {
        assert (sFGUID != null);
        mja mja2 = (mja)this.MessageDelegator.aae(1027);
        mja2.ajnu = true;
        mja2.afs = this.GUID;
        mja2.blaj = 1;
        mja2.eer = sFGUID;
        this.MessageDelegator.aaa(mja2);
    }

    private void aaa(gde gde2) {
        this.aau(gde2.Position, gde2.Rotation);
    }

    private void aaa(mrx mrx2) {
        if (mrx2.kph() != 0) {
            if (mrx2.kph() == -5) {
                nhv.aav(5, "SFPlayerSessionManager", "handleObjectPositionInfoResponse() Could not find object.");
            } else {
                nhv.aav(5, "SFPlayerSessionManager", "handleObjectPositionInfoResponse() Result=" + mrx2.kph());
            }
        }
        this.aau(mrx2.getPosition(), mrx2.getRotation());
    }

    private void bam(SFGUID sFGUID) {
        assert (sFGUID != null);
        Iterator iterator = this.vrh.iterator();
        while (iterator.hasNext()) {
            SFSessionHandler sFSessionHandler = (SFSessionHandler)iterator.next();
            if (!sFSessionHandler.getGUID().equals(sFGUID)) continue;
            if (sFSessionHandler instanceof dfv) {
                this.vqp = true;
            }
            iterator.remove();
            return;
        }
        nhv.aav(5, "SFPlayerSessionManager", "removeSessionHandler() Could not find handler " + String.valueOf(sFGUID));
    }

    private void aah(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFChatConstants$ChatNotificationType != null);
        SFGUID sFGUID = net.bpdb;
        if (this instanceof dgi) {
            int n = this.gpr().hbg().axt();
            sFGUID = net.acu(sFGUID, n);
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = null;
        this.MessageDelegator.abd(euj2);
    }

    public boolean ijd() {
        return this.vqp;
    }

    public boolean ijq() {
        for (SFSessionHandler sFSessionHandler : this.vrh) {
            if (!(sFSessionHandler instanceof dfs)) continue;
            return true;
        }
        return false;
    }

    private int ijr() {
        int n = 0;
        for (SFSessionHandler sFSessionHandler : this.vrh) {
            if (!(sFSessionHandler instanceof dfv)) continue;
            ++n;
        }
        return n;
    }

    public boolean ijs() {
        return this.ijr() > 0;
    }
}

