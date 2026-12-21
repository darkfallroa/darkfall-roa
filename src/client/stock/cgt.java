// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class cgt
extends cgf {
    private boolean ozo = false;
    private SFGUID ozp = null;
    private aiq egl = null;
    private Map ozq = ner.rzk();
    private Map ozr = ner.rzk();
    private Map ozs = ner.rzk();

    public final void aaf(aiq aiq2) {
        this.egl = aiq2;
    }

    public void aaf(cux cux2) {
        this.ozo = true;
        this.egl = cux2.bes();
        SFGUID sFGUID = this.egl.asi();
        this.ozp = net.aal(net.ozp, sFGUID.getNodeID(), this.GUID.getObjectSpaceGUID());
    }

    public void fvu() {
        this.ozo = false;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.log() == 270) {
            lzy lzy2 = (lzy)sFMiddlewareMessage;
            if (lzy2.biuk.equals("spenefett.request.systemrequest.SFSystemIProfRoutedRequest")) {
                this.amk("Incorrect node id specified for SFSystemIProfRoutedRequest!");
                return;
            }
            if (lzy2.biuk.equals("spenefett.request.systemrequest.SFSystemDebugInfoRoutedRequest")) {
                this.amk("Incorrect node id specified for SFSystemDebugInfoRoutedRequest!");
                return;
            }
            if (lzy2.biuk.equals("spenefett.request.containmentrequest.SFDistributionReportContainmentRequest")) {
                this.amk("Incorrect node id specified for SFDistributionReportContainmentRequest!");
                return;
            }
            if (lzy2.biuk.equals("spenefett.request.relationrequest.SFDistributionReportRelationRequest")) {
                this.amk("Incorrect node id specified for SFDistributionReportRelationRequest!");
                return;
            }
            if (lzy2.biuk.equals("spenefett.request.sensorrequest.SFDistributionReportSensorRequest")) {
                this.amk("Incorrect node id specified for SFDistributionReportSensorRequest!");
                return;
            }
            if (lzy2.biuk.equals("spenefett.request.timerrequest.SFDistributionReportTimerRequest")) {
                this.amk("Incorrect node id specified for SFDistributionReportTimerRequest!");
                return;
            }
            if (lzy2.biuk.equals("spenefett.response.systemresponse.SFSystemIProfResponse")) {
                return;
            }
            if (lzy2.biuk.equals("spenefett.gamelogic.message.command.SFCommandEngineOutputMessage")) {
                return;
            }
            if (lzy2.biuk.equals("spenefett.gamelogic.message.command.SFCommandEngineSystemIProfReportMessage")) {
                nhv.aav(5, this.getClass().getSimpleName(), " OrgToGUID = " + String.valueOf(lzy2.acon) + " OrgFromGUID = " + String.valueOf(lzy2.nvz));
                fed fed2 = (fed)this.ozr.get(lzy2.acon.getNodeID());
                if (fed2 != null) {
                    this.MessageDelegator.abd(fed2);
                } else {
                    mnx mnx2 = (mnx)this.ozs.get(lzy2.acon.getNodeID());
                    if (mnx2 != null) {
                        this.MessageDelegator.aaa(mnx2);
                    }
                }
                return;
            }
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 16655: {
                fec fec2 = (fec)sFMessageBase;
                if (this.egl != null && !this.egl.azx().hasCommandEngineSystemDebugInfoMessageAccess(fec2)) break;
                this.aaa(fec2);
                break;
            }
            case 16656: {
                fed fed2 = (fed)sFMessageBase;
                if (this.egl != null && !this.egl.azx().hasCommandEngineSystemIProfControlMessageAccess(fed2)) break;
                this.aab(fed2);
                break;
            }
            case 16657: {
                this.aaa((fee)sFMessageBase);
                break;
            }
            case 5642: {
                gds gds2 = (gds)sFMessageBase;
                fed fed3 = (fed)this.ozq.remove(gds2.aai);
                if (gds2.NodeID == -1) break;
                fed3.agwx = "";
                fed3.NodeID = gds2.NodeID;
                this.aab(fed3);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 6401: {
                this.aaa((mtr)sFResponseBase);
                break;
            }
            case 6402: {
                this.aaa((mts)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aaa(fec fec2) {
        if (fec2.Type <= 7) {
            mnt mnt2 = (mnt)this.MessageDelegator.aae(3845);
            mnt2.jjq = new SFGUID(fec2.NodeID, 0, 0);
            mnt2.bmnj = fec2.Type;
            mnt2.agwu = 2;
            mnt2.agwb = fec2.agwb;
            mnt2.agwc = fec2.agwc;
            mnt2.blu(this.getGUID());
            mnt2.avf(false);
            mnt2.bjk(false);
            this.MessageDelegator.aaa(mnt2);
        } else if (fec2.Type == 8) {
            mhm mhm2 = (mhm)this.MessageDelegator.aae(2825);
            mhm2.blu(this.getGUID());
            mhm2.avf(false);
            mhm2.bjk(false);
            mhm2.bkrj = 1;
            mhm2.jjq = new SFGUID(fec2.NodeID, 0, 0);
            this.MessageDelegator.aaa(mhm2);
        } else if (fec2.Type == 9) {
            mky mky2 = (mky)this.MessageDelegator.aae(783);
            mky2.blu(this.getGUID());
            mky2.avf(false);
            mky2.bjk(false);
            mky2.qqb = SFGUID.RESERVED_GUID;
            mky2.qqc = SFGUID.RESERVED_GUID;
            mky2.RelationGUID = SFGUID.RESERVED_GUID;
            mky2.jjq = new SFGUID(fec2.NodeID, 0, 0);
            this.MessageDelegator.aaa(mky2);
        } else if (fec2.Type == 10) {
            mmn mmn2 = (mmn)this.MessageDelegator.aae(538);
            mmn2.blu(this.getGUID());
            mmn2.avf(false);
            mmn2.bjk(false);
            mmn2.dhk = SFGUID.RESERVED_GUID;
            mmn2.jjq = new SFGUID(fec2.NodeID, 0, 0);
            this.MessageDelegator.aaa(mmn2);
        } else if (fec2.Type == 11) {
            mox mox2 = (mox)this.MessageDelegator.aae(2311);
            mox2.blu(this.getGUID());
            mox2.avf(false);
            mox2.bjk(false);
            mox2.evk = SFGUID.RESERVED_GUID;
            mox2.jjq = new SFGUID(fec2.NodeID, 0, 0);
            this.MessageDelegator.aaa(mox2);
        } else if (fec2.Type == 12) {
            mhm mhm3 = (mhm)this.MessageDelegator.aae(2825);
            mhm3.blu(this.getGUID());
            mhm3.avf(false);
            mhm3.bjk(false);
            mhm3.bkrj = 2;
            mhm3.Position = fec2.Position;
            mhm3.jjq = new SFGUID(fec2.NodeID, 0, 0);
            this.MessageDelegator.aaa(mhm3);
        }
    }

    private void aab(fed fed2) {
        if (fed2.agwx != null && !fed2.agwx.equals("")) {
            this.ozq.put(fed2.agwx, fed2);
            gds gds2 = (gds)this.MessageDelegator.aap(5642, this.getGUID(), net.aagg);
            gds2.aai = fed2.agwx;
            this.MessageDelegator.abc(gds2);
            return;
        }
        if (this.ozo && (fed2.aja == 2 || fed2.aja == 1)) {
            fed2.aal(fed2.ess());
            SFGUID sFGUID = new SFGUID(fed2.NodeID, net.ozp.getObjectSpaceGUID(), net.ozp.getObjectGUID());
            fed2.bfa(sFGUID);
            this.MessageDelegator.abc(fed2);
            fed fed3 = (fed)this.MessageDelegator.aap(16656, this.getGUID(), sFGUID);
            fed3.agwr = 1;
            fed3.agws = false;
            fed3.NodeID = fed2.NodeID;
            fed3.aja = fed2.aja;
            this.ozr.put(fed2.aej().getNodeID(), fed3);
        } else {
            if (!this.ozo) {
                this.ozp = fed2.aej();
            }
            mnx mnx2 = (mnx)this.MessageDelegator.aae(3842);
            mnx2.blu(this.getGUID());
            mnx2.avf(false);
            mnx2.bjk(false);
            mnx2.jjq = new SFGUID(fed2.NodeID, 0, 0);
            mnx2.agwr = fed2.agwr;
            mnx2.agws = fed2.agws;
            mnx2.agwt = fed2.agwt;
            mnx2.agwu = fed2.agwu;
            mnx2.agwv = fed2.agwv;
            mnx2.agww = fed2.agww;
            if ((fed2.agwr & 1) == 1) {
                mnx2.agwr |= 0x80 | 0x100;
                mnx2.bmof = fed2.agws;
                mnx2.bmog = false;
            }
            this.MessageDelegator.aaa(mnx2);
            mnx mnx3 = (mnx)this.MessageDelegator.aae(3842);
            mnx3.blu(this.getGUID());
            mnx3.avf(false);
            mnx3.bjk(false);
            mnx3.jjq = new SFGUID(fed2.NodeID, 0, 0);
            mnx3.agwr = 1 | 2 | 0x80;
            mnx3.agws = false;
            mnx3.agwt = false;
            mnx3.bmof = false;
            this.ozs.put(fed2.aej().getNodeID(), mnx3);
        }
    }

    private void aaa(fee fee2) {
        fee2.aal(fee2.ess());
        fee2.bfa(this.ozp);
        this.MessageDelegator.abc(fee2);
    }

    private void aaa(mtr mtr2) {
        this.amk(mtr2.bngv);
    }

    private void aaa(mts mts2) {
        fee fee2 = (fee)this.MessageDelegator.aap(16657, this.GUID, this.ozp);
        fee2.agwy = mts2.agwy;
        fee2.agwz = mts2.agwz;
        fee2.agxa = mts2.agxa;
        this.MessageDelegator.abd(fee2);
    }

    private void amk(String string) {
        feb feb2 = (feb)this.MessageDelegator.aap(16654, this.GUID, this.ozp);
        feb2.agvo = string;
        this.MessageDelegator.abd(feb2);
    }
}

