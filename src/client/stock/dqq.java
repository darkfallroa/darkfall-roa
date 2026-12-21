// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dqq
extends dqo {
    private static final double yvl = 5.0;
    private int jpk = 1;
    private Map yvm = ner.rzk();
    private Map yvn = ner.rzk();
    private LinkedList jpn = ner.rzo();
    private LinkedList yvo = ner.rzo();
    private LinkedList yvp = ner.rzo();
    private LinkedList yvq = ner.rzo();
    private Map jps = ner.rzk();
    private Map jpw = ner.rzk();
    private Map jpx = ner.rzk();
    private int jpy = 1;
    private SFGUID jpz = null;
    private int jqa = 0;
    private int jqb = 0;
    private int jqc = 0;
    private int pzw = 0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.jkw();
        this.dsk();
        this.jkx();
        this.jkv();
        this.jku();
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17665: {
                this.aaa((hai)sFMessageBase);
                break;
            }
            case 17666: {
                this.aaa((hal)sFMessageBase);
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

    private final void aaa(cyn cyn2, String string) {
        SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
        sFMiddlewareLogMessage.aol = 0;
        sFMiddlewareLogMessage.dfe = 0;
        if (cyn2 != null) {
            sFMiddlewareLogMessage.biur = cyn2.gwa() + " " + String.valueOf(cyn2.getGUID());
        }
        sFMiddlewareLogMessage.gnq = string;
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.System);
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.System_Unspawn);
        this.MessageDelegator.aab(sFMiddlewareLogMessage);
    }

    private final void jku() {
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

    private void aaa(fwx fwx2) {
        cyn cyn2 = (cyn)this.jpx.remove(fwx2.hqo());
        if (cyn2 == null) {
            ++this.jqa;
            nhv.aav(5, "SFTanksManagerServer", "handleInventoryResourceCreateResponseMessage(): No tank found for message tag " + fwx2.hqo());
            this.aaa(null, "Resource create response for unknown tank, tag=" + fwx2.hqo());
            return;
        }
        if (fwx2.aikq) {
            ++this.jqb;
            this.aaa(cyn2, "Completed addition to " + String.valueOf(cyn2.huv()) + " inventory");
        } else {
            ++this.jqa;
            this.aaa(cyn2, "Addition to " + String.valueOf(cyn2.huv()) + " inventory failed");
        }
    }

    private void aaa(gdh gdh2) {
        afm[] afmArray;
        afu afu2;
        cyn cyn2 = (cyn)this.jpw.remove(gdh2.eer);
        if (cyn2 == null) {
            ++this.jqa;
            nhv.aav(5, "SFTanksManagerServer", "handleObjectRemoveResponseMessage(): Could not find " + String.valueOf(gdh2.eer) + " in UnspawnAllMap");
            assert (false);
            return;
        }
        if (!gdh2.aiva) {
            ++this.jqa;
            nhv.aav(4, "SFTanksManagerServer", "handleObjectRemoveResponseMessage(): Not unspawned: " + String.valueOf(cyn2));
            this.aaa(cyn2, "Removal failed");
            return;
        }
        if (cyn2.huv() == null) {
            ++this.jqc;
            nhv.aav(4, "SFTanksManagerServer", "handleObjectRemoveResponseMessage(): No owner GUID for unspawned tank " + String.valueOf(cyn2));
            this.aaa(cyn2, "No last owner after unspawn, object lost");
            return;
        }
        int n = SFResourceConstants.brv(cyn2.getResourceType());
        if (n <= 0) {
            ++this.jqa;
            nhv.aav(4, "SFTanksManagerServer", "handleObjectRemoveResponseMessage(): FigurineResourceType is invalid.");
            this.aaa(cyn2, "Figurine resource type incorrect");
            return;
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), cyn2.huv());
        fww2.blt(this.jpy);
        this.jpx.put(this.jpy, cyn2);
        ++this.jpy;
        fww2.ResourceTypes = new int[]{n};
        fww2.ahtg = new int[]{1};
        ArrayList arrayList = ner.dwb(2);
        agi agi2 = (agi)cyn2.gvx().acx(1360);
        if (agi2 != null) {
            arrayList.add(agi2.ank());
        }
        if ((afu2 = (afu)cyn2.gvx().acx(352)) != null) {
            afmArray = afu2.ank();
            afmArray.setType(9472);
            arrayList.add(afmArray);
        }
        afmArray = new afm[arrayList.size()];
        afmArray = arrayList.toArray(afmArray);
        fww2.aiko = new afn[]{new afn(afmArray)};
        this.MessageDelegator.abc(fww2);
        this.aaa(cyn2, "Requested addition to " + String.valueOf(fww2.ess()) + " inventory");
    }

    private void aaa(gzk gzk2) {
        assert (this.jpw.isEmpty());
        assert (this.jpx.isEmpty());
        assert (this.jpz == null);
        this.jqb = 0;
        this.jqa = 0;
        this.jqc = 0;
        if (this.jpz != null) {
            nhv.aav(5, "SFTanksManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(1)");
            return;
        }
        if (!this.jpw.isEmpty()) {
            nhv.aav(5, "SFTanksManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(2)");
            return;
        }
        if (!this.jpx.isEmpty()) {
            nhv.aav(5, "SFTanksManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(3)");
            return;
        }
        this.jpz = gzk2.aej();
        this.jpw.putAll(this.yvn);
        Iterator iterator = this.jpw.keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            cyn cyn2 = (cyn)this.jpw.get(sFGUID);
            if (cyn2.huv() == null) {
                ++this.jqc;
                iterator.remove();
                this.aaa(cyn2, "No last owner - not unspawning");
                continue;
            }
            if (cyn2.htp()) {
                ++this.jqa;
                iterator.remove();
                this.aaa(cyn2, "Tank is locked - not unspawning");
                continue;
            }
            hal hal2 = (hal)this.MessageDelegator.aap(17666, this.getGUID(), this.getGUID());
            hal2.akfg = sFGUID;
            this.MessageDelegator.abg(hal2);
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

    private void aaa(hai hai2) {
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jpk);
        gnx2.dpj = this.GUID;
        gnx2.ResourceType = hai2.ResourceType;
        gnx2.gjm = 1;
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        nhz nhz2 = new nhz();
        nhz2.bszv = hai2;
        nhz2.bszw = null;
        this.yvm.put(new Integer(this.jpk), nhz2);
        ++this.jpk;
    }

    private void aac(gny gny2) {
        Object v = this.yvm.get(new Integer(gny2.hqo()));
        if (v == null) {
            nhv.aav(0, "SFTanksManagerServer", "handleResourceCreateResponseMessage() COULD NOT FIND THE KEY FOR THIS RESOURCECREATEMESSGE: " + gny2.ajmn.gwa());
            assert (false);
            this.aaa(null, gny2);
            return;
        }
        assert (v instanceof nhz);
        nhz nhz2 = (nhz)v;
        hai hai2 = (hai)nhz2.bszv;
        if (gny2.ajmn == null) {
            nhv.aav(0, "SFTanksManagerServer", "handleResourceCreateResponseMessage() Resource Created was NULL");
            assert (false);
            this.aaa(hai2, gny2);
            return;
        }
        if (gny2.ajmn.getResourceType() == hai2.ResourceType) {
            this.aah(gny2);
            if (hai2.aftd != null) {
                ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), hai2.aftd.aej());
                ghc2.nhn = hai2.aftd.nhn;
                ghc2.agf = true;
                ghc2.eer = gny2.ajmn.getGUID();
                this.MessageDelegator.abc(ghc2);
            }
            return;
        }
    }

    private void aah(gny gny2) {
        SFPhysicalObject sFPhysicalObject = gny2.ajmn;
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFTanksManagerServer", "handleTanksCreateResponse() Recieved PO was NULL");
            return;
        }
        if (sFPhysicalObject instanceof cyn) {
            this.aai(gny2);
        }
    }

    private void aai(gny gny2) {
        nhz nhz2 = (nhz)this.yvm.get(gny2.hqo());
        if (nhz2 == null) {
            nhv.aav(5, "SFTanksManagerServer", "handleTanksCreateResponse() ERROR COULD NOT FIND MESSAGETAG");
            assert (false);
            this.yvm.remove(new Integer(gny2.hqo()));
            return;
        }
        assert (gny2.ajmn instanceof cyn);
        cyn cyn2 = (cyn)gny2.ajmn;
        cyn2.blt(gny2.hqo());
        cyn2.setObjectType(93);
        cyn2.aaa(this);
        hai hai2 = (hai)nhz2.bszv;
        cyn2.ayx(hai2.ste);
        this.aaa(cyn2);
        nhz2.bszw = cyn2;
        cjc cjc2 = cyn2.gwc();
        assert (cjc2 != null);
        cyn2.aae(cjc2);
        this.aaa(cyn2, (hai)nhz2.bszv);
        this.yvo.add(cyn2);
        this.yvn.put(cyn2.getGUID(), cyn2);
        this.aab(cyn2);
    }

    private void aaa(cyn cyn2, hai hai2) {
        Object object;
        agi agi2 = (agi)cyn2.gvx().acx(1360);
        if (agi2 != null) {
            agi2.ach(hai2.ont);
        }
        if (hai2.jhb > 0.0f && (object = (afu)cyn2.gvx().acx(352)) != null) {
            ((afu)object).aak(hai2.jhb);
        }
        object = (cjz)cyn2.gdz();
        if (hai2.aftc) {
            ((cjz)object).gdd();
            ((cjc)object).aag(hai2.Rotation);
        } else {
            SFVector3 sFVector3 = hai2.Rotation.shq();
            sFVector3.z = 0.0f;
            sFVector3.x = 0.0f;
            ((cjc)object).aag(new nir(sFVector3));
        }
        ((cjz)object).aaj(hai2.Rotation);
        ((cjc)object).ado(hai2.Position);
        this.MessageDelegator.aaa(cyn2);
        cyn2.afc(SFResourceConstants.bsv(hai2.ResourceType));
        cyn2.ayy(hai2.ste);
        cyn2.axy(hai2.ste);
    }

    private void aaa(cyn cyn2) {
        bbd bbd2 = (bbd)SFGamelogicInfo.sdt().get(new Integer(cyn2.getResourceType()));
        if (bbd2 == null) {
            nhv.aav(5, "SFTanksManagerServer", "setupLandVehicleInfo() No LandvehicleInfo for this resource: " + cyn2.gwa());
            assert (false) : "NO LandVehicleInfo for this" + cyn2.gwa();
            return;
        }
        cyn2.aaa(bbd2);
    }

    private void aaa(fqm fqm2) {
        if (fqm2.lda() == null) {
            nhv.aav(5, "SFTanksManagerServer", "handleGunCreateResponseMessage() Did not get the guns from gunresourcemanager");
            assert (false);
            return;
        }
        nhz nhz2 = (nhz)this.yvm.get(new Integer(fqm2.hqo()));
        assert (nhz2 != null);
        cyn cyn2 = (cyn)nhz2.bszw;
        hai hai2 = (hai)nhz2.bszv;
        cyj[] cyjArray = fqm2.lda();
        assert (cyjArray.length == 1);
        cyl cyl2 = (cyl)cyjArray[0];
        cjc cjc2 = cyl2.gwc();
        cjc2.ado(cyn2.gdz().gav());
        cjc2.aag(cyn2.gdz().gax());
        cyl2.aae(cjc2);
        cyl2.axp(cyn2.getGUID());
        cyl2.axr(cyn2.gdz().gau());
        cyl2.axq(cyn2.gdz().getGUID());
        nhv.aav(0, "SFTanksManagerServer", "handleGunCreateResponseMessage() ADDING GUN ON SERVER: " + String.valueOf(cyl2.getGUID()));
        cyl2.aaa(this);
        this.MessageDelegator.aaa(cyl2);
        if (fqm2.lcz() == 0) {
            cyn2.aac(cyl2);
        }
        this.jpn.add(cyl2);
        this.aaa(cyn2, cyl2, fqm2.lcz());
    }

    private void aab(cyn cyn2) {
        assert (cyn2.gdz() != null);
        nhv.aav(0, "SFTanksManagerServer", "createTanksSteeringWheelRelation() Getting for this: " + cyn2.gdz().getFileName());
        Map map2 = afl.acb(cyn2.gdz().getFileName());
        assert (map2 != null);
        afk afk2 = (afk)map2.get("AttachPoint_Vehicle Steering Wheel Player");
        assert (afk2 != null);
        cyn2.aeu(afk2.amy());
        nir nir2 = new nir(afk2.getRotation());
        cyn2.aaw(nir2);
    }

    private void aaa(cyn cyn2, cyl cyl2, int n) {
        Object object;
        assert (cyn2.gdz() != null);
        Map map2 = afl.acb(cyn2.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n2 = afl.aca("AttachPoint_Vehicle Gun 01");
        int n3 = afl.aca("AttachPoint_Vehicle Gun 01 Player");
        assert (n3 >= 0);
        afk afk2 = (afk)map2.get(stringArray[n2 + n]);
        assert (afk2 != null);
        if (n > 0) {
            object = (afk)map2.get(stringArray[n3 + n]);
            assert (object != null);
            cyl2.aex(((afk)object).amy());
            cyl2.aaz(new nir(((afk)object).getRotation()));
        }
        nhv.aav(0, "SFTanksManagerServer", "createTanksGunRelations() XML: " + cyl2.gdz().getFileName());
        nhv.aav(0, "SFTanksManagerServer", "createTanksGunRelations() THIS IS REALTIONPOSITION: " + String.valueOf(afk2.amy()));
        cyl2.aer(afk2.amy());
        object = new nir(afk2.getRotation());
        cyl2.aat((nir)object);
    }

    private void aaa(gnw gnw2) {
        assert (gnw2.ajmj != null);
        Object v = this.yvm.get(new Integer(gnw2.hqo()));
        if (v == null) {
            nhv.aav(5, "SFTanksManagerServer", "handleResourceCreateMultiResponseMessage() Could not find the key for this resourcecreatemessage : " + gnw2.ajmj[0].gwa());
            assert (false);
            return;
        }
        assert (v instanceof nhz);
        nhz nhz2 = (nhz)v;
        hai hai2 = (hai)nhz2.bszv;
        assert (gnw2.ajmj.length > 0);
        cyn cyn2 = (cyn)nhz2.bszw;
        if (gnw2.ajmj[0].getResourceType() == cyn2.hsc().cml()) {
            assert (gnw2.ajmj[0] instanceof cys);
            this.aaa(cyn2, gnw2.ajmj);
            return;
        }
        nhv.aav(5, "SFTanksManagerServer", "handleResourceCreateMultiResponseMessage() Unwknow");
    }

    private void aaa(hai hai2, gny gny2) {
        if (hai2.aftd != null) {
            ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), hai2.aftd.aej());
            ghc2.nhn = hai2.aftd.nhn;
            ghc2.agf = false;
            this.MessageDelegator.abc(ghc2);
        }
        if (gny2.ajmn != null) {
            return;
        }
    }

    private void jkv() {
        if (this.yvq.isEmpty()) {
            return;
        }
        Iterator iterator = this.yvq.iterator();
        while (iterator.hasNext()) {
            cyn cyn2 = (cyn)iterator.next();
            if (cyn2.hry() > this.MessageDelegator.fcs().TotalTime) continue;
            iterator.remove();
            this.aae(cyn2);
        }
    }

    private void jkw() {
        if (this.yvo.isEmpty()) {
            return;
        }
        Iterator iterator = this.yvo.iterator();
        while (iterator.hasNext()) {
            hai hai2;
            nhz nhz2;
            cyn cyn2 = (cyn)iterator.next();
            assert (cyn2.gdz() != null);
            cjz cjz2 = (cjz)cyn2.gdz();
            if (cjz2.isReadyToRun()) {
                nhz2 = (nhz)this.yvm.get(new Integer(cyn2.hqo()));
                assert (nhz2 != null);
                hai2 = (hai)nhz2.bszv;
                assert (hai2 != null);
                iterator.remove();
                this.aab(cyn2.hqo(), nhz2);
                this.aaa(cyn2, hai2, true);
                continue;
            }
            if (!cjz2.gbb()) continue;
            nhz2 = (nhz)this.yvm.remove(new Integer(cyn2.hqo()));
            assert (nhz2 != null);
            hai2 = (hai)nhz2.bszv;
            assert (hai2 != null);
            iterator.remove();
            this.aaa(cyn2, hai2, false);
            this.aac(cyn2);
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
            nhv.aav(0, "SFTanksManagerServer", "checkGunAssembleList() SETTING UP!");
            cyj2.hkz();
            cyj2.hlb();
            cyn cyn2 = (cyn)this.yvn.get(cyj2.hlg());
            assert (cyn2 != null);
            cyn2.aab(cyj2);
            this.aad(cyn2);
        }
    }

    private void jkx() {
        if (this.yvp.isEmpty()) {
            return;
        }
        Iterator iterator = this.yvp.iterator();
        while (iterator.hasNext()) {
            cys cys2 = (cys)iterator.next();
            if (!cys2.gdz().isReadyToRun()) continue;
            iterator.remove();
            cys2.hkz();
            cys2.hlb();
            cyn cyn2 = (cyn)cys2.htz();
            cyn2.aag(cys2);
            this.aad(cyn2);
        }
    }

    private void aaa(cyn cyn2, hai hai2, boolean bl) {
        SFMessageBase sFMessageBase;
        if (!hai2.aftc) {
            sFMessageBase = (gcu)this.MessageDelegator.aap(1037, this.getGUID(), hai2.aej());
            sFMessageBase.eer = cyn2 != null ? cyn2.getGUID() : null;
            sFMessageBase.aiti = bl;
            this.MessageDelegator.abd(sFMessageBase);
        }
        if (bl && cyn2 != null) {
            nhv.aav(0, "SFTanksManagerServer", "finalizeTank() STarting TankSpawnEffect");
            cyn2.hrd();
            qtb.aaa(this.MessageDelegator, this.getGUID(), cyn2.getGUID(), 7, "Warhulk", "", true);
            if (cyn2.gdz() != null) {
                qtb.aaa(this.MessageDelegator, cyn2.getGUID(), cyn2.gdz().gav());
            }
            sFMessageBase = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
            ((gon)sFMessageBase).ajmv = true;
            ((gon)sFMessageBase).ResourceType = hai2.ResourceType;
            this.MessageDelegator.abd(sFMessageBase);
        } else {
            nhv.aav(0, "SFTanksManagerServer", "finalizeTank() NOT SUCCESSFULL!");
        }
    }

    private void aac(cyn cyn2) {
        cyn cyn3 = (cyn)this.yvn.remove(cyn2.getGUID());
        assert (cyn3 != null);
        this.MessageDelegator.aoi(cyn3.getGUID());
        qtb.aaa(this.MessageDelegator, this.getGUID(), cyn2.getGUID(), 7, "Warhulk", "", false);
    }

    private void aab(int n, nhz nhz2) {
        cyn cyn2 = (cyn)nhz2.bszw;
        assert (cyn2 != null);
        cyn2.axp(cyn2.getGUID());
        cyn2.axr(cyn2.gdz().gau());
        cyn2.axq(cyn2.gdz().getGUID());
        hai hai2 = (hai)nhz2.bszv;
        this.aab(n, cyn2);
        this.aaa(n, cyn2);
    }

    private void aaa(int n, cyn cyn2) {
        if (cyn2.hsc().cml() <= 0) {
            cyn2.blz(0);
            return;
        }
        Map map2 = afl.acb(cyn2.gdz().getFileName());
        assert (map2 != null);
        String[] stringArray = afl.and();
        int n2 = afl.aca("AttachPoint_Vehicle Fishnet 01");
        if (n2 >= 0) {
            afk afk2;
            for (int i = 0; i < 10 && (afk2 = (afk)map2.get(stringArray[n2 + i])) != null; ++i) {
                cyn2.blz(i + 1);
            }
        } else {
            cyn2.blz(0);
        }
        if (cyn2.hsq() <= 0) {
            nhv.aav(0, "SFTanksManagerServer", "checkTankLadders() No ladders on this one");
            return;
        }
        gnv gnv2 = (gnv)this.MessageDelegator.aap(6148, this.getGUID(), net.bpch);
        gnv2.blt(n);
        gnv2.dpj = this.getGUID();
        gnv2.ResourceType = cyn2.hsc().cml();
        gnv2.ajmi = cyn2.hsq();
        gnv2.aino = 1;
        this.MessageDelegator.abd(gnv2);
    }

    private void aab(int n, cyn cyn2) {
        int n2 = 0;
        if (cyn2.hsc().cly() > 0) {
            this.aad(n, cyn2.hsc().cly(), 1, 0);
            ++n2;
        }
        if (cyn2.hsc().clq() > 0) {
            this.aad(n, cyn2.hsc().clq(), 1, 1);
            ++n2;
        }
        if (cyn2.hsc().clr() > 0) {
            this.aad(n, cyn2.hsc().clr(), 1, 2);
            ++n2;
        }
        if (cyn2.hsc().cls() > 0) {
            this.aad(n, cyn2.hsc().cls(), 1, 3);
            ++n2;
        }
        if (cyn2.hsc().clt() > 0) {
            this.aad(n, cyn2.hsc().clt(), 1, 4);
            ++n2;
        }
        if (cyn2.hsc().clu() > 0) {
            this.aad(n, cyn2.hsc().clu(), 1, 5);
            ++n2;
        }
        if (cyn2.hsc().clv() > 0) {
            this.aad(n, cyn2.hsc().clv(), 1, 6);
            ++n2;
        }
        if (cyn2.hsc().clw() > 0) {
            this.aad(n, cyn2.hsc().clw(), 1, 7);
            ++n2;
        }
        if (cyn2.hsc().clx() > 0) {
            this.aad(n, cyn2.hsc().clx(), 1, 8);
            ++n2;
        }
        assert (n2 > 0);
        cyn2.bls(n2);
    }

    private void aad(int n, int n2, int n3, int n4) {
        fql fql2 = (fql)this.MessageDelegator.aap(8449, this.getGUID(), net.bozw);
        fql2.blt(n);
        fql2.aai(n2);
        fql2.coq(n3);
        fql2.axa(false);
        fql2.avn(true);
        fql2.bgj(this.getGUID());
        fql2.cos(n4);
        this.MessageDelegator.abd(fql2);
    }

    private void aaa(cyn cyn2, SFPhysicalObject[] sFPhysicalObjectArray) {
        int n;
        cys[] cysArray = new cys[sFPhysicalObjectArray.length];
        for (n = 0; n < sFPhysicalObjectArray.length; ++n) {
            cysArray[n] = (cys)sFPhysicalObjectArray[n];
        }
        assert (cyn2.hsq() == cysArray.length);
        for (n = 0; n < cyn2.hsq(); ++n) {
            cys cys2 = cysArray[n];
            cjc cjc2 = cys2.gwc();
            cjc2.ado(cyn2.gdz().gav());
            cjc2.aag(cyn2.gdz().gax());
            cys2.aae(cjc2);
            cys2.axp(cyn2.getGUID());
            cys2.axr(cyn2.gdz().gau());
            cys2.axq(cyn2.gdz().getGUID());
            cys2.aah(cyn2);
            this.MessageDelegator.aaa(cys2);
            this.yvp.add(cys2);
        }
        this.aaa(cyn2, cysArray);
    }

    private void aaa(cyn cyn2, cys[] cysArray) {
        assert (cyn2.gdz() != null);
        Map map2 = afl.acb(cyn2.gdz().getFileName());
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

    private void aad(cyn cyn2) {
        if (!cyn2.hsk()) {
            return;
        }
        nhv.aav(0, "SFTanksManagerServer", "checkForTankFinish() TANK IS ASSEMBLED!");
        Object v = this.yvm.remove(new Integer(cyn2.hqo()));
        assert (v != null);
    }

    private void aaa(hal hal2) {
        if (hal2.akfg == null) {
            return;
        }
        cyn cyn2 = (cyn)this.yvn.remove(hal2.akfg);
        if (cyn2 == null) {
            this.aaa(hal2, false);
            return;
        }
        cyn2.hqj();
        cyn2.hre();
        for (cyj cyj2 : cyn2.hqw()) {
            cyl cyl2 = (cyl)cyj2;
            assert (cyl2 != null);
            cyl2.apq(true);
        }
        cyn2.hql();
        cyn2.hqm();
        if (!cyn2.hut() && cyn2.htp()) {
            cyn2.aye(cyn2.htl());
        }
        cyn2.htm();
        this.MessageDelegator.aoi(cyn2.getGUID());
        qtb.aaa(this.MessageDelegator, this.getGUID(), cyn2.getGUID(), 7, "Warhulk", "", false);
        this.aaa(hal2, true);
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cyn2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    @Override
    public void aaa(SFGunTank sFGunTank) {
        assert (sFGunTank != null);
        cyn cyn2 = (cyn)sFGunTank;
        for (cyj cyj2 : cyn2.hqw()) {
            cyl cyl2 = (cyl)cyj2;
            assert (cyl2 != null);
            cyl2.apq(true);
        }
        cyn2.aaq(cyn2.hsc().clo(), false);
        cyn2.hql();
        cyn2.afa(this.MessageDelegator.fcs().TotalTime + 5.0);
        this.yvq.add(cyn2);
    }

    private void aae(cyn cyn2) {
        cyn2.aaq(cyn2.hsc().cln(), false);
        this.aaf(cyn2);
        cyn2.hqm();
        this.yvn.remove(cyn2.getGUID());
        this.MessageDelegator.aoi(cyn2.getGUID());
        qtb.aaa(this.MessageDelegator, this.getGUID(), cyn2.getGUID(), 7, "Warhulk", "", false);
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = cyn2.getResourceType();
        this.MessageDelegator.abd(gon2);
    }

    private void aaf(cyn cyn2) {
        assert (cyn2 != null);
        fnj fnj2 = (fnj)this.MessageDelegator.aap(9224, this.GUID, this.MessageDelegator.getGUID());
        fnj2.hig = SFFunctionConstants.nid;
        fnj2.SourceObjectGUID = net.boys;
        fnj2.TargetObjectGUID = net.bpgj;
        fnj2.hjk = net.boys;
        fnj2.hjl = cyn2.getResourceType();
        fnj2.hjm = SFSkillConstants.wgx;
        fnj2.xsw = 0.0f;
        fnj2.Magnitude = cyn2.hsc().cmj();
        fnj2.Duration = -3.0;
        fnj2.ahui = cyn2.hsc().cmi();
        fnj2.aaa(SFSkillConstants$HitLocationTypes.NO_HIT);
        fnj2.hjo = 1;
        fnj2.EffectType = bsb.mqo;
        fnj2.hji = 0;
        fnj2.xku = 5;
        fnj2.EffectDuration = -3.0;
        fnj2.SourcePosition = cyn2.gdz().gav();
        fnj2.Radius = cyn2.hsc().cmh();
        fnj2.Position = cyn2.gdz().gav();
        fnj2.nkm = new int[]{SFResourceConstants.ucl};
        fnj2.nkl = null;
        fnj2.xki = SFFunctionConstants.nia;
        fnj2.nkn = false;
        fnj2.njt = null;
        this.MessageDelegator.abf(fnj2);
    }

    private void aaa(hal hal2, boolean bl) {
        gdh gdh2 = (gdh)this.MessageDelegator.aap(1044, this.GUID, hal2.aej());
        gdh2.eer = hal2.akfg;
        gdh2.aiva = bl;
        this.MessageDelegator.abd(gdh2);
    }

    private mcm[] dsl() {
        ArrayList arrayList = ner.dwb(this.yvn.size());
        for (cyn cyn2 : this.yvn.values()) {
            if (cyn2 == null || cyn2.gdz() == null || !cyn2.gdz().gas() || cyn2.gvz() == null || cyn2.huu() || cyn2.gdz().gau() == null || cyn2.gdz().gaw() == null || cyn2.gdz().gay() == null) continue;
            afu afu2 = cyn2.gvz().adb(352);
            afu afu3 = cyn2.gvz().adb(354);
            agi agi2 = (agi)cyn2.gvx().acx(1360);
            if (afu2 == null || afu3 == null || afu2.aom() <= 0.0f) continue;
            mcm mcm2 = new mcm();
            mcm2.ResourceType = cyn2.getResourceType();
            mcm2.jhb = afu2.aom();
            mcm2.MaxHealth = afu3.aom();
            mcm2.ont = agi2 != null ? agi2.toString() : "";
            mcm2.Position = cyn2.gdz().gav();
            mcm2.Rotation = cyn2.gdz().gax();
            mcm2.bjdh = cyn2.huv();
            arrayList.add(mcm2);
        }
        mcm[] mcmArray = new mcm[arrayList.size()];
        mcmArray = arrayList.toArray(mcmArray);
        return mcmArray;
    }

    private void aab(gja gja2) {
        gjg gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.nhn = this.jpk;
        this.jps.put(this.jpk, gja2);
        ++this.jpk;
        gjg2.fox = this.getGUID().getNodeID();
        gjg2.Sequence = 3;
        gjg2.aae(SFPersistenceStorableCategory.SPAWNABLE);
        mco mco2 = new mco();
        mco2.bjdi = this.dsl();
        gjg2.fus = mco2;
        this.MessageDelegator.abc(gjg2);
    }

    private void aab(gjh gjh2) {
        gja gja2 = (gja)this.jps.remove(gjh2.nhn);
        if (gja2 == null) {
            nhv.aav(5, "SFTanksManagerServer", "handlePersistenceManagerStoreObjectResponseMessage(): No SaveRequest for tag " + gjh2.nhn);
            assert (false);
            return;
        }
        gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.getGUID(), gja2.aej());
        gjb2.nhn = gja2.nhn;
        gjb2.agf = gjh2.agf;
        this.MessageDelegator.abc(gjb2);
    }

    private void aaa(ghb ghb2) {
        mcm mcm2 = (mcm)ghb2.fus;
        hai hai2 = (hai)this.MessageDelegator.aap(17665, this.getGUID(), this.getGUID());
        hai2.jhb = mcm2.jhb;
        hai2.ont = mcm2.ont != null ? mcm2.ont : "";
        hai2.Position = mcm2.Position;
        hai2.Rotation = mcm2.Rotation;
        hai2.ResourceType = mcm2.ResourceType;
        hai2.aftc = true;
        hai2.ste = mcm2.bjdh;
        hai2.aftd = ghb2;
        this.receiveMessage(hai2);
    }
}

