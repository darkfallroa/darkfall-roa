// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFCollisionSchemeManager;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cuc
extends csp
implements cub {
    private static final int rko = 5;
    private bqk rkp = null;
    private bqn rkq = null;
    private bqp rfm = null;
    private final SFCollisionSchemeManager rkr;
    private int dhz = 0;
    private SFGUID dhy = null;
    private SFGUID rks = null;
    private SFGUID rkt = null;
    private int dia = 0;
    private int rku = 0;
    private cys rkv = null;
    private SFGUID chyo = null;
    private SFGUID chyp = null;
    private SFGUID chyq = null;
    private nip chyr = null;
    private int chys = Integer.MIN_VALUE;
    private nip cnxa = null;
    private int cnxb = Integer.MIN_VALUE;
    private boolean cnxc = false;
    private boolean cnxd = false;
    private double cnxe = -1.0;

    public cuc(cuu cuu2) {
        super(cuu2);
        this.rkr = new SFCollisionSchemeManager(cuu2);
    }

    public final bqn hdu() {
        return this.rkq;
    }

    @Override
    public final SFCollisionSchemeManager hdm() {
        return this.rkr;
    }

    public final int hdv() {
        return this.dhz;
    }

    @Override
    public final SFGUID hdp() {
        return this.dhy;
    }

    @Override
    public final SFGUID hdn() {
        return this.rks;
    }

    @Override
    public final SFGUID hdo() {
        return this.rkt;
    }

    public int hdw() {
        return this.dia;
    }

    public final int hdx() {
        return this.rku;
    }

    @Override
    public final cys dtp() {
        return this.rkv;
    }

    @Override
    public final void bil(int n) {
        if (this.gnz()) {
            if (!(this.rkv instanceof cyq)) {
                return;
            }
            switch (n) {
                case 2: 
                case 10: {
                    cyq cyq2 = (cyq)this.rkv;
                    cyq2.bil(n);
                    break;
                }
            }
            return;
        }
        switch (n) {
            case 1: {
                this.rcg = this.rfm;
                break;
            }
            case 3: {
                this.rcg = this.rkq;
                break;
            }
            case 5: {
                this.rcg = this.rkp;
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.rkr.doTick(sFGameTime);
        if (this.cnxd) {
            this.cnxd = false;
            this.cnxe = sFGameTime.TotalTime;
        }
        if (this.cnxa != null) {
            this.amo(sFGameTime.TotalTime);
        }
        if (this.gnz() && this.rkv != null && this.rkv.htq()) {
            int n = this.rkv.htr();
            int n2 = 0;
            if (n > 5) {
                n2 = n - 5;
            }
            for (int i = n2; i < n; ++i) {
                nip nip2 = this.rkv.bmb(i);
                assert (nip2 != null);
                gch gch2 = (gch)this.MessageDelegator.aap(20482, this.GUID, this.rcd.fpd());
                gch2.pql = nip2;
                this.MessageDelegator.abc(gch2);
            }
            this.rkv.hts();
        }
    }

    @Override
    public final boolean hdq() {
        return this.dhz == 1;
    }

    @Override
    public final boolean gnz() {
        return this.dhz != 0;
    }

    @Override
    public final boolean hdr() {
        return this.dhz == 3;
    }

    @Override
    public final boolean hds() {
        return this.dhz == 5;
    }

    @Override
    public final boolean hdt() {
        return this.dhz == 4;
    }

    @Override
    public final void acx(SFVector3 sFVector3) {
        if (this.gnz()) {
            if (this.rkv == null) {
                return;
            }
            this.rkv.acx(sFVector3);
        } else {
            super.acx(sFVector3);
        }
    }

    @Override
    public final void acw(SFVector3 sFVector3) {
        if (this.gnz()) {
            if (this.rkv != null) {
                this.rkv.acw(sFVector3);
            }
        } else {
            super.acw(sFVector3);
        }
    }

    @Override
    public final void etv() {
        if (this.gnz()) {
            if (this.rkv != null) {
                this.rkv.etv();
            }
        } else {
            super.etv();
        }
    }

    @Override
    public void bij(int n) {
        if (n <= 0) {
            return;
        }
        this.rkr.bij(n);
    }

    @Override
    public final void gsz() {
        if (((cuv)this.rcd).hal()) {
            this.rcg = this.rfm;
        }
        this.chyo = null;
        this.chyr = null;
        this.chys = Integer.MIN_VALUE;
        this.cnxa = null;
        this.cnxd = false;
        this.cnxe = -1.0;
    }

    private void amo(double d) {
        if (this.gnz() || this.chyo == null) {
            this.cnxa = null;
            return;
        }
        if (this.cnxe >= 0.0 && !qxp.aos(d - this.cnxe)) {
            this.cnxc = false;
            return;
        }
        if (!this.cnxc) {
            this.cnxc = true;
            return;
        }
        nip nip2 = this.cnxa;
        int n = qxp.asd(nip2.btmc, this.cnxb);
        this.chyo = null;
        this.chyr = null;
        this.chys = Integer.MIN_VALUE;
        this.aag(new nip(nip2, n, true));
    }

    public void aao(nip nip2) {
        this.chyr = nip2;
        int n = this.chys = nip2 == null ? Integer.MIN_VALUE : nip2.btmc;
        if (nip2 != null) {
            this.cnxd = true;
        }
    }

    public void bsd(SFGUID sFGUID) {
        if (sFGUID != null) {
            this.chyo = sFGUID;
        }
    }

    @Override
    public final void aag(nip nip2) {
        this.cnxa = null;
        if (this.gnz()) {
            return;
        }
        gck gck2 = (gck)this.MessageDelegator.aap(20483, this.GUID, this.rcd.fpd());
        gck2.pql = nip2;
        gck2.chzf = null;
        gck2.chzg = null;
        if (this.chyo != null) {
            SFGUID sFGUID = qtm.bsi(this.chyo);
            if (sFGUID == null) {
                this.chyo = null;
                this.chyr = null;
                this.chys = Integer.MIN_VALUE;
            } else {
                nip nip3 = this.chyr;
                if (nip3 == null) {
                    // empty if block
                }
                if (nip3 != null) {
                    boolean bl = qxp.asc(nip2.btmc, this.chys);
                    if (bl && qxp.aaq(nip3)) {
                        gck2.chzg = nip3;
                        gck2.chzf = sFGUID;
                        this.cnxa = nip2;
                        this.cnxb = nip3.btmc;
                        this.cnxc = false;
                    } else {
                        this.chyo = null;
                        this.chyr = null;
                        this.chys = Integer.MIN_VALUE;
                    }
                }
            }
        }
        qtm.ads(this.rcd != null && this.rcd.gdz() != null ? this.rcd.gdz().getGUID() : null, gck2.chzf);
        this.MessageDelegator.abc(gck2);
    }

    @Override
    public final void bik(int n) {
        if (n <= 0) {
            return;
        }
        if (this.rcf == null) {
            return;
        }
        this.rkr.bik(n);
    }

    @Override
    public final void aab(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        assert (sFVector33 != null);
        if (this.gnz() && this.rkv != null) {
            this.rkv.aab(sFVector3, sFVector32, sFVector33);
        } else {
            super.aab(sFVector3, sFVector32, sFVector33);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5121: {
                this.aaa((fhs)sFMessageBase);
                break;
            }
            case 5636: {
                this.aaa((gdw)sFMessageBase);
                break;
            }
            case 12294: {
                this.handleObserverObserveStatusMessage((get)sFMessageBase);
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
            case 5385: {
                this.rkr.aaa((msn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected final void gzx() {
        assert (this.rcf == null);
        assert (this.rkp == null);
        assert (this.rkq == null);
        assert (this.rfm == null);
        this.rkp = new bqk(this.rcd);
        this.rkp.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rkp);
        this.rkq = new bqn(this.rcd);
        this.rkq.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rkq);
        this.rfm = new bqp(this.rcd);
        this.rfm.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rfm);
        this.rcg = this.rfm;
        this.rkp.etd();
        this.rkq.etd();
        this.rfm.etd();
    }

    @Override
    protected final void gzy() {
        if (this.rkp.etm()) {
            this.rkp.ete();
        }
        if (this.rkq.etm()) {
            this.rkq.ete();
        }
        if (this.rfm.etm()) {
            this.rfm.ete();
        }
        this.MessageDelegator.aoi(this.rkp.getGUID());
        this.MessageDelegator.aoi(this.rkq.getGUID());
        this.MessageDelegator.aoi(this.rfm.getGUID());
    }

    private void aaa(fhs fhs2) {
        assert (this.rcd.gdz() != null);
        if (fhs2.mfs <= 0) {
            nhv.aav(5, "SFControllerManagerPlayerClient", "handleControllerChangeMessage() ControllerType is invalid.");
            return;
        }
        switch (fhs2.mfs) {
            case 3: {
                this.rcg = this.rkq;
                break;
            }
            case 8: {
                assert (this.dhz == 0);
                assert (this.dhy == null);
                if (fhs2.dhy == null) {
                    nhv.aav(5, "SFControllerManagerPlayerClient", "handleControllerChangeMessage() ExternalObjectGUID is null.");
                    return;
                }
                switch (fhs2.dhz) {
                    case 1: 
                    case 3: 
                    case 4: {
                        break;
                    }
                    case 5: {
                        if (this.rcd.hah().gmk().qkh) break;
                        this.rcd.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFControllerManagerPlayerClient", "handleControllerChangeMessage() Invalid externalobjecttype provided: " + fhs2.dhz);
                        assert (false);
                        return;
                    }
                }
                this.dhz = fhs2.dhz;
                this.dhy = net.acu(fhs2.dhy, this.GUID.getNodeID());
                SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.rcd.gdz();
                sFAnimatedMeshObjectClient.gbp().get();
                if (this.rcf != null) {
                    this.rcf.etq();
                    this.rcf = null;
                }
                this.asf(this.dhy);
                break;
            }
            case 9: {
                assert (this.dhz != 0);
                assert (this.dhy != null);
                assert (this.rkv != null);
                if (this.rkv == null || this.dhz == 0) {
                    nhv.aav(5, "SFControllerManagerPlayerClient", "handleControllerChangeMessage() CONTROLLER_REMOVE_EXTERNAL_OBJECT received with no active external object (ExternalObject=" + String.valueOf(this.rkv) + ", ExternalObjectType=" + this.dhz + ", ExternalObjectGUID=" + String.valueOf(this.dhy) + "). Sending result and ignoring.");
                    this.bji(fhs2.mfs);
                    return;
                }
                this.rkv.hpv();
                SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes = null;
                cod cod2 = null;
                boolean bl = false;
                switch (this.dhz) {
                    case 1: {
                        sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.EVENT_OBJECT_DETACHED;
                        cod2 = ((cmq)((cyb)this.rkv).hpm()).gmk();
                        cod2.qkl = 0;
                        bl = true;
                        break;
                    }
                    case 3: {
                        sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.EVENT_OBJECT_DETACHED;
                        break;
                    }
                    case 5: {
                        sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.EVENT_OBJECT_DETACHED;
                        cod2 = ((cos)((cym)this.rkv).hsb()).gmk();
                        break;
                    }
                    case 4: {
                        sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.EVENT_OBJECT_UNMOUNTED;
                        cod2 = ((cnr)((cyq)this.rkv).hsr()).gmk();
                        break;
                    }
                    default: {
                        return;
                    }
                }
                this.dhz = 0;
                SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.rcd.gdz();
                sFAnimatedMeshObjectClient.gbp().ges();
                this.aoi(true);
                this.hdy();
                this.dhy = null;
                this.rks = null;
                this.rkt = null;
                this.rkv = null;
                this.dia = 0;
                this.rku = 0;
                if (cod2 != null) {
                    coi coi2 = (coi)this.rcd.hah();
                    coi2.aad(cod2);
                    ((cuv)this.rcd).hfw().anu(true);
                }
                this.rcd.hah().aaa(sFObjectStateConstants$EventTypes);
                this.bji(fhs2.mfs);
                if (!bl) break;
                this.rcd.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_THE_WATER);
                break;
            }
            default: {
                nhv.aav(5, "SFControllerManagerPlayerClient", "handleControllerChangeMessage() Invalid controllertype provided: " + fhs2.mfs);
                return;
            }
        }
    }

    private void aaa(gdw gdw2) {
        assert (this.gnz());
        assert (this.dhy != null);
        assert (this.rkv == null);
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.dhy);
        if (sFObject == null) {
            nhv.aav(5, "SFControllerManagerPlayerClient", "handleObjectInfoGUIDResponse() ExternalObject " + String.valueOf(this.dhy) + " was not found.");
            assert (false);
            return;
        }
        if (!(sFObject instanceof cys)) {
            nhv.aav(5, "SFControllerManagerPlayerClient", "handleObjectInfoGUIDResponse() ExternalObject not a SFOwnedPhysicalObject: " + sFObject.getClass().getName());
            assert (false);
            return;
        }
        this.rkv = (cys)sFObject;
        this.rkv.ays(this.rcd.getGUID());
        this.rkv.hpu();
        assert (this.rkv.gdz() != null);
        this.rks = this.rkv.gdz().getGUID();
        this.rkt = this.rkv.gdz().gau();
        this.dia = this.rkv.getResourceType();
        switch (this.dhz) {
            case 1: {
                this.rku = 0;
                this.rcd.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_ATTACHED);
                break;
            }
            case 3: {
                this.rku = this.dia;
                this.rcd.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_ATTACHED);
                break;
            }
            case 5: {
                if (sFObject instanceof cym) {
                    cym cym2 = (cym)sFObject;
                    this.rku = cym2.hsg() != null ? cym2.hsg().getResourceType() : 0;
                }
                this.rcd.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_ATTACHED);
                break;
            }
            case 4: {
                this.rcd.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_MOUNTED);
                break;
            }
            default: {
                nhv.aav(5, "SFControllerManagerPlayerClient", "handleObjectInfoGUIDResponse() Invalid externalobjecttype provided: " + this.dhz);
                return;
            }
        }
        this.aoi(false);
        this.hdy();
        this.bji(8);
    }

    private void handleObserverObserveStatusMessage(get get2) {
        this.avm(this.dhy);
    }

    private void aor(boolean bl) {
        assert (this.rcd.getGUID() != null);
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.bjk(false);
        mkj2.avf(false);
        mkj2.blu(this.getGUID());
        mkj2.ahm(this.rcd.gwd());
        mkj2.drg(1);
        mkj2.afd(bl);
        this.MessageDelegator.aaa(mkj2);
    }

    private void hdy() {
        cuv cuv2 = (cuv)this.rcd;
        assert (cuv2.hal());
        assert (cuv2.hfy() != null);
        switch (this.dhz) {
            case 0: {
                this.aor(true);
                break;
            }
            case 1: 
            case 3: 
            case 5: {
                assert (this.dhy != null);
                SFClientStateInfo sFClientStateInfo = SFClientStateInfo.kaj();
                sFClientStateInfo.agv(this.rkv.hue());
                sFClientStateInfo.abt(this.rkv.hug());
                sFClientStateInfo.arh(this.rkv.huf());
                sFClientStateInfo.bed(this.rkv.getGUID());
                sFClientStateInfo.bee(this.rkv.gdz().gau());
                switch (this.dhz) {
                    case 1: {
                        sFClientStateInfo.cfq(1);
                        break;
                    }
                    case 3: {
                        sFClientStateInfo.cfq(2);
                        break;
                    }
                    case 5: {
                        sFClientStateInfo.cfq(4);
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFControllerManagerPlayerClient", "sendCharacterInfoMessage() ");
                        assert (false);
                        return;
                    }
                }
                this.aor(false);
                break;
            }
            case 4: {
                assert (this.dhy != null);
                SFClientStateInfo sFClientStateInfo = SFClientStateInfo.kaj();
                sFClientStateInfo.agv(this.rkv.hue());
                sFClientStateInfo.abt(this.rkv.hug());
                sFClientStateInfo.arh(this.rkv.huf());
                sFClientStateInfo.bed(this.rkv.getGUID());
                sFClientStateInfo.bee(this.rkv.gdz().gau());
                this.aor(false);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void bji(int n) {
        SFGUID sFGUID = this.rcd.fpd();
        fht fht2 = (fht)this.MessageDelegator.aap(5122, this.GUID, sFGUID);
        fht2.ahlg = true;
        fht2.mfs = n;
        this.MessageDelegator.abd(fht2);
    }

    private void avm(SFGUID sFGUID) {
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, sFGUID);
        gdv2.aiwq = 2;
        gdv2.aiwr = true;
        this.MessageDelegator.abd(gdv2);
    }

    private void asf(SFGUID sFGUID) {
        assert (sFGUID != null);
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, net.bowd);
        gep2.aake = 1;
        gep2.aakf = sFGUID;
        this.MessageDelegator.abd(gep2);
    }

    private void aoi(boolean bl) {
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(1);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.rcd.gdz().gau());
        mkj2.afd(bl);
        this.MessageDelegator.aaa(mkj2);
    }
}

