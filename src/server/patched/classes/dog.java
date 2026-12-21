// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dog
extends buq {
    private int Ul = 1;
    private Map exy = kvs.cgz();
    private Map exz = kvs.cgz();
    private LinkedList exA = kvs.cgD();
    private LinkedList exB = kvs.cgD();
    private LinkedList exC = kvs.cgD();
    private LinkedList exD = kvs.cgD();
    private LinkedList exE = kvs.cgD();
    private Map Us = kvs.cgz();
    private LinkedList exG = kvs.cgD();
    private LinkedList exI = kvs.cgD();
    private LinkedList exJ = kvs.cgD();
    private Map Uu = kvs.cgz();
    private Map Uv = kvs.cgz();
    private int Uw = 1;
    private SFGUID Ux = null;
    private int Uy = 0;
    private int Uz = 0;
    private int UA = 0;

    public void doTick(SFGameTime sFGameTime) {
        this.arM();
        this.arN();
        this.arO();
        this.arK();
        this.arL();
        this.arJ();
        this.arI();
        this.arH();
        super.doTick(sFGameTime);
        this.oB();
    }

    public void cleanUp() {
        this.exG.clear();
        super.cleanUp();
    }

    private void arH() {
        if (this.exJ.isEmpty()) {
            return;
        }
        Iterator iterator = this.exJ.iterator();
        while (iterator.hasNext()) {
            feg feg2 = (feg)((Object)iterator.next());
            if (this.MessageDelegator.yx().TotalTime < (double)feg2.aNP()) continue;
            iterator.remove();
            SFVector3 sFVector3 = new SFVector3(feg2.aNT());
            sFVector3.y += 1.0f;
            feg2.b(feg2.Tc().buT(), sFVector3, feg2.bu().getRotation());
            feg2.aNH();
            th th2 = feg2.IL();
            th th3 = feg2.cwD();
            if (th2 != null || th3 != null) {
                this.a(feg2, th2, th3);
            }
            feg2.aNI();
            this.e(feg2);
            this.exz.remove(feg2.getGUID());
            this.MessageDelegator.bv(feg2.getGUID());
            dct dct2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
            dct2.eoz = false;
            dct2.ResourceType = feg2.br();
            this.MessageDelegator.w((SFMessageBase)dct2);
        }
    }

    private void a(feg feg2, th th2, th th3) {
        ng[] ngArray;
        Object object;
        Object object2;
        if (feg2 == null) {
            return;
        }
        if (feg2.bu() == null) {
            return;
        }
        if (th2 == null && th3 == null) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        if (th2 != null && th2.bsI() != null && th2.bu() != null && th2.bsI().eR() != null && (object2 = th2.bsI().eR().rK()) != null && (object = (gxu)((Object)object2)) != null && (ngArray = ((gxu)((Object)object)).blw()) != null && ngArray.length > 0) {
            for (ng ng2 : ngArray) {
                arrayList.add(ng2);
            }
        }
        if (th3 != null && th3.bsI() != null && th3.bu() != null && th3.bsI().eR() != null && (object2 = th3.bsI().eR().rK()) != null && (object = (gxu)((Object)object2)) != null && (ngArray = ((gxu)((Object)object)).blw()) != null && ngArray.length > 0) {
            for (ng ng2 : ngArray) {
                arrayList.add(ng2);
            }
        }
        if (!arrayList.isEmpty()) {
            object2 = feg2.aNT() == null ? feg2.bu().getPosition() : feg2.aNT();
            object = feg2.bu().getRotation();
            ngArray = this.a(feg2);
            ngArray.bu().setPosition(object2);
            ngArray.bu().setRotation((jei)object);
            ((gxu)ngArray.eR().rK()).b(arrayList.toArray(new ng[arrayList.size()]));
            this.MessageDelegator.a((kof)ngArray);
            return;
        }
    }

    private final duc a(feg feg2) {
        duc duc2 = dog.a(this.MessageDelegator);
        duc2.oP(feg2.br());
        return duc2;
    }

    private static final duc a(exv exv2) {
        assert (exv2 != null);
        duc duc2 = new duc();
        duc2.setGUID(exv2.bk(bvd.cVs));
        if (knm.kCj) {
            duc2.ad(15.0);
        } else {
            duc2.ad(600.0);
        }
        duc2.S(lft.kYf);
        duc2.gn(false);
        eme eme2 = new eme();
        eme2.setType(1328);
        eme2.ib("Debris");
        duc2.aup().d((dsy)eme2);
        kbz kbz2 = (kbz)jqf.a((SFMeshObjectConstants.MeshTypes)SFMeshObjectConstants.MeshTypes.MESH_FOR_CORPSE);
        kbz2.setGUID(exv2.bk(duc2.getGUID()));
        kbz2.setFileName("prop/all/boats_playercontrolled\\boat_chest_lootbox_01.xml");
        duc2.b((bdf)kbz2);
        le le2 = new le();
        le2.setGUID(exv2.bk(duc2.getGUID()));
        le2.ya(1);
        le2.d(SFInventoryConstants.InventoryType.INVENTORY_SHIP_FLOATING_STRONG_BOX);
        duc2.eR().setGUID(exv2.bk(duc2.getGUID()));
        duc2.eR().a((kna)le2);
        duc2.eR().rK().setObjectType(95);
        return duc2;
    }

    private void arI() {
        if (this.exI.isEmpty()) {
            return;
        }
        Iterator iterator = this.exI.iterator();
        while (iterator.hasNext()) {
            feg feg2 = (feg)((Object)iterator.next());
            if (this.MessageDelegator.yx().TotalTime < (double)feg2.aNP()) continue;
            feg2.b(feg2.Tc().buU(), feg2.aNT(), feg2.bu().getRotation());
            iterator.remove();
            feg2.gd((float)this.MessageDelegator.yx().TotalTime + feg2.Tc().bFx());
            this.exJ.add(feg2);
        }
    }

    private void arJ() {
        if (this.exG.isEmpty()) {
            return;
        }
        Iterator iterator = this.exG.iterator();
        while (iterator.hasNext()) {
            feg feg2 = (feg)((Object)iterator.next());
            float f = ((float)this.MessageDelegator.yx().TotalTime - feg2.aNQ()) / feg2.aNP();
            float f2 = f;
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            SFVector3 sFVector3 = SFVector3.lerp((SFVector3)feg2.aNT(), (SFVector3)feg2.aNS(), (float)f2);
            sFVector3.x = feg2.aNT().x;
            sFVector3.z = feg2.aNT().z;
            jei jei2 = new jei(feg2.aNU());
            int n = dgt.ab((double)this.MessageDelegator.yx().TotalTime);
            if (n == feg2.Xx()) continue;
            feg2.jK(n);
            aqz aqz2 = (aqz)this.MessageDelegator.a(12041, feg2.bu().getGUID(), bvd.cVY);
            aqz2.RV = 4;
            bmi bmi2 = (bmi)this.MessageDelegator.a(1039, this.GUID, feg2.bu().getGUID());
            bmi2.aDQ = 3;
            bmi2.Position = sFVector3;
            bmi2.Rotation = jei2;
            feg2.bu().receiveMessage((SFMessageBase)bmi2);
            if (f >= 1.0f) {
                iterator.remove();
                aqz2.aQa = new mq(n + 2, sFVector3, jei2, true);
                feg2.gd((float)this.MessageDelegator.yx().TotalTime + feg2.Tc().bFw());
                this.exI.add(feg2);
            } else {
                aqz2.aQa = new mq(n + 2, sFVector3, jei2, false);
            }
            this.MessageDelegator.w((SFMessageBase)aqz2);
        }
    }

    private void arK() {
        if (this.exE.isEmpty()) {
            return;
        }
        Iterator iterator = this.exE.iterator();
        while (iterator.hasNext()) {
            mp mp2 = (mp)iterator.next();
            if (!mp2.bu().isReadyToRun()) continue;
            iterator.remove();
            mp2.iX();
            mp2.jc();
            feg feg2 = (feg)mp2.jb();
            assert (feg2 != null);
            feg2.g(mp2);
            this.d(feg2);
        }
    }

    private void arL() {
        if (this.exD.isEmpty()) {
            return;
        }
        Iterator iterator = this.exD.iterator();
        while (iterator.hasNext()) {
            mp mp2 = (mp)iterator.next();
            if (!mp2.bu().isReadyToRun()) continue;
            iterator.remove();
            mp2.iX();
            mp2.jc();
            feg feg2 = (feg)mp2.jb();
            assert (feg2 != null);
            feg2.h(mp2);
            this.d(feg2);
        }
    }

    private void arM() {
        if (this.exC.isEmpty()) {
            return;
        }
        Iterator iterator = this.exC.iterator();
        while (iterator.hasNext()) {
            mp mp2 = (mp)iterator.next();
            if (!mp2.bu().isReadyToRun()) continue;
            iterator.remove();
            mp2.iX();
            mp2.jc();
            feg feg2 = (feg)mp2.jb();
            assert (feg2 != null);
            feg2.i(mp2);
            this.d(feg2);
        }
    }

    private void arN() {
        if (this.exB.isEmpty()) {
            return;
        }
        Iterator iterator = this.exB.iterator();
        while (iterator.hasNext()) {
            fja fja2;
            gms gms2;
            feg feg2 = (feg)((Object)iterator.next());
            kbz kbz2 = (kbz)feg2.bu();
            if (kbz2.isReadyToRun()) {
                gms2 = (gms)this.exy.get(new Integer(feg2.ac()));
                assert (gms2 != null);
                fja2 = (fja)gms2.fGI;
                assert (fja2 != null);
                iterator.remove();
                this.a(feg2.ac(), gms2);
                this.a(feg2, fja2, true);
                continue;
            }
            if (!kbz2.Ju()) continue;
            gms2 = (gms)this.exy.remove(new Integer(feg2.ac()));
            assert (gms2 != null);
            fja2 = (fja)gms2.fGI;
            assert (fja2 != null);
            iterator.remove();
            this.a(feg2, fja2, false);
            this.c(feg2);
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
            guh2.iX();
            guh2.jc();
            feg feg2 = (feg)((Object)this.exz.get(guh2.bR()));
            assert (feg2 != null);
            feg2.b(guh2);
            this.d(feg2);
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 3073: {
                this.a((fja)sFMessageBase);
                break;
            }
            case 3074: {
                this.a((hrl)sFMessageBase);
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

    private void a(lmd lmd2) {
        feg feg2 = (feg)((Object)this.Uv.remove(lmd2.ac()));
        if (feg2 == null) {
            ++this.Uy;
            dkh.c((int)5, (String)"SFBoatManagerServer", (String)("handleInventoryResourceCreateResponseMessage(): No boat found for message tag " + lmd2.ac()));
            this.a(null, "Resource create response for unknown boat, tag=" + lmd2.ac());
            return;
        }
        if (lmd2.lny) {
            ++this.Uz;
            this.a(feg2, "Completed addition to " + feg2.jG() + " inventory");
        } else {
            ++this.Uy;
            this.a(feg2, "Addition to " + feg2.jG() + " inventory failed");
        }
    }

    private void b(byx byx2) {
        dsy[] dsyArray;
        efr efr2;
        feg feg2 = (feg)((Object)this.Uu.remove(byx2.bT));
        if (feg2 == null) {
            ++this.Uy;
            dkh.c((int)5, (String)"SFBoatManagerServer", (String)("handleObjectRemoveResponseMessage(): Could not find " + byx2.bT + " in UnspawnAllMap"));
            assert (false);
            return;
        }
        if (!byx2.dqy) {
            ++this.Uy;
            dkh.c((int)4, (String)"SFBoatManagerServer", (String)("handleObjectRemoveResponseMessage(): Not unspawned: " + (Object)((Object)feg2)));
            this.a(feg2, "Removal failed");
            return;
        }
        if (feg2.jG() == null) {
            ++this.UA;
            dkh.c((int)4, (String)"SFBoatManagerServer", (String)("handleObjectRemoveResponseMessage(): No owner GUID for unspawned boat " + (Object)((Object)feg2)));
            this.a(feg2, "No last owner after unspawn, object lost");
            return;
        }
        int n = lft.Jp(feg2.br());
        if (n <= 0) {
            ++this.Uy;
            dkh.c((int)4, (String)"SFBoatManagerServer", (String)"handleObjectRemoveResponseMessage(): FigurineResourceType is invalid.");
            this.a(feg2, "Figurine resource type incorrect");
            return;
        }
        ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), feg2.jG());
        ceu2.j(this.Uw);
        this.Uv.put(this.Uw, feg2);
        ++this.Uw;
        ceu2.ResourceTypes = new int[]{n};
        ceu2.aMt = new int[]{1};
        ArrayList arrayList = kvs.Il((int)2);
        eme eme2 = (eme)feg2.aup().js(1360);
        if (eme2 != null) {
            arrayList.add(eme2.FF());
        }
        if ((efr2 = (efr)feg2.aup().js(352)) != null) {
            dsyArray = efr2.FF();
            dsyArray.setType(9472);
            arrayList.add(dsyArray);
        }
        dsyArray = new dsy[arrayList.size()];
        dsyArray = arrayList.toArray(dsyArray);
        ceu2.dBA = new dbq[]{new dbq(dsyArray)};
        this.MessageDelegator.d((SFMessageBase)ceu2);
        this.a(feg2, "Requested addition to " + ceu2.alC() + " inventory");
    }

    private void a(kol kol2) {
        assert (this.Uu.isEmpty());
        assert (this.Uv.isEmpty());
        assert (this.Ux == null);
        this.Uz = 0;
        this.Uy = 0;
        this.UA = 0;
        if (this.Ux != null) {
            dkh.c((int)5, (String)"SFBoatManagerServer", (String)"handleSystemUnspawnAllRequestMessage(): Double unspawn all request(1)");
            return;
        }
        if (!this.Uu.isEmpty()) {
            dkh.c((int)5, (String)"SFBoatManagerServer", (String)"handleSystemUnspawnAllRequestMessage(): Double unspawn all request(2)");
            return;
        }
        if (!this.Uv.isEmpty()) {
            dkh.c((int)5, (String)"SFBoatManagerServer", (String)"handleSystemUnspawnAllRequestMessage(): Double unspawn all request(3)");
            return;
        }
        this.Ux = kol2.cC();
        this.Uu.putAll(this.exz);
        Iterator iterator = this.Uu.keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            feg feg2 = (feg)((Object)this.Uu.get(sFGUID));
            if (feg2.jG() == null) {
                ++this.UA;
                iterator.remove();
                this.a(feg2, "No last owner - not unspawning");
                continue;
            }
            if (feg2.iK()) {
                ++this.Uy;
                iterator.remove();
                this.a(feg2, "Boat is locked - not unspawning");
                continue;
            }
            hrl hrl2 = (hrl)this.MessageDelegator.a(3074, this.getGUID(), this.getGUID());
            hrl2.ivz = sFGUID;
            this.MessageDelegator.y((SFMessageBase)hrl2);
        }
    }

    private void a(hpm hpm2) {
        assert (hpm2.iuC != null);
        Object v = this.exy.get(new Integer(hpm2.ac()));
        if (v == null) {
            assert (false);
            return;
        }
        assert (v instanceof gms);
        gms gms2 = (gms)v;
        feg feg2 = (feg)((Object)gms2.fGJ);
        assert (hpm2.iuC != null);
        assert (hpm2.iuC.length > 0);
        if (hpm2.iuC[0].br() == feg2.Tc().bFu()) {
            assert (hpm2.iuC[0] instanceof mp);
            this.b(feg2, hpm2.iuC);
            return;
        }
        if (hpm2.iuC[0].br() == feg2.Tc().bFt()) {
            assert (hpm2.iuC[0] instanceof mp);
            this.a(feg2, hpm2.iuC);
            return;
        }
    }

    private void a(feg feg2, gcu[] gcuArray) {
        int n;
        mp[] mpArray = new mp[gcuArray.length];
        for (n = 0; n < gcuArray.length; ++n) {
            mpArray[n] = (mp)gcuArray[n];
        }
        assert (feg2.aNX() == mpArray.length);
        for (n = 0; n < feg2.aNX(); ++n) {
            mp mp2 = mpArray[n];
            bdf bdf2 = mp2.bbb();
            bdf2.setPosition(feg2.bu().getPosition());
            bdf2.setRotation(feg2.bu().getRotation());
            mp2.b(bdf2);
            mp2.j(feg2.getGUID());
            mp2.F(feg2.bu().Jr());
            mp2.K(feg2.bu().getGUID());
            mp2.a((mp)feg2);
            this.MessageDelegator.a((kof)mp2);
            this.exD.add(mp2);
        }
        this.a(feg2, mpArray);
    }

    private void b(feg feg2, gcu[] gcuArray) {
        int n;
        mp[] mpArray = new mp[gcuArray.length];
        for (n = 0; n < gcuArray.length; ++n) {
            mpArray[n] = (mp)gcuArray[n];
        }
        assert (feg2.aNW() == mpArray.length);
        for (n = 0; n < feg2.aNW(); ++n) {
            mp mp2 = mpArray[n];
            bdf bdf2 = mp2.bbb();
            bdf2.setPosition(feg2.bu().getPosition());
            bdf2.setRotation(feg2.bu().getRotation());
            mp2.b(bdf2);
            mp2.j(feg2.getGUID());
            mp2.F(feg2.bu().Jr());
            mp2.K(feg2.bu().getGUID());
            mp2.a((mp)feg2);
            this.MessageDelegator.a((kof)mp2);
            this.exE.add(mp2);
        }
        this.b(feg2, mpArray);
    }

    private void a(feg feg2, mp[] mpArray) {
        assert (feg2.bu() != null);
        for (int i = 0; i < mpArray.length; ++i) {
            mp mp2 = mpArray[i];
            mp2.m(new SFVector3());
            mp2.a(new jei());
        }
    }

    private void b(feg feg2, mp[] mpArray) {
        assert (feg2.bu() != null);
        Map map2 = ezk.iG((String)feg2.bu().getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        int n = ezk.iF((String)"AttachPoint_Vehicle Fishnet 01");
        for (int i = 0; i < mpArray.length; ++i) {
            dqc dqc2 = (dqc)map2.get(stringArray[n + i]);
            assert (dqc2 != null);
            mp mp2 = mpArray[i];
            mp2.m(dqc2.kD());
            jei jei2 = new jei(dqc2.getRotation());
            mp2.a(jei2);
        }
    }

    private void b(ejw ejw2) {
        Object v = this.exy.get(new Integer(ejw2.ac()));
        if (v == null) {
            assert (false);
            this.a(null, ejw2);
            return;
        }
        assert (v instanceof gms);
        gms gms2 = (gms)v;
        fja fja2 = (fja)gms2.fGI;
        if (ejw2.aDe == null) {
            assert (false);
            this.a(fja2, ejw2);
            return;
        }
        if (ejw2.aDe.br() == fja2.br()) {
            this.e(ejw2);
            if (fja2.eNB != null) {
                clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), fja2.eNB.cC());
                clz2.bu = fja2.eNB.bu;
                clz2.fm = true;
                clz2.bT = ejw2.aDe.getGUID();
                this.MessageDelegator.d((SFMessageBase)clz2);
            }
            return;
        }
        feg feg2 = (feg)((Object)gms2.fGJ);
        assert (feg2 != null);
        if (ejw2.aDe.br() == fja2.aQj()) {
            return;
        }
        if (ejw2.aDe.br() == lft.ldb) {
            assert (ejw2.aDe != null);
            this.a(feg2, ejw2.aDe);
            return;
        }
    }

    private void a(fja fja2) {
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        fja2.ty(lft.lel);
        gzg2.j(this.Ul);
        gzg2.UG = this.GUID;
        gzg2.ResourceType = fja2.br();
        gzg2.jW = 1;
        gzg2.aJF = 1;
        this.MessageDelegator.w((SFMessageBase)gzg2);
        gms gms2 = new gms();
        gms2.fGI = fja2;
        gms2.fGJ = null;
        this.exy.put(new Integer(this.Ul), gms2);
        ++this.Ul;
    }

    private void e(ejw ejw2) {
        gcu gcu2 = ejw2.aDe;
        if (gcu2 == null) {
            return;
        }
        assert (gcu2 instanceof feg);
        gms gms2 = (gms)this.exy.get(ejw2.ac());
        if (gms2 == null) {
            assert (false);
            this.exy.remove(new Integer(ejw2.ac()));
            return;
        }
        feg feg2 = (feg)((Object)gcu2);
        feg2.j(ejw2.ac());
        feg2.setObjectType(84);
        feg2.c((lug)this);
        this.b(feg2);
        gms2.fGJ = feg2;
        bdf bdf2 = feg2.bbb();
        feg2.b(bdf2);
        this.b(gms2);
        this.exz.put(feg2.getGUID(), feg2);
        this.a(feg2, (fja)gms2.fGI);
        this.exB.add(feg2);
    }

    private void b(feg feg2) {
        ijq ijq2 = (ijq)hsj.bwA().get(feg2.br());
        if (ijq2 == null) {
            assert (false) : "No WaterVesselInfo for this: " + feg2.getResourceName();
            return;
        }
        feg2.a(ijq2);
    }

    private void b(gms gms2) {
        feg feg2 = (feg)((Object)gms2.fGJ);
        fja fja2 = (fja)gms2.fGI;
        assert (feg2.bu() != null);
        Map map2 = ezk.iG((String)feg2.bu().getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        int n = ezk.iF((String)"AttachPoint_Vehicle Gun 01");
        if (n >= 0) {
            dqc dqc2;
            for (int i = 0; i < 50 && (dqc2 = (dqc)map2.get(stringArray[n + i])) != null; ++i) {
                feg2.sO(i + 1);
            }
        } else {
            feg2.sO(0);
        }
        if (feg2.aNJ() < fja2.aQk()) {
            fja2.tA(feg2.aNJ());
        }
        fja2.tA(feg2.aNJ());
    }

    private void a(feg feg2, gcu gcu2) {
        assert (gcu2 instanceof mp);
        mp mp2 = (mp)gcu2;
        bdf bdf2 = mp2.bbb();
        bdf2.setPosition(feg2.bu().getPosition());
        bdf2.setRotation(feg2.bu().getRotation());
        mp2.b(bdf2);
        mp2.a((mp)feg2);
        mp2.j(feg2.getGUID());
        mp2.F(feg2.bu().Jr());
        mp2.K(feg2.bu().getGUID());
        this.MessageDelegator.a((kof)mp2);
        this.exC.add(mp2);
        this.a(feg2, mp2);
    }

    private void c(jnx jnx2) {
        gms gms2 = (gms)this.exy.get(jnx2.ac());
        assert (gms2 != null);
        feg feg2 = (feg)((Object)gms2.fGJ);
        if (jnx2.bSM() == null && feg2.aNJ() == 0) {
            return;
        }
        if (jnx2.bSM() == null) {
            assert (false);
            return;
        }
        guh[] guhArray = jnx2.bSM();
        for (int i = 0; i < guhArray.length; ++i) {
            aje aje2 = (aje)guhArray[i];
            bdf bdf2 = aje2.bbb();
            bdf2.setPosition(feg2.bu().getPosition());
            bdf2.setRotation(feg2.bu().getRotation());
            aje2.b(bdf2);
            aje2.j(feg2.getGUID());
            aje2.F(feg2.bu().Jr());
            aje2.K(feg2.bu().getGUID());
            aje2.c((lug)this);
            this.MessageDelegator.a((kof)aje2);
            this.exA.add(aje2);
        }
        this.a(feg2, guhArray);
    }

    private void a(feg feg2, guh[] guhArray) {
        assert (feg2.bu() != null);
        Map map2 = ezk.iG((String)feg2.bu().getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        int n = ezk.iF((String)"AttachPoint_Vehicle Gun 01");
        int n2 = ezk.iF((String)"AttachPoint_Vehicle Gun 01 Player");
        assert (n2 >= 0);
        for (int i = 0; i < guhArray.length; ++i) {
            dqc dqc2 = (dqc)map2.get(stringArray[n + i]);
            dqc dqc3 = (dqc)map2.get(stringArray[n2 + i]);
            assert (dqc2 != null);
            assert (dqc3 != null);
            guh guh2 = guhArray[i];
            guh2.m(dqc2.kD());
            jei jei2 = new jei(dqc2.getRotation());
            guh2.a(jei2);
            guh2.bR(dqc3.kD());
            guh2.L(new jei(dqc3.getRotation()));
        }
    }

    private void a(feg feg2, mp mp2) {
        assert (feg2.bu() != null);
        Map map2 = ezk.iG((String)feg2.bu().getFileName());
        assert (map2 != null);
        dqc dqc2 = (dqc)map2.get("AttachPoint_Vehicle Steering Wheel");
        assert (dqc2 != null);
        mp2.m(dqc2.kD());
        jei jei2 = new jei(dqc2.getRotation());
        mp2.a(jei2);
        dqc2 = (dqc)map2.get("AttachPoint_Vehicle Steering Wheel Player");
        assert (dqc2 != null);
        feg2.ba(dqc2.kD());
        jei2 = new jei(dqc2.getRotation());
        feg2.B(jei2);
    }

    private void a(fja fja2, ejw ejw2) {
        if (fja2.eNB != null) {
            clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), fja2.eNB.cC());
            clz2.bu = fja2.eNB.bu;
            clz2.fm = false;
            this.MessageDelegator.d((SFMessageBase)clz2);
        }
        if (ejw2.aDe != null) {
            return;
        }
    }

    private void a(feg feg2, fja fja2, boolean bl) {
        bdu bdu2;
        if (!fja2.eNA) {
            bdu2 = (bdu)this.MessageDelegator.a(1037, this.getGUID(), fja2.cC());
            bdu2.bT = feg2 != null ? feg2.getGUID() : null;
            bdu2.clU = bl;
            this.MessageDelegator.w((SFMessageBase)bdu2);
        }
        if (bl && feg2 != null) {
            feg2.xq();
        }
        if (bl) {
            bdu2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
            bdu2.eoz = true;
            bdu2.ResourceType = fja2.ResourceType;
            this.MessageDelegator.w((SFMessageBase)bdu2);
        }
    }

    private void a(int n, gms gms2) {
        this.b(gms2);
        feg feg2 = (feg)((Object)gms2.fGJ);
        assert (feg2 != null);
        feg2.j(feg2.getGUID());
        feg2.F(feg2.bu().Jr());
        feg2.K(feg2.bu().getGUID());
        fja fja2 = (fja)gms2.fGI;
        khv khv2 = (khv)this.MessageDelegator.a(8449, this.getGUID(), bvd.cWv);
        khv2.j(n);
        khv2.S(fja2.akF());
        khv2.Hk(fja2.aQk());
        khv2.nH(false);
        khv2.ep(true);
        khv2.eu(this.getGUID());
        this.MessageDelegator.w((SFMessageBase)khv2);
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.getGUID(), bvd.cXv);
        gzg2.j(n);
        gzg2.UG = this.GUID;
        gzg2.ResourceType = lft.ldb;
        gzg2.aJF = 1;
        this.MessageDelegator.w((SFMessageBase)gzg2);
        this.a(n, feg2);
        this.b(n, feg2);
    }

    private void a(int n, feg feg2) {
        assert (feg2.Tc() != null);
        if (feg2.Tc().bFu() <= 0) {
            feg2.sP(0);
            return;
        }
        Map map2 = ezk.iG((String)feg2.bu().getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        int n2 = ezk.iF((String)"AttachPoint_Vehicle Fishnet 01");
        if (n2 >= 0) {
            dqc dqc2;
            for (int i = 0; i < 10 && (dqc2 = (dqc)map2.get(stringArray[n2 + i])) != null; ++i) {
                feg2.sP(i + 1);
            }
        } else {
            feg2.sP(0);
        }
        if (feg2.aNW() <= 0) {
            return;
        }
        jeg jeg2 = (jeg)this.MessageDelegator.a(6148, this.getGUID(), bvd.cXv);
        jeg2.j(n);
        jeg2.UG = this.getGUID();
        jeg2.ResourceType = feg2.Tc().bFu();
        jeg2.jxi = feg2.aNW();
        jeg2.aJF = 1;
        this.MessageDelegator.w((SFMessageBase)jeg2);
    }

    private void b(int n, feg feg2) {
        assert (feg2.Tc() != null);
        if (feg2.Tc().bFt() <= 0) {
            feg2.sQ(0);
            return;
        }
        feg2.sQ(1);
        jeg jeg2 = (jeg)this.MessageDelegator.a(6148, this.getGUID(), bvd.cXv);
        jeg2.j(n);
        jeg2.UG = this.getGUID();
        jeg2.ResourceType = feg2.Tc().bFt();
        jeg2.jxi = feg2.aNX();
        jeg2.aJF = 1;
        this.MessageDelegator.w((SFMessageBase)jeg2);
    }

    private void a(feg feg2, fja fja2) {
        kbz kbz2;
        eme eme2 = (eme)feg2.aup().js(1360);
        if (eme2 != null) {
            eme2.ib(fja2.Lf);
        }
        if (fja2.Ld > 0.0f && (kbz2 = (efr)feg2.aup().js(352)) != null) {
            kbz2.cL(fja2.Ld);
        }
        kbz2 = (kbz)feg2.bu();
        feg2.S(fja2.vK);
        if (fja2.eNA) {
            kbz2.NW();
        }
        kbz2.o(fja2.getRotation());
        kbz2.setPosition(fja2.getPosition());
        SFVector3 sFVector3 = fja2.getRotation().bPb();
        sFVector3.x = 0.0f;
        sFVector3.z = 0.0f;
        kbz2.setRotation(new jei(sFVector3));
        this.MessageDelegator.a((kof)feg2);
    }

    public void a(guh guh2) {
    }

    private void a(hrl hrl2) {
        aje aje2;
        guh guh22;
        if (hrl2.ivz == null) {
            return;
        }
        feg feg2 = (feg)((Object)this.exz.remove(hrl2.ivz));
        if (feg2 == null) {
            this.a(hrl2, false);
            return;
        }
        feg2.aNF();
        feg2.aNV();
        for (guh guh22 : feg2.aNO()) {
            aje2 = (aje)guh22;
            assert (aje2 != null);
            aje2.bf(true);
        }
        th th2 = feg2.IL();
        guh22 = feg2.cwD();
        if (th2 != null || guh22 != null) {
            this.a(feg2, th2, (th)guh22);
        }
        feg2.aNH();
        feg2.aNI();
        if (!feg2.jD() && feg2.iK()) {
            feg2.E(feg2.iG());
        }
        feg2.iI();
        this.MessageDelegator.bv(feg2.getGUID());
        this.a(hrl2, true);
        aje2 = (dct)this.MessageDelegator.a(6159, this.getGUID(), bvd.cXA);
        aje2.eoz = false;
        aje2.ResourceType = feg2.br();
        this.MessageDelegator.w((SFMessageBase)aje2);
    }

    public void a(bni bni2) {
        guh guh22;
        assert (bni2 != null);
        feg feg2 = (feg)bni2;
        feg2.iI();
        for (guh guh22 : feg2.aNO()) {
            aje aje2 = (aje)guh22;
            assert (aje2 != null);
            aje2.bf(true);
        }
        SFVector3 sFVector3 = feg2.bu().getRotation().bPb();
        guh22 = feg2.bu().getPosition();
        guh22.y -= feg2.Tc().bFy();
        feg2.C(new jei(sFVector3));
        feg2.bb((SFVector3)guh22);
        feg2.bc(feg2.bu().getPosition());
        feg2.D(feg2.bu().getRotation());
        feg2.ge((float)this.MessageDelegator.yx().TotalTime);
        feg2.gd(feg2.Tc().bFv());
        this.exG.add(feg2);
        feg2.a(feg2.Tc().bFn(), true);
    }

    private void c(feg feg2) {
        feg feg3 = (feg)((Object)this.exz.remove(feg2.getGUID()));
        assert (feg3 != null);
        this.MessageDelegator.bv(feg2.getGUID());
    }

    private void d(feg feg2) {
        if (!feg2.aNA()) {
            return;
        }
        Object v = this.exy.remove(new Integer(feg2.ac()));
        assert (v != null);
    }

    private void e(feg feg2) {
        assert (feg2 != null);
        jic jic2 = (jic)this.MessageDelegator.a(9224, this.GUID, this.MessageDelegator.getGUID());
        jic2.bt = lmr.lnI;
        jic2.SourceObjectGUID = bvd.cVR;
        jic2.TargetObjectGUID = bvd.cZl;
        jic2.IW = bvd.cVR;
        jic2.NG = feg2.br();
        jic2.IY = arc.aUa;
        jic2.IZ = 0.0f;
        jic2.Magnitude = feg2.Tc().bvp();
        jic2.Duration = -3.0;
        jic2.hFe = feg2.Tc().bvo();
        jic2.a(SFSkillConstants.HitLocationTypes.NO_HIT);
        jic2.hQ = 1;
        jic2.EffectType = mk.uA;
        jic2.dva = 0;
        jic2.dvb = 5;
        jic2.EffectDuration = -3.0;
        jic2.SourcePosition = feg2.bu().getPosition();
        jic2.Radius = feg2.Tc().bvn();
        jic2.Position = feg2.bu().getPosition();
        jic2.cOv = new int[]{lft.kYb};
        jic2.dzd = null;
        jic2.cOw = lmr.lnF;
        jic2.dzf = false;
        jic2.IU = null;
        this.MessageDelegator.x((SFMessageBase)jic2);
    }

    private void a(hrl hrl2, boolean bl) {
        byx byx2 = (byx)this.MessageDelegator.a(1044, this.GUID, hrl2.cC());
        byx2.bT = hrl2.ivz;
        byx2.dqy = bl;
        this.MessageDelegator.w((SFMessageBase)byx2);
    }

    private void a(gpq gpq2) {
        ab ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.bu = this.Ul;
        this.Us.put(this.Ul, gpq2);
        ++this.Ul;
        ab2.aG = this.getGUID().getNodeID();
        ab2.Sequence = 2;
        ab2.a(SFPersistenceStorableCategory.SPAWNABLE);
        ejs ejs2 = new ejs();
        ejs2.foM = this.oD();
        ab2.aH = ejs2;
        this.MessageDelegator.d((SFMessageBase)ab2);
    }

    private void a(inv inv2) {
        gpq gpq2 = (gpq)this.Us.remove(inv2.bu);
        if (gpq2 == null) {
            dkh.c((int)5, (String)"SFBoatManagerServer", (String)("handlePersistenceManagerStoreObjectResponseMessage(): No SaveRequest for tag " + inv2.bu));
            assert (false);
            return;
        }
        kzv kzv2 = (kzv)this.MessageDelegator.a(7194, this.getGUID(), gpq2.cC());
        kzv2.bu = gpq2.bu;
        kzv2.fm = inv2.fm;
        this.MessageDelegator.d((SFMessageBase)kzv2);
    }

    private qa[] oD() {
        ArrayList arrayList = kvs.Il((int)this.exz.size());
        for (feg feg2 : this.exz.values()) {
            if (feg2 == null || feg2.bu() == null || !feg2.bu().dY() || feg2.baZ() == null || feg2.jF() || feg2.bu().Jr() == null || feg2.bu().Js() == null || feg2.bu().Jt() == null) continue;
            efr efr2 = feg2.baZ().jt(352);
            efr efr3 = feg2.baZ().jt(354);
            eme eme2 = (eme)feg2.aup().js(1360);
            if (efr2 == null || efr3 == null || efr2.OX() <= 0.0f) continue;
            qa qa2 = new qa();
            qa2.ResourceType = feg2.br();
            qa2.Ld = efr2.OX();
            qa2.Le = efr3.OX();
            qa2.Lf = eme2 != null ? eme2.toString() : "";
            qa2.Position = feg2.bu().getPosition();
            qa2.Rotation = feg2.bu().getRotation();
            qa2.Lg = feg2.jG();
            arrayList.add(qa2);
        }
        qa[] qaArray = new qa[arrayList.size()];
        qaArray = arrayList.toArray(qaArray);
        return qaArray;
    }

    private void a(asf asf2) {
        qa qa2 = (qa)asf2.aH;
        fja fja2 = (fja)this.MessageDelegator.a(3073, this.getGUID(), this.getGUID());
        fja2.ResourceType = qa2.ResourceType;
        fja2.Ld = qa2.Ld;
        fja2.Lf = qa2.Lf != null ? qa2.Lf : "";
        fja2.Position = qa2.Position;
        fja2.Rotation = qa2.Rotation;
        fja2.eNA = true;
        fja2.vK = qa2.Lg;
        fja2.eNB = asf2;
        this.receiveMessage((SFMessageBase)fja2);
    }

    private final void a(feg feg2, String string) {
        jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
        jlr2.gP = 0;
        jlr2.M = 0;
        if (feg2 != null) {
            jlr2.jKd = feg2.getResourceName() + " " + feg2.getGUID();
        }
        jlr2.bD = string;
        jlr2.a(SFMiddlewareLogMessage.LogEventType.System);
        jlr2.a(SFMiddlewareLogMessage.LogEventSubType.System_Unspawn);
        this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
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
            this.MessageDelegator.d((SFMessageBase)bpm2);
            this.Ux = null;
        }
    }
}

