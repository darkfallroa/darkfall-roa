// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class evv
extends jov {
    private boolean fDy = false;
    private SFGUID nt = null;
    private SFGUID fDz = null;
    private SFGUID dt = null;
    private idp fDA = null;
    private boolean fDB = false;
    private int fDC = 0;
    private SFGUID bp = null;
    private SFGUID ab = null;
    private SFVector3 fDD = null;
    private boolean fDE = false;

    public evv(int n2) {
        super(n2, true);
    }

    public final SFGUID aIX() {
        return this.nt;
    }

    public final idp aIY() {
        return this.fDA;
    }

    public final boolean aIZ() {
        return this.fDE;
    }

    public final int aJa() {
        return this.aaZ().vK().Kw().kP().getNodeID();
    }

    public final int aJb() {
        return this.fDC;
    }

    public boolean ai(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        if (!this.dGS) {
            return false;
        }
        if (this.fDD == null) {
            return false;
        }
        float f2 = Math.abs(this.fDD.distanceLength(sFVector3));
        this.fDE = f2 > 6.5f;
        return this.fDE;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 514: {
                this.a((fnh)sFMessageBase);
                break;
            }
            case 518: {
                this.a((kdj)sFMessageBase);
                break;
            }
            case 520: {
                this.a((bdi)sFMessageBase);
                break;
            }
            case 4354: {
                this.a((dzr)sFMessageBase);
                break;
            }
            case 4357: {
                this.a((idt)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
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
            case 9989: {
                this.a((akt)sFMessageBase);
                break;
            }
            case 18180: {
                this.b((hzt)sFMessageBase);
                break;
            }
            case 18433: {
                this.a((dgn)sFMessageBase);
                break;
            }
            case 18434: {
                this.a((dbz)sFMessageBase);
                break;
            }
            case 18435: {
                this.a((bsl)sFMessageBase);
                break;
            }
            case 18436: {
                this.a((ckk)sFMessageBase);
                break;
            }
            case 18440: {
                this.a((ew)sFMessageBase);
                break;
            }
            case 18441: {
                this.a((ldf)sFMessageBase);
                break;
            }
            case 21768: {
                this.a((hpd)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        if (lpv2.lqO == 18434) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSystemMessageSendingErrorMessage(): " + this.GUID + " invite response failed, terminating session");
            this.nA();
            if (!this.dGS) {
                this.abc();
            }
        } else {
            super.handleSystemMessageSendingErrorMessage(lpv2);
        }
    }

    public void C(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        if (sFGUID == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "startHostingTradingSession() PlayerObjectGUID is null.");
            return;
        }
        if (sFGUID2 == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "startHostingTradingSession() PlayerMeshObjectGUID is null.");
            return;
        }
        this.dwf = SFSessionHandler$States.AWAITING_INVITATION_RESPONSE;
        this.dGS = true;
        String string = this.kQ() + " wants to start a trading session with you.";
        this.a(sFGUID, this.ry(), this.kQ(), string);
    }

    @Override
    public void nA() {
        if (this.fDB) {
            dkh.c(5, "SFTradingSessionHandlerServer", "stopSession() Session has already been stopped.");
            dkh.c(5, "SFTradingSessionHandlerServer", "stopSession() " + this.toString());
            return;
        }
        this.fDB = true;
        if (this.nt != null) {
            this.eO(this.nt);
            if (this.fDA != null && !this.fDA.bBH()) {
                this.fDA.bBI();
            }
        }
        if (this.dGS) {
            this.aJc();
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" SessionHost=");
        stringBuilder.append(this.dGS);
        return stringBuilder.toString();
    }

    private void aJc() {
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.fDy) {
            this.eO(this.aba());
        }
        if (this.dt != null) {
            this.cx(this.dt);
        }
        if (this.fDA != null) {
            if (this.fDA.bBH()) {
                this.fDA.bBJ();
            } else {
                this.MessageDelegator.bv(this.fDA.getGUID());
            }
        }
        if (this.bp != null) {
            if (this.ab != null) {
                this.aJe();
            }
            this.aJg();
        }
        this.dGS = false;
        this.dGT = null;
        this.dGU = null;
        this.nt = null;
        this.fDz = null;
        this.dt = null;
        this.fDA = null;
        this.fDC = 0;
        this.bp = null;
        this.ab = null;
        this.fDD = null;
        this.abc();
    }

    private void b(hzt hzt2) {
        if (this.dGS) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() Not sessionhost: " + this.toString());
            return;
        }
        if (hzt2.dAn == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() ConfirmationRespose is null.");
            return;
        }
        if (this.dt == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() TimerGUID is null.");
            return;
        }
        if (this.fDB) {
            return;
        }
        this.cx(this.dt);
        this.dt = null;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getTradingInviteButtonType(n2);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                dkh.c(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() Invalid button ordinal provided: " + n2);
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.DECLINE;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    int n3 = this.aaZ().vK().Kw().kP().getNodeID();
                    SFGUID sFGUID = this.aaZ().vK().bu().getGUID();
                    this.a(n3, this.kQ(), sFGUID);
                    return;
                }
                case DECLINE: {
                    this.t(1, this.kQ());
                    break;
                }
                case IGNORE: {
                    this.aaZ().vK().Kw().c(this.fDz, this.dGV, false);
                    this.t(2, this.kQ());
                    break;
                }
                default: {
                    dkh.c(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() Invalid buttontype provided: " + (Object)((Object)sFConfirmationDialogConstants$ButtonTypes));
                }
            }
            this.aJj();
        } else if (sk2 instanceof klt) {
            this.t(4, null);
            this.aJj();
        } else {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleConfirmationResponse() Invalid response received: " + sk2);
            this.t(1, null);
            this.aJj();
        }
    }

    private void a(ejw ejw2) {
        if (ejw2.aDe == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleResourceCreateResponse() Resource received from resourcemanager is null.");
            this.nA();
            return;
        }
        this.fDA = (idp)ejw2.aDe;
        this.fDA.a(this);
        this.fDA.lR(this.dGS);
        this.MessageDelegator.a(this.fDA);
        this.dGT = this.fDA.getGUID();
        if (this.dGS) {
            this.aJh();
        } else {
            this.aJi();
            this.gw(this.BN());
            int n2 = this.uD();
            SFGUID sFGUID = this.ry();
            this.c(this.dGT, n2, sFGUID);
            this.c(this.dGU, n2, sFGUID);
        }
    }

    private void a(fnh fnh2) {
        assert (this.ab == null);
        if (fnh2.awO < 0) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSensorCreateResponse() SensorType is invalid.");
            return;
        }
        if (fnh2.dE == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSensorCreateResponse() ObjectToSenseGUID is null.");
            return;
        }
        if (fnh2.ab == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSensorCreateResponse() SensorGUID is null.");
            return;
        }
        this.ab = fnh2.ab;
        if (this.fDB) {
            this.aJe();
            this.ab = null;
        }
    }

    private void a(kdj kdj2) {
        if (kdj2.Position == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSensorObjectPositionTriggeredMessage() Position is null.");
            return;
        }
        this.fDD = kdj2.Position;
    }

    private void a(bdi bdi2) {
        if (this.ab == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() SensorGUID is null.");
            return;
        }
        if (!this.ab.equals(bdi2.cC())) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() SensorGUID=" + this.ab);
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() Message.FromGUID=" + bdi2.cC());
            return;
        }
    }

    private void b(ixw ixw2) {
        if (this.nt == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSessionEndMessage() TradingSessionHandlerGUID is null. Session has ended.");
            return;
        }
        assert (!this.nt.equals(this.GUID));
        if (!ixw2.cC().equals(this.nt)) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSessionEndMessage() Received message from unknown object.");
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSessionEndMessage() Message.FromGUID=" + ixw2.cC() + " TradingSessionHandlerGUID=" + this.nt);
            return;
        }
        if (this.dGS) {
            ixw2.l(this.GUID);
            ixw2.hD(this.nt);
            this.MessageDelegator.w(ixw2);
            this.aJc();
        } else {
            this.aJc();
        }
    }

    private void a(ady ady2) {
        SFGUID sFGUID = this.aba();
        if (!ady2.cC().equalsObjectSpace(sFGUID)) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSessionEndRequest() Message received from unknown object.");
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSessionEndRequest() FromGUID=" + ady2.cC() + " ClientSessionHandlerGUID=" + sFGUID);
            return;
        }
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSessionEndRequest() Trading session is already stopped.");
            return;
        }
        this.eO(sFGUID);
        this.fDy = false;
        this.nA();
    }

    private void a(akt akt2) {
        if (!akt2.aEY) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleStorageSessionCreateResponse() StorageSession could not be created.");
            dkh.c(5, "SFTradingSessionHandlerServer", "handleStorageSessionCreateResponse() " + this.toString());
            if (!hip.bqA()) assert (false);
        }
    }

    private void a(hpd hpd2) {
        if (hpd2.bT == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleSubscriptionListenerNotificationMessage() ObjectGUID is null.");
            return;
        }
        if (this.fDB) {
            this.aJg();
            return;
        }
        this.nA();
    }

    private void a(dzr dzr2) {
        assert (!this.dGS);
        assert (this.dt == null);
        if (dzr2.dt == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleTimerCreateResponse() TimerGUID is null. Timer could not be created.");
            return;
        }
        this.dt = dzr2.dt;
    }

    private void a(idt idt2) {
        assert (!this.dGS);
        assert (this.dt != null);
        if (idt2.dt == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleTimerTimeoutMessage() TimerGUID is null.");
            return;
        }
        if (!this.dt.equals(idt2.dt)) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleTimerTimeoutMessage() TimerGUID is not equal to Message.TimerGUID.");
            dkh.c(5, "SFTradingSessionHandlerServer", "handleTimerTimeoutMessage() TimerGUID=" + this.dt + " Message.TimerGUID=" + idt2.dt);
            return;
        }
        this.dt = null;
        if (this.fDB) {
            return;
        }
        this.t(4, null);
        this.aJj();
    }

    private void a(ldf ldf2) {
        ldf2.l(this.GUID);
        ldf2.hD(this.aba());
        this.MessageDelegator.w(ldf2);
    }

    private void a(dgn dgn2) {
        assert (dgn2.my != null);
        assert (dgn2.eqF != null);
        assert (dgn2.eqG != null);
        this.dGS = false;
        this.dGV = dgn2.eqF;
        this.nt = dgn2.cC();
        this.fDz = dgn2.my;
        double d2 = this.MessageDelegator.yx().TotalTime + 20.0;
        String[] stringArray = hnm.irw;
        aws aws2 = new aws(this.GUID, d2, dgn2.eqG, stringArray);
        aws2.Title = "";
        SFGUID sFGUID = bvd.f(bvd.cXc, this.uD(), this.ry().getObjectSpaceGUID());
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.GUID, sFGUID);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.H(20.0);
    }

    private void a(dbz dbz2) {
        assert (this.dGS);
        assert (this.ab == null);
        assert (this.bp == null);
        if (!dbz2.enb) {
            switch (dbz2.LZ) {
                case 2: {
                    lns lns2 = dbz2.enc != null ? new lns(dbz2.enc) : new lns("Unknown");
                    this.aaZ().vK().Kw().g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_REQUEST_ADD_IN_IGNORE_LIST, lns2);
                    break;
                }
                case 3: {
                    lns lns3 = dbz2.enc != null ? new lns(dbz2.enc) : new lns("Unknown");
                    this.aaZ().vK().Kw().g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_REQUEST_IN_IGNORE_LIST, lns3);
                    break;
                }
                case 1: {
                    this.aaZ().vK().Kw().a("", SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_REQUEST_REJECTED);
                    break;
                }
                case 4: {
                    this.aaZ().vK().Kw().a("", SFChatConstants$ChatNotificationType.NOTIFICATION_TRADING_REQUEST_TIMED_OUT);
                    break;
                }
                case 5: {
                    this.aaZ().vK().Kw().a("", SFChatConstants$ChatNotificationType.NOTIFICATION_REQUEST_TRADING_PLAYER_DEAD);
                    break;
                }
                case 6: {
                    this.aaZ().vK().Kw().a("", SFChatConstants$ChatNotificationType.NOTIFICATION_REQUEST_MAX_SIMULTANEOUS_TRADING_SESSION);
                    break;
                }
                default: {
                    dkh.c(5, "SFTradingSessionHandlerServer", "handleTradingInviteResponse() Unhandled reason provided: " + dbz2.LZ);
                }
            }
            this.nA();
            return;
        }
        if (dbz2.ano <= 0) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleTradingInviteResponse() ClientNodeID is invalid.");
            return;
        }
        if (dbz2.enc == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleTradingInviteResponse() ParticipantPlayerName is null.");
            return;
        }
        if (dbz2.bp == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleTradingInviteResponse() MeshObjectGUID is null.");
            return;
        }
        if (this.aaZ().vK().cdd().LI().bXW()) {
            this.eO(dbz2.cC());
            this.nA();
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.dGV = dbz2.enc;
        this.nt = dbz2.cC();
        this.fDC = dbz2.ano;
        this.bp = dbz2.bp;
        this.g(lft.ldf, this.GUID.getOSGUID());
        this.aJd();
        this.aJf();
    }

    private void a(bsl bsl2) {
        assert (!this.dGS);
        assert (this.nt != null);
        if (bsl2.bkS == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleTradingSessionSetupRequest() StorageObjectGUID is null.");
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.dGU = bsl2.bkS;
        this.g(lft.ldf, this.GUID.getOSGUID());
    }

    private void a(ckk ckk2) {
        assert (this.dGS);
        if (ckk2.bkS == null) {
            dkh.c(5, "SFTradingSessionHandlerServer", "handleTradingSessionSetupResponse() StorageObjectGUID is null.");
            return;
        }
        this.dGU = ckk2.bkS;
        this.gw(this.BN());
        int n2 = this.uD();
        SFGUID sFGUID = this.ry();
        this.c(this.dGT, n2, sFGUID);
        this.c(this.dGU, n2, sFGUID);
    }

    private void a(ew ew2) {
        assert (this.fDA != null);
        if (this.dGS) {
            if (ew2.cC().equals(this.aba())) {
                ew2.l(this.GUID);
            }
            this.fDA.receiveMessage(ew2);
        } else {
            ew2.l(this.GUID);
            ew2.hD(this.nt);
            this.MessageDelegator.w(ew2);
        }
    }

    private void g(int n2, SFGUID sFGUID) {
        assert (n2 > 0);
        assert (sFGUID != null);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.GUID, bvd.cXv);
        gzg2.ResourceType = n2;
        gzg2.aJF = 1;
        gzg2.UG = sFGUID;
        this.MessageDelegator.w(gzg2);
    }

    private void aJd() {
        assert (this.bp != null);
        jkg jkg2 = (jkg)this.MessageDelegator.a(513, this.GUID, this.bp.getOSGUID());
        jkg2.awO = SFSensorConstants$SensorTypes.POSITION_SENSOR.ordinal();
        jkg2.dE = this.bp;
        this.MessageDelegator.w(jkg2);
    }

    private void aJe() {
        assert (this.ab != null);
        jdp jdp2 = (jdp)this.MessageDelegator.a(515, this.GUID, this.ab);
        jdp2.awP = false;
        this.MessageDelegator.w(jdp2);
    }

    private void gw(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.hQ > 0);
        assert (this.dGT != null);
        assert (this.dGU != null);
        assert (this.dGV != null);
        assert (!this.fDy);
        cjs cjs2 = (cjs)this.MessageDelegator.a(4871, this.GUID, sFGUID);
        cjs2.hQ = this.hQ;
        cjs2.dGS = this.dGS;
        cjs2.dGT = this.dGT;
        cjs2.dGU = this.dGU;
        cjs2.dGV = this.dGV;
        this.MessageDelegator.w(cjs2);
        this.fDy = true;
    }

    private void eO(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (!sFGUID.equals(this.GUID));
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, sFGUID);
        this.MessageDelegator.w(ixw2);
    }

    private void c(SFGUID sFGUID, int n2, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (sFGUID2 != null);
        hxd hxd2 = (hxd)this.MessageDelegator.a(9988, this.GUID, sFGUID);
        hxd2.ano = n2;
        hxd2.my = sFGUID2;
        this.MessageDelegator.w(hxd2);
    }

    private void aJf() {
        assert (this.bp != null);
        SFGUID sFGUID = this.aaZ().vK().Kw().kP();
        SFGUID sFGUID2 = bvd.i(bvd.cVZ, this.bp.getNodeID());
        dqr dqr2 = (dqr)this.MessageDelegator.a(21766, this.GUID, sFGUID2);
        dqr2.mv = sFGUID;
        dqr2.bT = this.bp;
        this.MessageDelegator.w(dqr2);
    }

    private void aJg() {
        assert (this.bp != null);
        SFGUID sFGUID = this.aaZ().vK().Kw().kP();
        SFGUID sFGUID2 = bvd.i(bvd.cVZ, this.bp.getNodeID());
        cox cox2 = (cox)this.MessageDelegator.a(21767, this.GUID, sFGUID2);
        cox2.mv = sFGUID;
        cox2.bT = this.bp;
        this.MessageDelegator.w(cox2);
    }

    private void H(double d2) {
        assert (!this.dGS);
        assert (d2 > 0.0);
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = 1;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = d2;
        this.MessageDelegator.w(bbw2);
    }

    private void cx(SFGUID sFGUID) {
        assert (!this.dGS);
        assert (sFGUID != null);
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = 1;
        cju2.dt = sFGUID;
        cju2.dGW = false;
        this.MessageDelegator.w(cju2);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, String string, String string2) {
        assert (this.dGS);
        assert (this.nt == null);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (string != null);
        assert (string2 != null);
        dgn dgn2 = (dgn)this.MessageDelegator.a(18433, this.GUID, sFGUID);
        dgn2.mP(true);
        dgn2.my = sFGUID2;
        dgn2.eqF = string;
        dgn2.eqG = string2;
        this.MessageDelegator.w(dgn2);
    }

    private void t(int n2, String string) {
        assert (!this.dGS);
        assert (this.nt != null);
        assert (n2 > 0);
        dbz dbz2 = (dbz)this.MessageDelegator.a(18434, this.GUID, this.nt);
        dbz2.enb = false;
        dbz2.LZ = n2;
        dbz2.ano = 0;
        dbz2.enc = string;
        dbz2.bp = null;
        this.MessageDelegator.w(dbz2);
        this.nt = null;
        this.fDz = null;
    }

    private void a(int n2, String string, SFGUID sFGUID) {
        assert (!this.dGS);
        assert (this.nt != null);
        assert (n2 > 0);
        assert (string != null);
        assert (sFGUID != null);
        dbz dbz2 = (dbz)this.MessageDelegator.a(18434, this.GUID, this.nt);
        dbz2.mP(true);
        dbz2.enb = true;
        dbz2.ano = n2;
        dbz2.enc = string;
        dbz2.bp = sFGUID;
        this.MessageDelegator.w(dbz2);
    }

    private void aJh() {
        assert (this.dGS);
        assert (this.nt != null);
        assert (this.dGT != null);
        bsl bsl2 = (bsl)this.MessageDelegator.a(18435, this.GUID, this.nt);
        bsl2.bkS = this.dGT;
        this.MessageDelegator.w(bsl2);
    }

    private void aJi() {
        assert (!this.dGS);
        assert (this.nt != null);
        assert (this.dGT != null);
        ckk ckk2 = (ckk)this.MessageDelegator.a(18436, this.GUID, this.nt);
        ckk2.bkS = this.dGT;
        this.MessageDelegator.w(ckk2);
    }

    private void aJj() {
        assert (!this.dGS);
        assert (!this.fDB);
        assert (this.nt == null);
        this.fDB = true;
        this.aJc();
    }
}

