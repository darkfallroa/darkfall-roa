// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cll
extends clk {
    private int jpk = 1;
    private Map pzp = ner.rzk();
    private Map pzq = ner.rzk();
    private Map pzr = ner.rzk();
    private Map pzs = ner.rzk();
    private LinkedList pzt = ner.rzo();
    private LinkedList pzu = ner.rzo();
    private Map jps = ner.rzk();
    private float pzv = 5.0f;
    private Map jpw = ner.rzk();
    private Map jpx = ner.rzk();
    private int jpy = 1;
    private SFGUID jpz = null;
    private int jqa = 0;
    private int jqb = 0;
    private int jqc = 0;
    private int pzw = 0;
    private final Map cnmy = ner.rzk();
    private rkt cnmz = null;
    private boolean cnna = false;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.giz();
        this.gjb();
        this.gja();
        if (this.cnmz != null) {
            this.cnmz.ame(sFGameTime.TotalTime);
        }
    }

    private void giz() {
        if (!this.pzt.isEmpty()) {
            Iterator iterator = this.pzt.iterator();
            while (iterator.hasNext()) {
                gcb gcb2;
                cyr cyr2 = (cyr)iterator.next();
                cjt cjt2 = (cjt)cyr2.gdz();
                if (cjt2.isReadyToRun()) {
                    iterator.remove();
                    gcb2 = (gcb)this.pzp.remove(cyr2.hqo());
                    if (gcb2 == null) continue;
                    this.aaa(cyr2, gcb2, true);
                    continue;
                }
                if (!cjt2.gbb()) continue;
                nhv.aav(5, "SFMountManagerServer", "checkMountAssembleList() Could not spawn mount!");
                iterator.remove();
                gcb2 = (gcb)this.pzp.remove(cyr2.hqo());
                if (gcb2 != null) {
                    this.aaa(cyr2, gcb2, false);
                }
                this.aaa(cyr2, false);
            }
        }
    }

    private void aaa(cyr cyr2, gcb gcb2, boolean bl) {
        gcu gcu2 = (gcu)this.MessageDelegator.aap(1037, this.getGUID(), gcb2.aej());
        gcu2.eer = cyr2 != null ? cyr2.getGUID() : null;
        gcu2.aiti = bl;
        this.MessageDelegator.abd(gcu2);
        if (bl) {
            gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
            gon2.ajmv = true;
            gon2.ResourceType = gcb2.ResourceType;
            this.MessageDelegator.abd(gon2);
            if (cyr2 != null) {
                qtb.aaa(this.MessageDelegator, this.getGUID(), cyr2.getGUID(), 4, "Mount", "", true);
                if (cyr2.gdz() != null) {
                    qtb.aaa(this.MessageDelegator, cyr2.getGUID(), cyr2.gdz().gav());
                }
            }
            if (cyr2 != null) {
                cyr2.bhq(SFSpecialEffectConstants.yhb);
            }
            if (cyr2 != null) {
                cyr2.xcc();
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 14593: {
                this.aaa((gcb)sFMessageBase);
                break;
            }
            case 14594: {
                this.aaa((gce)sFMessageBase);
                break;
            }
            case 6146: {
                this.aac((gny)sFMessageBase);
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
            case 22788: {
                this.aaa((enr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(cyr cyr2, SFGUID sFGUID) {
        if (cyr2 == null || cyr2.gdz() == null) {
            return;
        }
        rkt rkt2 = this.wxg();
        if (rkt2 == null) {
            return;
        }
        rkt2.aaa(cyr2.getGUID(), sFGUID, cyr2.gdz().gav(), this.MessageDelegator.fcs().TotalTime);
    }

    public void aab(cyr cyr2) {
        if (cyr2 == null || this.cnmz == null) {
            return;
        }
        this.cnmz.aag(cyr2.getGUID(), this.MessageDelegator.fcs().TotalTime);
    }

    private rkt wxg() {
        if (this.cnmz != null || this.cnna) {
            return this.cnmz;
        }
        if (SFResourceConstants.coog <= 0) {
            this.cnna = true;
            nhv.aav(5, "SFMountManagerServer", "getOwnerMarkers() r_Marker My Mount is missing from the resource tree - no mount markers.");
            return null;
        }
        this.cnmz = new rkt(new rks(this), SFResourceConstants.coog);
        return this.cnmz;
    }

    private void aaa(enr enr2) {
        if (enr2.ago == 1) {
            if (this.cnmz != null) {
                this.cnmz.aaa(enr2.nhn, enr2.dsi);
            }
            return;
        }
        if (enr2.ago == 4 || enr2.ago == 5) {
            nhv.aav(5, "SFMountManagerServer", "handleAnnotationResponseMessage() mount marker annotation failed, response type " + enr2.ago + " from " + String.valueOf(enr2.aej()));
        }
    }

    private void aaa(gcb gcb2) {
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jpk);
        gnx2.dpj = this.GUID;
        gnx2.ResourceType = gcb2.ResourceType;
        gnx2.gjm = 1;
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
        this.pzp.put(new Integer(this.jpk), gcb2);
        ++this.jpk;
    }

    private final void aaa(cyr cyr2, String string) {
        SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
        sFMiddlewareLogMessage.aol = 0;
        sFMiddlewareLogMessage.dfe = 0;
        if (cyr2 != null) {
            sFMiddlewareLogMessage.biur = cyr2.gwa() + " " + String.valueOf(cyr2.getGUID());
        }
        sFMiddlewareLogMessage.gnq = string;
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.System);
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.System_Unspawn);
        this.MessageDelegator.aab(sFMiddlewareLogMessage);
    }

    private final void gja() {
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
        cyr cyr2 = (cyr)this.jpx.remove(fwx2.hqo());
        if (cyr2 == null) {
            ++this.jqa;
            nhv.aav(5, "SFMountManagerServer", "handleInventoryResourceCreateResponseMessage(): No mount found for message tag " + fwx2.hqo());
            this.aaa((cyr)null, "Resource create response for unknown mount, tag=" + fwx2.hqo());
            return;
        }
        if (fwx2.aikq) {
            ++this.jqb;
            this.aaa(cyr2, "Completed addition to " + String.valueOf(cyr2.huv()) + " inventory");
        } else {
            ++this.jqa;
            this.aaa(cyr2, "Addition to " + String.valueOf(cyr2.huv()) + " inventory failed");
        }
    }

    private void aaa(gdh gdh2) {
        afm[] afmArray;
        afm afm2;
        afu afu2;
        cyr cyr2 = (cyr)this.jpw.remove(gdh2.eer);
        if (cyr2 == null) {
            ++this.jqa;
            nhv.aav(5, "SFMountManagerServer", "handleObjectRemoveResponseMessage(): Could not find " + String.valueOf(gdh2.eer) + " in UnspawnAllMap");
            assert (false);
            return;
        }
        if (!gdh2.aiva) {
            ++this.jqa;
            nhv.aav(4, "SFMountManagerServer", "handleObjectRemoveResponseMessage(): Not unspawned: " + String.valueOf(cyr2));
            this.aaa(cyr2, "Removal failed");
            return;
        }
        if (cyr2.huv() == null) {
            ++this.jqc;
            nhv.aav(4, "SFMountManagerServer", "handleObjectRemoveResponseMessage(): No owner GUID for unspawned mount " + String.valueOf(cyr2));
            this.aaa(cyr2, "No last owner after unspawn, object lost");
            return;
        }
        int n = SFResourceConstants.brv(cyr2.getResourceType());
        if (n <= 0) {
            ++this.jqa;
            nhv.aav(4, "SFMountManagerServer", "handleObjectRemoveResponseMessage(): FigurineResourceType is invalid.");
            this.aaa(cyr2, "Figurine resource type incorrect");
            return;
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), cyr2.huv());
        fww2.blt(this.jpy);
        this.jpx.put(this.jpy, cyr2);
        ++this.jpy;
        fww2.ResourceTypes = new int[]{n};
        fww2.ahtg = new int[]{1};
        ArrayList arrayList = ner.dwb(2);
        agi agi2 = (agi)cyr2.gvx().acx(1360);
        if (agi2 != null) {
            arrayList.add(agi2.ank());
        }
        if ((afu2 = (afu)cyr2.gvx().acx(352)) != null) {
            afm2 = afu2.ank();
            afm2.setType(9472);
            arrayList.add(afm2);
        }
        if ((afm2 = (afu)cyr2.gvx().acx(400)) != null) {
            afmArray = ((afu)afm2).ank();
            afmArray.setType(12352);
            arrayList.add(afmArray);
        }
        afmArray = new afm[arrayList.size()];
        afmArray = arrayList.toArray(afmArray);
        fww2.aiko = new afn[]{new afn(afmArray)};
        this.MessageDelegator.abc(fww2);
        this.aaa(cyr2, "Requested addition to " + String.valueOf(fww2.ess()) + " inventory");
    }

    private void aaa(gzk gzk2) {
        assert (this.jpw.isEmpty());
        assert (this.jpx.isEmpty());
        assert (this.jpz == null);
        this.jqb = 0;
        this.jqa = 0;
        this.jqc = 0;
        if (this.jpz != null) {
            nhv.aav(5, "SFMountManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(1)");
            return;
        }
        if (!this.jpw.isEmpty()) {
            nhv.aav(5, "SFMountManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(2)");
            return;
        }
        if (!this.jpx.isEmpty()) {
            nhv.aav(5, "SFMountManagerServer", "handleSystemUnspawnAllRequestMessage(): Double unspawn all request(3)");
            return;
        }
        this.jpz = gzk2.aej();
        this.jpw.putAll(this.pzs);
        Iterator iterator = this.jpw.keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            cyr cyr2 = (cyr)this.jpw.get(sFGUID);
            if (cyr2.huv() == null) {
                ++this.jqc;
                iterator.remove();
                this.aaa(cyr2, "No last owner - not unspawning");
                continue;
            }
            if (cyr2.htp()) {
                ++this.jqa;
                iterator.remove();
                this.aaa(cyr2, "Mount is locked - not unspawning");
                continue;
            }
            gce gce2 = (gce)this.MessageDelegator.aap(14594, this.getGUID(), this.getGUID());
            gce2.aisq = sFGUID;
            this.MessageDelegator.abg(gce2);
        }
    }

    private void aaa(gce gce2) {
        if (gce2.aisq == null) {
            return;
        }
        cyr cyr2 = (cyr)this.pzs.get(gce2.aisq);
        if (cyr2 == null) {
            this.aaa(gce2, false);
            return;
        }
        if (!cyr2.hut() && cyr2.htp()) {
            cyr2.aye(cyr2.htl());
        }
        this.aaa(cyr2, true);
        this.aaa(gce2, true);
    }

    private void aac(gny gny2) {
        Object object;
        ghb ghb2 = (ghb)this.pzr.remove(gny2.nhn);
        if (ghb2 != null) {
            mcm mcm2 = (mcm)ghb2.fus;
            ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
            ghc2.nhn = ghb2.nhn;
            ghc2.eer = this.aaa(mcm2, gny2);
            ghc2.agf = true;
            this.MessageDelegator.abc(ghc2);
            return;
        }
        Object v = this.pzp.get(new Integer(gny2.hqo()));
        if (v == null) {
            nhv.aav(5, "SFMountServerManagerServer", "handleResourceCreateResponseMessage() COULD NOT FIND THE KEY FOR THIS RESOURCECREATEMESSGE: " + gny2.ajmn.gwa());
            assert (false);
            this.aaf(gny2);
            return;
        }
        assert (v instanceof gcb);
        gcb gcb2 = (gcb)v;
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFMountServerManagerServer", "handleResourceCreateResponseMessage() Resource Created was NULL");
            assert (false);
            this.aaf(gny2);
            return;
        }
        assert (gny2.ajmn instanceof cyr);
        cyr cyr2 = (cyr)gny2.ajmn;
        cyr2.blt(gny2.hqo());
        cyr2.axp(this.getGUID());
        cyr2.ayx(gcb2.ste);
        this.pzs.put(cyr2.getGUID(), cyr2);
        agi agi2 = (agi)cyr2.gvx().acx(1360);
        if (agi2 != null) {
            agi2.ach(gcb2.ont);
        }
        if (gcb2.jhb > 0.0f && (object = (afu)cyr2.gvx().acx(352)) != null) {
            ((afu)object).aak(gcb2.jhb);
        }
        if (gcb2.jia > 0.0f && (object = (afu)cyr2.gvx().acx(400)) != null) {
            ((afu)object).aak(gcb2.jia);
        }
        object = (cjt)cyr2.gdz();
        SFVector3 sFVector3 = new SFVector3(gcb2.Position);
        ((cjc)object).ado(sFVector3);
        SFVector3 sFVector32 = gcb2.Rotation.shq();
        sFVector32.setY(sFVector32.getY() + 3.14f);
        ((cjc)object).aag(new nir(0.0f, sFVector32.getY(), 0.0f));
        ((cjt)object).aai(gcb2.Rotation);
        this.aaa((cjt)object, gcb2.cqvj);
        this.MessageDelegator.aaa(cyr2);
        this.pzt.add(cyr2);
        this.aaa(cyr2);
        cyr2.aaa(this);
        cyr2.axy(gcb2.ste);
        cyr2.afc(SFResourceConstants.bsv(gcb2.ResourceType));
    }

    private SFGUID aaa(mcm mcm2, gny gny2) {
        Object object;
        cyr cyr2 = (cyr)gny2.ajmn;
        cyr2.blt(gny2.hqo());
        cyr2.axp(this.getGUID());
        cyr2.ayx(mcm2.bjdh);
        this.pzs.put(cyr2.getGUID(), cyr2);
        agi agi2 = (agi)cyr2.gvx().acx(1360);
        if (agi2 != null && mcm2.ont != null) {
            agi2.ach(mcm2.ont);
        }
        if (mcm2.jhb > 0.0f && (object = (afu)cyr2.gvx().acx(352)) != null) {
            ((afu)object).aak(mcm2.jhb);
        }
        if (mcm2.bjdg > 0.0f && (object = (afu)cyr2.gvx().acx(400)) != null) {
            ((afu)object).aak(mcm2.jia);
        }
        object = (cjt)cyr2.gdz();
        ((cjt)object).gdd();
        ((cjc)object).ado(mcm2.Position);
        ((cjc)object).aag(mcm2.Rotation);
        ((cjt)object).aai(mcm2.Rotation);
        this.MessageDelegator.aaa(cyr2);
        this.pzt.add(cyr2);
        this.aaa(cyr2);
        cyr2.aaa(this);
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = cyr2.getResourceType();
        this.MessageDelegator.abd(gon2);
        qtb.aaa(this.MessageDelegator, this.getGUID(), cyr2.getGUID(), 4, "Mount", "", true);
        if (cyr2.gdz() != null) {
            qtb.aaa(this.MessageDelegator, cyr2.getGUID(), cyr2.gdz().gav());
        }
        return cyr2.getGUID();
    }

    private void aaa(cjt cjt2, String string) {
        String[] stringArray;
        if (string == null || string.length() == 0 || cjt2 == null) {
            return;
        }
        String string2 = cjt2.getFileName() + "|" + string;
        if (this.cnmy.containsKey(string2)) {
            stringArray = (String[])this.cnmy.get(string2);
        } else {
            stringArray = this.aab(cjt2, string);
            this.cnmy.put(string2, stringArray);
        }
        if (stringArray == null) {
            return;
        }
        cjt2.amr(stringArray[0]);
        cjt2.amq(stringArray[1]);
    }

    private String[] aab(cjt cjt2, String string) {
        Object object = null;
        cjc cjc2 = null;
        if (!res.cil(string)) {
            object = "is not a template key";
        } else {
            cjc2 = new lvo(true).aad(string + ".xml", cjt2.gat());
            if (cjc2 == null || cjc2.getFileName() == null || ((cjb)cjc2).gar() == null) {
                object = "has no usable animation template object/animation/" + string + ".xml";
            }
        }
        if (object == null) {
            Map map2 = afl.acb(cjc2.getFileName());
            Map map3 = afl.acb(cjt2.getFileName());
            if (map2 == null) {
                object = "has no attach-point set for '" + cjc2.getFileName() + "' in attachpoints.xml";
            } else if (map3 != null && !map2.keySet().containsAll(map3.keySet())) {
                object = "attach-point set for '" + cjc2.getFileName() + "' lacks points the base '" + cjt2.getFileName() + "' has";
            }
        }
        if (object != null) {
            nhv.aav(5, "SFMountManagerServer", "applyMountSkin() Mount skin '" + string + "' " + (String)object + " - spawning the base look. Logged once per template.");
            return null;
        }
        return new String[]{cjc2.getFileName(), ((cjb)cjc2).gar()};
    }

    private void aaa(cyr cyr2) {
        assert (cyr2.gdz() != null);
        assert (cyr2.gdz().getFileName() != null);
        assert (cyr2.gdz() != null);
        Map map2 = afl.acb(cyr2.gdz().getFileName());
        assert (map2 != null);
        afk afk2 = (afk)map2.get("AttachPoint_Mount_Rider1 BaseOffset");
        assert (afk2 != null);
        cyr2.abb(new nir(afk2.getRotation()));
        assert (afk2.amy() != null);
        cyr2.afa(afk2.amy());
        afk2 = (afk)map2.get("AttachPoint_Mount_Rider1");
        assert (afk2 != null);
        cyr2.api(afk2.amx());
        cyr2.aey(afk2.getRotation());
        cyr2.aez(afk2.amy());
    }

    private void aaf(gny gny2) {
        if (gny2.ajmn != null) {
            return;
        }
    }

    @Override
    public void aaa(cyp cyp2) {
        cyr cyr2 = (cyr)cyp2;
        assert (cyr2 != null);
        cyr2.afb(this.MessageDelegator.fcs().TotalTime + (double)this.pzv);
        this.pzu.add(cyr2);
    }

    private void gjb() {
        cyr cyr2;
        if (this.pzu.isEmpty()) {
            return;
        }
        Iterator iterator = this.pzu.iterator();
        while (iterator.hasNext() && (cyr2 = (cyr)iterator.next()).htj() <= this.MessageDelegator.fcs().TotalTime) {
            iterator.remove();
            this.aaa(cyr2, true);
        }
    }

    private void aaa(cyr cyr2, boolean bl) {
        cyr cyr3 = (cyr)this.pzs.remove(cyr2.getGUID());
        if (cyr3 == null) {
            nhv.aav(5, "SFMountManagerServer", "removeMount() Could not find mount " + String.valueOf(cyr2.getGUID()));
            assert (false);
            return;
        }
        this.aab(cyr2);
        cyr2.htm();
        this.MessageDelegator.aoi(cyr2.getGUID());
        qtb.aaa(this.MessageDelegator, this.getGUID(), cyr2.getGUID(), 4, "Mount", "", false);
        if (bl) {
            gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
            gon2.ResourceType = cyr3.getResourceType();
            gon2.ajmv = false;
            this.MessageDelegator.abd(gon2);
        }
    }

    private void aaa(gce gce2, boolean bl) {
        gdh gdh2 = (gdh)this.MessageDelegator.aap(1044, this.GUID, gce2.aej());
        gdh2.eer = gce2.aisq;
        gdh2.aiva = bl;
        this.MessageDelegator.abd(gdh2);
    }

    private void aab(gja gja2) {
        gjg gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.nhn = this.jpk;
        this.jps.put(this.jpk, gja2);
        ++this.jpk;
        gjg2.fox = this.getGUID().getNodeID();
        gjg2.Sequence = 1;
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
        ArrayList arrayList = ner.dwb(this.pzs.size());
        for (cyr cyr2 : this.pzs.values()) {
            if (cyr2 == null || cyr2.gdz() == null || !cyr2.gdz().gas() || cyr2.gvz() == null || cyr2.huu() || cyr2.gdz().gau() == null || cyr2.gdz().gaw() == null || cyr2.gdz().gay() == null) continue;
            afu afu2 = cyr2.gvz().adb(352);
            afu afu3 = cyr2.gvz().adb(354);
            agi agi2 = (agi)cyr2.gvx().acx(1360);
            if (afu2 == null || afu3 == null || afu2.aom() <= 0.0f) continue;
            mcm mcm2 = new mcm();
            mcm2.ResourceType = cyr2.getResourceType();
            mcm2.jhb = afu2.aom();
            mcm2.MaxHealth = afu3.aom();
            mcm2.ont = agi2 != null ? agi2.toString() : "";
            mcm2.Position = cyr2.gdz().gav();
            mcm2.Rotation = cyr2.gdz().gax();
            mcm2.bjdh = cyr2.huv();
            arrayList.add(mcm2);
        }
        mcm[] mcmArray = new mcm[arrayList.size()];
        mcmArray = arrayList.toArray(mcmArray);
        return mcmArray;
    }

    private void aaa(ghb ghb2) {
        mcm mcm2 = (mcm)ghb2.fus;
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.getGUID(), net.bpch);
        gnx2.blt(this.jpk);
        this.pzr.put(this.jpk, ghb2);
        ++this.jpk;
        gnx2.dpj = this.GUID;
        gnx2.ResourceType = mcm2.ResourceType;
        gnx2.gjm = 1;
        gnx2.aino = 1;
        this.MessageDelegator.abd(gnx2);
    }

    static /* synthetic */ ekm aaa(cll cll2) {
        return cll2.MessageDelegator;
    }

    static /* synthetic */ ekm aab(cll cll2) {
        return cll2.MessageDelegator;
    }

    static /* synthetic */ ekm aac(cll cll2) {
        return cll2.MessageDelegator;
    }

    static /* synthetic */ ekm aad(cll cll2) {
        return cll2.MessageDelegator;
    }

    static /* synthetic */ ekm aae(cll cll2) {
        return cll2.MessageDelegator;
    }

    static /* synthetic */ ekm aaf(cll cll2) {
        return cll2.MessageDelegator;
    }
}

