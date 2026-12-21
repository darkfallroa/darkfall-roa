// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class igb
extends kqw {
    private static final double iMW = 5.0;
    private int Ul = 1;
    private Map iOU = kvs.cgz();
    private Map iOV = kvs.cgz();
    private LinkedList exA = kvs.cgD();
    private LinkedList iOW = kvs.cgD();
    private LinkedList iOX = kvs.cgD();
    private LinkedList iOY = kvs.cgD();
    private Map Us = kvs.cgz();
    private Map Uu = kvs.cgz();
    private Map Uv = kvs.cgz();
    private int Uw = 1;
    private SFGUID Ux = null;
    private int Uy = 0;
    private int Uz = 0;
    private int UA = 0;
    private int UB = 0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.bDy();
        this.arO();
        this.bDz();
        this.bDx();
        this.oB();
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17665: {
                this.a((dzp)sFMessageBase);
                break;
            }
            case 17666: {
                this.a((enn)sFMessageBase);
                break;
            }
            case 6146: {
                this.b((ejw)sFMessageBase);
                break;
            }
            case 8451: {
                this.c((jnx)sFMessageBase);
                break;
            }
            case 6149: {
                this.a((hpm)sFMessageBase);
                break;
            }
            case 11093: {
                this.a((kol)sFMessageBase);
                break;
            }
            case 1044: {
                this.b((byx)sFMessageBase);
                break;
            }
            case 7956: {
                this.a((lmd)sFMessageBase);
                break;
            }
            case 7179: {
                this.a((asf)sFMessageBase);
                break;
            }
            case 7193: {
                this.a((gpq)sFMessageBase);
                break;
            }
            case 7192: {
                this.a((inv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void a(ihj ihj2, String string) {
        jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
        jlr2.gP = 0;
        jlr2.M = 0;
        if (ihj2 != null) {
            jlr2.jKd = ihj2.getResourceName() + " " + ihj2.getGUID();
        }
        jlr2.bD = string;
        jlr2.a(SFMiddlewareLogMessage$LogEventType.System);
        jlr2.a(SFMiddlewareLogMessage$LogEventSubType.System_Unspawn);
        this.MessageDelegator.b(jlr2);
    }

    private final void oB() {
        if (this.Ux == null) {
            return;
        }
        if (this.Uu.isEmpty() && this.Uv.isEmpty()) {
            bpm bpm2 = (bpm)this.MessageDelegator.a(11094, this.getGUID(), this.Ux);
            bpm2.cKA = this.UA;
            bpm2.cKz = this.Uz;
            bpm2.Uy = this.Uy;
            this.MessageDelegator.d(bpm2);
            this.Ux = null;
        }
    }

    private void a(lmd lmd2) {
        ihj ihj2 = (ihj)this.Uv.remove(lmd2.ac());
        if (ihj2 == null) {
            ++this.Uy;
            dkh.c(5, "SFTanksManagerServer", "handleInventoryResourceCreateResponseMessage(): No tank found for message tag " + lmd2.ac());
            this.a(null, "Resource create response for unknown tank, tag=" + lmd2.ac());
            return;
        }
        if (lmd2.lny) {
            ++this.Uz;
            this.a(ihj2, "Completed addition to " + ihj2.jG() + " inventory");
        } else {
            ++this.Uy;
            this.a(ihj2, "Addition to " + ihj2.jG() + " inventory failed");
        }
    }

    private void b(byx byx2) {
        dsy[] dsyArray;
        efr efr2;
        ihj ihj2 = (ihj)this.Uu.remove(byx2.bT);
        if (ihj2 == null) {
            ++this.Uy;
            dkh.c(5, "SFTanksManagerServer", "handleObjectRemoveResponseMessage(): Could not find " + byx2.bT + " in UnspawnAllMap");
            assert (false);
            return;
        }
        if (!byx2.dqy) {
            ++this.Uy;
            dkh.c(4, "SFTanksManagerServer", "handleObjectRemoveResponseMessage(): Not unspawned: " + ihj2);
            this.a(ihj2, "Removal failed");
            return;
        }
        if (ihj2.jG() == null) {
            ++this.UA;
            dkh.c(4, "SFTanksManagerServer", "handleObjectRemoveResponseMessage(): No owner GUID for unspawned tank " + ihj2);
            this.a(ihj2, "No last owner after unspawn, object lost");
            return;
        }
        int n2 = lft.Jp(ihj2.br());
        if (n2 <= 0) {
            ++this.Uy;
            dkh.c(4, "SFTanksManagerServer", "handleObjectRemoveResponseMessage(): FigurineResourceType is invalid.");
            this.a(ihj2, "Figurine resource type incorrect");
            return;
        }
        ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), ihj2.jG());
        ceu2.j(this.Uw);
        this.Uv.put(this.Uw, ihj2);
        ++this.Uw;
        ceu2.ResourceTypes = new int[]{n2};
        ceu2.aMt = new int[]{1};
        ArrayList arrayList = kvs.Il(2);
        eme eme2 = (eme)ihj2.aup().js(1360);
        if (eme2 != null) {
            arrayList.add(eme2.FF());
        }
        if ((efr2 = (efr)ihj2.aup().js(352)) != null) {
            dsyArray = efr2.FF();
            dsyArray.setType(9472);
            arrayList.add(dsyArray);
        }
        dsyArray = new dsy[arrayList.size()];
        dsyArray = arrayList.toArray(dsyArray);
        ceu2.dBA = new dbq[]{new dbq(dsyArray)};
        this.MessageDelegator.d(ceu2);
        this.a(ihj2, "Requested addition to " + ceu2.alC() + " inventory");
    }

    private void a(kol kol2) {
        assert (this.Uu.isEmpty());
        assert (this.Uv.isEmpty());
        assert (this.Ux == null);
        this.Uz = 0;
        this.Uy = 0;
        this.UA = 0;
        if (this.Ux != null) {
            dkh.c(5, "SFTanksManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(1)");
            return;
        }
        if (!this.Uu.isEmpty()) {
            dkh.c(5, "SFTanksManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(2)");
            return;
        }
        if (!this.Uv.isEmpty()) {
            dkh.c(5, "SFTanksManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(3)");
            return;
        }
        this.Ux = kol2.cC();
        this.Uu.putAll(this.iOV);
        Iterator iterator = this.Uu.keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            ihj ihj2 = (ihj)this.Uu.get(sFGUID);
            if (ihj2.jG() == null) {
                ++this.UA;
                iterator.remove();
                this.a(ihj2, "No last owner - not unspawning");
                continue;
            }
            if (ihj2.iK()) {
                ++this.Uy;
                iterator.remove();
                this.a(ihj2, "Tank is locked - not unspawning");
                continue;
            }
            enn enn2 = (enn)this.MessageDelegator.a(17666, this.getGUID(), this.getGUID());
            enn2.ftG = sFGUID;
            this.MessageDelegator.y(enn2);
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void a(dzp dzp2) {
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(this.Ul);
        gzg2.UG = this.GUID;
        gzg2.ResourceType = dzp2.ResourceType;
        gzg2.jW = 1;
        gzg2.aJF = 1;
        this.MessageDelegator.w(gzg2);
        gms gms2 = new gms();
        gms2.fGI = dzp2;
        gms2.fGJ = null;
        this.iOU.put(new Integer(this.Ul), gms2);
        ++this.Ul;
    }

    private void b(ejw ejw2) {
        Object v2 = this.iOU.get(new Integer(ejw2.ac()));
        if (v2 == null) {
            dkh.c(0, "SFTanksManagerServer", "handleResourceCreateResponseMessage() COULD NOT FIND THE KEY FOR THIS RESOURCECREATEMESSGE: " + ejw2.aDe.getResourceName());
            assert (false);
            this.a(null, ejw2);
            return;
        }
        assert (v2 instanceof gms);
        gms gms2 = (gms)v2;
        dzp dzp2 = (dzp)gms2.fGI;
        if (ejw2.aDe == null) {
            dkh.c(0, "SFTanksManagerServer", "handleResourceCreateResponseMessage() Resource Created was NULL");
            assert (false);
            this.a(dzp2, ejw2);
            return;
        }
        if (ejw2.aDe.br() == dzp2.ResourceType) {
            this.f(ejw2);
            if (dzp2.eNB != null) {
                clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), dzp2.eNB.cC());
                clz2.bu = dzp2.eNB.bu;
                clz2.fm = true;
                clz2.bT = ejw2.aDe.getGUID();
                this.MessageDelegator.d(clz2);
            }
            return;
        }
    }

    private void f(ejw ejw2) {
        gcu gcu2 = ejw2.aDe;
        if (gcu2 == null) {
            dkh.c(5, "SFTanksManagerServer", "handleTanksCreateResponse() Recieved PO was NULL");
            return;
        }
        if (gcu2 instanceof ihj) {
            this.g(ejw2);
        }
    }

    private void g(ejw ejw2) {
        gms gms2 = (gms)this.iOU.get(ejw2.ac());
        if (gms2 == null) {
            dkh.c(5, "SFTanksManagerServer", "handleTanksCreateResponse() ERROR COULD NOT FIND MESSAGETAG");
            assert (false);
            this.iOU.remove(new Integer(ejw2.ac()));
            return;
        }
        assert (ejw2.aDe instanceof ihj);
        ihj ihj2 = (ihj)ejw2.aDe;
        ihj2.j(ejw2.ac());
        ihj2.setObjectType(93);
        ihj2.c(this);
        dzp dzp2 = (dzp)gms2.fGI;
        ihj2.S(dzp2.vK);
        this.a(ihj2);
        gms2.fGJ = ihj2;
        bdf bdf2 = ihj2.bbb();
        assert (bdf2 != null);
        ihj2.b(bdf2);
        this.a(ihj2, (dzp)gms2.fGI);
        this.iOW.add(ihj2);
        this.iOV.put(ihj2.getGUID(), ihj2);
        this.b(ihj2);
    }

    private void a(ihj ihj2, dzp dzp2) {
        Object object;
        eme eme2 = (eme)ihj2.aup().js(1360);
        if (eme2 != null) {
            eme2.ib(dzp2.Lf);
        }
        if (dzp2.Ld > 0.0f && (object = (efr)ihj2.aup().js(352)) != null) {
            ((efr)object).cL(dzp2.Ld);
        }
        object = (kbz)ihj2.bu();
        if (dzp2.eNA) {
            ((kbz)object).NW();
            ((bdf)object).setRotation(dzp2.Rotation);
        } else {
            SFVector3 sFVector3 = dzp2.Rotation.bPb();
            sFVector3.z = 0.0f;
            sFVector3.x = 0.0f;
            ((bdf)object).setRotation(new jei(sFVector3));
        }
        ((kbz)object).o(dzp2.Rotation);
        ((bdf)object).setPosition(dzp2.Position);
        this.MessageDelegator.a(ihj2);
    }

    private void a(ihj ihj2) {
        hsd hsd2 = (hsd)hsj.bwz().get(new Integer(ihj2.br()));
        if (hsd2 == null) {
            dkh.c(5, "SFTanksManagerServer", "setupLandVehicleInfo() No LandvehicleInfo for this resource: " + ihj2.getResourceName());
            assert (false) : "NO LandVehicleInfo for this" + ihj2.getResourceName();
            return;
        }
        ihj2.a(hsd2);
    }

    private void c(jnx jnx2) {
        if (jnx2.bSM() == null) {
            dkh.c(5, "SFTanksManagerServer", "handleGunCreateResponseMessage() Did not get the guns from gunresourcemanager");
            assert (false);
            return;
        }
        gms gms2 = (gms)this.iOU.get(new Integer(jnx2.ac()));
        assert (gms2 != null);
        ihj ihj2 = (ihj)gms2.fGJ;
        dzp dzp2 = (dzp)gms2.fGI;
        guh[] guhArray = jnx2.bSM();
        assert (guhArray.length == 1);
        aje aje2 = (aje)guhArray[0];
        bdf bdf2 = aje2.bbb();
        bdf2.setPosition(ihj2.bu().getPosition());
        bdf2.setRotation(ihj2.bu().getRotation());
        aje2.b(bdf2);
        aje2.j(ihj2.getGUID());
        aje2.F(ihj2.bu().Jr());
        aje2.K(ihj2.bu().getGUID());
        dkh.c(0, "SFTanksManagerServer", "handleGunCreateResponseMessage() ADDING GUN ON SERVER: " + aje2.getGUID());
        aje2.c(this);
        this.MessageDelegator.a(aje2);
        if (jnx2.bSN() == 0) {
            ihj2.c(aje2);
        }
        this.exA.add(aje2);
        this.a(ihj2, aje2, jnx2.bSN());
    }

    private void b(ihj ihj2) {
        assert (ihj2.bu() != null);
        dkh.c(0, "SFTanksManagerServer", "createTanksSteeringWheelRelation() Getting for this: " + ihj2.bu().getFileName());
        Map map2 = ezk.iG(ihj2.bu().getFileName());
        assert (map2 != null);
        dqc dqc2 = (dqc)map2.get("AttachPoint_Vehicle Steering Wheel Player");
        assert (dqc2 != null);
        ihj2.ba(dqc2.kD());
        jei jei2 = new jei(dqc2.getRotation());
        ihj2.B(jei2);
    }

    private void a(ihj ihj2, aje aje2, int n2) {
        Object object;
        assert (ihj2.bu() != null);
        Map map2 = ezk.iG(ihj2.bu().getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        int n3 = ezk.iF("AttachPoint_Vehicle Gun 01");
        int n4 = ezk.iF("AttachPoint_Vehicle Gun 01 Player");
        assert (n4 >= 0);
        dqc dqc2 = (dqc)map2.get(stringArray[n3 + n2]);
        assert (dqc2 != null);
        if (n2 > 0) {
            object = (dqc)map2.get(stringArray[n4 + n2]);
            assert (object != null);
            aje2.bR(((dqc)object).kD());
            aje2.L(new jei(((dqc)object).getRotation()));
        }
        dkh.c(0, "SFTanksManagerServer", "createTanksGunRelations() XML: " + aje2.bu().getFileName());
        dkh.c(0, "SFTanksManagerServer", "createTanksGunRelations() THIS IS REALTIONPOSITION: " + dqc2.kD());
        aje2.m(dqc2.kD());
        object = new jei(dqc2.getRotation());
        aje2.a((jei)object);
    }

    private void a(hpm hpm2) {
        assert (hpm2.iuC != null);
        Object v2 = this.iOU.get(new Integer(hpm2.ac()));
        if (v2 == null) {
            dkh.c(5, "SFTanksManagerServer", "handleResourceCreateMultiResponseMessage() Could not find the key for this resourcecreatemessage : " + hpm2.iuC[0].getResourceName());
            assert (false);
            return;
        }
        assert (v2 instanceof gms);
        gms gms2 = (gms)v2;
        dzp dzp2 = (dzp)gms2.fGI;
        assert (hpm2.iuC.length > 0);
        ihj ihj2 = (ihj)gms2.fGJ;
        if (hpm2.iuC[0].br() == ihj2.bSz().bvr()) {
            assert (hpm2.iuC[0] instanceof mp);
            this.a(ihj2, hpm2.iuC);
            return;
        }
        dkh.c(5, "SFTanksManagerServer", "handleResourceCreateMultiResponseMessage() Unwknow");
    }

    private void a(dzp dzp2, ejw ejw2) {
        if (dzp2.eNB != null) {
            clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), dzp2.eNB.cC());
            clz2.bu = dzp2.eNB.bu;
            clz2.fm = false;
            this.MessageDelegator.d(clz2);
        }
        if (ejw2.aDe != null) {
            return;
        }
    }

    private void bDx() {
        if (this.iOY.isEmpty()) {
            return;
        }
        Iterator iterator = this.iOY.iterator();
        while (iterator.hasNext()) {
            ihj ihj2 = (ihj)iterator.next();
            if (ihj2.xr() > this.MessageDelegator.yx().TotalTime) continue;
            iterator.remove();
            this.e(ihj2);
        }
    }

    private void bDy() {
        if (this.iOW.isEmpty()) {
            return;
        }
        Iterator iterator = this.iOW.iterator();
        while (iterator.hasNext()) {
            dzp dzp2;
            gms gms2;
            ihj ihj2 = (ihj)iterator.next();
            assert (ihj2.bu() != null);
            kbz kbz2 = (kbz)ihj2.bu();
            if (kbz2.isReadyToRun()) {
                gms2 = (gms)this.iOU.get(new Integer(ihj2.ac()));
                assert (gms2 != null);
                dzp2 = (dzp)gms2.fGI;
                assert (dzp2 != null);
                iterator.remove();
                this.b(ihj2.ac(), gms2);
                this.a(ihj2, dzp2, true);
                continue;
            }
            if (!kbz2.Ju()) continue;
            gms2 = (gms)this.iOU.remove(new Integer(ihj2.ac()));
            assert (gms2 != null);
            dzp2 = (dzp)gms2.fGI;
            assert (dzp2 != null);
            iterator.remove();
            this.a(ihj2, dzp2, false);
            this.c(ihj2);
        }
    }

    private void arO() {
        if (this.exA.isEmpty()) {
            return;
        }
        Iterator iterator = this.exA.iterator();
        while (iterator.hasNext()) {
            guh guh2 = (guh)iterator.next();
            if (!guh2.bu().isReadyToRun()) continue;
            iterator.remove();
            dkh.c(0, "SFTanksManagerServer", "checkGunAssembleList() SETTING UP!");
            guh2.iX();
            guh2.jc();
            ihj ihj2 = (ihj)this.iOV.get(guh2.bR());
            assert (ihj2 != null);
            ihj2.b(guh2);
            this.d(ihj2);
        }
    }

    private void bDz() {
        if (this.iOX.isEmpty()) {
            return;
        }
        Iterator iterator = this.iOX.iterator();
        while (iterator.hasNext()) {
            mp mp2 = (mp)iterator.next();
            if (!mp2.bu().isReadyToRun()) continue;
            iterator.remove();
            mp2.iX();
            mp2.jc();
            ihj ihj2 = (ihj)mp2.jb();
            ihj2.k(mp2);
            this.d(ihj2);
        }
    }

    private void a(ihj ihj2, dzp dzp2, boolean bl2) {
        SFMessageBase sFMessageBase;
        if (!dzp2.eNA) {
            sFMessageBase = (bdu)this.MessageDelegator.a(1037, this.getGUID(), dzp2.cC());
            sFMessageBase.bT = ihj2 != null ? ihj2.getGUID() : null;
            sFMessageBase.clU = bl2;
            this.MessageDelegator.w(sFMessageBase);
        }
        if (bl2 && ihj2 != null) {
            dkh.c(0, "SFTanksManagerServer", "finalizeTank() STarting TankSpawnEffect");
            ihj2.xq();
            sFMessageBase = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
            ((dct)sFMessageBase).eoz = true;
            ((dct)sFMessageBase).ResourceType = dzp2.ResourceType;
            this.MessageDelegator.w(sFMessageBase);
        } else {
            dkh.c(0, "SFTanksManagerServer", "finalizeTank() NOT SUCCESSFULL!");
        }
    }

    private void c(ihj ihj2) {
        ihj ihj3 = (ihj)this.iOV.remove(ihj2.getGUID());
        assert (ihj3 != null);
        this.MessageDelegator.bv(ihj3.getGUID());
    }

    private void b(int n2, gms gms2) {
        ihj ihj2 = (ihj)gms2.fGJ;
        assert (ihj2 != null);
        ihj2.j(ihj2.getGUID());
        ihj2.F(ihj2.bu().Jr());
        ihj2.K(ihj2.bu().getGUID());
        dzp dzp2 = (dzp)gms2.fGI;
        this.b(n2, ihj2);
        this.a(n2, ihj2);
    }

    private void a(int n2, ihj ihj2) {
        if (ihj2.bSz().bvr() <= 0) {
            ihj2.CG(0);
            return;
        }
        Map map2 = ezk.iG(ihj2.bu().getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        int n3 = ezk.iF("AttachPoint_Vehicle Fishnet 01");
        if (n3 >= 0) {
            dqc dqc2;
            for (int i2 = 0; i2 < 10 && (dqc2 = (dqc)map2.get(stringArray[n3 + i2])) != null; ++i2) {
                ihj2.CG(i2 + 1);
            }
        } else {
            ihj2.CG(0);
        }
        if (ihj2.bEN() <= 0) {
            dkh.c(0, "SFTanksManagerServer", "checkTankLadders() No ladders on this one");
            return;
        }
        jeg jeg2 = (jeg)this.MessageDelegator.a(6148, this.getGUID(), bvd.cXv);
        jeg2.j(n2);
        jeg2.UG = this.getGUID();
        jeg2.ResourceType = ihj2.bSz().bvr();
        jeg2.jxi = ihj2.bEN();
        jeg2.aJF = 1;
        this.MessageDelegator.w(jeg2);
    }

    private void b(int n2, ihj ihj2) {
        int n3 = 0;
        if (ihj2.bSz().bve() > 0) {
            this.o(n2, ihj2.bSz().bve(), 1, 0);
            ++n3;
        }
        if (ihj2.bSz().buW() > 0) {
            this.o(n2, ihj2.bSz().buW(), 1, 1);
            ++n3;
        }
        if (ihj2.bSz().buX() > 0) {
            this.o(n2, ihj2.bSz().buX(), 1, 2);
            ++n3;
        }
        if (ihj2.bSz().buY() > 0) {
            this.o(n2, ihj2.bSz().buY(), 1, 3);
            ++n3;
        }
        if (ihj2.bSz().buZ() > 0) {
            this.o(n2, ihj2.bSz().buZ(), 1, 4);
            ++n3;
        }
        if (ihj2.bSz().bva() > 0) {
            this.o(n2, ihj2.bSz().bva(), 1, 5);
            ++n3;
        }
        if (ihj2.bSz().bvb() > 0) {
            this.o(n2, ihj2.bSz().bvb(), 1, 6);
            ++n3;
        }
        if (ihj2.bSz().bvc() > 0) {
            this.o(n2, ihj2.bSz().bvc(), 1, 7);
            ++n3;
        }
        if (ihj2.bSz().bvd() > 0) {
            this.o(n2, ihj2.bSz().bvd(), 1, 8);
            ++n3;
        }
        assert (n3 > 0);
        ihj2.sO(n3);
    }

    private void o(int n2, int n3, int n4, int n5) {
        khv khv2 = (khv)this.MessageDelegator.a(8449, this.getGUID(), bvd.cWv);
        khv2.j(n2);
        khv2.S(n3);
        khv2.Hk(n4);
        khv2.nH(false);
        khv2.ep(true);
        khv2.eu(this.getGUID());
        khv2.FC(n5);
        this.MessageDelegator.w(khv2);
    }

    private void a(ihj ihj2, gcu[] gcuArray) {
        int n2;
        mp[] mpArray = new mp[gcuArray.length];
        for (n2 = 0; n2 < gcuArray.length; ++n2) {
            mpArray[n2] = (mp)gcuArray[n2];
        }
        assert (ihj2.bEN() == mpArray.length);
        for (n2 = 0; n2 < ihj2.bEN(); ++n2) {
            mp mp2 = mpArray[n2];
            bdf bdf2 = mp2.bbb();
            bdf2.setPosition(ihj2.bu().getPosition());
            bdf2.setRotation(ihj2.bu().getRotation());
            mp2.b(bdf2);
            mp2.j(ihj2.getGUID());
            mp2.F(ihj2.bu().Jr());
            mp2.K(ihj2.bu().getGUID());
            mp2.a(ihj2);
            this.MessageDelegator.a(mp2);
            this.iOX.add(mp2);
        }
        this.a(ihj2, mpArray);
    }

    private void a(ihj ihj2, mp[] mpArray) {
        assert (ihj2.bu() != null);
        Map map2 = ezk.iG(ihj2.bu().getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        int n2 = ezk.iF("AttachPoint_Vehicle Fishnet 01");
        for (int i2 = 0; i2 < mpArray.length; ++i2) {
            dqc dqc2 = (dqc)map2.get(stringArray[n2 + i2]);
            assert (dqc2 != null);
            mp mp2 = mpArray[i2];
            mp2.m(dqc2.kD());
            jei jei2 = new jei(dqc2.getRotation());
            mp2.a(jei2);
        }
    }

    private void d(ihj ihj2) {
        if (!ihj2.bEH()) {
            return;
        }
        dkh.c(0, "SFTanksManagerServer", "checkForTankFinish() TANK IS ASSEMBLED!");
        Object v2 = this.iOU.remove(new Integer(ihj2.ac()));
        assert (v2 != null);
    }

    private void a(enn enn2) {
        if (enn2.ftG == null) {
            return;
        }
        ihj ihj2 = (ihj)this.iOV.remove(enn2.ftG);
        if (ihj2 == null) {
            this.a(enn2, false);
            return;
        }
        ihj2.aNF();
        ihj2.aNV();
        for (guh guh2 : ihj2.aNO()) {
            aje aje2 = (aje)guh2;
            assert (aje2 != null);
            aje2.bf(true);
        }
        ihj2.aNH();
        ihj2.aNI();
        if (!ihj2.jD() && ihj2.iK()) {
            ihj2.E(ihj2.iG());
        }
        ihj2.iI();
        this.MessageDelegator.bv(ihj2.getGUID());
        this.a(enn2, true);
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = ihj2.br();
        this.MessageDelegator.w(dct2);
    }

    @Override
    public void a(jnb jnb2) {
        assert (jnb2 != null);
        ihj ihj2 = (ihj)jnb2;
        for (guh guh2 : ihj2.aNO()) {
            aje aje2 = (aje)guh2;
            assert (aje2 != null);
            aje2.bf(true);
        }
        ihj2.a(ihj2.bSz().buU(), false);
        ihj2.aNH();
        ihj2.A(this.MessageDelegator.yx().TotalTime + 5.0);
        this.iOY.add(ihj2);
    }

    private void e(ihj ihj2) {
        ihj2.a(ihj2.bSz().buT(), false);
        this.f(ihj2);
        ihj2.aNI();
        this.iOV.remove(ihj2.getGUID());
        this.MessageDelegator.bv(ihj2.getGUID());
        dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        dct2.eoz = false;
        dct2.ResourceType = ihj2.br();
        this.MessageDelegator.w(dct2);
    }

    private void f(ihj ihj2) {
        assert (ihj2 != null);
        jic jic2 = (jic)this.MessageDelegator.a(9224, this.GUID, this.MessageDelegator.getGUID());
        jic2.bt = lmr.lnI;
        jic2.SourceObjectGUID = bvd.cVR;
        jic2.TargetObjectGUID = bvd.cZl;
        jic2.IW = bvd.cVR;
        jic2.NG = ihj2.br();
        jic2.IY = arc.aUa;
        jic2.IZ = 0.0f;
        jic2.Magnitude = ihj2.bSz().bvp();
        jic2.Duration = -3.0;
        jic2.hFe = ihj2.bSz().bvo();
        jic2.a(SFSkillConstants$HitLocationTypes.NO_HIT);
        jic2.hQ = 1;
        jic2.EffectType = mk.uA;
        jic2.dva = 0;
        jic2.dvb = 5;
        jic2.EffectDuration = -3.0;
        jic2.SourcePosition = ihj2.bu().getPosition();
        jic2.Radius = ihj2.bSz().bvn();
        jic2.Position = ihj2.bu().getPosition();
        jic2.cOv = new int[]{lft.kYb};
        jic2.dzd = null;
        jic2.cOw = lmr.lnF;
        jic2.dzf = false;
        jic2.IU = null;
        this.MessageDelegator.x(jic2);
    }

    private void a(enn enn2, boolean bl2) {
        byx byx2 = (byx)this.MessageDelegator.a(1044, this.GUID, enn2.cC());
        byx2.bT = enn2.ftG;
        byx2.dqy = bl2;
        this.MessageDelegator.w(byx2);
    }

    private qa[] oD() {
        ArrayList arrayList = kvs.Il(this.iOV.size());
        for (ihj ihj2 : this.iOV.values()) {
            if (ihj2 == null || ihj2.bu() == null || !ihj2.bu().dY() || ihj2.baZ() == null || ihj2.jF() || ihj2.bu().Jr() == null || ihj2.bu().Js() == null || ihj2.bu().Jt() == null) continue;
            efr efr2 = ihj2.baZ().jt(352);
            efr efr3 = ihj2.baZ().jt(354);
            eme eme2 = (eme)ihj2.aup().js(1360);
            if (efr2 == null || efr3 == null || efr2.OX() <= 0.0f) continue;
            qa qa2 = new qa();
            qa2.ResourceType = ihj2.br();
            qa2.Ld = efr2.OX();
            qa2.Le = efr3.OX();
            qa2.Lf = eme2 != null ? eme2.toString() : "";
            qa2.Position = ihj2.bu().getPosition();
            qa2.Rotation = ihj2.bu().getRotation();
            qa2.Lg = ihj2.jG();
            arrayList.add(qa2);
        }
        qa[] qaArray = new qa[arrayList.size()];
        qaArray = arrayList.toArray(qaArray);
        return qaArray;
    }

    private void a(gpq gpq2) {
        ab ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.bu = this.Ul;
        this.Us.put(this.Ul, gpq2);
        ++this.Ul;
        ab2.aG = this.getGUID().getNodeID();
        ab2.Sequence = 3;
        ab2.a(SFPersistenceStorableCategory.SPAWNABLE);
        ejs ejs2 = new ejs();
        ejs2.foM = this.oD();
        ab2.aH = ejs2;
        this.MessageDelegator.d(ab2);
    }

    private void a(inv inv2) {
        gpq gpq2 = (gpq)this.Us.remove(inv2.bu);
        if (gpq2 == null) {
            dkh.c(5, "SFTanksManagerServer", "handlePersistenceManagerStoreObjectResponseMessage(): No SaveRequest for tag " + inv2.bu);
            assert (false);
            return;
        }
        kzv kzv2 = (kzv)this.MessageDelegator.a(7194, this.getGUID(), gpq2.cC());
        kzv2.bu = gpq2.bu;
        kzv2.fm = inv2.fm;
        this.MessageDelegator.d(kzv2);
    }

    private void a(asf asf2) {
        qa qa2 = (qa)asf2.aH;
        dzp dzp2 = (dzp)this.MessageDelegator.a(17665, this.getGUID(), this.getGUID());
        dzp2.Ld = qa2.Ld;
        dzp2.Lf = qa2.Lf != null ? qa2.Lf : "";
        dzp2.Position = qa2.Position;
        dzp2.Rotation = qa2.Rotation;
        dzp2.ResourceType = qa2.ResourceType;
        dzp2.eNA = true;
        dzp2.vK = qa2.Lg;
        dzp2.eNB = asf2;
        this.receiveMessage(dzp2);
    }
}

