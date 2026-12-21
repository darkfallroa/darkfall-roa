// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bie
extends bic {
    private int jpk = 1;
    private Map jpl = ner.rzk();
    private Map jpm = ner.rzk();
    private LinkedList jpn = ner.rzo();
    private LinkedList jpo = ner.rzo();
    private LinkedList jpp = ner.rzo();
    private LinkedList jpq = ner.rzo();
    private LinkedList jpr = ner.rzo();
    private Map jps = ner.rzk();
    private LinkedList jpt = ner.rzo();
    private LinkedList jpu = ner.rzo();
    private LinkedList jpv = ner.rzo();
    private Map jpw = ner.rzk();
    private Map jpx = ner.rzk();
    private int jpy = 1;
    private SFGUID jpz = null;
    private int jqa = 0;
    private int jqb = 0;
    private int jqc = 0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.dsi();
        this.dsj();
        this.dsk();
        this.dsg();
        this.dsh();
        this.dsf();
        this.dse();
        this.dsd();
        super.doTick(sFGameTime);
        this.dsm();
    }

    @Override
    public void cleanUp() {
        this.jpt.clear();
        super.cleanUp();
    }

    private void dsd() {
        if (this.jpv.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpv.iterator();
        while (iterator.hasNext()) {
            cyg cyg2 = (cyg)iterator.next();
            if (this.MessageDelegator.fcs().TotalTime < (double)cyg2.hqx()) continue;
            iterator.remove();
            SFVector3 sFVector3 = new SFVector3(cyg2.hrb());
            sFVector3.y += 1.0f;
            cyg2.aad(cyg2.hpn().cln(), sFVector3, cyg2.gdz().gax());
            cyg2.hql();
            cwh cwh2 = cyg2.hpy();
            cwh cwh3 = cyg2.hpz();
            if (cwh2 != null || cwh3 != null) {
                this.aaa(cyg2, cwh2, cwh3);
            }
            cyg2.hqm();
            this.aae(cyg2);
            this.jpm.remove(cyg2.getGUID());
            this.MessageDelegator.aoi(cyg2.getGUID());
            qtb.aaa(this.MessageDelegator, this.getGUID(), cyg2.getGUID(), 5, "Ship", "", false);
            gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
            gon2.ajmv = false;
            gon2.ResourceType = cyg2.getResourceType();
            this.MessageDelegator.abd(gon2);
        }
    }

    private void aaa(cyg cyg2, cwh cwh2, cwh cwh3) {
        ceo[] ceoArray;
        Object object;
        Object object2;
        if (cyg2 == null) {
            return;
        }
        if (cyg2.gdz() == null) {
            return;
        }
        if (cwh2 == null && cwh3 == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        if (cwh2 != null && cwh2.hkj() != null && cwh2.gdz() != null && cwh2.hkj().hag() != null && (object2 = cwh2.hkj().hag().fgb()) != null && (object = (cec)object2) != null && (ceoArray = ((cec)object).fqh()) != null && ceoArray.length > 0) {
            for (ceo ceo2 : ceoArray) {
                arrayList.add(ceo2);
            }
        }
        if (cwh3 != null && cwh3.hkj() != null && cwh3.gdz() != null && cwh3.hkj().hag() != null && (object2 = cwh3.hkj().hag().fgb()) != null && (object = (cec)object2) != null && (ceoArray = ((cec)object).fqh()) != null && ceoArray.length > 0) {
            for (ceo ceo2 : ceoArray) {
                arrayList.add(ceo2);
            }
        }
        if (!arrayList.isEmpty()) {
            object2 = cyg2.hrb() == null ? cyg2.gdz().gav() : cyg2.hrb();
            object = cyg2.gdz().gax();
            ceoArray = this.aaa(cyg2);
            ceoArray.gdz().ado((SFVector3)object2);
            ceoArray.gdz().aag((nir)object);
            ((cec)ceoArray.hag().fgb()).aac(arrayList.toArray(new ceo[arrayList.size()]));
            this.MessageDelegator.aaa((SFObject)ceoArray);
            return;
        }
    }

    private final cxf aaa(cyg cyg2) {
        cxf cxf2 = bie.aab(this.MessageDelegator);
        cxf2.bli(cyg2.getResourceType());
        return cxf2;
    }

    private static final cxf aab(ekm ekm2) {
        assert (ekm2 != null);
        cxf cxf2 = new cxf();
        cxf2.setGUID(ekm2.azx(net.boxl));
        if (ddt.tya) {
            cxf2.ady(15.0);
        } else {
            cxf2.ady(600.0);
        }
        cxf2.bhn(SFResourceConstants.ucp);
        cxf2.apj(false);
        agi agi2 = new agi();
        agi2.setType(1328);
        agi2.ach("Debris");
        cxf2.gvx().aab(agi2);
        cjz cjz2 = (cjz)cjx.aad(SFMeshObjectConstants$MeshTypes.MESH_FOR_CORPSE);
        cjz2.setGUID(ekm2.azx(cxf2.getGUID()));
        cjz2.amr("prop/all/boats_playercontrolled\\boat_chest_lootbox_01.xml");
        cxf2.aae(cjz2);
        cef cef2 = new cef();
        cef2.setGUID(ekm2.azx(cxf2.getGUID()));
        cef2.bcl(1);
        cef2.aac(SFInventoryConstants$InventoryType.INVENTORY_SHIP_FLOATING_STRONG_BOX);
        cxf2.hag().setGUID(ekm2.azx(cxf2.getGUID()));
        cxf2.hag().aab(cef2);
        cxf2.hag().fgb().setObjectType(95);
        return cxf2;
    }

    private void dse() {
        if (this.jpu.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpu.iterator();
        while (iterator.hasNext()) {
            cyg cyg2 = (cyg)iterator.next();
            if (this.MessageDelegator.fcs().TotalTime < (double)cyg2.hqx()) continue;
            cyg2.aad(cyg2.hpn().clo(), cyg2.hrb(), cyg2.gdz().gax());
            iterator.remove();
            cyg2.ajm((float)this.MessageDelegator.fcs().TotalTime + cyg2.hpn().cps());
            this.jpv.add(cyg2);
        }
    }

    private void dsf() {
        if (this.jpt.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpt.iterator();
        while (iterator.hasNext()) {
            cyg cyg2 = (cyg)iterator.next();
            float f = ((float)this.MessageDelegator.fcs().TotalTime - cyg2.hqy()) / cyg2.hqx();
            float f2 = f;
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            SFVector3 sFVector3 = SFVector3.lerp(cyg2.hrb(), cyg2.hra(), f2);
            sFVector3.x = cyg2.hrb().x;
            sFVector3.z = cyg2.hrb().z;
            nir nir2 = new nir(cyg2.hrc());
            int n = nsl.ajp(this.MessageDelegator.fcs().TotalTime);
            if (n == cyg2.gdy()) continue;
            cyg2.beh(n);
            heb heb2 = (heb)this.MessageDelegator.aap(12041, cyg2.gdz().getGUID(), net.boyy);
            heb2.afnn = 4;
            gdb gdb2 = (gdb)this.MessageDelegator.aap(1039, this.GUID, cyg2.gdz().getGUID());
            gdb2.afva = 3;
            gdb2.Position = sFVector3;
            gdb2.Rotation = nir2;
            cyg2.gdz().receiveMessage(gdb2);
            if (f >= 1.0f) {
                iterator.remove();
                heb2.pql = new nip(n + 2, sFVector3, nir2, true);
                cyg2.ajm((float)this.MessageDelegator.fcs().TotalTime + cyg2.hpn().cpr());
                this.jpu.add(cyg2);
            } else {
                heb2.pql = new nip(n + 2, sFVector3, nir2, false);
            }
            this.MessageDelegator.abd(heb2);
        }
    }

    private void dsg() {
        if (this.jpr.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpr.iterator();
        while (iterator.hasNext()) {
            cys cys2 = (cys)iterator.next();
            if (!cys2.gdz().isReadyToRun()) continue;
            iterator.remove();
            cys2.hkz();
            cys2.hlb();
            cyg cyg2 = (cyg)cys2.htz();
            assert (cyg2 != null);
            cyg2.aab(cys2);
            this.aad(cyg2);
        }
    }

    private void dsh() {
        if (this.jpq.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpq.iterator();
        while (iterator.hasNext()) {
            cys cys2 = (cys)iterator.next();
            if (!cys2.gdz().isReadyToRun()) continue;
            iterator.remove();
            cys2.hkz();
            cys2.hlb();
            cyg cyg2 = (cyg)cys2.htz();
            assert (cyg2 != null);
            cyg2.aac(cys2);
            this.aad(cyg2);
        }
    }

    private void dsi() {
        if (this.jpp.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpp.iterator();
        while (iterator.hasNext()) {
            cys cys2 = (cys)iterator.next();
            if (!cys2.gdz().isReadyToRun()) continue;
            iterator.remove();
            cys2.hkz();
            cys2.hlb();
            cyg cyg2 = (cyg)cys2.htz();
            assert (cyg2 != null);
            cyg2.aad(cys2);
            this.aad(cyg2);
        }
    }

    private void dsj() {
        if (this.jpo.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpo.iterator();
        while (iterator.hasNext()) {
            epw epw2;
            nhz nhz2;
            cyg cyg2 = (cyg)iterator.next();
            cjz cjz2 = (cjz)cyg2.gdz();
            if (cjz2.isReadyToRun()) {
                nhz2 = (nhz)this.jpl.get(new Integer(cyg2.hqo()));
                assert (nhz2 != null);
                epw2 = (epw)nhz2.bszv;
                assert (epw2 != null);
                iterator.remove();
                this.aaa(cyg2.hqo(), nhz2);
                this.aaa(cyg2, epw2, true);
                continue;
            }
            if (!cjz2.gbb()) continue;
            nhz2 = (nhz)this.jpl.remove(new Integer(cyg2.hqo()));
            assert (nhz2 != null);
            epw2 = (epw)nhz2.bszv;
            assert (epw2 != null);
            iterator.remove();
            this.aaa(cyg2, epw2, false);
            this.aac(cyg2);
        }
    }

    private void dsk() {
        if (this.jpn.isEmpty()) {
            return;
        }
        Iterator iterator = this.jpn.iterator();
        while (iterator.hasNext()) {
            cyj cyj2 = (cyj)iterator.next();
            if (!cyj2.gdz().isReadyToRun()) continue;
            iterator.remove();
            cyj2.hkz();
            cyj2.hlb();
            cyg cyg2 = (cyg)this.jpm.get(cyj2.hlg());
            assert (cyg2 != null);
            cyg2.aab(cyj2);
            this.aad(cyg2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3073: {
                this.aaa((epw)sFMessageBase);
                break;
            }
            case 3074: {
                this.aaa((eqg)sFMessageBase);
                break;
            }
            case 6146: {
                this.aac((gny)sFMessageBase);
                break;
            }
            case 8451: {
                this.aaa((fqm)sFMessageBase);
                break;
            }
            case 6149: {
                this.aaa((gnw)sFMessageBase);
                break;
            }
            case 11093: {
                this.aaa((gzk)sFMessageBase);
                break;
            }
            case 1044: {
                this.aaa((gdh)sFMessageBase);
                break;
            }
            case 7956: {
                this.aaa((fwx)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 7193: {
                this.aab((gja)sFMessageBase);
                break;
            }
            case 7192: {
                this.aab((gjh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fwx fwx2) {
        cyg cyg2 = (cyg)this.jpx.remove(fwx2.hqo());
        if (cyg2 == null) {
            ++this.jqa;
            nhv.aav(5, "SFBoatManagerServer", "handleInventoryResourceCreateResponseMessage(): No boat found for message tag " + fwx2.hqo());
            this.aaa(null, "Resource create response for unknown boat, tag=" + fwx2.hqo());
            return;
        }
        if (fwx2.aikq) {
            ++this.jqb;
            this.aaa(cyg2, "Completed addition to " + String.valueOf(cyg2.huv()) + " inventory");
        } else {
            ++this.jqa;
            this.aaa(cyg2, "Addition to " + String.valueOf(cyg2.huv()) + " inventory failed");
        }
    }

    private void aaa(gdh gdh2) {
        afm[] afmArray;
        afu afu2;
        cyg cyg2 = (cyg)this.jpw.remove(gdh2.eer);
        if (cyg2 == null) {
            ++this.jqa;
            nhv.aav(5, "SFBoatManagerServer", "handleObjectRemoveResponseMessage(): Could not find " + String.valueOf(gdh2.eer) + " in UnspawnAllMap");
            assert (false);
            return;
        }
        if (!gdh2.aiva) {
            ++this.jqa;
            nhv.aav(4, "SFBoatManagerServer", "handleObjectRemoveResponseMessage(): Not unspawned: " + String.valueOf(cyg2));
            this.aaa(cyg2, "Removal failed");
            return;
        }
        if (cyg2.huv() == null) {
            ++this.jqc;
            nhv.aav(4, "SFBoatManagerServer", "handleObjectRemoveResponseMessage(): No owner GUID for unspawned boat " + String.valueOf(cyg2));
            this.aaa(cyg2, "No last owner after unspawn, object lost");
            return;
        }
        int n = SFResourceConstants.brv(cyg2.getResourceType());
        if (n <= 0) {
            ++this.jqa;
            nhv.aav(4, "SFBoatManagerServer", "handleObjectRemoveResponseMessage(): FigurineResourceType is invalid.");
            this.aaa(cyg2, "Figurine resource type incorrect");
            return;
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), cyg2.huv());
        fww2.blt(this.jpy);
        this.jpx.put(this.jpy, cyg2);
        ++this.jpy;
        fww2.ResourceTypes = new int[]{n};
        fww2.ahtg = new int[]{1};
        ArrayList arrayList = ner.dwb(2);
        agi agi2 = (agi)cyg2.gvx().acx(1360);
        if (agi2 != null) {
            arrayList.add(agi2.ank());
        }
        if ((afu2 = (afu)cyg2.gvx().acx(352)) != null) {
            afmArray = afu2.ank();
            afmArray.setType(9472);
            arrayList.add(afmArray);
        }
        afmArray = new afm[arrayList.size()];
        afmArray = arrayList.toArray(afmArray);
        fww2.aiko = new afn[]{new afn(afmArray)};
        this.MessageDelegator.abc(fww2);
        this.aaa(cyg2, "Requested addition to " + String.valueOf(fww2.ess()) + " inventory");
    }

    private void aaa(gzk gzk2) {
        assert (this.jpw.isEmpty());
        assert (this.jpx.isEmpty());
        assert (this.jpz == null);
        this.jqb = 0;
        this.jqa = 0;
        this.jqc = 0;
        if (this.jpz != null) {
            nhv.aav(5, "SFBoatManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(1)");
            return;
        }
        if (!this.jpw.isEmpty()) {
            nhv.aav(5, "SFBoatManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(2)");
            return;
        }
        if (!this.jpx.isEmpty()) {
            nhv.aav(5, "SFBoatManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(3)");
            return;
        }
        this.jpz = gzk2.aej();
        this.jpw.putAll(this.jpm);
        Iterator iterator = this.jpw.keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            cyg cyg2 = (cyg)this.jpw.get(sFGUID);
            if (cyg2.huv() == null) {
                ++this.jqc;
                iterator.remove();
                this.aaa(cyg2, "No last owner - not unspawning");
                continue;
            }
            if (cyg2.htp()) {
                ++this.jqa;
                iterator.remove();
                this.aaa(cyg2, "Boat is locked - not unspawning");
                continue;
            }
            eqg eqg2 = (eqg)this.MessageDelegator.aap(3074, this.getGUID(), this.getGUID());
            eqg2.afua = sFGUID;
            this.MessageDelegator.abg(eqg2);
        }
    }

    private void aaa(gnw gnw2) {
        assert (gnw2.ajmj != null);
        Object v = this.jpl.get(new Integer(gnw2.hqo()));
        if (v == null) {
            assert (false);
            return;
        }
        assert (v instanceof nhz);
        nhz nhz2 = (nhz)v;
        cyg cyg2 = (cyg)nhz2.bszw;
        assert (gnw2.ajmj != null);
        assert (gnw2.ajmj.length > 0);
        if (gnw2.ajmj[0].getResourceType() == cyg2.hpn().cpp()) {
            assert (gnw2.ajmj[0] instanceof cys);
            this.aab(cyg2, gnw2.ajmj);
            return;
        }
        if (gnw2.ajmj[0].getResourceType() == cyg2.hpn().cpo()) {
            assert (gnw2.ajmj[0] instanceof cys);
            this.aaa(cyg2, gnw2.ajmj);
            return;
        }
    }

    private void aaa(cyg cyg2, SFPhysicalObject[] sFPhysicalObjectArray) {
        int n;
        cys[] cysArray = new cys[sFPhysicalObjectArray.length];
        for (n = 0; n < sFPhysicalObjectArray.length; ++n) {
            cysArray[n] = (cys)sFPhysicalObjectArray[n];
        }
        assert (cyg2.hrg() == cysArray.length);
        for (n = 0; n < cyg2.hrg(); ++n) {
            cys cys2 = cysArray[n];
            cjc cjc2 = cys2.gwc();
            cjc2.ado(cyg2.gdz().gav());
            cjc2.aag(cyg2.gdz().gax());
            cys2.aae(cjc2);
            cys2.axp(cyg2.getGUID());
            cys2.axr(cyg2.gdz().gau());
            cys2.axq(cyg2.gdz().getGUID());
            cys2.aah(cyg2);
            this.MessageDelegator.aaa(cys2);
            this.jpq.add(cys2);
        }
        this.aaa(cyg2, cysArray);
    }

    private void aab(cyg cyg2, SFPhysicalObject[] sFPhysicalObjectArray) {
        int n;
        cys[] cysArray = new cys[sFPhysicalObjectArray.length];
        for (n = 0; n < sFPhysicalObjectArray.length; ++n) {
            cysArray[n] = (cys)sFPhysicalObjectArray[n];
        }
        assert (cyg2.hrf() == cysArray.length);
        for (n = 0; n < cyg2.hrf(); ++n) {
            cys cys2 = cysArray[n];
            cjc cjc2 = cys2.gwc();
            cjc2.ado(cyg2.gdz().gav());
            cjc2.aag(cyg2.gdz().gax());
            cys2.aae(cjc2);
            cys2.axp(cyg2.getGUID());
            cys2.axr(cyg2.gdz().gau());
            cys2.axq(cyg2.gdz().getGUID());
            cys2.aah(cyg2);
            this.MessageDelegator.aaa(cys2);
            this.jpr.add(cys2);
        }
        this.aab(cyg2, cysArray);
    }

    private void aaa(cyg cyg2, cys[] cysArray) {
        assert (cyg2.gdz() != null);
        for (int i = 0; i < cysArray.length; ++i) {
            cys cys2 = cysArray[i];
            cys2.aer(new SFVector3());
            cys2.aat(new nir());
        }
    }

    private void aab(cyg cyg2, cys[] cysArray) {
        assert (cyg2.gdz() != null);
        Map map2 = afl.acb(cyg2.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n = afl.aca("AttachPoint_Vehicle Fishnet 01");
        for (int i = 0; i < cysArray.length; ++i) {
            afk afk2 = (afk)map2.get(stringArray[n + i]);
            assert (afk2 != null);
            cys cys2 = cysArray[i];
            cys2.aer(afk2.amy());
            nir nir2 = new nir(afk2.getRotation());
            cys2.aat(nir2);
        }
    }

    private void aac(gny gny2) {
        Object v = this.jpl.get(new Integer(gny2.hqo()));
        if (v == null) {
            assert (false);
            this.aaa(null, gny2);
            return;
        }
        assert (v instanceof nhz);
        nhz nhz2 = (nhz)v;
        epw epw2 = (epw)nhz2.bszv;
        if (gny2.ajmn == null) {
            assert (false);
            this.aaa(epw2, gny2);
            return;
        }
        if (gny2.ajmn.getResourceType() == epw2.getResourceType()) {
            this.aad(gny2);
            if (epw2.aftd != null) {
                ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), epw2.aftd.aej());
                ghc2.nhn = epw2.aftd.nhn;
                ghc2.agf = true;
                ghc2.eer = gny2.ajmn.getGUID();
                this.MessageDelegator.abc(ghc2);
            }
            return;
        }
        cyg cyg2 = (cyg)nhz2.bszw;
        assert (cyg2 != null);
        if (gny2.ajmn.getResourceType() == epw2.kqx()) {
            return;
        }
        if (gny2.ajmn.getResourceType() == SFResourceConstants.utu) {
            assert (gny2.ajmn != null);
            this.aaa(cyg2, gny2.ajmn);
            return;
        }
    }

    private void aaa(epw epw2) {
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        epw2.cja(SFResourceConstants.uxa);
        gnx2.blt(this.jpk);
        gnx2.dpj = this.GUID;
        gnx2.ResourceType = epw2.getResourceType();
        gnx2.gjm = 1;
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        nhz nhz2 = new nhz();
        nhz2.bszv = epw2;
        nhz2.bszw = null;
        this.jpl.put(new Integer(this.jpk), nhz2);
        ++this.jpk;
    }

    private void aad(gny gny2) {
        SFPhysicalObject sFPhysicalObject = gny2.ajmn;
        if (sFPhysicalObject == null) {
            return;
        }
        assert (sFPhysicalObject instanceof cyg);
        nhz nhz2 = (nhz)this.jpl.get(gny2.hqo());
        if (nhz2 == null) {
            assert (false);
            this.jpl.remove(new Integer(gny2.hqo()));
            return;
        }
        cyg cyg2 = (cyg)sFPhysicalObject;
        cyg2.blt(gny2.hqo());
        cyg2.setObjectType(84);
        cyg2.aaa(this);
        this.aab(cyg2);
        nhz2.bszw = cyg2;
        cjc cjc2 = cyg2.gwc();
        cyg2.aae(cjc2);
        this.aab(nhz2);
        this.jpm.put(cyg2.getGUID(), cyg2);
        this.aaa(cyg2, (epw)nhz2.bszv);
        this.jpo.add(cyg2);
    }

    private void aab(cyg cyg2) {
        bbm bbm2 = (bbm)SFGamelogicInfo.sdu().get(cyg2.getResourceType());
        if (bbm2 == null) {
            assert (false) : "No WaterVesselInfo for this: " + cyg2.gwa();
            return;
        }
        cyg2.aaa(bbm2);
    }

    private void aab(nhz nhz2) {
        cyg cyg2 = (cyg)nhz2.bszw;
        epw epw2 = (epw)nhz2.bszv;
        assert (cyg2.gdz() != null);
        Map map2 = afl.acb(cyg2.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n = afl.aca("AttachPoint_Vehicle Gun 01");
        if (n >= 0) {
            afk afk2;
            for (int i = 0; i < 50 && (afk2 = (afk)map2.get(stringArray[n + i])) != null; ++i) {
                cyg2.bls(i + 1);
            }
        } else {
            cyg2.bls(0);
        }
        if (cyg2.hqn() < epw2.kqy()) {
            epw2.cjc(cyg2.hqn());
        }
        epw2.cjc(cyg2.hqn());
    }

    private void aaa(cyg cyg2, SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject instanceof cys);
        cys cys2 = (cys)sFPhysicalObject;
        cjc cjc2 = cys2.gwc();
        cjc2.ado(cyg2.gdz().gav());
        cjc2.aag(cyg2.gdz().gax());
        cys2.aae(cjc2);
        cys2.aah(cyg2);
        cys2.axp(cyg2.getGUID());
        cys2.axr(cyg2.gdz().gau());
        cys2.axq(cyg2.gdz().getGUID());
        this.MessageDelegator.aaa(cys2);
        this.jpp.add(cys2);
        this.aaa(cyg2, cys2);
    }

    private void aaa(fqm fqm2) {
        nhz nhz2 = (nhz)this.jpl.get(fqm2.hqo());
        assert (nhz2 != null);
        cyg cyg2 = (cyg)nhz2.bszw;
        if (fqm2.lda() == null && cyg2.hqn() == 0) {
            return;
        }
        if (fqm2.lda() == null) {
            assert (false);
            return;
        }
        cyj[] cyjArray = fqm2.lda();
        for (int i = 0; i < cyjArray.length; ++i) {
            cyl cyl2 = (cyl)cyjArray[i];
            cjc cjc2 = cyl2.gwc();
            cjc2.ado(cyg2.gdz().gav());
            cjc2.aag(cyg2.gdz().gax());
            cyl2.aae(cjc2);
            cyl2.axp(cyg2.getGUID());
            cyl2.axr(cyg2.gdz().gau());
            cyl2.axq(cyg2.gdz().getGUID());
            cyl2.aaa(this);
            this.MessageDelegator.aaa(cyl2);
            this.jpn.add(cyl2);
        }
        this.aaa(cyg2, cyjArray);
    }

    private void aaa(cyg cyg2, cyj[] cyjArray) {
        assert (cyg2.gdz() != null);
        Map map2 = afl.acb(cyg2.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n = afl.aca("AttachPoint_Vehicle Gun 01");
        int n2 = afl.aca("AttachPoint_Vehicle Gun 01 Player");
        assert (n2 >= 0);
        for (int i = 0; i < cyjArray.length; ++i) {
            afk afk2 = (afk)map2.get(stringArray[n + i]);
            afk afk3 = (afk)map2.get(stringArray[n2 + i]);
            assert (afk2 != null);
            assert (afk3 != null);
            cyj cyj2 = cyjArray[i];
            cyj2.aer(afk2.amy());
            nir nir2 = new nir(afk2.getRotation());
            cyj2.aat(nir2);
            cyj2.aex(afk3.amy());
            cyj2.aaz(new nir(afk3.getRotation()));
        }
    }

    private void aaa(cyg cyg2, cys cys2) {
        assert (cyg2.gdz() != null);
        Map map2 = afl.acb(cyg2.gdz().getFileName());
        assert (map2 != null);
        afk afk2 = (afk)map2.get("AttachPoint_Vehicle Steering Wheel");
        assert (afk2 != null);
        cys2.aer(afk2.amy());
        nir nir2 = new nir(afk2.getRotation());
        cys2.aat(nir2);
        afk2 = (afk)map2.get("AttachPoint_Vehicle Steering Wheel Player");
        assert (afk2 != null);
        cyg2.aeu(afk2.amy());
        nir2 = new nir(afk2.getRotation());
        cyg2.aaw(nir2);
    }

    private void aaa(epw epw2, gny gny2) {
        if (epw2.aftd != null) {
            ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), epw2.aftd.aej());
            ghc2.nhn = epw2.aftd.nhn;
            ghc2.agf = false;
            this.MessageDelegator.abc(ghc2);
        }
        if (gny2.ajmn != null) {
            return;
        }
    }

    private void aaa(cyg cyg2, epw epw2, boolean bl) {
        SFMessageBase sFMessageBase;
        if (!epw2.aftc) {
            sFMessageBase = (gcu)this.MessageDelegator.aap(1037, this.getGUID(), epw2.aej());
            sFMessageBase.eer = cyg2 != null ? cyg2.getGUID() : null;
            sFMessageBase.aiti = bl;
            this.MessageDelegator.abd(sFMessageBase);
        }
        if (bl && cyg2 != null) {
            cyg2.hrd();
        }
        if (bl) {
            sFMessageBase = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
            ((gon)sFMessageBase).ajmv = true;
            ((gon)sFMessageBase).ResourceType = epw2.ResourceType;
            this.MessageDelegator.abd(sFMessageBase);
            qtb.aaa(this.MessageDelegator, this.getGUID(), cyg2.getGUID(), 5, "Ship", "", true);
            if (cyg2.gdz() != null) {
                qtb.aaa(this.MessageDelegator, cyg2.getGUID(), cyg2.gdz().gav());
            }
        }
    }

    private void aaa(int n, nhz nhz2) {
        cyg cyg2 = (cyg)nhz2.bszw;
        assert (cyg2 != null);
        cyg2.axp(cyg2.getGUID());
        cyg2.axr(cyg2.gdz().gau());
        cyg2.axq(cyg2.gdz().getGUID());
        epw epw2 = (epw)nhz2.bszv;
        fql fql2 = (fql)this.MessageDelegator.aap(8449, this.getGUID(), net.bozw);
        fql2.blt(n);
        fql2.aai(epw2.ggu());
        fql2.coq(epw2.kqy());
        fql2.axa(false);
        fql2.avn(true);
        fql2.bgj(this.getGUID());
        this.MessageDelegator.abd(fql2);
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(n);
        gnx2.dpj = this.GUID;
        gnx2.ResourceType = SFResourceConstants.utu;
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        this.aaa(n, cyg2);
        this.aab(n, cyg2);
    }

    private void aaa(int n, cyg cyg2) {
        assert (cyg2.hpn() != null);
        if (cyg2.hpn().cpp() <= 0) {
            cyg2.blu(0);
            return;
        }
        Map map2 = afl.acb(cyg2.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n2 = afl.aca("AttachPoint_Vehicle Fishnet 01");
        if (n2 >= 0) {
            afk afk2;
            for (int i = 0; i < 10 && (afk2 = (afk)map2.get(stringArray[n2 + i])) != null; ++i) {
                cyg2.blu(i + 1);
            }
        } else {
            cyg2.blu(0);
        }
        if (cyg2.hrf() <= 0) {
            return;
        }
        gnv gnv2 = (gnv)this.MessageDelegator.aap(6148, this.getGUID(), net.bpch);
        gnv2.blt(n);
        gnv2.dpj = this.getGUID();
        gnv2.ResourceType = cyg2.hpn().cpp();
        gnv2.ajmi = cyg2.hrf();
        gnv2.aino = 1;
        this.MessageDelegator.abd(gnv2);
    }

    private void aab(int n, cyg cyg2) {
        assert (cyg2.hpn() != null);
        if (cyg2.hpn().cpo() <= 0) {
            cyg2.blv(0);
            return;
        }
        cyg2.blv(1);
        gnv gnv2 = (gnv)this.MessageDelegator.aap(6148, this.getGUID(), net.bpch);
        gnv2.blt(n);
        gnv2.dpj = this.getGUID();
        gnv2.ResourceType = cyg2.hpn().cpo();
        gnv2.ajmi = cyg2.hrg();
        gnv2.aino = 1;
        this.MessageDelegator.abd(gnv2);
    }

    private void aaa(cyg cyg2, epw epw2) {
        Object object;
        agi agi2 = (agi)cyg2.gvx().acx(1360);
        if (agi2 != null) {
            agi2.ach(epw2.ont);
        }
        if (epw2.jhb > 0.0f && (object = (afu)cyg2.gvx().acx(352)) != null) {
            ((afu)object).aak(epw2.jhb);
        }
        object = (cjz)cyg2.gdz();
        cyg2.ayx(epw2.ste);
        if (epw2.aftc) {
            ((cjz)object).gdd();
        }
        ((cjz)object).aaj(epw2.getRotation());
        ((cjc)object).ado(epw2.getPosition());
        SFVector3 sFVector3 = epw2.getRotation().shq();
        sFVector3.x = 0.0f;
        sFVector3.z = 0.0f;
        ((cjc)object).aag(new nir(sFVector3));
        this.MessageDelegator.aaa(cyg2);
        cyg2.ayy(epw2.ste);
        cyg2.axy(epw2.ste);
        cyg2.afc(SFResourceConstants.bsv(epw2.ResourceType));
    }

    @Override
    public void aaa(cyj cyj2) {
    }

    private void aaa(eqg eqg2) {
        Object object;
        SFPhysicalObject sFPhysicalObject2;
        if (eqg2.afua == null) {
            return;
        }
        cyg cyg2 = (cyg)this.jpm.remove(eqg2.afua);
        if (cyg2 == null) {
            this.aaa(eqg2, false);
            return;
        }
        cyg2.hqj();
        cyg2.hre();
        for (SFPhysicalObject sFPhysicalObject2 : cyg2.hqw()) {
            object = (cyl)sFPhysicalObject2;
            assert (object != null);
            ((cyl)object).apq(true);
        }
        cwh cwh2 = cyg2.hpy();
        sFPhysicalObject2 = cyg2.hpz();
        if (cwh2 != null || sFPhysicalObject2 != null) {
            this.aaa(cyg2, cwh2, (cwh)sFPhysicalObject2);
        }
        cyg2.hql();
        cyg2.hqm();
        if (!cyg2.hut() && cyg2.htp()) {
            cyg2.aye(cyg2.htl());
        }
        cyg2.htm();
        this.MessageDelegator.aoi(cyg2.getGUID());
        qtb.aaa(this.MessageDelegator, this.getGUID(), cyg2.getGUID(), 5, "Ship", "", false);
        this.aaa(eqg2, true);
        object = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        ((gon)object).ajmv = false;
        ((gon)object).ResourceType = cyg2.getResourceType();
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    @Override
    public void aaa(cya cya2) {
        Object object2;
        assert (cya2 != null);
        cyg cyg2 = (cyg)cya2;
        cyg2.htm();
        for (Object object2 : cyg2.hqw()) {
            cyl cyl2 = (cyl)object2;
            assert (cyl2 != null);
            cyl2.apq(true);
        }
        SFVector3 sFVector3 = cyg2.gdz().gax().shq();
        object2 = cyg2.gdz().gav();
        ((SFVector3)object2).y -= cyg2.hpn().cpt();
        cyg2.aax(new nir(sFVector3));
        cyg2.aev((SFVector3)object2);
        cyg2.aew(cyg2.gdz().gav());
        cyg2.aay(cyg2.gdz().gax());
        cyg2.ajn((float)this.MessageDelegator.fcs().TotalTime);
        cyg2.ajm(cyg2.hpn().cpq());
        this.jpt.add(cyg2);
        cyg2.aaq(cyg2.hpn().cpd(), true);
    }

    private void aac(cyg cyg2) {
        cyg cyg3 = (cyg)this.jpm.remove(cyg2.getGUID());
        assert (cyg3 != null);
        this.MessageDelegator.aoi(cyg2.getGUID());
        qtb.aaa(this.MessageDelegator, this.getGUID(), cyg2.getGUID(), 5, "Ship", "", false);
    }

    private void aad(cyg cyg2) {
        if (!cyg2.hqe()) {
            return;
        }
        Object v = this.jpl.remove(new Integer(cyg2.hqo()));
        assert (v != null);
    }

    private void aae(cyg cyg2) {
        assert (cyg2 != null);
        fnj fnj2 = (fnj)this.MessageDelegator.aap(9224, this.GUID, this.MessageDelegator.getGUID());
        fnj2.hig = SFFunctionConstants.nid;
        fnj2.SourceObjectGUID = net.boys;
        fnj2.TargetObjectGUID = net.bpgj;
        fnj2.hjk = net.boys;
        fnj2.hjl = cyg2.getResourceType();
        fnj2.hjm = SFSkillConstants.wgx;
        fnj2.xsw = 0.0f;
        fnj2.Magnitude = cyg2.hpn().cmj();
        fnj2.Duration = -3.0;
        fnj2.ahui = cyg2.hpn().cmi();
        fnj2.aaa(SFSkillConstants$HitLocationTypes.NO_HIT);
        fnj2.hjo = 1;
        fnj2.EffectType = bsb.mqo;
        fnj2.hji = 0;
        fnj2.xku = 5;
        fnj2.EffectDuration = -3.0;
        fnj2.SourcePosition = cyg2.gdz().gav();
        fnj2.Radius = cyg2.hpn().cmh();
        fnj2.Position = cyg2.gdz().gav();
        fnj2.nkm = new int[]{SFResourceConstants.ucl};
        fnj2.nkl = null;
        fnj2.xki = SFFunctionConstants.nia;
        fnj2.nkn = false;
        fnj2.njt = null;
        this.MessageDelegator.abf(fnj2);
    }

    private void aaa(eqg eqg2, boolean bl) {
        gdh gdh2 = (gdh)this.MessageDelegator.aap(1044, this.GUID, eqg2.aej());
        gdh2.eer = eqg2.afua;
        gdh2.aiva = bl;
        this.MessageDelegator.abd(gdh2);
    }

    private void aab(gja gja2) {
        gjg gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.nhn = this.jpk;
        this.jps.put(this.jpk, gja2);
        ++this.jpk;
        gjg2.fox = this.getGUID().getNodeID();
        gjg2.Sequence = 2;
        gjg2.aae(SFPersistenceStorableCategory.SPAWNABLE);
        mco mco2 = new mco();
        mco2.bjdi = this.dsl();
        gjg2.fus = mco2;
        this.MessageDelegator.abc(gjg2);
    }

    private void aab(gjh gjh2) {
        gja gja2 = (gja)this.jps.remove(gjh2.nhn);
        if (gja2 == null) {
            nhv.aav(5, "SFBoatManagerServer", "handlePersistenceManagerStoreObjectResponseMessage(): No SaveRequest for tag " + gjh2.nhn);
            assert (false);
            return;
        }
        gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.getGUID(), gja2.aej());
        gjb2.nhn = gja2.nhn;
        gjb2.agf = gjh2.agf;
        this.MessageDelegator.abc(gjb2);
    }

    private mcm[] dsl() {
        ArrayList arrayList = ner.dwb(this.jpm.size());
        for (cyg cyg2 : this.jpm.values()) {
            if (cyg2 == null || cyg2.gdz() == null || !cyg2.gdz().gas() || cyg2.gvz() == null || cyg2.huu() || cyg2.gdz().gau() == null || cyg2.gdz().gaw() == null || cyg2.gdz().gay() == null) continue;
            afu afu2 = cyg2.gvz().adb(352);
            afu afu3 = cyg2.gvz().adb(354);
            agi agi2 = (agi)cyg2.gvx().acx(1360);
            if (afu2 == null || afu3 == null || afu2.aom() <= 0.0f) continue;
            mcm mcm2 = new mcm();
            mcm2.ResourceType = cyg2.getResourceType();
            mcm2.jhb = afu2.aom();
            mcm2.MaxHealth = afu3.aom();
            mcm2.ont = agi2 != null ? agi2.toString() : "";
            mcm2.Position = cyg2.uuh();
            mcm2.Rotation = cyg2.uui();
            if (mcm2.Position == null || mcm2.Rotation == null) continue;
            mcm2.bjdh = cyg2.huv();
            arrayList.add(mcm2);
        }
        mcm[] mcmArray = new mcm[arrayList.size()];
        mcmArray = arrayList.toArray(mcmArray);
        return mcmArray;
    }

    private void aaa(ghb ghb2) {
        mcm mcm2 = (mcm)ghb2.fus;
        epw epw2 = (epw)this.MessageDelegator.aap(3073, this.getGUID(), this.getGUID());
        epw2.ResourceType = mcm2.ResourceType;
        epw2.jhb = mcm2.jhb;
        epw2.ont = mcm2.ont != null ? mcm2.ont : "";
        epw2.Position = qdj.amc(mcm2.Position);
        epw2.Rotation = mcm2.Rotation;
        epw2.aftc = true;
        epw2.ste = mcm2.bjdh;
        epw2.aftd = ghb2;
        this.receiveMessage(epw2);
    }

    private final void aaa(cyg cyg2, String string) {
        SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
        sFMiddlewareLogMessage.aol = 0;
        sFMiddlewareLogMessage.dfe = 0;
        if (cyg2 != null) {
            sFMiddlewareLogMessage.biur = cyg2.gwa() + " " + String.valueOf(cyg2.getGUID());
        }
        sFMiddlewareLogMessage.gnq = string;
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.System);
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.System_Unspawn);
        this.MessageDelegator.aab(sFMiddlewareLogMessage);
    }

    private final void dsm() {
        if (this.jpz == null) {
            return;
        }
        if (this.jpw.isEmpty() && this.jpx.isEmpty()) {
            gzl gzl2 = (gzl)this.MessageDelegator.aap(11094, this.getGUID(), this.jpz);
            gzl2.akeh = this.jqc;
            gzl2.akeg = this.jqb;
            gzl2.jqa = this.jqa;
            this.MessageDelegator.abc(gzl2);
            this.jpz = null;
        }
    }
}

