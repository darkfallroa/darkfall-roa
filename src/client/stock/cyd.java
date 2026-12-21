// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cyd
extends cgf
implements cgi,
cqp {
    private final cyg sli;
    private static final boolean slj = false;
    private static final double slk = 0.5;
    private static final double sll = 600.0;
    private static final double slm = 1800.0;
    private static final double sln = 120.0;
    private static final double slo = 300.0;
    private static final double slp = 10.0;
    private double gfb = 0.0;
    private nkt gef = new nkt();
    private nkt geg = new nkt();
    private nkt geh = new nkt();
    private nkt slq = new nkt();
    private Map gei = ner.rzk();
    private Map gep = ner.rzk();
    private int geq = 0;
    private Map ger = ner.rzk();
    private int ges = 0;
    private cys slr = null;
    private boolean sls = false;
    private cys slt = null;
    private boolean slu = false;
    private epx slv = null;

    public cyd(cyg cyg2) {
        this.sli = cyg2;
    }

    public boolean hpw() {
        if (!this.sli.hto()) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "canSpawnObject() Boat object is not accessible.");
            return false;
        }
        if (this.sli.gdz() == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "canSpawnObject() Boat mesh object is not ready.");
            return false;
        }
        SFVector3 sFVector3 = this.sli.gdz().gav();
        if (sFVector3 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "canSpawnObject() Invalid position.");
            return false;
        }
        return true;
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, SFVector3 sFVector3, int n, SFGUID sFGUID, int n2, int n3, boolean bl) {
        if (SFResourceConstants.btv(sFPhysicalObject.getResourceType())) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "sendBoatDeployableObjectInformationMessageToPlayerOwner() Should not be able to modify fish box.");
            assert (false);
            return;
        }
        eqb eqb2 = (eqb)this.MessageDelegator.aap(3079, this.getGUID(), sFGUID);
        eqb2.aftq = n;
        eqb2.aftr = sFVector3;
        eqb2.aftj = sFPhysicalObject.getResourceType();
        eqb2.afts = n2;
        eqb2.aftt = sFPhysicalObject.gwl().exz();
        eqb2.aftu = n3;
        eqb2.aftv = bl;
        this.MessageDelegator.abd(eqb2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3075: {
                this.aaa((epx)sFMessageBase);
                break;
            }
            case 25858: {
                this.aaa((gab)sFMessageBase);
                break;
            }
            case 3077: {
                this.aaa((epz)sFMessageBase);
                break;
            }
            case 6146: {
                this.aac((gny)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(epx epx2) {
        int n = epx2.afth;
        int n2 = epx2.rjq;
        switch (n2) {
            case 1: {
                if (!this.hqa()) {
                    nhv.aav(5, "SFBoatDeployableObjectManager", "handleBoatDeployCheckRequestMessage() There is no lock.");
                    assert (false);
                    return;
                }
                this.slv = null;
                break;
            }
            case 0: {
                int n3 = this.blq(n);
                if (n3 != 1) {
                    epy epy2 = (epy)this.MessageDelegator.aap(3076, this.getGUID(), epx2.aej());
                    epy2.agn = n3;
                    this.MessageDelegator.abd(epy2);
                    return;
                }
                this.slv = epx2;
                epy epy3 = (epy)this.MessageDelegator.aap(3076, this.getGUID(), epx2.aej());
                epy3.agn = 1;
                this.MessageDelegator.abd(epy3);
                break;
            }
        }
    }

    private int blq(int n) {
        if (!this.hpw()) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "canDeployObject() Boat State is invalid");
            return 0;
        }
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "canDeployObject() Invalid resource type :" + n);
            assert (false);
            return 3;
        }
        if (!SFResourceConstants.ads(this.sli.getResourceType(), n)) {
            return 2;
        }
        if (SFResourceConstants.btu(n)) {
            if (this.hpy() != null) {
                return 4;
            }
            return 1;
        }
        if (SFResourceConstants.btv(n)) {
            if (this.hpz() != null) {
                return 4;
            }
            return 1;
        }
        if (SFResourceConstants.buc(n)) {
            if (this.hpx()) {
                return 4;
            }
            return 1;
        }
        return 3;
    }

    private void aaa(epz epz2) {
        if (!this.hqa()) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() There is not any deploy request.");
            this.aab(epz2.aftj, 5, epz2.aej());
            assert (false);
            return;
        }
        int n = this.blq(SFResourceConstants.btz(epz2.aftj));
        if (n != 1) {
            this.aab(epz2.aftj, n, epz2.aej());
            return;
        }
        ark ark2 = (ark)SFGamelogicInfo.sck().get(epz2.aftj);
        if (ark2 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() not a deployable object.");
            this.aab(epz2.aftj, 3, epz2.aej());
            assert (false);
            return;
        }
        if (epz2.afti == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() There is no owner set.");
            this.aab(epz2.aftj, 6, epz2.aej());
            assert (false);
            return;
        }
        Map map2 = afl.acb(this.sli.gdz().getFileName());
        if (map2 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() Could not find attachpoints for : " + this.sli.gdz().getFileName());
            this.aab(epz2.aftj, 0, epz2.aej());
            assert (false);
            return;
        }
        String string = null;
        if (SFResourceConstants.btv(ark2.bwz())) {
            string = "AttachPoint_Vehicle Fishnet 10";
        } else if (SFResourceConstants.btu(ark2.bwz())) {
            string = "AttachPoint_Vehicle Storage 01";
        } else if (SFResourceConstants.buc(ark2.bwz())) {
            string = "AttachPoint_Depth Charger";
        }
        if (string == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() There is not any attachpoint for Object :" + ark2.bwz() + " for boat :" + this.sli.gwo());
            this.aab(epz2.aftj, 0, epz2.aej());
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get(string);
        if (afk2 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() Could not find an appropriate attachpoint");
            this.aab(epz2.aftj, 0, epz2.aej());
            assert (false);
            return;
        }
        SFVector3 sFVector3 = afk2.amy();
        nir nir2 = new nir(afk2.getRotation());
        SFVector3 sFVector32 = new SFVector3(this.sli.gdz().gaw());
        nir nir3 = new nir(this.sli.gdz().gay());
        sFVector32.add(nir3.akc(sFVector3));
        nir3.aco(nir2);
        this.aab(ark2.bwz(), sFVector32, nir3, epz2.afti, -1);
    }

    private void aab(int n, SFVector3 sFVector3, nir nir2, SFGUID sFGUID, int n2) {
        if (sFGUID == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "sendLocalStorageObjectCreateRequest(): OwnerGUID == null");
            assert (false);
            return;
        }
        if (SFResourceConstants.btu(n) || SFResourceConstants.btv(n)) {
            gaa gaa2 = (gaa)this.MessageDelegator.aap(25857, this.getGUID(), net.bpbb);
            gaa2.cpw(n);
            gaa2.ahf(sFVector3);
            gaa2.aby(nir2);
            gaa2.axo(true);
            gaa2.blt(this.geq);
            this.MessageDelegator.abd(gaa2);
            this.gep.put(this.geq, sFGUID);
            ++this.geq;
            if (SFResourceConstants.btv(n)) {
                gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
                gnx2.blt(n2);
                gnx2.dpj = this.GUID;
                gnx2.ResourceType = SFResourceConstants.umr;
                gnx2.aino = 1;
                this.MessageDelegator.abd(gnx2);
            }
            return;
        }
        if (SFResourceConstants.btw(n)) {
            gaa gaa3 = (gaa)this.MessageDelegator.aap(25857, this.getGUID(), net.bpbb);
            gaa3.cpw(n);
            gaa3.ahf(sFVector3);
            gaa3.aby(nir2);
            gaa3.axo(true);
            gaa3.blt(n2);
            this.MessageDelegator.abd(gaa3);
            return;
        }
        if (SFResourceConstants.buc(n)) {
            gnx gnx3 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
            gnx3.blt(n2);
            gnx3.dpj = this.GUID;
            gnx3.ResourceType = SFResourceConstants.umu;
            gnx3.aino = 1;
            this.MessageDelegator.abd(gnx3);
        }
    }

    private void aaa(gab gab2) {
        afk afk2;
        if (gab2.aiqf == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Message.LocalStorageObjectGUID == null");
            this.slv = null;
            assert (false);
            return;
        }
        if (gab2.rye == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage() Local Storage == null");
            this.slv = null;
            assert (false);
            return;
        }
        if (!(gab2.lgm() instanceof cwh)) {
            this.slv = null;
            assert (false);
            return;
        }
        if (!this.hpw()) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Something happen and boat is not accessible anymore");
            this.slv = null;
            return;
        }
        cwh cwh2 = (cwh)gab2.lgm();
        int n = cwh2.getResourceType();
        ark ark2 = (ark)SFGamelogicInfo.scl().get(n);
        if (ark2 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Info == null for RT " + n);
            this.aat(cwh2);
            this.slv = null;
            assert (false);
            return;
        }
        Map map2 = afl.acb(this.sli.gdz().getFileName());
        if (map2 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage():  No attachpoints for " + this.sli.gdz().getFileName());
            this.aat(cwh2);
            this.slv = null;
            assert (false);
            return;
        }
        String string = "AttachPoint_Vehicle Fishnet 10";
        String string2 = "AttachPoint_Vehicle Storage 01";
        afk afk3 = afk2 = SFResourceConstants.btv(ark2.bwz()) ? (afk)map2.get("AttachPoint_Vehicle Fishnet 10") : (afk)map2.get("AttachPoint_Vehicle Storage 01");
        if (afk2 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage() Could not find an appropriate attachpoint");
            this.aab(n, 0, gab2.aej());
            this.slv = null;
            assert (false);
            return;
        }
        this.aaa((SFPhysicalObject)cwh2, ark2);
        cwh2.gxe();
        cwh2.aab(this);
        cwh2.axp(this.getGUID());
        cwh2.axr(this.sli.gdz().gau());
        cwh2.axq(this.sli.gdz().getGUID());
        cwh2.aer(afk2.amy());
        cwh2.aat(new nir(afk2.getRotation()));
        this.slv = null;
        int n2 = gab2.hqo();
        if (SFResourceConstants.btu(n) || SFResourceConstants.btv(n)) {
            SFGUID sFGUID = (SFGUID)this.gep.remove(n2);
            if (sFGUID == null) {
                nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): there is no entry for MessageTag " + n2);
                assert (false);
                return;
            }
            if (!SFResourceConstants.btv(n)) {
                cwh2.aad(this);
            }
            cwh2.axn(sFGUID);
            gab2.rye.aaa((mcd)null);
            return;
        }
        if (SFResourceConstants.btw(n)) {
            nhz nhz2 = (nhz)this.ger.remove(n2);
            if (nhz2 == null) {
                nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Pair is null for MT " + n2);
                assert (false);
                return;
            }
            if (nhz2.bszv == null) {
                nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): There is no items in Inventory " + n2);
                assert (false);
                return;
            }
            if (nhz2.bszw == null) {
                nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): There is no owner for this object " + n2);
                assert (false);
                return;
            }
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryTypeByResourceType(cwh2.getResourceType());
            if (sFInventoryConstants$InventoryType == null) {
                nhv.aav(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): InvType is null for RT " + cwh2.getResourceType());
                assert (false);
                return;
            }
            cwh2.axn((SFGUID)nhz2.bszw);
            cef cef2 = new cef();
            cef2.aac(sFInventoryConstants$InventoryType);
            cef2.setGUID(this.MessageDelegator.kbu());
            cwe cwe2 = new cwe(cwh2);
            cwe2.setGUID(this.MessageDelegator.kbu());
            cwe2.setObjectType(115);
            cwe2.bhn(SFResourceConstants.utj);
            cwe2.hag().setGUID(this.MessageDelegator.kbu());
            cwe2.hag().aab(cef2);
            cef2.aac((ceo[])nhz2.bszv);
            this.MessageDelegator.aaa(cwe2);
            cwh2.aaa(cwe2);
        }
    }

    private void aac(gny gny2) {
        SFPhysicalObject sFPhysicalObject = gny2.ajmn;
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage() Resource Created was NULL");
            this.slv = null;
            assert (false);
            return;
        }
        if (!(sFPhysicalObject instanceof cys)) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage() Resource Created was invalid");
            this.slv = null;
            assert (false);
            return;
        }
        cys cys2 = (cys)sFPhysicalObject;
        String string = null;
        if (SFResourceConstants.buc(sFPhysicalObject.getResourceType())) {
            int n = this.blq(sFPhysicalObject.getResourceType());
            if (n != 1) {
                nhv.aav(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage(): Something happen and boat is not accessible anymore");
                this.slv = null;
                return;
            }
            string = "AttachPoint_Depth Charger";
            this.slt = cys2;
        } else if (sFPhysicalObject.getResourceType() == SFResourceConstants.umr) {
            string = "AttachPoint_Vehicle Fishnet 09";
            this.slr = cys2;
        } else {
            nhv.aav(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage() Resource Created is unhandled :" + sFPhysicalObject.gwa());
            this.slv = null;
            assert (false);
            return;
        }
        Map map2 = afl.acb(this.sli.gdz().getFileName());
        if (map2 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage():  No attachpoints for " + this.sli.gdz().getFileName());
            this.slv = null;
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get(string);
        if (afk2 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage() Could not find an appropriate attachpoint for resource :" + sFPhysicalObject.gwa() + " and on ship :" + this.sli.gwa());
            this.slv = null;
            assert (false);
            return;
        }
        cjc cjc2 = cys2.gwc();
        cjc2.ado(this.sli.gdz().gav());
        cjc2.aag(this.sli.gdz().gax());
        cys2.aae(cjc2);
        cys2.axp(this.sli.getGUID());
        cys2.axr(this.sli.gdz().gau());
        cys2.axq(this.sli.gdz().getGUID());
        cys2.aah(this.sli);
        cys2.aer(afk2.amy());
        cys2.aat(new nir(afk2.getRotation()));
        this.MessageDelegator.aaa(cys2);
        this.slv = null;
    }

    private void aab(int n, int n2, SFGUID sFGUID) {
        eqa eqa2 = (eqa)this.MessageDelegator.aap(3078, this.getGUID(), sFGUID);
        eqa2.aftk = n2;
        eqa2.aftj = n;
        this.MessageDelegator.abd(eqa2);
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        Object object;
        afm afm2;
        cyc cyc2 = (cyc)this.gei.get(sFPhysicalObject);
        if (cyc2 == null) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleDeadObject() Could not find this PO: " + String.valueOf(sFPhysicalObject));
            assert (false);
            return;
        }
        this.aaa(cyc2);
        afm afm3 = sFPhysicalObject.gvz().acx(5552);
        if (afm3 != null && afm3 instanceof afs) {
            afm2 = (afs)afm3;
            ((afs)afm2).acc(false);
        }
        if ((afm2 = sFPhysicalObject.gvz().acx(10960)) != null && afm2 instanceof afs) {
            object = (afs)afm2;
            ((afs)object).acc(false);
        }
        if (SFResourceConstants.btv(sFPhysicalObject.getResourceType()) && this.slr != null && (object = this.slr.gvz()) != null) {
            afm afm4;
            afm afm5 = ((afo)object).acx(5552);
            if (afm5 != null && afm5 instanceof afs) {
                afm4 = (afs)afm5;
                ((afs)afm4).acc(false);
            }
            if ((afm4 = ((afo)object).acx(10960)) != null && afm4 instanceof afs) {
                afs afs2 = (afs)afm4;
                afs2.acc(false);
            }
        }
        cyc2.sle = true;
        cyc2.slh = true;
        cyc2.sld = this.MessageDelegator.fcs().TotalTime + 1.5;
        this.slq.aaa(cyc2.sld, cyc2);
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, ark ark2) {
        cyc cyc2 = new cyc(sFPhysicalObject);
        if (cyc2.slf && ark2.bxe() > 0.0f) {
            cyc2.gfe = (double)ark2.bxe() + this.MessageDelegator.fcs().TotalTime;
            this.gef.aaa(cyc2.gfe, cyc2);
        }
        if (cyc2.slg) {
            cyc2.gff = this.MessageDelegator.fcs().TotalTime;
            this.geg.aaa(cyc2.gff, cyc2);
            cyc2.gfg = this.MessageDelegator.fcs().TotalTime;
            this.geh.aaa(cyc2.gfg, cyc2);
            assert (false) : "Probably new object.";
        }
        this.gei.put(sFPhysicalObject, cyc2);
    }

    private void aaa(cyc cyc2) {
        if (cyc2.slf && cyc2.gfe > 0.0) {
            this.gef.aab(cyc2.gfe, cyc2);
            cyc2.gfe = -1.0;
        }
        if (cyc2.slg) {
            if (cyc2.gff > 0.0) {
                this.geg.aab(cyc2.gff, cyc2);
                cyc2.gff = -1.0;
            }
            if (cyc2.gfg > 0.0) {
                this.geh.aab(cyc2.gfg, cyc2);
                cyc2.gfg = -1.0;
            }
        }
        if (cyc2.sle) {
            this.slq.aab(cyc2.sld, cyc2);
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        Object object;
        Object object2;
        afm afm2;
        Object object3;
        Object object4;
        if (!this.slu && this.slt != null && this.slt.gdz().isReadyToRun()) {
            this.slt.hkz();
            this.slt.hlb();
            object4 = (cyg)this.slt.htz();
            assert (object4 != null);
            this.slu = true;
        }
        if (!this.sls && this.slr != null && this.slr.gdz().isReadyToRun()) {
            this.slr.hkz();
            this.slr.hlb();
            object4 = (cyg)this.slr.htz();
            assert (object4 != null);
            this.sls = true;
        }
        if (this.gei.isEmpty()) {
            return;
        }
        this.abo(sFGameTime);
        object4 = (cyc)this.gef.aiy(sFGameTime.TotalTime);
        if (object4 != null && ((cyc)object4).slf) {
            if (((cyc)object4).slc != null) {
                if (SFResourceConstants.btw(((cyc)object4).slc.getResourceType())) {
                    if (!((cyc)object4).sle) {
                        object3 = ((cyc)object4).slc.gvz();
                        if (object3 != null) {
                            afm2 = ((afo)object3).acx(5552);
                            if (afm2 != null && afm2 instanceof afs) {
                                object2 = (afs)afm2;
                                ((afs)object2).acc(false);
                            }
                            if ((object2 = ((afo)object3).acx(10960)) != null && object2 instanceof afs) {
                                object = (afs)object2;
                                ((afs)object).acc(false);
                            }
                        }
                        ((cyc)object4).sle = true;
                        this.aaa((cyc)object4);
                        ((cyc)object4).sld = this.MessageDelegator.fcs().TotalTime + 1.5;
                        this.slq.aaa(((cyc)object4).sld, object4);
                    } else {
                        nhv.aav(5, "SFBoatDeployableObjectManager", "doTick() Expired Object : " + ((cyc)object4).slc.gwa() + " has been set ready for removal.");
                        assert (false);
                    }
                } else {
                    nhv.aav(5, "SFBoatDeployableObjectManager", "doTick() Expired Object : " + ((cyc)object4).slc.gwa() + " is not a lootable ship strong box.");
                }
            } else {
                nhv.aav(5, "SFBoatDeployableObjectManager", "doTick() Expired Object but Physical Object is NULL.");
                assert (false);
            }
        }
        if ((object4 = (cyc)this.geg.aiy(sFGameTime.TotalTime)) != null && ((cyc)object4).slg) {
            if (((cyc)object4).slc != null) {
                if (!((cyc)object4).sle) {
                    int n = (int)(((cyc)object4).gfe - sFGameTime.TotalTime);
                    int n2 = (n + 30) / 60;
                    object2 = (cwg)((cyc)object4).slc;
                    object = ((cyc)object4).slc.gdz() != null && ((cyc)object4).slc.gdz().gaw() != null ? ((cyc)object4).slc.gdz().gaw() : null;
                    this.aaa(((cyc)object4).slc, (SFVector3)object, 0, ((cwg)object2).hks(), n2, 1, false);
                    ((cyc)object4).gff = (double)n <= 300.0 ? (((cyc)object4).gff += 60.0) : (((cyc)object4).gff += 1800.0);
                    this.geg.aaa(((cyc)object4).gff, object4);
                } else {
                    nhv.aav(5, "SFBoatDeployableObjectManager", "doTick() Report Object : " + ((cyc)object4).slc.gwa() + " has been set ready for removal.");
                    assert (false);
                }
            } else {
                nhv.aav(5, "SFBoatDeployableObjectManager", "doTick() Report Object but Physical Object is NULL.");
                assert (false);
            }
        }
        if ((object4 = (cyc)this.geh.aiy(sFGameTime.TotalTime)) != null && ((cyc)object4).slg) {
            if (((cyc)object4).slc != null) {
                if (!((cyc)object4).sle) {
                    int n = (int)(((cyc)object4).gfe - sFGameTime.TotalTime);
                    int n3 = (n + 30) / 60;
                    object2 = (cwg)((cyc)object4).slc;
                    ((SFPhysicalObject)object2).aoh(((cwg)object2).hkv() + "[" + n3 + "]");
                    ((cyc)object4).gfg += 60.0;
                    this.geh.aaa(((cyc)object4).gfg, object4);
                    assert (false) : "None of the current items gets notifications for removal";
                } else {
                    nhv.aav(5, "SFBoatDeployableObjectManager", "doTick() Report Attribute Object : " + ((cyc)object4).slc.gwa() + " has been set ready for removal.");
                    assert (false);
                }
            } else {
                nhv.aav(5, "SFBoatDeployableObjectManager", "doTick() Report Attribute Object but Physical Object is NULL.");
                assert (false);
            }
        }
        if ((object4 = (cyc)this.slq.aiy(sFGameTime.TotalTime)) != null) {
            if (((cyc)object4).slc != null) {
                if (((cyc)object4).sle) {
                    if (((cyc)object4).slc instanceof cwh) {
                        ceo[] ceoArray;
                        cec cec2;
                        this.aaa((cyc)object4);
                        object3 = (cwh)((cyc)object4).slc;
                        ((cwh)object3).hlc();
                        this.gei.remove(((cyc)object4).slc);
                        afm2 = ((SFPhysicalObject)object3).gdz() != null ? ((SFPhysicalObject)object3).gdz().gaw() : null;
                        this.aau(((cyc)object4).slc);
                        boolean bl = false;
                        if (SFResourceConstants.btu(((SFPhysicalObject)object3).getResourceType()) && (object = ((cwd)object3).hkj()) != null && (cec2 = (cec)((cxj)object).hag().fgb()) != null && (ceoArray = cec2.fqh()) != null && ceoArray.length > 0) {
                            int n = SFResourceConstants.btx(((SFPhysicalObject)object3).getResourceType());
                            assert (n != -1);
                            this.aab(n, ((SFPhysicalObject)object3).gdz().gav(), ((SFPhysicalObject)object3).gdz().gax(), ((cwg)object3).hks(), this.ges);
                            this.ger.put(this.ges, new nhz(ceoArray, ((cwg)object3).hks()));
                            ++this.ges;
                            bl = true;
                        }
                        if (!bl) {
                            if (!((cyc)object4).slh) {
                                this.aaa(((cyc)object4).slc, (SFVector3)((Object)afm2), 1, ((cwg)object3).hks(), -1, -1, true);
                            } else {
                                this.aaa(((cyc)object4).slc, (SFVector3)((Object)afm2), 2, ((cwg)object3).hks(), -1, -1, true);
                            }
                        } else if (!((cyc)object4).slh) {
                            this.aaa(((cyc)object4).slc, (SFVector3)((Object)afm2), 1, ((cwg)object3).hks(), -1, -1, false);
                        } else {
                            this.aaa(((cyc)object4).slc, (SFVector3)((Object)afm2), 2, ((cwg)object3).hks(), -1, -1, false);
                        }
                    }
                } else {
                    nhv.aav(5, "SFBoatDeployableObjectManager", "doTick() Object : " + ((cyc)object4).slc.gwa() + " is not ready for removal.");
                }
            } else {
                nhv.aav(5, "SFBoatDeployableObjectManager", "doTick() Object ready for removal but Physical Object is NULL.");
                assert (false);
            }
        }
    }

    private void abo(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.gfb >= 10.0) {
            for (Map.Entry entry : this.gei.entrySet()) {
                cwh cwh2;
                boolean bl;
                if (!SFResourceConstants.btw(((SFPhysicalObject)entry.getKey()).getResourceType()) || !(bl = (cwh2 = (cwh)entry.getKey()).hkj().hag().fgb().fmm())) continue;
                afq afq2 = cwh2.gvz();
                if (afq2 != null) {
                    afm afm2;
                    afm afm3 = afq2.acx(5552);
                    if (afm3 != null && afm3 instanceof afs) {
                        afm2 = (afs)afm3;
                        ((afs)afm2).acc(false);
                    }
                    if ((afm2 = afq2.acx(10960)) != null && afm2 instanceof afs) {
                        afs afs2 = (afs)afm2;
                        afs2.acc(false);
                    }
                }
                ((cyc)entry.getValue()).sle = true;
                this.aaa((cyc)entry.getValue());
                ((cyc)entry.getValue()).sld = this.MessageDelegator.fcs().TotalTime + 1.5;
                this.slq.aaa(((cyc)entry.getValue()).sld, (cyc)entry.getValue());
            }
            this.gfb = sFGameTime.TotalTime;
        }
    }

    private void aat(SFPhysicalObject sFPhysicalObject) {
        gae gae2 = (gae)this.MessageDelegator.aap(25859, this.getGUID(), net.bpbb);
        gae2.acom = true;
        gae2.aiqf = sFPhysicalObject.getGUID();
        gae2.ahmv = false;
        this.MessageDelegator.abd(gae2);
        if (SFResourceConstants.btv(sFPhysicalObject.getResourceType()) && this.slr != null) {
            this.slr.hlc();
            this.MessageDelegator.aoi(this.slr.getGUID());
            this.slr = null;
            this.sls = false;
        }
    }

    public void aai(nip nip2) {
        if (this.gei.isEmpty()) {
            return;
        }
        for (SFPhysicalObject sFPhysicalObject : this.gei.keySet()) {
            cwh cwh2;
            if (!SFResourceConstants.btu(sFPhysicalObject.getResourceType()) && !SFResourceConstants.btw(sFPhysicalObject.getResourceType()) && !SFResourceConstants.btv(sFPhysicalObject.getResourceType()) || (cwh2 = (cwh)sFPhysicalObject).gdz() == null) continue;
            cwh2.aai(nip2);
        }
    }

    public boolean hpx() {
        return this.slt != null && this.slu;
    }

    public cwh hpy() {
        for (SFPhysicalObject sFPhysicalObject : this.gei.keySet()) {
            if (!SFResourceConstants.btu(sFPhysicalObject.getResourceType()) && !SFResourceConstants.btw(sFPhysicalObject.getResourceType())) continue;
            return (cwh)sFPhysicalObject;
        }
        return null;
    }

    public cwh hpz() {
        for (SFPhysicalObject sFPhysicalObject : this.gei.keySet()) {
            if (!SFResourceConstants.btv(sFPhysicalObject.getResourceType())) continue;
            return (cwh)sFPhysicalObject;
        }
        return null;
    }

    private void aau(SFPhysicalObject sFPhysicalObject) {
        if (sFPhysicalObject == null) {
            assert (false);
            return;
        }
        if (sFPhysicalObject instanceof cwg) {
            this.aat(sFPhysicalObject);
        } else {
            nhv.aav(5, "SFBoatDeployableObjectManager", "removeObject() Unknown objectype: " + sFPhysicalObject.getClass().getSimpleName());
            assert (false);
        }
    }

    public void removeAll() {
        if (this.slt != null) {
            this.slt.hlc();
            this.MessageDelegator.aoi(this.slt.getGUID());
            this.slt = null;
            this.slu = false;
        }
        if (!this.gei.isEmpty()) {
            for (Map.Entry entry : this.gei.entrySet()) {
                SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)entry.getKey();
                if (!(sFPhysicalObject instanceof cwh)) continue;
                ((cwh)sFPhysicalObject).hlc();
                this.aat(sFPhysicalObject);
            }
            this.gei.clear();
        }
        this.slq.clear();
        this.slv = null;
        this.gef.clear();
        this.geg.clear();
        this.geh.clear();
        this.gep.clear();
        this.ger.clear();
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        cwh cwh2;
        if (!this.gei.containsKey(sFPhysicalObject)) {
            nhv.aav(5, "SFBoatDeployableObjectManager", "handleFloatAttributeChanged() Does not contain this object: " + sFPhysicalObject.gwa());
            assert (false);
            return;
        }
        if (afu2.getType() != 352) {
            return;
        }
        if (sFPhysicalObject instanceof cwh && (cwh2 = (cwh)sFPhysicalObject).hkx() + 0.5 < this.MessageDelegator.fcs().TotalTime) {
            SFVector3 sFVector3;
            cwh2.aeu(this.MessageDelegator.fcs().TotalTime);
            SFVector3 sFVector32 = sFVector3 = cwh2.gdz() != null ? cwh2.gdz().gav() : null;
            if (SFResourceConstants.btv(sFPhysicalObject.getResourceType())) {
                cys cys2 = this.sli.hqp();
                if (cys2 == null) {
                    return;
                }
                cys cys3 = cys2.htz();
                if (cys3 == null) {
                    return;
                }
                SFGUID sFGUID = cys3.htl();
                if (sFGUID == null) {
                    return;
                }
                SFGUID sFGUID2 = net.bmt(sFGUID);
                this.aaa(sFPhysicalObject, sFVector3, 3, sFGUID2, -1, (int)afu2.aom(), false);
            } else {
                this.aaa(sFPhysicalObject, sFVector3, 3, cwh2.hks(), -1, (int)afu2.aom(), false);
            }
        }
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        return false;
    }

    public boolean hqa() {
        return this.slv != null;
    }
}

