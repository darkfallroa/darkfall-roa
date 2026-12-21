// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class arl
extends cgf
implements cgi,
cqp {
    private final arn ged;
    private static final float gee = 200.0f;
    private nkt gef = new nkt();
    private nkt geg = new nkt();
    private nkt geh = new nkt();
    private Map gei = ner.rzk();
    private Map gej = ner.rzk();
    private Map gek = ner.rzk();
    private Map gel = ner.rzk();
    private Map gem = ner.rzk();
    private int gen = 1;
    private int geo = 1;
    private Map gep = ner.rzk();
    private int geq = 0;
    private Map ger = ner.rzk();
    private int ges = 0;
    private static final boolean get = false;
    private static final double geu = 0.5;
    private static final double gev = 600.0;
    private static final double gew = 1800.0;
    private static final double gex = 120.0;
    private static final double gey = 300.0;
    private static final boolean gez = true;
    private static final double gfa = 10.0;
    private double gfb = -1.0;

    public arl(arn arn2) {
        this.ged = arn2;
    }

    public void doTick(SFGameTime sFGameTime) {
        cwg cwg2;
        int n;
        int n2;
        if (this.gei.isEmpty()) {
            return;
        }
        this.aat(sFGameTime);
        arm arm2 = (arm)this.gef.aiy(sFGameTime.TotalTime);
        if (arm2 != null) {
            if (SFResourceConstants.bto(arm2.gfd.getResourceType())) {
                arm2.gfd.gwl().exy();
                this.aad(arm2.gfd);
            } else {
                this.aaa(arm2);
                this.gei.remove(arm2.gfd);
                this.aaa(arm2.gfd, true);
                this.ged.aab(arm2.gfd, true);
            }
        }
        if ((arm2 = (arm)this.geg.aiy(sFGameTime.TotalTime)) != null) {
            n2 = (int)(arm2.gfe - sFGameTime.TotalTime);
            n = (n2 + 30) / 60;
            if (!(arm2.gfd instanceof cwg)) {
                this.ged.bxm().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DEPLOYABLE_OBJECT_TIMEOUT_WARNING, SFResourceConstants.bru(arm2.gfd.getResourceType()), new nmc(Integer.toString(Math.max(1, n))));
                this.aaa(arm2, n2);
                return;
            }
            cwg2 = (cwg)arm2.gfd;
            nmc nmc2 = new nmc(Integer.toString(n));
            nlg nlg2 = SFResourceConstants.bru(cwg2.getResourceType());
            nmc nmc3 = cwg2.gdz() != null && cwg2.gdz().gaw() != null ? new nmc(SFDarkfallConfig.ajk(cwg2.gdz().gaw())) : new nmc("Unknown");
            this.ged.bxm().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_TIMEOUT_WARNING, nlg2, nmc3, nmc2);
            this.aaa(arm2, n2);
        }
        if ((arm2 = (arm)this.geh.aiy(sFGameTime.TotalTime)) != null) {
            if (!(arm2.gfd instanceof cwg)) {
                nhv.aav(5, "SFDeployablePhysicalObjectManager", "doTick(): Don't know how to update attributes for " + String.valueOf(arm2.gfd));
                assert (false);
                return;
            }
            n2 = (int)(arm2.gfe - sFGameTime.TotalTime);
            n = (n2 + 30) / 60;
            cwg2 = (cwg)arm2.gfd;
            cwg2.aoh(cwg2.hkv() + "[" + n + "]");
            arm2.gfg += 60.0;
            this.geh.aaa(arm2.gfg, arm2);
        }
    }

    private void aaa(arm arm2, int n) {
        arm2.gff = (double)n <= 300.0 ? (arm2.gff += 60.0) : (arm2.gff += 1800.0);
        this.geg.aaa(arm2.gff, arm2);
    }

    private void aat(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.gfb >= 10.0) {
            Iterator iterator = this.gei.entrySet().iterator();
            while (iterator.hasNext()) {
                cwg cwg2;
                boolean bl;
                Map.Entry entry = iterator.next();
                if (!SFResourceConstants.btp(((SFPhysicalObject)entry.getKey()).getResourceType()) || !(bl = (cwg2 = (cwg)entry.getKey()).hkj().hag().fgb().fmm())) continue;
                this.aaa((arm)entry.getValue());
                iterator.remove();
                this.aaa((SFPhysicalObject)entry.getKey(), true);
                this.ged.aab((SFPhysicalObject)entry.getKey(), true);
            }
            this.gfb = sFGameTime.TotalTime;
        }
    }

    private void aaa(arm arm2) {
        if (arm2.gfe > 0.0) {
            this.gef.aab(arm2.gfe, arm2);
            arm2.gfe = -1.0;
        }
        if (arm2.gff > 0.0) {
            this.geg.aab(arm2.gff, arm2);
            arm2.gff = -1.0;
        }
        if (arm2.gfg > 0.0) {
            this.geh.aab(arm2.gfg, arm2);
            arm2.gfg = -1.0;
        }
    }

    public void aaa(ark ark2, SFVector3 sFVector3, nir nir2, SFGUID sFGUID) {
        if (SFGamelogicInfo.sby().adz(ark2.bwz(), SFResourceConstants.uly) || SFGamelogicInfo.sby().adz(ark2.bwz(), SFResourceConstants.vga)) {
            this.aaa(ark2.bwz(), sFVector3, nir2);
        } else if (SFGamelogicInfo.sby().adz(ark2.bwz(), SFResourceConstants.umm)) {
            this.aaa(ark2.bwz(), sFVector3, nir2, sFGUID, -1);
            String string = "INSERT INTO strongbox_spawn_log (`GameID`,`WorldID`,`CharacterID`,`Position`,`ResourceType`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.GUID.getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj(sFVector3.toString()) + "," + ark2.bwz() + ")";
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string);
            this.MessageDelegator.aab(mam2);
        } else {
            this.aab(ark2.bwz(), sFVector3, nir2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25346: {
                this.aaa((fpb)sFMessageBase);
                break;
            }
            case 19458: {
                this.aaa((eqk)sFMessageBase);
                break;
            }
            case 25858: {
                this.aaa((gab)sFMessageBase);
                break;
            }
            case 22788: {
                this.aaa((enr)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(int n, SFVector3 sFVector3, nir nir2) {
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.afsg = true;
        fpa2.Position = sFVector3;
        fpa2.Rotation = nir2;
        fpa2.ResourceType = n;
        fpa2.afuh = null;
        this.MessageDelegator.abd(fpa2);
    }

    private void aaa(int n, SFVector3 sFVector3, nir nir2, SFGUID sFGUID, int n2) {
        gaa gaa2 = (gaa)this.MessageDelegator.aap(25857, this.getGUID(), net.bpbb);
        gaa2.cpw(n);
        gaa2.ahf(sFVector3);
        gaa2.aby(nir2);
        gaa2.axo(true);
        if (SFResourceConstants.bto(n)) {
            if (sFGUID == null) {
                nhv.aav(5, "SFDeployablePhysicalObjectManager", "sendLocalStorageObjectCreateRequest(): OwnerGUID == null");
                assert (false);
                return;
            }
            gaa2.blt(this.geq);
            this.gep.put(this.geq, sFGUID);
            ++this.geq;
        } else if (SFResourceConstants.btp(n)) {
            assert (sFGUID == null);
            gaa2.blt(n2);
        }
        this.MessageDelegator.abd(gaa2);
    }

    private void aam(SFGUID sFGUID, int n) {
        gae gae2 = (gae)this.MessageDelegator.aap(25859, this.getGUID(), net.bpbb);
        gae2.acom = true;
        gae2.aiqf = sFGUID;
        gae2.ahmv = false;
        this.MessageDelegator.abd(gae2);
    }

    private void ahv(SFGUID sFGUID) {
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), net.bpaz);
        fpe2.ahxc = sFGUID;
        fpe2.ahmv = false;
        this.MessageDelegator.abd(fpe2);
    }

    private void aab(int n, SFVector3 sFVector3, nir nir2) {
        eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
        eqj2.afsg = true;
        eqj2.Position = sFVector3;
        eqj2.Rotation = nir2;
        eqj2.ResourceType = n;
        eqj2.afuh = null;
        this.MessageDelegator.abd(eqj2);
    }

    private void ahw(SFGUID sFGUID) {
        eqp eqp2 = (eqp)this.MessageDelegator.aap(19459, this.getGUID(), net.bpae);
        eqp2.qze = sFGUID;
        eqp2.afum = false;
        this.MessageDelegator.abd(eqp2);
    }

    private void aaa(fpb fpb2) {
        if (fpb2.ahxd == null) {
            assert (false);
            return;
        }
        ark ark2 = (ark)SFGamelogicInfo.scl().get(fpb2.ahxd.getResourceType());
        if (ark2 == null) {
            this.ahv(fpb2.ahxd.getGUID());
            assert (false);
            return;
        }
        this.aaa((SFPhysicalObject)fpb2.ahxd, ark2);
        fpb2.ahxd.aab(this);
        fpb2.ahxd.aab(this);
    }

    private void aaa(eqk eqk2) {
        assert (eqk2.afui != null);
        if (eqk2.afui == null) {
            return;
        }
        ark ark2 = (ark)SFGamelogicInfo.scl().get(eqk2.afui.getResourceType());
        if (ark2 == null) {
            this.ahw(eqk2.qze);
            assert (false);
            return;
        }
        this.aaa((SFPhysicalObject)eqk2.afui, ark2);
        eqk2.afui.aaa(this);
        eqk2.afui.aaa(this);
    }

    private void aaa(gab gab2) {
        if (gab2.aiqf == null) {
            nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Message.LocalStorageObjectGUID == null");
            assert (false);
            return;
        }
        if (gab2.rye == null) {
            nhv.aav(5, "handleLocalStorageObjectCreateResponseMessage", "registerObject() Local Storage == null");
            assert (false);
            return;
        }
        if (!(gab2.lgm() instanceof cwg)) {
            assert (false);
            return;
        }
        cwg cwg2 = (cwg)gab2.lgm();
        int n = cwg2.getResourceType();
        ark ark2 = (ark)SFGamelogicInfo.scl().get(n);
        if (ark2 == null) {
            nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Info == null for RT " + n);
            this.aam(gab2.aiqf, n);
            assert (false);
            return;
        }
        this.aaa((SFPhysicalObject)cwg2, ark2);
        cwg2.gxe();
        cwg2.aab(this);
        int n2 = gab2.hqo();
        if (SFResourceConstants.bto(n)) {
            SFGUID sFGUID = (SFGUID)this.gep.remove(n2);
            if (sFGUID == null) {
                nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): OwnerGUID=null for MT " + n2);
                assert (false);
                return;
            }
            cwg2.aad(this);
            cwg2.axn(sFGUID);
            gab2.rye.aaa((mcd)null);
        } else if (SFResourceConstants.btp(n)) {
            ceo[] ceoArray = (ceo[])this.ger.remove(n2);
            if (ceoArray == null) {
                nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Items is null for MT " + n2);
                assert (false);
                return;
            }
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryTypeByResourceType(cwg2.getResourceType());
            if (sFInventoryConstants$InventoryType == null) {
                nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): InvType is null for RT " + cwg2.getResourceType());
                assert (false);
                return;
            }
            cef cef2 = new cef();
            cef2.aac(sFInventoryConstants$InventoryType);
            cef2.setGUID(this.MessageDelegator.kbu());
            cwe cwe2 = new cwe(cwg2);
            cwe2.setGUID(this.MessageDelegator.kbu());
            cwe2.setObjectType(115);
            cwe2.bhn(SFResourceConstants.utj);
            cwe2.hag().setGUID(this.MessageDelegator.kbu());
            cwe2.hag().aab(cef2);
            cef2.aac(ceoArray);
            this.MessageDelegator.aaa(cwe2);
            cwg2.aaa(cwe2);
        }
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, ark ark2) {
        this.aab(sFPhysicalObject, ark2);
        arm arm2 = new arm(this, sFPhysicalObject);
        if (ark2.bxe() > 0.0f) {
            arm2.gfe = (double)ark2.bxe() + this.MessageDelegator.fcs().TotalTime;
            this.gef.aaa(arm2.gfe, arm2);
        }
        if (SFResourceConstants.bto(sFPhysicalObject.getResourceType())) {
            arm2.gff = this.MessageDelegator.fcs().TotalTime;
            this.geg.aaa(arm2.gff, arm2);
            arm2.gfg = this.MessageDelegator.fcs().TotalTime;
            this.geh.aaa(arm2.gfg, arm2);
        } else if (arm2.gfe > 0.0) {
            arm2.gff = this.MessageDelegator.fcs().TotalTime;
            this.geg.aaa(arm2.gff, arm2);
        }
        this.gei.put(sFPhysicalObject, arm2);
    }

    private void aab(SFPhysicalObject sFPhysicalObject, ark ark2) {
        if (ark2.bxf() <= 0) {
            return;
        }
        if (sFPhysicalObject == null) {
            assert (false);
            return;
        }
        if (sFPhysicalObject.gdz() == null) {
            assert (false);
            return;
        }
        if (sFPhysicalObject.gdz().gaw() == null) {
            assert (false);
            return;
        }
        assert (!this.gek.containsKey(this.gen));
        this.gek.put(this.gen, sFPhysicalObject);
        enm enm2 = (enm)this.MessageDelegator.aap(22785, this.getGUID(), this.ged.bxm().getGUID());
        enm2.Position = sFPhysicalObject.gdz().gav();
        enm2.gnq = ark2.bxg();
        enm2.ResourceType = ark2.bxf();
        enm2.gnr = false;
        enm2.nhn = this.gen++;
        this.ged.bxm().receiveMessage(enm2);
    }

    private void aaa(enr enr2) {
        if (enr2.ago == 3) {
            return;
        }
        if (enr2.ago != 2) {
            nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleAnnotationResponseMessage() Failed in adding annotation. Responsetype: " + enr2.ago);
            assert (false);
            return;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.gek.remove(enr2.hqo());
        assert (enr2.dsi != null);
        assert (enr2.dsi.length == 1);
        assert (sFPhysicalObject != null);
        if (enr2.dsi == null || enr2.dsi.length != 1) {
            nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleAnnotationResponseMessage() Annotations fucked up");
            return;
        }
        bgw bgw2 = enr2.dsi[0];
        if (sFPhysicalObject == null) {
            this.aaa(bgw2);
            return;
        }
        if (!this.gei.containsKey(sFPhysicalObject)) {
            this.aaa(bgw2);
            return;
        }
        this.gej.put(sFPhysicalObject, bgw2);
    }

    private void aaa(bgw bgw2) {
        assert (bgw2 != null);
        if (bgw2 == null) {
            return;
        }
        enq enq2 = (enq)this.MessageDelegator.aap(22786, this.getGUID(), this.ged.bxm().getGUID());
        enq2.afrk = bgw2.ID;
        this.ged.bxm().receiveMessage(enq2);
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        arm arm2 = (arm)this.gei.remove(sFPhysicalObject);
        if (arm2 == null) {
            nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleDeadObject() Could not find this PO: " + String.valueOf(sFPhysicalObject));
            assert (false);
            return;
        }
        this.aaa(arm2);
        boolean bl = true;
        if (sFPhysicalObject instanceof cwd) {
            bgw bgw2 = (bgw)this.gej.remove(sFPhysicalObject);
            if (bgw2 != null) {
                this.aaa(bgw2);
            }
            if (SFResourceConstants.bto(sFPhysicalObject.getResourceType())) {
                Object object;
                Object object2;
                cwg cwg2 = (cwg)sFPhysicalObject;
                cxj cxj2 = cwg2.hkj();
                if (cxj2 != null && (object2 = (cec)cxj2.hag().fgb()) != null && (object = ((cec)object2).fqh()) != null && ((ceo[])object).length > 0) {
                    int n = SFResourceConstants.btq(sFPhysicalObject.getResourceType());
                    assert (n != -1);
                    this.aaa(n, sFPhysicalObject.gdz().gav(), sFPhysicalObject.gdz().gax(), null, this.ges);
                    this.ger.put(this.ges, object);
                    ++this.ges;
                    bl = false;
                }
                this.aaa(sFPhysicalObject, bl);
                object2 = cwg2.gvz().acx(352);
                if (object2 != null && object2 instanceof afu) {
                    object = (afu)object2;
                    float f = ((afu)object).aom();
                    if (f <= 0.0f) {
                        this.ged.aaa(sFPhysicalObject, sFPhysicalObject.gwl().exz(), bl);
                    } else {
                        this.ged.aab(sFPhysicalObject, bl);
                    }
                }
            }
            return;
        }
        if (SFGamelogicInfo.sby().adz(sFPhysicalObject.getResourceType(), SFResourceConstants.uly)) {
            bgw bgw3 = (bgw)this.gej.remove(sFPhysicalObject);
            if (bgw3 != null) {
                this.aaa(bgw3);
            }
            this.aaa(arm2.gfd, true);
            this.ged.aaa(sFPhysicalObject, sFPhysicalObject.gwl().exz(), true);
            return;
        }
        this.ged.aaa(sFPhysicalObject, sFPhysicalObject.gwl().exz(), bl);
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, boolean bl) {
        if (sFPhysicalObject == null) {
            assert (false);
            return;
        }
        ark ark2 = (ark)SFGamelogicInfo.scl().get(sFPhysicalObject.getResourceType());
        if (ark2 != null && ark2.bxh() > 0 && bl) {
            sFPhysicalObject.bhq(ark2.bxh());
        }
        if (sFPhysicalObject instanceof cru) {
            this.ahw(sFPhysicalObject.getGUID());
        } else if (sFPhysicalObject instanceof cvk) {
            this.ahv(sFPhysicalObject.getGUID());
        } else if (sFPhysicalObject instanceof cwg) {
            this.aam(sFPhysicalObject.getGUID(), sFPhysicalObject.getResourceType());
        } else {
            nhv.aav(5, "SFDeployablePhysicalObjectManager", "removeObject() Unknown objectype: " + sFPhysicalObject.getClass().getSimpleName());
            assert (false);
        }
        bgw bgw2 = (bgw)this.gej.remove(sFPhysicalObject);
        if (bgw2 != null) {
            this.aaa(bgw2);
        }
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        cwg cwg2;
        if (!this.gei.containsKey(sFPhysicalObject)) {
            nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleFloatAttributeChanged() Does not contain this object: " + sFPhysicalObject.gwa());
            assert (false);
            return;
        }
        if (afu2.getType() != 352) {
            return;
        }
        if (sFPhysicalObject instanceof cwg && (cwg2 = (cwg)sFPhysicalObject).hkx() + 0.5 < this.MessageDelegator.fcs().TotalTime) {
            cwg2.aeu(this.MessageDelegator.fcs().TotalTime);
            nlg nlg2 = SFResourceConstants.bru(sFPhysicalObject.getResourceType());
            nmc nmc2 = sFPhysicalObject.gdz() != null && sFPhysicalObject.gdz().gaw() != null ? new nmc(SFDarkfallConfig.ajk(sFPhysicalObject.gdz().gaw())) : new nmc("Unknown");
            nmc nmc3 = new nmc(Integer.toString((int)afu2.aom()));
            this.ged.bxm().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_HEALTH_CHANGED, nlg2, nmc2, nmc3);
        }
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        switch (sFMessageBase.kor()) {
            case 1046: {
                if (!(cgf2 instanceof SFPhysicalObject)) {
                    nhv.aav(0, "SFDeployablePhysicalObjectManager", "acceptMessage() not a physicalobject!");
                    assert (false);
                    return false;
                }
                SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)cgf2;
                if (!SFGamelogicInfo.sby().adz(sFPhysicalObject.getResourceType(), SFResourceConstants.vga)) {
                    assert (false);
                    return false;
                }
                this.aaa((gdo)sFMessageBase, sFPhysicalObject);
                return true;
            }
        }
        return false;
    }

    private void aaa(gdo gdo2, SFPhysicalObject sFPhysicalObject) {
        if (this.gel.containsKey(sFPhysicalObject)) {
            return;
        }
        this.gel.put(sFPhysicalObject, gdo2);
        this.gem.put(this.geo, sFPhysicalObject);
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), gdo2.mvx);
        ery2.blt(this.geo);
        this.MessageDelegator.abd(ery2);
        ++this.geo;
    }

    private void aaa(erz erz2) {
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.gem.remove(erz2.hqo());
        assert (sFPhysicalObject != null);
        if (sFPhysicalObject == null) {
            return;
        }
        gdo gdo2 = (gdo)this.gel.remove(sFPhysicalObject);
        assert (gdo2 != null);
        if (gdo2 == null) {
            return;
        }
        if (!this.gei.containsKey(sFPhysicalObject)) {
            return;
        }
        nmc nmc2 = new nmc(erz2.avw() + " " + erz2.avy());
        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_USE_FLAGS_AREA_PLAYER_FOUND_FLAG, sFPhysicalObject.gdz().gav(), nmc2, this.ged.bxm().awa());
        this.ged.bxm().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_USE_FLAGS_PERSONAL_PLAYER_FOUND_FLAG, nmc2);
        arm arm2 = (arm)this.gei.remove(sFPhysicalObject);
        if (arm2 == null) {
            nhv.aav(5, "SFDeployablePhysicalObjectManager", "handleDeadObject() Could not find this PO: " + String.valueOf(sFPhysicalObject));
            assert (false);
            return;
        }
        this.aaa(arm2);
        this.gei.remove(sFPhysicalObject);
        this.aaa(sFPhysicalObject, true);
        this.ged.aaf(sFPhysicalObject.getResourceType(), sFPhysicalObject.gdz().gav());
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFVector3 sFVector3, nlg ... nlgArray) {
        eud eud2 = (eud)this.MessageDelegator.aap(2347, this.getGUID(), net.bozb);
        eud2.aaf(sFChatConstants$ChatNotificationType);
        eud2.agbe = nlgArray;
        eud2.agbk = sFVector3;
        eud2.SphereRadius = 200.0f;
        this.MessageDelegator.abd(eud2);
    }
}

