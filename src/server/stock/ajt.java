// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class ajt
extends esw {
    private boolean aDw = false;
    private SFGUID aDx = null;
    private jis aDy = null;
    private Map aDz = kvs.cgz();
    private Map aDA = kvs.cgz();
    private Map aDB = kvs.cgz();

    public final void b(jis jis2) {
        this.aDy = jis2;
    }

    public void a(beo beo2) {
        this.aDw = true;
        this.aDy = beo2.Kw();
        SFGUID sFGUID = this.aDy.kP();
        this.aDx = bvd.f(bvd.aDx, sFGUID.getNodeID(), this.GUID.getObjectSpaceGUID());
    }

    public void xU() {
        this.aDw = false;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.getMessageType() == 270) {
            dky dky2 = (dky)sFMiddlewareMessage;
            if (dky2.eud.equals("spenefett.request.systemrequest.SFSystemIProfRoutedRequest")) {
                this.ci("Incorrect node id specified for SFSystemIProfRoutedRequest!");
                return;
            }
            if (dky2.eud.equals("spenefett.request.systemrequest.SFSystemDebugInfoRoutedRequest")) {
                this.ci("Incorrect node id specified for SFSystemDebugInfoRoutedRequest!");
                return;
            }
            if (dky2.eud.equals("spenefett.request.containmentrequest.SFDistributionReportContainmentRequest")) {
                this.ci("Incorrect node id specified for SFDistributionReportContainmentRequest!");
                return;
            }
            if (dky2.eud.equals("spenefett.request.relationrequest.SFDistributionReportRelationRequest")) {
                this.ci("Incorrect node id specified for SFDistributionReportRelationRequest!");
                return;
            }
            if (dky2.eud.equals("spenefett.request.sensorrequest.SFDistributionReportSensorRequest")) {
                this.ci("Incorrect node id specified for SFDistributionReportSensorRequest!");
                return;
            }
            if (dky2.eud.equals("spenefett.request.timerrequest.SFDistributionReportTimerRequest")) {
                this.ci("Incorrect node id specified for SFDistributionReportTimerRequest!");
                return;
            }
            if (dky2.eud.equals("spenefett.response.systemresponse.SFSystemIProfResponse")) {
                return;
            }
            if (dky2.eud.equals("spenefett.gamelogic.message.command.SFCommandEngineOutputMessage")) {
                return;
            }
            if (dky2.eud.equals("spenefett.gamelogic.message.command.SFCommandEngineSystemIProfReportMessage")) {
                dkh.c(5, this.getClass().getSimpleName(), " OrgToGUID = " + dky2.euc + " OrgFromGUID = " + dky2.eub);
                nn nn2 = (nn)this.aDA.get(dky2.euc.getNodeID());
                if (nn2 != null) {
                    this.MessageDelegator.w(nn2);
                } else {
                    bww bww2 = (bww)this.aDB.get(dky2.euc.getNodeID());
                    if (bww2 != null) {
                        this.MessageDelegator.a(bww2);
                    }
                }
                return;
            }
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 16655: {
                gxl gxl2 = (gxl)sFMessageBase;
                if (this.aDy != null && !this.aDy.bRw().hasCommandEngineSystemDebugInfoMessageAccess(gxl2)) break;
                this.a(gxl2);
                break;
            }
            case 16656: {
                nn nn2 = (nn)sFMessageBase;
                if (this.aDy != null && !this.aDy.bRw().hasCommandEngineSystemIProfControlMessageAccess(nn2)) break;
                this.b(nn2);
                break;
            }
            case 16657: {
                this.a((kav)sFMessageBase);
                break;
            }
            case 5642: {
                qz qz2 = (qz)sFMessageBase;
                nn nn3 = (nn)this.aDz.remove(qz2.rH);
                if (qz2.NodeID == -1) break;
                nn3.HG = "";
                nn3.NodeID = qz2.NodeID;
                this.b(nn3);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 6401: {
                this.a((ezs)sFResponseBase);
                break;
            }
            case 6402: {
                this.a((avk)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void a(gxl gxl2) {
        if (gxl2.Type <= 7) {
            czw czw2 = (czw)this.MessageDelegator.ef(3845);
            czw2.ddr = new SFGUID(gxl2.NodeID, 0, 0);
            czw2.hfo = gxl2.Type;
            czw2.HD = 2;
            czw2.hfp = gxl2.hfp;
            czw2.hfq = gxl2.hfq;
            czw2.i(this.getGUID());
            czw2.mP(false);
            czw2.ey(false);
            this.MessageDelegator.a(czw2);
        } else if (gxl2.Type == 8) {
            crg crg2 = (crg)this.MessageDelegator.ef(2825);
            crg2.i(this.getGUID());
            crg2.mP(false);
            crg2.ey(false);
            crg2.dTN = 1;
            crg2.ddr = new SFGUID(gxl2.NodeID, 0, 0);
            this.MessageDelegator.a(crg2);
        } else if (gxl2.Type == 9) {
            erk erk2 = (erk)this.MessageDelegator.ef(783);
            erk2.i(this.getGUID());
            erk2.mP(false);
            erk2.ey(false);
            erk2.amv = SFGUID.RESERVED_GUID;
            erk2.amw = SFGUID.RESERVED_GUID;
            erk2.RelationGUID = SFGUID.RESERVED_GUID;
            erk2.ddr = new SFGUID(gxl2.NodeID, 0, 0);
            this.MessageDelegator.a(erk2);
        } else if (gxl2.Type == 10) {
            fbi fbi2 = (fbi)this.MessageDelegator.ef(538);
            fbi2.i(this.getGUID());
            fbi2.mP(false);
            fbi2.ey(false);
            fbi2.ab = SFGUID.RESERVED_GUID;
            fbi2.ddr = new SFGUID(gxl2.NodeID, 0, 0);
            this.MessageDelegator.a(fbi2);
        } else if (gxl2.Type == 11) {
            dzt dzt2 = (dzt)this.MessageDelegator.ef(2311);
            dzt2.i(this.getGUID());
            dzt2.mP(false);
            dzt2.ey(false);
            dzt2.dt = SFGUID.RESERVED_GUID;
            dzt2.ddr = new SFGUID(gxl2.NodeID, 0, 0);
            this.MessageDelegator.a(dzt2);
        } else if (gxl2.Type == 12) {
            crg crg3 = (crg)this.MessageDelegator.ef(2825);
            crg3.i(this.getGUID());
            crg3.mP(false);
            crg3.ey(false);
            crg3.dTN = 2;
            crg3.Position = gxl2.Position;
            crg3.ddr = new SFGUID(gxl2.NodeID, 0, 0);
            this.MessageDelegator.a(crg3);
        }
    }

    private void b(nn nn2) {
        if (nn2.HG != null && !nn2.HG.equals("")) {
            this.aDz.put(nn2.HG, nn2);
            qz qz2 = (qz)this.MessageDelegator.a(5642, this.getGUID(), bvd.cWf);
            qz2.rH = nn2.HG;
            this.MessageDelegator.d(qz2);
            return;
        }
        if (this.aDw && (nn2.HH == 2 || nn2.HH == 1)) {
            nn2.l(nn2.alC());
            SFGUID sFGUID = new SFGUID(nn2.NodeID, bvd.aDx.getObjectSpaceGUID(), bvd.aDx.getObjectGUID());
            nn2.hD(sFGUID);
            this.MessageDelegator.d(nn2);
            nn nn3 = (nn)this.MessageDelegator.a(16656, this.getGUID(), sFGUID);
            nn3.HA = 1;
            nn3.HB = false;
            nn3.NodeID = nn2.NodeID;
            nn3.HH = nn2.HH;
            this.aDA.put(nn2.cC().getNodeID(), nn3);
        } else {
            if (!this.aDw) {
                this.aDx = nn2.cC();
            }
            bww bww2 = (bww)this.MessageDelegator.ef(3842);
            bww2.i(this.getGUID());
            bww2.mP(false);
            bww2.ey(false);
            bww2.ddr = new SFGUID(nn2.NodeID, 0, 0);
            bww2.HA = nn2.HA;
            bww2.HB = nn2.HB;
            bww2.HC = nn2.HC;
            bww2.HD = nn2.HD;
            bww2.HE = nn2.HE;
            bww2.HF = nn2.HF;
            if ((nn2.HA & 1) == 1) {
                bww2.HA |= 0x80 | 0x100;
                bww2.iGP = nn2.HB;
                bww2.iGQ = false;
            }
            this.MessageDelegator.a(bww2);
            bww bww3 = (bww)this.MessageDelegator.ef(3842);
            bww3.i(this.getGUID());
            bww3.mP(false);
            bww3.ey(false);
            bww3.ddr = new SFGUID(nn2.NodeID, 0, 0);
            bww3.HA = 1 | 2 | 0x80;
            bww3.HB = false;
            bww3.HC = false;
            bww3.iGP = false;
            this.aDB.put(nn2.cC().getNodeID(), bww3);
        }
    }

    private void a(kav kav2) {
        kav2.l(kav2.alC());
        kav2.hD(this.aDx);
        this.MessageDelegator.d(kav2);
    }

    private void a(ezs ezs2) {
        this.ci(ezs2.fTc);
    }

    private void a(avk avk2) {
        kav kav2 = (kav)this.MessageDelegator.a(16657, this.GUID, this.aDx);
        kav2.bkH = avk2.bkH;
        kav2.bkI = avk2.bkI;
        kav2.bkJ = avk2.bkJ;
        this.MessageDelegator.w(kav2);
    }

    private void ci(String string) {
        dzs dzs2 = (dzs)this.MessageDelegator.a(16654, this.GUID, this.aDx);
        dzs2.eND = string;
        this.MessageDelegator.w(dzs2);
    }
}

