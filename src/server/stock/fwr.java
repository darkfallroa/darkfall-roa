// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fwr
extends bje {
    private boolean gXe = false;
    private boolean gXf = false;
    private SFGUID L = null;
    private SFGUID dNt = null;
    private SFGUID dNu = null;
    private SFGUID ab = null;

    public fwr(int n2) {
        super(n2, true);
    }

    public boolean ai(SFVector3 sFVector3) {
        if (this.cvj == null || sFVector3 == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "isTooFarAway() BankPosition=" + this.cvj + " Position=" + sFVector3);
            assert (false);
            return true;
        }
        float f2 = Math.abs(this.cvj.distanceLength(sFVector3));
        float f3 = 6.5f;
        ecf ecf2 = null;
        ecf2 = (ecf)hsj.bwG().get(lft.lcT);
        if (ecf2 != null) {
            f3 = ecf2.feb;
        }
        return f2 > f3;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4865: {
                this.a((cmx)sFMessageBase);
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
            case 9990: {
                this.a((aij)sFMessageBase);
                break;
            }
            case 13851: {
                this.a((geq)sFMessageBase);
                break;
            }
            case 13892: {
                this.a((frg)sFMessageBase);
                break;
            }
            case 25864: {
                this.aaZ().receiveMessage(sFMessageBase);
                break;
            }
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void nA() {
        assert (this.dwf == SFSessionHandler$States.SESSION_STARTED);
        this.aXG();
    }

    private void aXG() {
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.gXe) {
            this.eO(this.aNR);
        }
        if (this.gXf) {
            this.eO(this.aba());
        }
        if (this.cvi.isDynamicBank() && this.cvi.isRequireAccessCheck() && this.cvi.isClanBank()) {
            this.aXH();
        }
        if (this.dNu != null && this.ab != null) {
            this.aJe();
        }
        this.cvi = null;
        this.aNR = null;
        this.cvj = null;
        this.L = null;
        this.dNt = null;
        this.dNu = null;
        this.ab = null;
        this.abc();
    }

    private void a(frg frg2) {
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleClanBankAccessRemoveMessage() Bank session is already stopped.");
            return;
        }
        this.aXG();
    }

    private void a(geq geq2) {
        assert (this.aNR == null);
        assert (this.L != null);
        if (geq2.hgP == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleClanVaultSessionResponse() ClanVaultGUID is null.");
            this.cvi = null;
            this.aNR = null;
            this.cvj = null;
            this.L = null;
            this.abc();
            return;
        }
        this.aNR = geq2.hgP;
        this.i(this.BN().getNodeID(), this.ry());
    }

    private void a(cmx cmx2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        this.cvi = SFSessionConstants$BankTypes.getBankType(cmx2.dNs);
        if (this.cvi == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankTypeOrdinal is invalid.");
            return;
        }
        if (cmx2.cvj == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankPosition is null.");
            return;
        }
        if (this.cvi.isClanBank()) {
            if (cmx2.L == null) {
                dkh.c(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() ClanGUID is null.");
                return;
            }
            if (this.cvi.isDynamicBank() && cmx2.dNt == null) {
                dkh.c(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankAccessManagerGUID is null.");
                return;
            }
        } else if (this.cvi.isPersonalBank()) {
            if (cmx2.aNR == null) {
                dkh.c(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankGUID is null.");
                return;
            }
        } else {
            if (cmx2.aNR == null) {
                dkh.c(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankGUID is null.");
                return;
            }
            if (cmx2.dNt == null) {
                dkh.c(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankAccessManagerGUID is null.");
                return;
            }
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        if (this.cvi.isClanBank()) {
            this.aNR = null;
            this.cvj = new SFVector3(cmx2.cvj);
            this.L = cmx2.L;
            this.dNt = cmx2.dNt;
            this.aXI();
        } else if (this.cvi.isPersonalBank()) {
            this.aNR = cmx2.aNR;
            this.cvj = new SFVector3(cmx2.cvj);
            this.L = null;
            this.dNt = null;
            this.i(this.BN().getNodeID(), this.ry());
        } else {
            this.aNR = cmx2.aNR;
            this.cvj = new SFVector3(cmx2.cvj);
            this.L = null;
            this.dNt = cmx2.dNt;
            this.dNu = cmx2.dNu;
            this.i(this.BN().getNodeID(), this.ry());
            if (this.cvi.isShipStrongBoxBank()) {
                this.aJd();
            }
        }
    }

    private void aJd() {
        if (this.dNu == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "sendSensorCreateRequest() BankMeshObjectGUID == NULL");
            assert (false);
            return;
        }
        if (!this.cvi.isShipStrongBoxBank()) {
            dkh.c(5, "SFBankSessionHandlerServer", "sendSensorCreateRequest() wrong bank type");
            assert (false);
            return;
        }
        jkg jkg2 = (jkg)this.MessageDelegator.a(513, this.GUID, this.dNu.getOSGUID());
        jkg2.awO = SFSensorConstants$SensorTypes.POSITION_SENSOR.ordinal();
        jkg2.dE = this.dNu;
        this.MessageDelegator.w(jkg2);
    }

    private void a(fnh fnh2) {
        if (this.ab != null) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() There is already a sensor attached.");
            assert (false);
            return;
        }
        if (!this.cvi.isShipStrongBoxBank()) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() wrong bank type");
            assert (false);
            return;
        }
        if (fnh2.awO < 0) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() SensorType is invalid.");
            assert (false);
            return;
        }
        if (fnh2.dE == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() ObjectToSenseGUID is null.");
            assert (false);
            return;
        }
        if (fnh2.ab == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() SensorGUID is null.");
            assert (false);
            return;
        }
        this.ab = fnh2.ab;
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            this.aJe();
            this.ab = null;
        }
    }

    private void aJe() {
        if (this.ab == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "sendSensorRemoveRequest() SensorGUID == NULL.");
            assert (false);
            return;
        }
        if (!this.cvi.isShipStrongBoxBank()) {
            dkh.c(5, "SFBankSessionHandlerServer", "sendSensorRemoveRequest() wrong bank type");
            assert (false);
            return;
        }
        jdp jdp2 = (jdp)this.MessageDelegator.a(515, this.GUID, this.ab);
        jdp2.awP = false;
        this.MessageDelegator.w(jdp2);
    }

    private void a(kdj kdj2) {
        if (!this.cvi.isShipStrongBoxBank()) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorObjectPositionTriggeredMessage() wrong bank type");
            assert (false);
            return;
        }
        if (kdj2.Position == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorObjectPositionTriggeredMessage() Position is null.");
            return;
        }
        this.cvj = kdj2.Position;
    }

    private void a(bdi bdi2) {
        if (!this.cvi.isShipStrongBoxBank()) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() wrong bank type");
            assert (false);
            return;
        }
        if (this.ab == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() SensorGUID is null.");
            return;
        }
        if (!this.ab.equals(bdi2.cC())) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() SensorGUID=" + this.ab);
            dkh.c(5, "SFBankSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() Message.FromGUID=" + bdi2.cC());
            return;
        }
    }

    private void a(ady ady2) {
        SFGUID sFGUID = this.aba();
        if (!ady2.cC().equals(sFGUID) && !ady2.cC().equals(this.aNR)) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSessionEndRequest() Message received from unknown object: " + ady2.cC());
            dkh.c(5, "SFBankSessionHandlerServer", "handleSessionEndRequest() ClientSessionHandlerGUID=" + sFGUID);
            dkh.c(5, "SFBankSessionHandlerServer", "handleSessionEndRequest() BankGUID=" + this.aNR);
            return;
        }
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleSessionEndRequest() Bank session is already stopped.");
            return;
        }
        this.aXG();
    }

    private void a(aij aij2) {
        if (this.aNR == null) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleStorageObjectAwaitingRemovalMessage() BankGUID is null.");
            return;
        }
        if (!this.aNR.equals(aij2.cC())) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleStorageObjectAwaitingRemovalMessage() BankGUID=" + this.aNR + " Message.FromGUID=" + aij2.cC());
            return;
        }
        this.aXG();
    }

    private void a(akt akt2) {
        assert (this.cvi != null);
        assert (this.aNR != null);
        assert (this.cvj != null);
        if (this.cvi.isShipStrongBoxBank()) assert (this.dNu != null);
        assert (!this.gXf);
        if (!akt2.aEY) {
            dkh.c(5, "SFBankSessionHandlerServer", "handleStorageSessionCreateResponse() StorageSession could not be created.");
            this.aXG();
            return;
        }
        this.gXf = true;
        cmx cmx2 = (cmx)this.MessageDelegator.a(4865, this.GUID, this.BN());
        cmx2.hQ = this.hQ;
        cmx2.dNs = this.cvi.ordinal();
        cmx2.aNR = this.aNR;
        cmx2.cvj = this.cvj;
        this.MessageDelegator.w(cmx2);
    }

    private void aXH() {
        assert (this.cvi != null);
        assert (this.cvi.isClanBank());
        assert (this.dNt != null);
        frg frg2 = (frg)this.MessageDelegator.a(13892, this.GUID, this.dNt);
        frg2.my = this.ry();
        this.MessageDelegator.w(frg2);
    }

    private void aXI() {
        assert (this.aNR == null);
        assert (this.L != null);
        if (this.ry() == null) {
            this.cvi = null;
            this.aNR = null;
            this.cvj = null;
            this.L = null;
            this.abc();
            return;
        }
        bsk bsk2 = (bsk)this.MessageDelegator.a(13850, this.GUID, this.L);
        bsk2.kT = this.ry();
        this.MessageDelegator.w(bsk2);
    }

    private void eO(SFGUID sFGUID) {
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        assert (sFGUID != null);
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, sFGUID);
        this.MessageDelegator.w(ixw2);
    }

    private void i(int n2, SFGUID sFGUID) {
        assert (this.aNR != null);
        assert (n2 > 0);
        assert (sFGUID != null);
        hxd hxd2 = (hxd)this.MessageDelegator.a(9988, this.GUID, this.aNR);
        hxd2.ano = n2;
        hxd2.my = sFGUID;
        this.MessageDelegator.w(hxd2);
        this.gXe = true;
    }
}

