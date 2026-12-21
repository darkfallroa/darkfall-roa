// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dgr
extends dgn {
    private boolean vtc = false;
    private SFGUID vtd = null;
    private SFGUID vte = null;
    private SFGUID evk = null;
    private cxk vtf = null;
    private boolean sgc = false;
    private SFVector3 vtg = null;
    private int vth = 0;
    private SFGUID dho = null;
    private SFGUID dhk = null;
    private SFVector3 vti = null;
    private boolean vtj = false;

    public dgr(int n) {
        super(n, true);
    }

    public final SFGUID iky() {
        return this.vtd;
    }

    public final cxk ikz() {
        return this.vtf;
    }

    public final boolean ila() {
        return this.vtj;
    }

    public final int ilb() {
        return this.iki().gpr().bes().asi().getNodeID();
    }

    public final int ilc() {
        return this.vth;
    }

    public boolean afg(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        if (!this.vsn) {
            return false;
        }
        if (this.vti == null) {
            return false;
        }
        float f = Math.abs(this.vti.distanceLength(sFVector3));
        this.vtj = f > 6.5f;
        if (!this.vtj) {
            if (this.vtg == null) {
                return false;
            }
            float f2 = Math.abs(this.vtg.distanceLength(sFVector3));
            this.vtj = f2 > 6.5f;
        }
        return this.vtj;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 514: {
                this.aaa((goz)sFMessageBase);
                break;
            }
            case 518: {
                this.aaa((gpf)sFMessageBase);
                break;
            }
            case 520: {
                this.aaa((gph)sFMessageBase);
                break;
            }
            case 4354: {
                this.aaa((hbn)sFMessageBase);
                break;
            }
            case 4357: {
                this.aaa((hbt)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 4878: {
                this.aab((gko)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            case 9989: {
                this.aaa((gud)sFMessageBase);
                break;
            }
            case 18180: {
                this.aab((ffd)sFMessageBase);
                break;
            }
            case 18433: {
                this.aaa((hcv)sFMessageBase);
                break;
            }
            case 18434: {
                this.aaa((hcw)sFMessageBase);
                break;
            }
            case 18435: {
                this.aaa((hcz)sFMessageBase);
                break;
            }
            case 18436: {
                this.aaa((hda)sFMessageBase);
                break;
            }
            case 18440: {
                this.aac((hde)sFMessageBase);
                break;
            }
            case 18441: {
                this.aaa((hct)sFMessageBase);
                break;
            }
            case 21768: {
                this.aaa((guy)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        if (gxy2.akci == 18434) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSystemMessageSendingErrorMessage(): " + String.valueOf(this.GUID) + " invite response failed, terminating session");
            this.ceg();
            if (!this.vsn) {
                this.ikp();
            }
        } else {
            super.handleSystemMessageSendingErrorMessage(gxy2);
        }
    }

    public void acg(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        if (sFGUID == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "startHostingTradingSession() PlayerObjectGUID is null.");
            return;
        }
        if (sFGUID2 == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "startHostingTradingSession() PlayerMeshObjectGUID is null.");
            return;
        }
        this.vsf = SFSessionHandler$States.AWAITING_INVITATION_RESPONSE;
        this.vsn = true;
        String string = this.ikn() + " wants to start a trading session with you.";
        this.aaa(sFGUID, this.ikm(), this.ikn(), string);
    }

    @Override
    public void ceg() {
        if (this.sgc) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "stopSession() Session has already been stopped.");
            nhv.aav(5, "SFTradingSessionHandlerServer", "stopSession() " + this.toString());
            return;
        }
        this.sgc = true;
        if (this.vtd != null) {
            this.bah(this.vtd);
            if (this.vtf != null && !this.vtf.hoi()) {
                this.vtf.hoj();
            }
        }
        if (this.vsn) {
            this.ild();
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" SessionHost=");
        stringBuilder.append(this.vsn);
        return stringBuilder.toString();
    }

    private void ild() {
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.vtc) {
            this.bah(this.ikl());
        }
        if (this.evk != null) {
            this.ags(this.evk);
        }
        if (this.vtf != null) {
            if (this.vtf.hoi()) {
                this.vtf.hok();
            } else {
                this.MessageDelegator.aoi(this.vtf.getGUID());
            }
        }
        if (this.dho != null) {
            if (this.dhk != null) {
                this.iiu();
            }
            this.ilf();
        }
        this.vsn = false;
        this.vso = null;
        this.vsp = null;
        this.vtd = null;
        this.vte = null;
        this.evk = null;
        this.vtf = null;
        this.vth = 0;
        this.dho = null;
        this.dhk = null;
        this.vti = null;
        this.ikp();
    }

    private void aab(ffd ffd2) {
        if (this.vsn) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() Not sessionhost: " + this.toString());
            return;
        }
        if (ffd2.ahcs == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() ConfirmationRespose is null.");
            return;
        }
        if (this.evk == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() TimerGUID is null.");
            return;
        }
        if (this.sgc) {
            return;
        }
        this.ags(this.evk);
        this.evk = null;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getTradingInviteButtonType(n);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                nhv.aav(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() Invalid button ordinal provided: " + n);
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    int n2 = this.iki().gpr().bes().asi().getNodeID();
                    SFGUID sFGUID = this.iki().gpr().gdz().getGUID();
                    this.aaa(n2, this.ikn(), sFGUID);
                    return;
                }
                case Decline: {
                    this.aan(1, this.ikn());
                    break;
                }
                case Ignore: {
                    this.iki().gpr().bes().aab(this.vte, this.vsq, false);
                    this.aan(2, this.ikn());
                    break;
                }
                default: {
                    nhv.aav(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() Invalid buttontype provided: " + String.valueOf((Object)sFConfirmationDialogConstants$ButtonTypes));
                }
            }
            this.ili();
        } else if (bpz2 instanceof bqb) {
            this.aan(4, null);
            this.ili();
        } else {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() Invalid response received: " + String.valueOf(bpz2));
            this.aan(1, null);
            this.ili();
        }
    }

    private void aaa(gny gny2) {
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleResourceCreateResponse() Resource received from resourcemanager is null.");
            this.ceg();
            return;
        }
        this.vtf = (cxk)gny2.ajmn;
        this.vtf.aaa(this);
        this.vtf.apn(this.vsn);
        this.MessageDelegator.aaa(this.vtf);
        this.vso = this.vtf.getGUID();
        if (this.vsn) {
            this.ilg();
        } else {
            this.ilh();
            this.bar(this.ikj());
            int n = this.ikk();
            SFGUID sFGUID = this.ikm();
            this.aaf(this.vso, n, sFGUID);
            this.aaf(this.vsp, n, sFGUID);
        }
    }

    private void aaa(goz goz2) {
        assert (this.dhk == null);
        if (goz2.ajnd < 0) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSensorCreateResponse() SensorType is invalid.");
            return;
        }
        if (goz2.vpn == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSensorCreateResponse() ObjectToSenseGUID is null.");
            return;
        }
        if (goz2.dhk == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSensorCreateResponse() SensorGUID is null.");
            return;
        }
        this.dhk = goz2.dhk;
        if (this.sgc) {
            this.iiu();
            this.dhk = null;
        }
    }

    private void aaa(gpf gpf2) {
        if (gpf2.Position == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSensorObjectPositionTriggeredMessage() Position is null.");
            return;
        }
        this.vti = gpf2.Position;
    }

    private void aaa(gph gph2) {
        if (this.dhk == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() SensorGUID is null.");
            return;
        }
        if (!this.dhk.equals(gph2.aej())) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() SensorGUID=" + String.valueOf(this.dhk));
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() Message.FromGUID=" + String.valueOf(gph2.aej()));
            return;
        }
    }

    private void aab(gko gko2) {
        if (this.vtd == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSessionEndMessage() TradingSessionHandlerGUID is null. Session has ended.");
            return;
        }
        assert (!this.vtd.equals(this.GUID));
        if (!gko2.aej().equals(this.vtd)) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSessionEndMessage() Received message from unknown object.");
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSessionEndMessage() Message.FromGUID=" + String.valueOf(gko2.aej()) + " TradingSessionHandlerGUID=" + String.valueOf(this.vtd));
            return;
        }
        if (this.vsn) {
            gko2.aal(this.GUID);
            gko2.bfa(this.vtd);
            this.MessageDelegator.abd(gko2);
            this.ild();
        } else {
            this.ild();
        }
    }

    private void aaa(gkp gkp2) {
        SFGUID sFGUID = this.ikl();
        if (!gkp2.aej().equalsObjectSpace(sFGUID)) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSessionEndRequest() Message received from unknown object.");
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSessionEndRequest() FromGUID=" + String.valueOf(gkp2.aej()) + " ClientSessionHandlerGUID=" + String.valueOf(sFGUID));
            return;
        }
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSessionEndRequest() Trading session is already stopped.");
            return;
        }
        this.bah(sFGUID);
        this.vtc = false;
        this.ceg();
    }

    private void aaa(gud gud2) {
        if (!gud2.airk) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleStorageSessionCreateResponse() StorageSession could not be created.");
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleStorageSessionCreateResponse() " + this.toString());
            if (!SFDarkfallConfig.sah()) assert (false);
        }
    }

    private void aaa(guy guy2) {
        if (guy2.eer == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleSubscriptionListenerNotificationMessage() ObjectGUID is null.");
            return;
        }
        if (this.sgc) {
            this.ilf();
            return;
        }
        this.ceg();
    }

    private void aaa(hbn hbn2) {
        assert (!this.vsn);
        assert (this.evk == null);
        if (hbn2.evk == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleTimerCreateResponse() TimerGUID is null. Timer could not be created.");
            return;
        }
        this.evk = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        assert (!this.vsn);
        assert (this.evk != null);
        if (hbt2.evk == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleTimerTimeoutMessage() TimerGUID is null.");
            return;
        }
        if (!this.evk.equals(hbt2.evk)) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleTimerTimeoutMessage() TimerGUID is not equal to Message.TimerGUID.");
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleTimerTimeoutMessage() TimerGUID=" + String.valueOf(this.evk) + " Message.TimerGUID=" + String.valueOf(hbt2.evk));
            return;
        }
        this.evk = null;
        if (this.sgc) {
            return;
        }
        this.aan(4, null);
        this.ili();
    }

    private void aaa(hct hct2) {
        hct2.aal(this.GUID);
        hct2.bfa(this.ikl());
        this.MessageDelegator.abd(hct2);
    }

    private void aaa(hcv hcv2) {
        assert (hcv2.dgh != null);
        assert (hcv2.akhe != null);
        assert (hcv2.akhf != null);
        this.vsn = false;
        this.vsq = hcv2.akhe;
        this.vtd = hcv2.aej();
        this.vte = hcv2.dgh;
        double d = this.MessageDelegator.fcs().TotalTime + 20.0;
        String[] stringArray = SFConfirmationDialogConstants.mej;
        bpy bpy2 = new bpy(this.GUID, d, hcv2.akhf, stringArray);
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, this.ikk(), this.ikm().getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.aao(20.0);
    }

    private void aaa(hcw hcw2) {
        assert (this.vsn);
        assert (this.dhk == null);
        assert (this.dho == null);
        if (!hcw2.akhn) {
            switch (hcw2.agoz) {
                case 2: {
                    nly nly2 = hcw2.akho != null ? new nly(hcw2.akho) : new nly("Unknown");
                    this.iki().gpr().bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_REQUEST_ADD_IN_IGNORE_LIST, nly2);
                    break;
                }
                case 3: {
                    nly nly3 = hcw2.akho != null ? new nly(hcw2.akho) : new nly("Unknown");
                    this.iki().gpr().bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_REQUEST_IN_IGNORE_LIST, nly3);
                    break;
                }
                case 1: {
                    this.iki().gpr().bes().aaa("", SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_REQUEST_REJECTED);
                    break;
                }
                case 4: {
                    this.iki().gpr().bes().aaa("", SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_REQUEST_TIMED_OUT);
                    break;
                }
                case 5: {
                    this.iki().gpr().bes().aaa("", SFChatConstants$ChatNotificationType.NOTIFICATION_REQUEST_TRADING_PLAYER_DEAD);
                    break;
                }
                case 6: {
                    nly nly4 = hcw2.akho != null ? new nly(hcw2.akho) : new nly("Unknown");
                    this.iki().gpr().bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_REQUEST_TARGET_BUSY, nly4);
                    break;
                }
                case 7: {
                    this.iki().gpr().bes().aaa("", SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_SHIELDED);
                    break;
                }
                default: {
                    nhv.aav(5, "SFTradingSessionHandlerServer", "handleTradingInviteResponse() Unhandled reason provided: " + hcw2.agoz);
                }
            }
            this.ceg();
            return;
        }
        if (hcw2.dcl <= 0) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleTradingInviteResponse() ClientNodeID is invalid.");
            return;
        }
        if (hcw2.akho == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleTradingInviteResponse() ParticipantPlayerName is null.");
            return;
        }
        if (hcw2.dho == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleTradingInviteResponse() MeshObjectGUID is null.");
            return;
        }
        if (this.iki().gpr().hfk().goy().gob()) {
            this.bah(hcw2.aej());
            this.ceg();
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vsq = hcw2.akho;
        this.vtd = hcw2.aej();
        this.vth = hcw2.dcl;
        this.dho = hcw2.dho;
        if (this.iki().gpr().gdz() != null) {
            this.vtg = this.iki().gpr().gdz().gav();
        }
        this.aak(SFResourceConstants.uty, this.GUID.getOSGUID());
        this.iit();
        this.ile();
    }

    private void aaa(hcz hcz2) {
        assert (!this.vsn);
        assert (this.vtd != null);
        if (hcz2.sjl == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleTradingSessionSetupRequest() StorageObjectGUID is null.");
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vsp = hcz2.sjl;
        this.aak(SFResourceConstants.uty, this.GUID.getOSGUID());
    }

    private void aaa(hda hda2) {
        assert (this.vsn);
        if (hda2.sjl == null) {
            nhv.aav(5, "SFTradingSessionHandlerServer", "handleTradingSessionSetupResponse() StorageObjectGUID is null.");
            return;
        }
        this.vsp = hda2.sjl;
        this.bar(this.ikj());
        int n = this.ikk();
        SFGUID sFGUID = this.ikm();
        this.aaf(this.vso, n, sFGUID);
        this.aaf(this.vsp, n, sFGUID);
    }

    private void aac(hde hde2) {
        assert (this.vtf != null);
        if (this.vsn) {
            if (hde2.aej().equals(this.ikl())) {
                hde2.aal(this.GUID);
            }
            this.vtf.receiveMessage(hde2);
        } else {
            hde2.aal(this.GUID);
            hde2.bfa(this.vtd);
            this.MessageDelegator.abd(hde2);
        }
    }

    private void aak(int n, SFGUID sFGUID) {
        assert (n > 0);
        assert (sFGUID != null);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        gnx2.ResourceType = n;
        gnx2.aino = 1;
        gnx2.dpj = sFGUID;
        this.MessageDelegator.abd(gnx2);
    }

    private void iit() {
        assert (this.dho != null);
        goy goy2 = (goy)this.MessageDelegator.aap(513, this.GUID, this.dho.getOSGUID());
        goy2.ajnd = SFSensorConstants$SensorTypes.POSITION_SENSOR.ordinal();
        goy2.vpn = this.dho;
        this.MessageDelegator.abd(goy2);
    }

    private void iiu() {
        assert (this.dhk != null);
        gpl gpl2 = (gpl)this.MessageDelegator.aap(515, this.GUID, this.dhk);
        gpl2.ajnu = false;
        this.MessageDelegator.abd(gpl2);
    }

    private void bar(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.vsd > 0);
        assert (this.vso != null);
        assert (this.vsp != null);
        assert (this.vsq != null);
        assert (!this.vtc);
        gkh gkh2 = (gkh)this.MessageDelegator.aap(4871, this.GUID, sFGUID);
        gkh2.hjo = this.vsd;
        gkh2.vsn = this.vsn;
        gkh2.vso = this.vso;
        gkh2.vsp = this.vsp;
        gkh2.vsq = this.vsq;
        this.MessageDelegator.abd(gkh2);
        this.vtc = true;
    }

    private void bah(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (!sFGUID.equals(this.GUID));
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, sFGUID);
        this.MessageDelegator.abd(gko2);
    }

    private void aaf(SFGUID sFGUID, int n, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (sFGUID2 != null);
        guc guc2 = (guc)this.MessageDelegator.aap(9988, this.GUID, sFGUID);
        guc2.dcl = n;
        guc2.dgh = sFGUID2;
        this.MessageDelegator.abd(guc2);
    }

    private void ile() {
        assert (this.dho != null);
        SFGUID sFGUID = this.iki().gpr().bes().asi();
        SFGUID sFGUID2 = net.acu(net.boyz, this.dho.getNodeID());
        guu guu2 = (guu)this.MessageDelegator.aap(21766, this.GUID, sFGUID2);
        guu2.eeq = sFGUID;
        guu2.eer = this.dho;
        this.MessageDelegator.abd(guu2);
    }

    private void ilf() {
        assert (this.dho != null);
        SFGUID sFGUID = this.iki().gpr().bes().asi();
        SFGUID sFGUID2 = net.acu(net.boyz, this.dho.getNodeID());
        gve gve2 = (gve)this.MessageDelegator.aap(21767, this.GUID, sFGUID2);
        gve2.eeq = sFGUID;
        gve2.eer = this.dho;
        this.MessageDelegator.abd(gve2);
    }

    private void aao(double d) {
        assert (!this.vsn);
        assert (d > 0.0);
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        this.MessageDelegator.abd(hbm2);
    }

    private void ags(SFGUID sFGUID) {
        assert (!this.vsn);
        assert (sFGUID != null);
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = sFGUID;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, String string, String string2) {
        assert (this.vsn);
        assert (this.vtd == null);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (string != null);
        assert (string2 != null);
        hcv hcv2 = (hcv)this.MessageDelegator.aap(18433, this.GUID, sFGUID);
        hcv2.avf(true);
        hcv2.dgh = sFGUID2;
        hcv2.akhe = string;
        hcv2.akhf = string2;
        this.MessageDelegator.abd(hcv2);
    }

    private void aan(int n, String string) {
        assert (!this.vsn);
        assert (this.vtd != null);
        assert (n > 0);
        hcw hcw2 = (hcw)this.MessageDelegator.aap(18434, this.GUID, this.vtd);
        hcw2.akhn = false;
        hcw2.agoz = n;
        hcw2.dcl = 0;
        hcw2.akho = string;
        hcw2.dho = null;
        this.MessageDelegator.abd(hcw2);
        this.vtd = null;
        this.vte = null;
    }

    private void aaa(int n, String string, SFGUID sFGUID) {
        assert (!this.vsn);
        assert (this.vtd != null);
        assert (n > 0);
        assert (string != null);
        assert (sFGUID != null);
        hcw hcw2 = (hcw)this.MessageDelegator.aap(18434, this.GUID, this.vtd);
        hcw2.avf(true);
        hcw2.akhn = true;
        hcw2.dcl = n;
        hcw2.akho = string;
        hcw2.dho = sFGUID;
        this.MessageDelegator.abd(hcw2);
    }

    private void ilg() {
        assert (this.vsn);
        assert (this.vtd != null);
        assert (this.vso != null);
        hcz hcz2 = (hcz)this.MessageDelegator.aap(18435, this.GUID, this.vtd);
        hcz2.sjl = this.vso;
        this.MessageDelegator.abd(hcz2);
    }

    private void ilh() {
        assert (!this.vsn);
        assert (this.vtd != null);
        assert (this.vso != null);
        hda hda2 = (hda)this.MessageDelegator.aap(18436, this.GUID, this.vtd);
        hda2.sjl = this.vso;
        this.MessageDelegator.abd(hda2);
    }

    private void ili() {
        assert (!this.vsn);
        assert (!this.sgc);
        assert (this.vtd == null);
        this.sgc = true;
        this.ild();
    }
}

