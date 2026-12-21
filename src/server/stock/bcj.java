// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bcj
extends esw
implements cuf,
lug {
    private final feg bxK;
    private static final boolean bxs = false;
    private static final double bxt = 0.5;
    private static final double bxu = 600.0;
    private static final double bxv = 1800.0;
    private static final double bxw = 120.0;
    private static final double bxx = 300.0;
    private static final double bxy = 10.0;
    private double RE = 0.0;
    private cir bxz = new cir();
    private cir bxA = new cir();
    private cir bxB = new cir();
    private cir bxC = new cir();
    private Map bxD = kvs.cgz();
    private Map bxE = kvs.cgz();
    private int bxF = 0;
    private Map bxG = kvs.cgz();
    private int bxH = 0;
    private mp lHj = null;
    private boolean lHk = false;
    private mp lHl = null;
    private boolean lHm = false;
    private mbr lHn = null;

    public bcj(feg feg2) {
        this.bxK = feg2;
    }

    public boolean IJ() {
        if (!this.bxK.IK()) {
            dkh.c(5, "SFBoatDeployableObjectManager", "canSpawnObject() Boat object is not accessible.");
            return false;
        }
        if (this.bxK.bu() == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "canSpawnObject() Boat mesh object is not ready.");
            return false;
        }
        SFVector3 sFVector3 = this.bxK.bu().getPosition();
        if (sFVector3 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "canSpawnObject() Invalid position.");
            return false;
        }
        return true;
    }

    private void a(gcu gcu2, SFVector3 sFVector3, int n2, SFGUID sFGUID, int n3, int n4, boolean bl2) {
        if (lft.JY(gcu2.br())) {
            dkh.c(5, "SFBoatDeployableObjectManager", "sendBoatDeployableObjectInformationMessageToPlayerOwner() Should not be able to modify fish box.");
            assert (false);
            return;
        }
        mbp mbp2 = (mbp)this.MessageDelegator.a(3079, this.getGUID(), sFGUID);
        mbp2.iE = n2;
        mbp2.lHB = sFVector3;
        mbp2.lHA = gcu2.br();
        mbp2.lHC = n3;
        mbp2.lHD = gcu2.iC().bjm();
        mbp2.lHE = n4;
        mbp2.lHF = bl2;
        this.MessageDelegator.w(mbp2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 3075: {
                this.a((mbr)sFMessageBase);
                break;
            }
            case 25858: {
                this.a((avy)sFMessageBase);
                break;
            }
            case 3077: {
                this.a((mcc)sFMessageBase);
                break;
            }
            case 6146: {
                this.b((ejw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(mbr mbr2) {
        int n2 = mbr2.lHJ;
        int n3 = mbr2.FO;
        switch (n3) {
            case 1: {
                if (!this.cwc()) {
                    dkh.c(5, "SFBoatDeployableObjectManager", "handleBoatDeployCheckRequestMessage() There is no lock.");
                    assert (false);
                    return;
                }
                this.lHn = null;
                break;
            }
            case 0: {
                int n4 = this.JW(n2);
                if (n4 != 1) {
                    mcf mcf2 = (mcf)this.MessageDelegator.a(3076, this.getGUID(), mbr2.cC());
                    mcf2.cW = n4;
                    this.MessageDelegator.w(mcf2);
                    return;
                }
                this.lHn = mbr2;
                mcf mcf3 = (mcf)this.MessageDelegator.a(3076, this.getGUID(), mbr2.cC());
                mcf3.cW = 1;
                this.MessageDelegator.w(mcf3);
                break;
            }
        }
    }

    private int JW(int n2) {
        if (!this.IJ()) {
            dkh.c(5, "SFBoatDeployableObjectManager", "canDeployObject() Boat State is invalid");
            return 0;
        }
        String string = hsj.bvJ().getName(n2);
        if (string == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "canDeployObject() Invalid resource type :" + n2);
            assert (false);
            return 3;
        }
        if (!lft.cB(this.bxK.br(), n2)) {
            return 2;
        }
        if (lft.JX(n2)) {
            if (this.IL() != null) {
                return 4;
            }
            return 1;
        }
        if (lft.JY(n2)) {
            if (this.cwD() != null) {
                return 4;
            }
            return 1;
        }
        if (lft.MD(n2)) {
            if (this.cwb()) {
                return 4;
            }
            return 1;
        }
        return 3;
    }

    private void a(mcc mcc2) {
        if (!this.cwc()) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() There is not any deploy request.");
            this.a(mcc2.lHA, 5, mcc2.cC());
            assert (false);
            return;
        }
        int n2 = this.JW(lft.MC(mcc2.lHA));
        if (n2 != 1) {
            this.a(mcc2.lHA, n2, mcc2.cC());
            return;
        }
        iwp iwp2 = (iwp)hsj.bvW().get(mcc2.lHA);
        if (iwp2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() not a deployable object.");
            this.a(mcc2.lHA, 3, mcc2.cC());
            assert (false);
            return;
        }
        if (mcc2.lJG == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() There is no owner set.");
            this.a(mcc2.lHA, 6, mcc2.cC());
            assert (false);
            return;
        }
        Map map2 = ezk.iG(this.bxK.bu().getFileName());
        if (map2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() Could not find attachpoints for : " + this.bxK.bu().getFileName());
            this.a(mcc2.lHA, 0, mcc2.cC());
            assert (false);
            return;
        }
        String string = null;
        if (lft.JY(iwp2.br())) {
            string = "AttachPoint_Vehicle Fishnet 10";
        } else if (lft.JX(iwp2.br())) {
            string = "AttachPoint_Vehicle Storage 01";
        } else if (lft.MD(iwp2.br())) {
            string = "AttachPoint_Depth Charger";
        }
        if (string == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() There is not any attachpoint for Object :" + iwp2.br() + " for boat :" + this.bxK.bbj());
            this.a(mcc2.lHA, 0, mcc2.cC());
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get(string);
        if (dqc2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleBoatDeployObjectRequestMessage() Could not find an appropriate attachpoint");
            this.a(mcc2.lHA, 0, mcc2.cC());
            assert (false);
            return;
        }
        SFVector3 sFVector3 = dqc2.kD();
        jei jei2 = new jei(dqc2.getRotation());
        SFVector3 sFVector32 = new SFVector3(this.bxK.bu().Js());
        jei jei3 = new jei(this.bxK.bu().Jt());
        sFVector32.add(jei3.cx(sFVector3));
        jei3.P(jei2);
        this.b(iwp2.br(), sFVector32, jei3, mcc2.lJG, -1);
    }

    private void b(int n2, SFVector3 sFVector3, jei jei2, SFGUID sFGUID, int n3) {
        if (sFGUID == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "sendLocalStorageObjectCreateRequest(): OwnerGUID == null");
            assert (false);
            return;
        }
        if (lft.JX(n2) || lft.JY(n2)) {
            eyy eyy2 = (eyy)this.MessageDelegator.a(25857, this.getGUID(), bvd.cWR);
            eyy2.S(n2);
            eyy2.setPosition(sFVector3);
            eyy2.setRotation(jei2);
            eyy2.ep(true);
            eyy2.j(this.bxF);
            this.MessageDelegator.w(eyy2);
            this.bxE.put(this.bxF, sFGUID);
            ++this.bxF;
            if (lft.JY(n2)) {
                gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
                gzg2.j(n3);
                gzg2.UG = this.GUID;
                gzg2.ResourceType = lft.lba;
                gzg2.aJF = 1;
                this.MessageDelegator.w(gzg2);
            }
            return;
        }
        if (lft.JZ(n2)) {
            eyy eyy3 = (eyy)this.MessageDelegator.a(25857, this.getGUID(), bvd.cWR);
            eyy3.S(n2);
            eyy3.setPosition(sFVector3);
            eyy3.setRotation(jei2);
            eyy3.ep(true);
            eyy3.j(n3);
            this.MessageDelegator.w(eyy3);
            return;
        }
        if (lft.MD(n2)) {
            gzg gzg3 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
            gzg3.j(n3);
            gzg3.UG = this.GUID;
            gzg3.ResourceType = lft.lKw;
            gzg3.aJF = 1;
            this.MessageDelegator.w(gzg3);
        }
    }

    private void a(avy avy2) {
        dqc dqc2;
        if (avy2.blE == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Message.LocalStorageObjectGUID == null");
            this.lHn = null;
            assert (false);
            return;
        }
        if (avy2.blF == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage() Local Storage == null");
            this.lHn = null;
            assert (false);
            return;
        }
        if (!(avy2.FI() instanceof th)) {
            this.lHn = null;
            assert (false);
            return;
        }
        if (!this.IJ()) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Something happen and boat is not accessible anymore");
            this.lHn = null;
            return;
        }
        th th2 = (th)avy2.FI();
        int n2 = th2.br();
        iwp iwp2 = (iwp)hsj.bvX().get(n2);
        if (iwp2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Info == null for RT " + n2);
            this.c(th2);
            this.lHn = null;
            assert (false);
            return;
        }
        Map map2 = ezk.iG(this.bxK.bu().getFileName());
        if (map2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage():  No attachpoints for " + this.bxK.bu().getFileName());
            this.c(th2);
            this.lHn = null;
            assert (false);
            return;
        }
        String string = "AttachPoint_Vehicle Fishnet 10";
        String string2 = "AttachPoint_Vehicle Storage 01";
        dqc dqc3 = dqc2 = lft.JY(iwp2.br()) ? (dqc)map2.get("AttachPoint_Vehicle Fishnet 10") : (dqc)map2.get("AttachPoint_Vehicle Storage 01");
        if (dqc2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage() Could not find an appropriate attachpoint");
            this.a(n2, 0, avy2.cC());
            this.lHn = null;
            assert (false);
            return;
        }
        this.a((gcu)th2, iwp2);
        th2.jo();
        th2.a(this);
        th2.j(this.getGUID());
        th2.F(this.bxK.bu().Jr());
        th2.K(this.bxK.bu().getGUID());
        th2.m(dqc2.kD());
        th2.a(new jei(dqc2.getRotation()));
        this.lHn = null;
        int n3 = avy2.ac();
        if (lft.JX(n2) || lft.JY(n2)) {
            SFGUID sFGUID = (SFGUID)this.bxE.remove(n3);
            if (sFGUID == null) {
                dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): there is no entry for MessageTag " + n3);
                assert (false);
                return;
            }
            if (!lft.JY(n2)) {
                th2.f(this);
            }
            th2.jS(sFGUID);
            avy2.blF.a((dfp)null);
            return;
        }
        if (lft.JZ(n2)) {
            gms gms2 = (gms)this.bxG.remove(n3);
            if (gms2 == null) {
                dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Pair is null for MT " + n3);
                assert (false);
                return;
            }
            if (gms2.fGI == null) {
                dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): There is no items in Inventory " + n3);
                assert (false);
                return;
            }
            if (gms2.fGJ == null) {
                dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): There is no owner for this object " + n3);
                assert (false);
                return;
            }
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryTypeByResourceType(th2.br());
            if (sFInventoryConstants$InventoryType == null) {
                dkh.c(5, "SFBoatDeployableObjectManager", "handleLocalStorageObjectCreateResponseMessage(): InvType is null for RT " + th2.br());
                assert (false);
                return;
            }
            th2.jS((SFGUID)gms2.fGJ);
            le le2 = new le();
            le2.d(sFInventoryConstants$InventoryType);
            le2.setGUID(this.MessageDelegator.DT());
            hty hty2 = new hty();
            hty2.setGUID(this.MessageDelegator.DT());
            hty2.setObjectType(115);
            hty2.S(lft.lcT);
            hty2.eR().setGUID(this.MessageDelegator.DT());
            hty2.eR().a(le2);
            le2.b((ng[])gms2.fGI);
            this.MessageDelegator.a(hty2);
            th2.b(hty2);
        }
    }

    private void b(ejw ejw2) {
        gcu gcu2 = ejw2.aDe;
        if (gcu2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage() Resource Created was NULL");
            this.lHn = null;
            assert (false);
            return;
        }
        if (!(gcu2 instanceof mp)) {
            dkh.c(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage() Resource Created was invalid");
            this.lHn = null;
            assert (false);
            return;
        }
        mp mp2 = (mp)gcu2;
        String string = null;
        if (lft.MD(gcu2.br())) {
            int n2 = this.JW(gcu2.br());
            if (n2 != 1) {
                dkh.c(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage(): Something happen and boat is not accessible anymore");
                this.lHn = null;
                return;
            }
            string = "AttachPoint_Depth Charger";
            this.lHl = mp2;
        } else if (gcu2.br() == lft.lba) {
            string = "AttachPoint_Vehicle Fishnet 09";
            this.lHj = mp2;
        } else {
            dkh.c(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage() Resource Created is unhandled :" + gcu2.getResourceName());
            this.lHn = null;
            assert (false);
            return;
        }
        Map map2 = ezk.iG(this.bxK.bu().getFileName());
        if (map2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage():  No attachpoints for " + this.bxK.bu().getFileName());
            this.lHn = null;
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get(string);
        if (dqc2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "SFResourceCreateResponseMessage() Could not find an appropriate attachpoint for resource :" + gcu2.getResourceName() + " and on ship :" + this.bxK.getResourceName());
            this.lHn = null;
            assert (false);
            return;
        }
        bdf bdf2 = mp2.bbb();
        bdf2.setPosition(this.bxK.bu().getPosition());
        bdf2.setRotation(this.bxK.bu().getRotation());
        mp2.b(bdf2);
        mp2.j(this.bxK.getGUID());
        mp2.F(this.bxK.bu().Jr());
        mp2.K(this.bxK.bu().getGUID());
        mp2.a(this.bxK);
        mp2.m(dqc2.kD());
        mp2.a(new jei(dqc2.getRotation()));
        this.MessageDelegator.a(mp2);
        this.lHn = null;
    }

    private void a(int n2, int n3, SFGUID sFGUID) {
        mbt mbt2 = (mbt)this.MessageDelegator.a(3078, this.getGUID(), sFGUID);
        mbt2.gcv = n3;
        mbt2.lHA = n2;
        this.MessageDelegator.w(mbt2);
    }

    @Override
    public void b(gcu gcu2) {
        Object object;
        dsy dsy2;
        fis fis2 = (fis)this.bxD.get(gcu2);
        if (fis2 == null) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleDeadObject() Could not find this PO: " + gcu2);
            assert (false);
            return;
        }
        this.a(fis2);
        dsy dsy3 = gcu2.baZ().js(5552);
        if (dsy3 != null && dsy3 instanceof exf) {
            dsy2 = (exf)dsy3;
            ((exf)dsy2).hL(false);
        }
        if ((dsy2 = gcu2.baZ().js(10960)) != null && dsy2 instanceof exf) {
            object = (exf)dsy2;
            ((exf)object).hL(false);
        }
        if (lft.JY(gcu2.br()) && this.lHj != null && (object = this.lHj.baZ()) != null) {
            dsy dsy4;
            dsy dsy5 = ((dxl)object).js(5552);
            if (dsy5 != null && dsy5 instanceof exf) {
                dsy4 = (exf)dsy5;
                ((exf)dsy4).hL(false);
            }
            if ((dsy4 = ((dxl)object).js(10960)) != null && dsy4 instanceof exf) {
                exf exf2 = (exf)dsy4;
                exf2.hL(false);
            }
        }
        fis2.gee = true;
        fis2.geh = true;
        fis2.ged = this.MessageDelegator.yx().TotalTime + 1.5;
        this.bxC.a(fis2.ged, fis2);
    }

    private void a(gcu gcu2, iwp iwp2) {
        fis fis2 = new fis(gcu2);
        if (fis2.gef && iwp2.bKY() > 0.0f) {
            fis2.etF = (double)iwp2.bKY() + this.MessageDelegator.yx().TotalTime;
            this.bxz.a(fis2.etF, fis2);
        }
        if (fis2.geg) {
            fis2.etG = this.MessageDelegator.yx().TotalTime;
            this.bxA.a(fis2.etG, fis2);
            fis2.etH = this.MessageDelegator.yx().TotalTime;
            this.bxB.a(fis2.etH, fis2);
            assert (false) : "Probably new object.";
        }
        this.bxD.put(gcu2, fis2);
    }

    private void a(fis fis2) {
        if (fis2.gef && fis2.etF > 0.0) {
            this.bxz.b(fis2.etF, fis2);
            fis2.etF = -1.0;
        }
        if (fis2.geg) {
            if (fis2.etG > 0.0) {
                this.bxA.b(fis2.etG, fis2);
                fis2.etG = -1.0;
            }
            if (fis2.etH > 0.0) {
                this.bxB.b(fis2.etH, fis2);
                fis2.etH = -1.0;
            }
        }
        if (fis2.gee) {
            this.bxC.b(fis2.ged, fis2);
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        Object object;
        Object object2;
        dsy dsy2;
        Object object3;
        Object object4;
        if (!this.lHm && this.lHl != null && this.lHl.bu().isReadyToRun()) {
            this.lHl.iX();
            this.lHl.jc();
            object4 = (feg)this.lHl.jb();
            assert (object4 != null);
            this.lHm = true;
        }
        if (!this.lHk && this.lHj != null && this.lHj.bu().isReadyToRun()) {
            this.lHj.iX();
            this.lHj.jc();
            object4 = (feg)this.lHj.jb();
            assert (object4 != null);
            this.lHk = true;
        }
        if (this.bxD.isEmpty()) {
            return;
        }
        this.m(sFGameTime);
        object4 = (fis)this.bxz.V(sFGameTime.TotalTime);
        if (object4 != null && ((fis)object4).gef) {
            if (((fis)object4).acg != null) {
                if (lft.JZ(((fis)object4).acg.br())) {
                    if (!((fis)object4).gee) {
                        object3 = ((fis)object4).acg.baZ();
                        if (object3 != null) {
                            dsy2 = ((dxl)object3).js(5552);
                            if (dsy2 != null && dsy2 instanceof exf) {
                                object2 = (exf)dsy2;
                                ((exf)object2).hL(false);
                            }
                            if ((object2 = ((dxl)object3).js(10960)) != null && object2 instanceof exf) {
                                object = (exf)object2;
                                ((exf)object).hL(false);
                            }
                        }
                        ((fis)object4).gee = true;
                        this.a((fis)object4);
                        ((fis)object4).ged = this.MessageDelegator.yx().TotalTime + 1.5;
                        this.bxC.a(((fis)object4).ged, object4);
                    } else {
                        dkh.c(5, "SFBoatDeployableObjectManager", "doTick() Expired Object : " + ((fis)object4).acg.getResourceName() + " has been set ready for removal.");
                        assert (false);
                    }
                } else {
                    dkh.c(5, "SFBoatDeployableObjectManager", "doTick() Expired Object : " + ((fis)object4).acg.getResourceName() + " is not a lootable ship strong box.");
                }
            } else {
                dkh.c(5, "SFBoatDeployableObjectManager", "doTick() Expired Object but Physical Object is NULL.");
                assert (false);
            }
        }
        if ((object4 = (fis)this.bxA.V(sFGameTime.TotalTime)) != null && ((fis)object4).geg) {
            if (((fis)object4).acg != null) {
                if (!((fis)object4).gee) {
                    int n2 = (int)(((fis)object4).etF - sFGameTime.TotalTime);
                    int n3 = (n2 + 30) / 60;
                    object2 = (ieb)((fis)object4).acg;
                    object = ((fis)object4).acg.bu() != null && ((fis)object4).acg.bu().Js() != null ? ((fis)object4).acg.bu().Js() : null;
                    this.a(((fis)object4).acg, (SFVector3)object, 0, ((ieb)object2).bBU(), n3, 1, false);
                    ((fis)object4).etG = (double)n2 <= 300.0 ? (((fis)object4).etG += 60.0) : (((fis)object4).etG += 1800.0);
                    this.bxA.a(((fis)object4).etG, object4);
                } else {
                    dkh.c(5, "SFBoatDeployableObjectManager", "doTick() Report Object : " + ((fis)object4).acg.getResourceName() + " has been set ready for removal.");
                    assert (false);
                }
            } else {
                dkh.c(5, "SFBoatDeployableObjectManager", "doTick() Report Object but Physical Object is NULL.");
                assert (false);
            }
        }
        if ((object4 = (fis)this.bxB.V(sFGameTime.TotalTime)) != null && ((fis)object4).geg) {
            if (((fis)object4).acg != null) {
                if (!((fis)object4).gee) {
                    int n4 = (int)(((fis)object4).etF - sFGameTime.TotalTime);
                    int n5 = (n4 + 30) / 60;
                    object2 = (ieb)((fis)object4).acg;
                    ((gcu)object2).kg(((ieb)object2).bBX() + "[" + n5 + "]");
                    ((fis)object4).etH += 60.0;
                    this.bxB.a(((fis)object4).etH, object4);
                    assert (false) : "None of the current items gets notifications for removal";
                } else {
                    dkh.c(5, "SFBoatDeployableObjectManager", "doTick() Report Attribute Object : " + ((fis)object4).acg.getResourceName() + " has been set ready for removal.");
                    assert (false);
                }
            } else {
                dkh.c(5, "SFBoatDeployableObjectManager", "doTick() Report Attribute Object but Physical Object is NULL.");
                assert (false);
            }
        }
        if ((object4 = (fis)this.bxC.V(sFGameTime.TotalTime)) != null) {
            if (((fis)object4).acg != null) {
                if (((fis)object4).gee) {
                    if (((fis)object4).acg instanceof th) {
                        ng[] ngArray;
                        gxu gxu2;
                        this.a((fis)object4);
                        object3 = (th)((fis)object4).acg;
                        ((th)object3).iY();
                        this.bxD.remove(((fis)object4).acg);
                        dsy2 = ((gcu)object3).bu() != null ? ((gcu)object3).bu().Js() : null;
                        this.d(((fis)object4).acg);
                        boolean bl2 = false;
                        if (lft.JX(((gcu)object3).br()) && (object = ((jvb)object3).bsI()) != null && (gxu2 = (gxu)((hty)object).eR().rK()) != null && (ngArray = gxu2.blw()) != null && ngArray.length > 0) {
                            int n6 = lft.Ka(((gcu)object3).br());
                            assert (n6 != -1);
                            this.b(n6, ((gcu)object3).bu().getPosition(), ((gcu)object3).bu().getRotation(), ((ieb)object3).bBU(), this.bxH);
                            this.bxG.put(this.bxH, new gms(ngArray, ((ieb)object3).bBU()));
                            ++this.bxH;
                            bl2 = true;
                        }
                        if (!bl2) {
                            if (!((fis)object4).geh) {
                                this.a(((fis)object4).acg, (SFVector3)((Object)dsy2), 1, ((ieb)object3).bBU(), -1, -1, true);
                            } else {
                                this.a(((fis)object4).acg, (SFVector3)((Object)dsy2), 2, ((ieb)object3).bBU(), -1, -1, true);
                            }
                        } else if (!((fis)object4).geh) {
                            this.a(((fis)object4).acg, (SFVector3)((Object)dsy2), 1, ((ieb)object3).bBU(), -1, -1, false);
                        } else {
                            this.a(((fis)object4).acg, (SFVector3)((Object)dsy2), 2, ((ieb)object3).bBU(), -1, -1, false);
                        }
                    }
                } else {
                    dkh.c(5, "SFBoatDeployableObjectManager", "doTick() Object : " + ((fis)object4).acg.getResourceName() + " is not ready for removal.");
                }
            } else {
                dkh.c(5, "SFBoatDeployableObjectManager", "doTick() Object ready for removal but Physical Object is NULL.");
                assert (false);
            }
        }
    }

    private void m(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.RE >= 10.0) {
            for (Map.Entry entry : this.bxD.entrySet()) {
                th th2;
                boolean bl2;
                if (!lft.JZ(((gcu)entry.getKey()).br()) || !(bl2 = (th2 = (th)entry.getKey()).bsI().eR().rK().isEmpty())) continue;
                evm evm2 = th2.baZ();
                if (evm2 != null) {
                    dsy dsy2;
                    dsy dsy3 = evm2.js(5552);
                    if (dsy3 != null && dsy3 instanceof exf) {
                        dsy2 = (exf)dsy3;
                        ((exf)dsy2).hL(false);
                    }
                    if ((dsy2 = evm2.js(10960)) != null && dsy2 instanceof exf) {
                        exf exf2 = (exf)dsy2;
                        exf2.hL(false);
                    }
                }
                ((fis)entry.getValue()).gee = true;
                this.a((fis)entry.getValue());
                ((fis)entry.getValue()).ged = this.MessageDelegator.yx().TotalTime + 1.5;
                this.bxC.a(((fis)entry.getValue()).ged, entry.getValue());
            }
            this.RE = sFGameTime.TotalTime;
        }
    }

    private void c(gcu gcu2) {
        bxo bxo2 = (bxo)this.MessageDelegator.a(25859, this.getGUID(), bvd.cWR);
        bxo2.jse = true;
        bxo2.blE = gcu2.getGUID();
        bxo2.apc = false;
        this.MessageDelegator.w(bxo2);
        if (lft.JY(gcu2.br()) && this.lHj != null) {
            this.lHj.iY();
            this.MessageDelegator.bv(this.lHj.getGUID());
            this.lHj = null;
            this.lHk = false;
        }
    }

    public void c(mq mq2) {
        if (this.bxD.isEmpty()) {
            return;
        }
        for (gcu gcu2 : this.bxD.keySet()) {
            th th2;
            if (!lft.JX(gcu2.br()) && !lft.JZ(gcu2.br()) && !lft.JY(gcu2.br()) || (th2 = (th)gcu2).bu() == null) continue;
            th2.c(mq2);
        }
    }

    public boolean cwb() {
        return this.lHl != null && this.lHm;
    }

    public th IL() {
        for (gcu gcu2 : this.bxD.keySet()) {
            if (!lft.JX(gcu2.br()) && !lft.JZ(gcu2.br())) continue;
            return (th)gcu2;
        }
        return null;
    }

    public th cwD() {
        for (gcu gcu2 : this.bxD.keySet()) {
            if (!lft.JY(gcu2.br())) continue;
            return (th)gcu2;
        }
        return null;
    }

    private void d(gcu gcu2) {
        if (gcu2 == null) {
            assert (false);
            return;
        }
        if (gcu2 instanceof ieb) {
            this.c(gcu2);
        } else {
            dkh.c(5, "SFBoatDeployableObjectManager", "removeObject() Unknown objectype: " + gcu2.getClass().getSimpleName());
            assert (false);
        }
    }

    public void removeAll() {
        if (this.lHl != null) {
            this.lHl.iY();
            this.MessageDelegator.bv(this.lHl.getGUID());
            this.lHl = null;
            this.lHm = false;
        }
        if (!this.bxD.isEmpty()) {
            for (Map.Entry entry : this.bxD.entrySet()) {
                gcu gcu2 = (gcu)entry.getKey();
                if (!(gcu2 instanceof th)) continue;
                ((th)gcu2).iY();
                this.c(gcu2);
            }
            this.bxD.clear();
        }
        this.bxC.clear();
        this.lHn = null;
        this.bxz.clear();
        this.bxA.clear();
        this.bxB.clear();
        this.bxE.clear();
        this.bxG.clear();
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
        th th2;
        if (!this.bxD.containsKey(gcu2)) {
            dkh.c(5, "SFBoatDeployableObjectManager", "handleFloatAttributeChanged() Does not contain this object: " + gcu2.getResourceName());
            assert (false);
            return;
        }
        if (efr2.getType() != 352) {
            return;
        }
        if (gcu2 instanceof th && (th2 = (th)gcu2).bBZ() + 0.5 < this.MessageDelegator.yx().TotalTime) {
            SFVector3 sFVector3;
            th2.bk(this.MessageDelegator.yx().TotalTime);
            SFVector3 sFVector32 = sFVector3 = th2.bu() != null ? th2.bu().getPosition() : null;
            if (lft.JY(gcu2.br())) {
                mp mp2 = this.bxK.aNK();
                if (mp2 == null) {
                    return;
                }
                mp mp3 = mp2.jb();
                if (mp3 == null) {
                    return;
                }
                SFGUID sFGUID = mp3.iG();
                if (sFGUID == null) {
                    return;
                }
                SFGUID sFGUID2 = bvd.dO(sFGUID);
                this.a(gcu2, sFVector3, 3, sFGUID2, -1, (int)efr2.OX(), false);
            } else {
                this.a(gcu2, sFVector3, 3, th2.bBU(), -1, (int)efr2.OX(), false);
            }
        }
    }

    @Override
    public boolean b(gcu gcu2, efr efr2) {
        return true;
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        return false;
    }

    public boolean cwc() {
        return this.lHn != null;
    }
}

