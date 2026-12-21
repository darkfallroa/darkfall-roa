// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class pyw
extends cgf
implements cgj {
    private SFAnimatedMeshObjectClient qmo = null;
    cow bwye = null;
    private SFGUID cbzm = null;
    private int[] cbzn = new int[255];
    int State = 65539;
    float MaxVelocity = 0.0f;
    int cbzo = 0;

    @Override
    public void initialize() {
        lvo lvo2 = new lvo(false);
        this.qmo = (SFAnimatedMeshObjectClient)lvo2.aad("dwarf_f.xml", SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (this.qmo == null) {
            return;
        }
        this.qmo.setGUID(this.MessageDelegator.kbu());
        this.qmo.ado(SFWorldbuilderGlobals.bvxf.createCopy());
        this.qmo.aag(new nir());
        this.MessageDelegator.aaa(this.qmo);
        this.bwye = new cow();
        this.bwye.aab(this.qmo);
        this.bwye.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bwye);
        mhi mhi2 = (mhi)this.MessageDelegator.aae(2052);
        mhi2.bkqo = 7195;
        mhi2.afs = this.GUID;
        mhi2.ayg = net.bbr;
        mhi2.aob = net.bpbi;
        mhi2.eer = this.qmo.getGUID();
        mhi2.bkoy = 2040030;
        mhi2.ssj = 0.3f;
        mhi2.bkqt = 0.5f;
        mhi2.bkqu = 3.5f;
        mhi2.bkqp = false;
        mhi2.Active = true;
        mhi2.aicu = new SFVector3(0.0f, 1.5f, 0.0f);
        this.MessageDelegator.aaa(mhi2);
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.ajnu = true;
        mkv2.afs = this.GUID;
        mkv2.blwj = 6145;
        mkv2.bloo = 1.1E-4f;
        mkv2.blop = 1.1E-4f;
        mkv2.eer = this.GUID;
        mkv2.njs = true;
        this.MessageDelegator.aaa(mkv2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 5376 && this.cbzm == null) {
            this.cbzm = sFResponseBase.gau();
            mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
            mkj2.drg(8);
            mkj2.bjk(false);
            mkj2.blu(this.GUID);
            mkj2.ahm(this.qmo.gau());
            mkj2.bmh(this.cbzm);
            this.MessageDelegator.aaa(mkj2);
        }
    }

    @Override
    public void cleanUp() {
        if (this.qmo != null) {
            this.MessageDelegator.aoi(this.bwye.getGUID());
            this.bwye = null;
            mgx mgx2 = (mgx)this.MessageDelegator.aae(2057);
            mgx2.dpd(2);
            mgx2.bgk(net.bbr);
            mgx2.aak(net.bpbi);
            mgx2.blu(this.GUID);
            this.MessageDelegator.aaa(mgx2);
            mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
            mkv2.ajnu = false;
            mkv2.afs = this.GUID;
            mkv2.blwj = 2;
            mkv2.eer = this.cbzm;
            this.MessageDelegator.aaa(mgx2);
            this.MessageDelegator.aoi(this.qmo.getGUID());
            this.qmo = null;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        SFVector3 sFVector3;
        SFObject sFObject;
        if (this.qmo != null && (sFObject = this.MessageDelegator.kbw().kbs().aad(net.bbr)) != null) {
            dpv dpv2 = (dpv)sFObject;
            sFVector3 = dpv2.getRotation().shq();
            this.qmo.adq(new SFVector3(0.0f, sFVector3.y + 3.14f, 0.0f));
        }
        int n = 65539;
        float f = 0.0f;
        sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        if (this.cbzn[17] == 1) {
            sFVector3.add(new SFVector3(0.0f, 0.0f, -1.0f));
            n = 0x10000E;
            f = 3.7f;
            if (this.cbzn[42] == 1) {
                n = 0x100190;
                f = 5.5f;
            }
        }
        if (this.cbzn[30] == 1) {
            sFVector3.add(new SFVector3(1.0f, 0.0f, 0.0f));
            n = 0x100011;
            f = 2.8f;
        }
        if (this.cbzn[32] == 1) {
            sFVector3.add(new SFVector3(-1.0f, 0.0f, 0.0f));
            n = 0x100010;
            f = 2.8f;
        }
        if (this.cbzn[31] == 1) {
            sFVector3.add(new SFVector3(0.0f, 0.0f, 1.0f));
            n = 983050;
            f = 2.5f;
        }
        if (this.cbzn[17] == 1 && this.cbzn[30] == 1) {
            n = 0x100012;
        }
        if (this.cbzn[17] == 1 && this.cbzn[32] == 1) {
            n = 0x10000F;
        }
        if (this.cbzn[31] == 1 && this.cbzn[30] == 1) {
            n = 983051;
        }
        if (this.cbzn[31] == 1 && this.cbzn[32] == 1) {
            n = 983049;
        }
        if (this.cbzn[57] == 1 && this.cbzo == 0) {
            n = 196793;
            this.uiv();
        } else if (!sFVector3.isZero()) {
            this.ald(sFVector3);
        }
        if (this.MaxVelocity != f) {
            this.MaxVelocity = f;
            mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
            mkj2.blqk = 2;
            mkj2.afs = this.GUID;
            mkj2.eer = this.qmo.getGUID();
            mkj2.blql = this.MaxVelocity;
            this.MessageDelegator.aaa(mkj2);
        }
        if (n != this.State) {
            this.State = n;
            this.eed(this.State);
        }
        this.cbzo = this.cbzn[57];
    }

    public void eed(int n) {
        enh enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, this.qmo.getGUID());
        enh2.pou = n;
        this.MessageDelegator.abd(enh2);
    }

    public boolean aab(ftg ftg2) {
        pwy[] pwyArray = ftg2.ldy();
        pwy pwy22 = null;
        int n = 0;
        for (pwy pwy22 : pwyArray) {
            if (pwy22 == null) {
                nhv.aav(4, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "handleKeyInput() : Got a NULL keyEvent!");
                return false;
            }
            n = pwy22.getScanCode();
            if (n < 0 || n > 255) continue;
            if (pwy22.ugd()) {
                this.cbzn[n] = 1;
            }
            if (!pwy22.ugc()) continue;
            this.cbzn[n] = 0;
        }
        return this.cbzn[87] != 1 || this.cbzn[29] != 1 && this.cbzn[157] != 1;
    }

    public void uiv() {
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.ajnu = false;
        mkv2.afs = this.GUID;
        mkv2.eer = this.cbzm;
        mkv2.blwj = 16;
        mkv2.blog = true;
        this.MessageDelegator.aaa(mkv2);
    }

    void ald(SFVector3 sFVector3) {
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.ajnu = false;
        mkv2.afs = this.GUID;
        mkv2.eer = this.cbzm;
        mkv2.blwj = 8;
        mkv2.blwk = sFVector3;
        this.MessageDelegator.aaa(mkv2);
    }
}

