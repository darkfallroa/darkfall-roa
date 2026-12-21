// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class bxt
extends bvy {
    private final int npt = 5;
    private final int npu = 6;
    private final int npv = 7;
    private final int npw = 8;
    private final int npx = 9;
    private final int cjog = 11;
    private final int chlo = 10;
    private fow npy = null;
    private SFPhysicalObject npz = null;
    private int TargetResourceType;
    private boolean nqa = false;
    private boolean nqb = false;
    private int nqc = 0;
    private int nqd = -1;
    private SFGUID nqe = null;
    private int nqf = -1;
    private gol nqg;
    private SFVector3 nqh = null;
    private erz nqj = null;
    private SFAlignmentInteractionType nqk = SFAlignmentInteractionType.NONE;

    public bxt() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.USE_OBJECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFUseObjectFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9240) {
            nhv.aav(5, "SFUseObjectFO", "doFunction() Message is not a SFFunctionUseObjectMessage: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.npy = (fow)foo2;
        boolean bl = true;
        SFObject sFObject = this.apq(foo2.TargetObjectGUID);
        if (sFObject == null) {
            nhv.aav(5, "SFUseObjectFO", "doFunction() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            bl = false;
        } else if (!(sFObject instanceof SFPhysicalObject)) {
            nhv.aav(5, "SFUseObjectFO", "doFunction() TargetObject is of unknown type: " + sFObject.getClass().getName());
            bl = false;
        }
        if (!bl) {
            if (foo2.lbw()) {
                this.apt(this.npy.SourceObjectGUID);
            }
            this.fdb();
            return;
        }
        this.npz = (SFPhysicalObject)sFObject;
        int n2 = this.npz.getResourceType();
        if (this.npy.TargetResourceType > 0) {
            n2 = this.npy.TargetResourceType;
        }
        this.aza(n2);
        if (this.nqb) {
            this.apt(this.npy.SourceObjectGUID);
        }
        if (this.nqa) {
            this.fdb();
        }
    }

    private void feo() {
        this.fep();
        this.fdb();
    }

    private void fep() {
        this.apt(this.npy.SourceObjectGUID);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18180: {
                this.aab((ffd)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 6153: {
                this.aaa((gom)sFMessageBase);
                break;
            }
            case 7982: {
                this.aab((fxa)sFMessageBase);
                break;
            }
            case 13885: {
                this.aaa((fdm)sFMessageBase);
                break;
            }
            case 13891: {
                this.aaa((fcy)sFMessageBase);
                break;
            }
            case 13903: {
                this.aaa((ezx)sFMessageBase);
                break;
            }
            case 23045: {
                this.aaa((glj)sFMessageBase);
                break;
            }
            case 37122: {
                this.aaa((qvi)sFMessageBase);
                break;
            }
            case 24581: {
                this.aaa((hbe)sFMessageBase);
                break;
            }
            case 23047: {
                this.aaa((glo)sFMessageBase);
                break;
            }
            case 25861: {
                this.aaa((fzz)sFMessageBase);
                break;
            }
            case 23312: {
                this.aaa((elz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aac(int n, int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        switch (n2) {
            case 13890: {
                nhv.aav(5, "SFUseObjectFO", "handleSendingErrorMessage() Clan bank was not found.");
                this.fdb();
                break;
            }
            case 13884: {
                nhv.aav(5, "SFUseObjectFO", "handleSendingErrorMessage() Clan workstation was not found.");
                this.fdb();
                break;
            }
            case 24580: {
                nhv.aav(0, "SFUseObjectFO", "handleSendingErrorMessage() Teleporter was not found");
                this.fdb();
                break;
            }
            case 37121: {
                nhv.aav(0, "SFUseObjectFO", "handleSendingErrorMessage() Beneath the Roots manager was not found");
                this.fdb();
                break;
            }
            default: {
                nhv.aav(5, "SFUseObjectFO", "handleSendingErrorMessage() Unhandled notification of failed message: " + n2);
                super.aac(n, n2, sFGUID, sFGUID2);
            }
        }
    }

    private void aza(int n) {
        assert (this.npy != null);
        assert (this.npz != null);
        this.nqc = n;
        boolean bl = false;
        if (n == SFResourceConstants.cjgr) {
            gol gol2 = (gol)this.MessageDelegator.aap(6152, this.GUID, net.cjmc);
            gol2.avf(true);
            gol2.dcl = this.npy.dcl;
            gol2.SourceObjectGUID = this.npy.SourceObjectGUID;
            gol2.ajmt = this.npz.getGUID();
            gol2.ajmu = n;
            this.MessageDelegator.abd(gol2);
            this.nqb = true;
            this.nqa = false;
        } else if (ResourceTree.adz(n, SFResourceConstants.utj)) {
            this.aaa(this.npy.SourceObjectGUID, SFSessionConstants$BankTypes.PERSONAL_BANK_STATIC, this.npy.TargetPosition);
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            gms gms2 = (gms)this.MessageDelegator.aap(10253, this.GUID, sFGUID);
            gms2.bai(this.npy.hjm);
            gms2.baj(n);
            this.MessageDelegator.abd(gms2);
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.uuo) || ResourceTree.adz(n, SFResourceConstants.vaf)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            this.abg(this.npz.getGUID(), sFGUID);
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.uxj) || ResourceTree.adz(n, SFResourceConstants.uzo)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            this.abe(this.npz.getGUID(), sFGUID);
            this.nqb = true;
            this.nqa = false;
        } else if (ResourceTree.adz(n, SFResourceConstants.vds)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            this.abh(this.npz.getGUID(), sFGUID);
            this.nqb = true;
            this.nqa = false;
        } else if (ResourceTree.adz(n, SFResourceConstants.umm)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            this.abh(this.npz.getGUID(), sFGUID);
            this.nqb = true;
            this.nqa = false;
        } else if (n == SFResourceConstants.utl) {
            this.feq();
            this.nqb = true;
            this.nqa = true;
        } else if (SFResourceConstants.efd(n)) {
            this.nqf = n;
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            this.abe(this.npz.getGUID(), sFGUID);
            this.nqb = true;
            this.nqa = false;
        } else if (n == SFResourceConstants.uuc || n == SFResourceConstants.uzp) {
            this.nqf = n;
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            this.abe(this.npz.getGUID(), sFGUID);
            this.nqb = true;
            this.nqa = false;
        } else if (ResourceTree.adz(n, SFResourceConstants.vdt)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            gsb gsb2 = (gsb)this.MessageDelegator.aap(26121, this.getGUID(), sFGUID);
            gsb2.ResourceType = this.npz.getResourceType();
            gsb2.ajta = this.npz.getGUID();
            this.MessageDelegator.abd(gsb2);
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.vfy)) {
            SFGUID sFGUID = net.bmt(this.npy.SourceObjectGUID);
            this.aay(sFGUID, 5);
            this.nqb = true;
            this.nqa = false;
        } else if (ResourceTree.adz(n, SFResourceConstants.urw)) {
            Object object;
            SFGUID sFGUID = net.bmt(this.npy.SourceObjectGUID);
            if (this.npy.xoi && this.npz instanceof crj) {
                object = (crj)this.npz;
                if (((crj)object).bod() != null) {
                    qsn qsn2 = (qsn)this.MessageDelegator.aap(18765, this.GUID, sFGUID);
                    qsn2.chlz = ((crj)object).bod();
                    this.MessageDelegator.abd(qsn2);
                    this.nqb = true;
                    this.nqa = true;
                    return;
                }
                nhv.aav(4, "SFUseObjectFO", "checkTargetResourceType() Faction stone " + String.valueOf(this.npz.getGUID()) + " has no city GUID -- cannot open the holding window.");
            }
            object = (epi)this.MessageDelegator.aap(17423, this.GUID, sFGUID);
            ((epi)object).jmw = this.npz.getGUID();
            this.MessageDelegator.abd((SFMessageBase)object);
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.ukc)) {
            if (this.npy.xoi) {
                gol gol3 = (gol)this.MessageDelegator.aap(6152, this.GUID, this.npy.TargetObjectGUID);
                gol3.dcl = this.npy.dcl;
                gol3.SourceObjectGUID = this.npy.SourceObjectGUID;
                gol3.ajmt = this.npy.njt;
                gol3.ajmu = n;
                this.MessageDelegator.abd(gol3);
                this.nqb = true;
                this.nqa = false;
                return;
            }
            if (this.npz instanceof cxj) {
                cxj cxj2 = (cxj)this.npz;
                if (this.npy.SourceObjectGUID == null || cxj2.gdz() == null || cxj2.gdz().gav() == null) {
                    this.nqb = true;
                    this.nqa = true;
                    return;
                }
                afw afw2 = this.npz.gvx().adk(2512);
                if (afw2 != null && afw2.aoo() != null) {
                    this.nqe = afw2.aoo();
                    SFGUID sFGUID = net.bmt(this.npy.hjk);
                    if (sFGUID != null && sFGUID.getObjectSpaceGUID() != this.nqe.getObjectSpaceGUID() && !this.aab(cxj2)) {
                        SFAlignmentInteractionType sFAlignmentInteractionType;
                        nhv.acv("SFUseObjectFO", "checkTargetResourceType() SourceObject does not own the corpse, checking for permissions.");
                        cxf cxf2 = (cxf)cxj2;
                        SFAlignmentInteractionType sFAlignmentInteractionType2 = sFAlignmentInteractionType = SFResourceConstants.buq(cxf2.hnk()) ? SFAlignmentInteractionType.PLAYER_GRAVE_USE : SFAlignmentInteractionType.MONSTER_GRAVE_USE;
                        if (this.bqu(this.nqe)) {
                            this.nqk = sFAlignmentInteractionType;
                            this.aay(sFGUID, 10);
                            this.nqb = true;
                            this.nqa = false;
                            return;
                        }
                        if (sFAlignmentInteractionType == SFAlignmentInteractionType.PLAYER_GRAVE_USE && this.aaa(cxj2)) {
                            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You cannot loot this corpse with your current PVP settings."));
                            this.nqb = true;
                            this.nqa = true;
                            return;
                        }
                        this.aaa(sFAlignmentInteractionType, sFGUID);
                        this.nqb = true;
                        this.nqa = false;
                        return;
                    }
                }
                if (this.npy.SourceObjectGUID == null || cxj2 == null || cxj2.gdz() == null || cxj2.gdz().gav() == null) {
                    this.nqb = true;
                    this.nqa = true;
                    return;
                }
                this.aaa(this.npy.SourceObjectGUID, cxj2.getGUID(), cxj2.gdz().gav());
            }
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.uce)) {
            if (this.npz instanceof cxj) {
                cxj cxj3 = (cxj)this.npz;
                afw afw3 = this.npz.gvx().adk(2512);
                if (afw3 != null && afw3.aoo() != null) {
                    this.nqe = afw3.aoo();
                    SFGUID sFGUID = net.bmt(this.npy.hjk);
                    if (sFGUID != null && sFGUID.getObjectSpaceGUID() != this.nqe.getObjectSpaceGUID() && !this.aab(cxj3)) {
                        SFAlignmentInteractionType sFAlignmentInteractionType;
                        nhv.acv("SFUseObjectFO", "checkTargetResourceType() SourceObject does not own the corpse, checking for permissions.");
                        cxf cxf3 = (cxf)cxj3;
                        SFAlignmentInteractionType sFAlignmentInteractionType3 = sFAlignmentInteractionType = SFResourceConstants.buq(cxf3.hnk()) ? SFAlignmentInteractionType.PLAYER_GRAVE_USE : SFAlignmentInteractionType.MONSTER_GRAVE_USE;
                        if (this.bqu(this.nqe)) {
                            this.nqk = sFAlignmentInteractionType;
                            this.aay(sFGUID, 10);
                            this.nqb = true;
                            this.nqa = false;
                            return;
                        }
                        if (sFAlignmentInteractionType == SFAlignmentInteractionType.PLAYER_GRAVE_USE && this.aaa(cxj3)) {
                            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You cannot loot this corpse with your current PVP settings."));
                            this.nqb = true;
                            this.nqa = true;
                            return;
                        }
                        this.aaa(sFAlignmentInteractionType, sFGUID);
                        this.nqb = true;
                        this.nqa = false;
                        return;
                    }
                }
                if (this.npy.SourceObjectGUID == null || cxj3 == null || cxj3.gdz() == null || cxj3.gdz().gav() == null) {
                    this.nqb = true;
                    this.nqa = true;
                    return;
                }
                this.aaa(this.npy.SourceObjectGUID, cxj3.getGUID(), cxj3.gdz().gav());
            }
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.uco)) {
            this.azb(n);
        } else if (ResourceTree.adz(n, SFResourceConstants.uto)) {
            assert (this.npz instanceof cyj);
            cyj cyj2 = (cyj)this.npz;
            if (cyj2.htn() || cyj2.ayo(this.npy.SourceObjectGUID)) {
                this.aaa(this.npy.SourceObjectGUID, 2, this.npz.getGUID(), n);
                this.nqb = false;
            } else {
                this.nqb = true;
            }
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.utv)) {
            if (this.npz instanceof cyj) {
                cyj cyj3 = (cyj)this.npz;
                if (cyj3.htn() || cyj3.ayo(this.npy.SourceObjectGUID)) {
                    this.aaa(this.npy.SourceObjectGUID, 4, this.npz.getGUID(), n);
                    this.nqb = false;
                } else {
                    this.nqb = true;
                }
            } else {
                nhv.aav(5, "SFUseObjectFO", "checkTargetResourceType() This is not an instance of gun: " + String.valueOf(this.npz));
                this.nqb = true;
            }
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.utw)) {
            this.azc(n);
        } else if (ResourceTree.adz(n, SFResourceConstants.ufd)) {
            if (this.npz instanceof czb) {
                if (this.npz.gdz() != null) {
                    assert (this.npz.gdz() != null);
                    czb czb2 = (czb)this.npz;
                    boolean bl2 = czb2.hvf().fgf();
                    this.aaa(this.npy.SourceObjectGUID, czb2.getGUID(), czb2.gdz().gav(), bl2);
                }
            } else {
                nhv.aav(5, "SFUseObjectFO", "checkTargetResourceType() Not an instanceof SFVendorObjectServer: " + String.valueOf(this.npz));
            }
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.uub)) {
            if (this.npz instanceof cyg) {
                cyg cyg2 = (cyg)this.npz;
                if (cyg2.htl() != null && cyg2.htl().equals(this.npy.SourceObjectGUID)) {
                    this.aaa(this.npy.SourceObjectGUID, 1, cyg2.getGUID(), n);
                    this.nqb = false;
                } else {
                    this.nqb = true;
                }
            } else {
                nhv.aav(5, "SFUseObjectFO", "checkTargetResourceType() TargetObject not instanceof SFBoatServer: " + String.valueOf(this.npz));
                this.nqb = true;
            }
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.ulx)) {
            this.azh(n);
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.uyb) || ResourceTree.adz(n, SFResourceConstants.vag)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            this.abf(this.npz.getGUID(), sFGUID);
            this.nqb = true;
            this.nqa = false;
        } else if (ResourceTree.adz(n, SFResourceConstants.utq)) {
            this.azd(n);
        } else if (ResourceTree.adz(n, SFResourceConstants.ujz)) {
            this.fer();
        } else if (ResourceTree.adz(n, SFResourceConstants.ujv)) {
            gol gol4 = (gol)this.MessageDelegator.aap(6152, this.GUID, net.bozo);
            gol4.dcl = this.npy.dcl;
            gol4.SourceObjectGUID = this.npy.SourceObjectGUID;
            boolean bl3 = ResourceTree.adz(n, SFResourceConstants.ujw) || ResourceTree.adz(n, SFResourceConstants.ujx);
            SFGUID sFGUID = gol4.ajmt = bl3 ? this.npy.TargetObjectGUID : this.npy.njt;
            if (ResourceTree.adz(n, SFResourceConstants.ukc) || n == SFResourceConstants.ucq) {
                gol4.bfa(this.npy.TargetObjectGUID);
            }
            gol4.ajmu = n;
            this.nqd = n;
            this.MessageDelegator.abd(gol4);
            this.nqb = true;
            this.nqa = false;
        } else if (rqh.cnh(ResourceTree.dww(n))) {
            this.nqb = true;
            this.nqa = true;
        } else if (this.epe(n)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            this.aay(sFGUID, 11);
            this.nqb = true;
            this.nqa = false;
        } else if (ResourceTree.adz(n, SFResourceConstants.vbt)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            gms gms3 = (gms)this.MessageDelegator.aap(10253, this.GUID, sFGUID);
            gms3.bai(this.npy.hjm);
            gms3.baj(n);
            this.MessageDelegator.abd(gms3);
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.vgg)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            fcv fcv2 = (fcv)this.MessageDelegator.aap(13917, this.getGUID(), sFGUID);
            fcv2.mvx = sFGUID;
            fcv2.agsd = this.npy.TargetObjectGUID;
            this.MessageDelegator.abd(fcv2);
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.vgk) || ResourceTree.adz(n, SFResourceConstants.vgl) || ResourceTree.adz(n, SFResourceConstants.vgm)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            hcr hcr2 = (hcr)this.MessageDelegator.aap(25606, this.getGUID(), sFGUID);
            hcr2.ywm = this.npy.TargetObjectGUID;
            hcr2.ResourceType = n;
            this.MessageDelegator.abd(hcr2);
            this.nqb = true;
            this.nqa = true;
        } else if (SFResourceConstants.bvk(n) || SFResourceConstants.bvl(n)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            ezw ezw2 = (ezw)this.MessageDelegator.aap(13902, this.GUID, this.npz.getGUID());
            ezw2.acom = true;
            ezw2.mvx = sFGUID;
            this.MessageDelegator.abd(ezw2);
            this.nqb = true;
            this.nqa = true;
        } else if (this.azg(n)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            fqv fqv2 = (fqv)this.MessageDelegator.aap(23822, this.GUID, sFGUID);
            fqv2.acko = this.npz.getGUID();
            this.MessageDelegator.abd(fqv2);
            this.nqb = true;
            this.nqa = true;
        } else if (SFResourceConstants.bte(n)) {
            SFGUID sFGUID = new SFGUID(this.npy.dcl, net.bpew.getObjectSpaceGUID(), net.bpew.getObjectGUID());
            SFGUID sFGUID2 = net.bmt(this.npy.hjk);
            hbb hbb2 = (hbb)this.MessageDelegator.aap(24582, this.GUID, sFGUID);
            hbb2.mvx = sFGUID2;
            hbb2.akfn = this.npy.TargetObjectGUID;
            hbb2.dqd = this.npy.SourceObjectGUID;
            this.MessageDelegator.abd(hbb2);
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.vfo)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            hbu hbu2 = (hbu)this.MessageDelegator.aap(27142, this.getGUID(), this.npz.getGUID());
            hbu2.mvx = sFGUID;
            this.MessageDelegator.abd(hbu2);
            this.nqb = true;
            this.nqa = true;
        } else if (ResourceTree.adz(n, SFResourceConstants.vga)) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            gdo gdo2 = (gdo)this.MessageDelegator.aap(1046, this.getGUID(), this.npz.getGUID());
            gdo2.mvx = sFGUID;
            this.MessageDelegator.abd(gdo2);
            this.nqb = true;
            this.nqa = true;
        } else if (SFResourceConstants.bsy(n)) {
            int[] nArray = this.aze(n);
            if (nArray == null || nArray.length == 0) {
                this.nqb = true;
                this.nqa = true;
                return;
            }
            for (int n2 : nArray) {
                if (n2 == -1) {
                    this.nqb = true;
                    this.nqa = true;
                    return;
                }
                this.azf(n2);
                this.nqb = true;
                this.nqa = true;
            }
        } else {
            this.nqb = true;
            this.nqa = true;
        }
    }

    private void azb(int n) {
        if (!(this.npz instanceof cyp)) {
            nhv.acy("SFUseObjectFO", "startUsingMount() This is not instance of SFMount: " + String.valueOf(this.npz));
            this.feo();
        }
        cyp cyp2 = (cyp)this.npz;
        SFGUID sFGUID = cyp2.hnn();
        SFGUID sFGUID2 = net.bmt(this.npy.hjk);
        if (sFGUID != null && !sFGUID.equals(sFGUID2) && this.abd(cyp2)) {
            this.feo();
            return;
        }
        if (cyp2.htn()) {
            this.TargetResourceType = n;
            SFGUID sFGUID3 = net.bmt(this.npy.hjk);
            this.aay(sFGUID3, 7);
            this.feu();
        } else if (cyp2.ayo(this.npy.SourceObjectGUID)) {
            if (cyp2.hah().goy().goa() || cyp2.hah().goy().god()) {
                nhv.acy("SFUseObjectFO", "checkTargetResourceType() Mount is not grounded");
                this.feo();
            } else if (cyp2.hah().goy().goc()) {
                if (!cyp2.hah().goy().goi()) {
                    this.aaa(this.npy.SourceObjectGUID, 3, this.npz.getGUID(), n);
                    this.fdb();
                } else {
                    this.feo();
                }
            } else {
                SFVector3 sFVector3 = cyp2.gdz().gav();
                SFVector3 sFVector32 = new SFVector3((double)sFVector3.x, (double)sFVector3.y + 0.25, (double)sFVector3.z);
                this.aab(sFVector32, new SFVector3(0.0f, -1.0f, 0.0f), 1.35f);
                this.fep();
            }
        } else {
            this.feo();
        }
    }

    private void azc(int n) {
        if (!(this.npz instanceof cys)) {
            nhv.acy("SFUseObjectFO", "startUsingSteeringWheel() Not instanceof SFOwnedPhysicalObject: " + String.valueOf(this.npz));
            this.feo();
            return;
        }
        cys cys2 = (cys)this.npz;
        if (cys2.htz() == null) {
            nhv.aav(5, "SFUseObjectFO", "checkTargetResourceType() Ownerobject in steeringwheel is null.");
            this.feo();
            return;
        }
        if (!(cys2.htz() instanceof cyg)) {
            nhv.aav(5, "SFUseObjectFO", "checkTargetResourceType() OwnerObject in steeringwheel is not a boat.");
            this.feo();
            return;
        }
        cyg cyg2 = (cyg)cys2.htz();
        if (cyg2.htn() || cyg2.ayo(this.npy.SourceObjectGUID)) {
            this.TargetResourceType = n;
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            this.aay(sFGUID, 8);
            return;
        }
        this.feo();
    }

    private void azd(int n) {
        if (this.npz instanceof SFGunTank) {
            SFGunTank sFGunTank = (SFGunTank)this.npz;
            if (sFGunTank.htn() || sFGunTank.ayo(this.npy.SourceObjectGUID)) {
                this.TargetResourceType = n;
                SFGUID sFGUID = net.bmt(this.npy.hjk);
                this.aay(sFGUID, 9);
                this.feu();
                return;
            }
            this.nqb = true;
        } else {
            nhv.aav(5, "SFUseObjectFO", "checkTargetResourceType() This is not an instance of land vehicle.");
            this.nqb = true;
        }
        this.nqa = true;
    }

    private void aab(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sFVector32);
        mhp2.setLength(f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        cyp cyp2;
        if (mrn2.ResourceTypes == null) {
            nhv.aav(5, "SFUseObjectFO", "handleLineContainmentResponse() Resource types are null");
            this.fdb();
            return;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            nhv.aav(5, "SFUseObjectFO", "handleLineContainmentResponse() Resource types length is 0");
            this.fdb();
            return;
        }
        if (this.npz instanceof cyp && (cyp2 = (cyp)this.npz).hah().goy().god()) {
            this.fdb();
            return;
        }
        int n = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (!SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.ulk) && !SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.ulj) && !SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.uni) && !SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.ukp) && !SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.utx) && !SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.uyy)) continue;
            n = i;
            break;
        }
        if (n < 0) {
            this.fdb();
            return;
        }
        this.aaa(this.npy.SourceObjectGUID, 3, this.npz.getGUID(), this.nqc);
        this.fdb();
    }

    private int[] aze(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree.adz(n, SFResourceConstants.vbx) || sFListItemTree.adz(n, SFResourceConstants.vbw) || sFListItemTree.adz(n, SFResourceConstants.uyd) || sFListItemTree.adz(n, SFResourceConstants.uye) || sFListItemTree.adz(n, SFResourceConstants.uyf) || sFListItemTree.adz(n, SFResourceConstants.uyg) || sFListItemTree.adz(n, SFResourceConstants.uyh) || sFListItemTree.adz(n, SFResourceConstants.uyi) || sFListItemTree.adz(n, SFResourceConstants.uyj) || sFListItemTree.adz(n, SFResourceConstants.uzy) || sFListItemTree.adz(n, SFResourceConstants.uzs) || sFListItemTree.adz(n, SFResourceConstants.uzt) || sFListItemTree.adz(n, SFResourceConstants.uzu) || sFListItemTree.adz(n, SFResourceConstants.uzv) || sFListItemTree.adz(n, SFResourceConstants.uzw) || sFListItemTree.adz(n, SFResourceConstants.uzx) || SFResourceConstants.bqu(n) || sFListItemTree.adz(n, SFResourceConstants.uyj) || SFResourceConstants.bqu(n) || SFResourceConstants.bqv(n) && !SFResourceConstants.bqw(n)) {
            return new int[]{SFResourceConstants.uqt};
        }
        if (sFListItemTree.adz(n, SFResourceConstants.vbu) || sFListItemTree.adz(n, SFResourceConstants.uyc) || sFListItemTree.adz(n, SFResourceConstants.uzr) || sFListItemTree.adz(n, SFResourceConstants.vdp) || sFListItemTree.adz(n, SFResourceConstants.vdp)) {
            return new int[]{SFResourceConstants.ura};
        }
        if (sFListItemTree.adz(n, SFResourceConstants.vby) || sFListItemTree.adz(n, SFResourceConstants.uyk) || sFListItemTree.adz(n, SFResourceConstants.uyl) || sFListItemTree.adz(n, SFResourceConstants.uym) || sFListItemTree.adz(n, SFResourceConstants.uyn) || sFListItemTree.adz(n, SFResourceConstants.uyo) || sFListItemTree.adz(n, SFResourceConstants.uyp) || sFListItemTree.adz(n, SFResourceConstants.vdq) || SFResourceConstants.bqw(n) || sFListItemTree.adz(n, SFResourceConstants.uyp) || sFListItemTree.adz(n, SFResourceConstants.uzz) || sFListItemTree.adz(n, SFResourceConstants.vaa) || sFListItemTree.adz(n, SFResourceConstants.vab) || sFListItemTree.adz(n, SFResourceConstants.vac) || sFListItemTree.adz(n, SFResourceConstants.vad) || sFListItemTree.adz(n, SFResourceConstants.vae) || sFListItemTree.adz(n, SFResourceConstants.vdq)) {
            return new int[]{SFResourceConstants.url};
        }
        return new int[0];
    }

    private void azf(int n) {
        if (n == -1) {
            return;
        }
        SFGUID sFGUID = net.bmt(this.npy.hjk);
        fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.getGUID(), sFGUID);
        fwo2.ResourceType = n;
        fwo2.rjq = 8;
        this.MessageDelegator.abd(fwo2);
    }

    private boolean azg(int n) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.vdg);
    }

    private void azh(int n) {
        assert (n > 0);
        assert (this.npy.njt != null);
        assert (this.npy.TargetPosition != null);
        if (n == SFResourceConstants.ukh || n == SFResourceConstants.uxy || n == SFResourceConstants.vez || n == SFResourceConstants.vah) {
            gkc gkc2 = (gkc)this.MessageDelegator.aap(4868, this.GUID, this.npy.SourceObjectGUID);
            gkc2.vqx = SFSkillConstants.wdp;
            gkc2.vqy = this.npy.njt;
            gkc2.hdd = this.npy.TargetPosition;
            this.MessageDelegator.abd(gkc2);
        } else {
            int[] nArray = dhc.bwf(n);
            if (nArray == null || nArray.length == 0) {
                nhv.aav(5, "SFUseObjectFO", "checkWorkstation() No crafting skilltypes found for resource '" + ResourceTree.dww(n) + "'");
                this.fdb();
                return;
            }
            gkb gkb2 = (gkb)this.MessageDelegator.aap(4867, this.GUID, this.npy.SourceObjectGUID);
            gkb2.vqp = true;
            gkb2.vqq = nArray;
            gkb2.vqr = new int[0];
            gkb2.vkw = n;
            gkb2.vqs = this.npy.njt;
            gkb2.vqt = this.npy.TargetObjectGUID;
            gkb2.hdd = this.npy.TargetPosition;
            this.MessageDelegator.abd(gkb2);
        }
    }

    private void feq() {
        gkd gkd2 = (gkd)this.MessageDelegator.aap(4881, this.GUID, this.npy.SourceObjectGUID);
        gkd2.vre = this.npy.TargetPosition;
        this.MessageDelegator.abd(gkd2);
    }

    private void aaa(fcy fcy2) {
        assert (this.npy != null);
        assert (this.npz != null);
        if (this.nqf != -1) {
            this.aab(fcy2);
            return;
        }
        if (fcy2.agly) {
            nhv.acv("SFUseObjectFO", "handleClanStructureAccessResponse() Access was granted.");
            this.aaa(this.npy.SourceObjectGUID, SFSessionConstants$BankTypes.PERSONAL_BANK_DYNAMIC, this.npy.TargetPosition);
        } else {
            nhv.acv("SFUseObjectFO", "handleClanStructureAccessResponse() Access was denied.");
            if (fcy2.kwn()) {
                this.aan(fcy2.kwo(), fcy2.agsh);
            } else if (fcy2.agsf) {
                this.aan(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_BANK_ACCESS_DENIED, new nlg[0]);
            } else {
                this.aan(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_BANK_DISABLED, new nlg[0]);
            }
        }
        this.fdb();
    }

    private void aab(fcy fcy2) {
        int n = this.nqf;
        if (!fcy2.agly) {
            if (fcy2.kwn()) {
                this.aan(fcy2.kwo(), fcy2.agsh);
            }
            return;
        }
        if (n == SFResourceConstants.uuc || n == SFResourceConstants.uzp) {
            this.feq();
            this.fdb();
        } else if (SFResourceConstants.efd(n)) {
            pzs pzs2 = (pzs)this.MessageDelegator.aap(18758, this.GUID, this.npz.getGUID());
            pzs2.dbz = net.bmt(this.npy.hjk);
            this.MessageDelegator.abd(pzs2);
            this.fdb();
        } else {
            nhv.acz("SFUseObjectFO", String.format("handleNonBankClanStructureAccessResponse: Unhandled resource type [%d]", n));
            this.fdb();
        }
    }

    private void aan(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.npy.SourceObjectGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(ezx ezx2) {
        this.fdb();
    }

    private void aaa(fdm fdm2) {
        assert (this.npy != null);
        if (fdm2.agly) {
            this.azh(this.npz.getResourceType());
        }
        this.fdb();
    }

    private void aaa(fzz fzz2) {
        assert (this.npy != null);
        assert (this.npz != null);
        int n = fzz2.aiqe;
        SFSessionConstants$BankTypes sFSessionConstants$BankTypes = SFSessionConstants$BankTypes.getBankTypeByResourceType(n);
        if (fzz2.agly) {
            if (sFSessionConstants$BankTypes.equals((Object)SFSessionConstants$BankTypes.PLAYER_HOUSE_BANK)) {
                this.aaa(this.npy.SourceObjectGUID, SFSessionConstants$BankTypes.PERSONAL_BANK_DYNAMIC, this.npy.TargetPosition);
                this.fdb();
                return;
            }
            gjz gjz2 = (gjz)this.MessageDelegator.aap(4865, this.GUID, this.npy.SourceObjectGUID);
            gjz2.ajgc = sFSessionConstants$BankTypes.ordinal();
            gjz2.odh = fzz2.odh;
            gjz2.vpu = this.npy.TargetPosition;
            gjz2.vpz = fzz2.aej();
            if (sFSessionConstants$BankTypes.isShipStrongBoxBank()) {
                gjz2.vqa = fzz2.vqa;
            }
            this.MessageDelegator.abd(gjz2);
        } else {
            nly nly2 = new nly("");
            String string = SFResourceConstants.brt(n);
            if (string != null) {
                nly2 = new nly(string);
            }
            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_ACCESS_DENIED, nly2);
        }
        this.fdb();
    }

    private void aab(ffd ffd2) {
        if (ffd2.ahcs == null) {
            nhv.aav(5, "SFUseObjectFO", "handleConfirmationResponse() ConfirmationResponse is null?!");
            return;
        }
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            switch (ffd2.ahcs.aft) {
                case 1: {
                    SFGUID sFGUID = net.bmt(this.npy.hjk);
                    esy esy2 = (esy)this.MessageDelegator.aap(12842, this.GUID, sFGUID);
                    esy2.afzo = 2;
                    this.MessageDelegator.abd(esy2);
                    break;
                }
                default: {
                    nhv.aav(5, "SFUseObject", "handleConfirmationResponse() unhandled confirmation response messageTag " + ffd2.hqo());
                }
            }
        }
        this.fdb();
    }

    private void fer() {
        SFGUID sFGUID = net.bmt(this.npy.hjk);
        this.aay(sFGUID, 6);
        this.nqb = true;
        this.nqa = false;
    }

    private void fes() {
        if (this.nqj == null) {
            nhv.aav(5, "SFUseObjectFO", "checkAndPickUpObelisk() RequestorInfoMessage is Null!! Failing here.");
            this.fdb();
            return;
        }
        if (this.nqj.bxw()) {
            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CARRYING_OBELISK, null);
            this.fdb();
            return;
        }
        int n = this.npz.getResourceType();
        gol gol2 = (gol)this.MessageDelegator.aap(6152, this.GUID, net.bozo);
        gol2.dcl = this.npy.dcl;
        gol2.SourceObjectGUID = this.npy.SourceObjectGUID;
        gol2.ajmt = this.npy.TargetObjectGUID;
        gol2.ajmu = n;
        this.MessageDelegator.abd(gol2);
        this.nqg = gol2;
    }

    private boolean epe(int n) {
        return ResourceTree.adz(n, SFResourceConstants.ulh) || ResourceTree.adz(n, SFResourceConstants.vfk) || ResourceTree.adz(n, SFResourceConstants.vfl);
    }

    private void vtr() {
        if (this.nqj == null) {
            nhv.aav(5, "SFUseObjectFO", "checkIfCarryingObeliskAndContinuePortalUse() RequestorInfoMessage is Null!! Failing here.");
            this.fdb();
            return;
        }
        if (this.nqj.bxw()) {
            nhv.acx("SFUseObjectFO", "checkIfCarryingObeliskAndContinuePortalUse() Player is carrying an obelisk!");
            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CARRYING_OBELISK, null);
            this.fdb();
            return;
        }
        this.vts();
    }

    private void vts() {
        int n = this.nqc;
        if (ResourceTree.adz(n, SFResourceConstants.ulh)) {
            qvg qvg2;
            qvb qvb2 = qvb.vqo();
            qvg qvg3 = qvg2 = qvb2 != null ? qvb2.brp(this.npz.getGUID()) : null;
            if (qvg2 != null || n == SFResourceConstants.cjgs) {
                SFGUID sFGUID = net.bmt(this.npy.hjk);
                qvh qvh2 = (qvh)this.MessageDelegator.aap(37121, this.GUID, net.cjmc);
                qvh2.avf(true);
                qvh2.dqd = this.npy.hjk;
                qvh2.mvx = sFGUID;
                qvh2.cjgi = this.npz.getGUID();
                this.MessageDelegator.abd(qvh2);
            } else if (this.ume()) {
                this.umf();
                this.fdb();
            } else {
                gli gli2 = (gli)this.MessageDelegator.aap(23044, this.GUID, this.npz.getGUID());
                gli2.avf(true);
                gli2.SourceObjectGUID = this.npy.SourceObjectGUID;
                this.MessageDelegator.abd(gli2);
            }
        } else if (ResourceTree.adz(n, SFResourceConstants.vfk)) {
            SFGUID sFGUID;
            hbd hbd2 = (hbd)this.MessageDelegator.aap(24580, this.GUID, this.npz.getGUID());
            hbd2.acom = true;
            hbd2.mvx = sFGUID = net.bmt(this.npy.hjk);
            hbd2.SourceObjectGUID = this.npy.SourceObjectGUID;
            this.MessageDelegator.abd(hbd2);
        } else if (ResourceTree.adz(n, SFResourceConstants.vfl)) {
            SFGUID sFGUID;
            hbd hbd3 = (hbd)this.MessageDelegator.aap(24580, this.GUID, this.npz.getGUID());
            hbd3.acom = true;
            hbd3.mvx = sFGUID = net.bmt(this.npy.hjk);
            hbd3.SourceObjectGUID = this.npy.SourceObjectGUID;
            this.MessageDelegator.abd(hbd3);
        } else {
            nhv.aav(5, "SFUseObjectFO", "continuePortalUse() resource is no longer a portal family: " + n);
            this.fdb();
        }
    }

    private void aaa(erz erz2) {
        if (erz2.hqo() == 10) {
            this.nqj = erz2;
            this.aaj(erz2);
            return;
        }
        if (erz2.hqo() == 5) {
            this.nqj = erz2;
            this.ffc();
            this.nqh = erz2.getPosition();
            return;
        }
        if (erz2.hqo() == 6) {
            this.nqj = erz2;
            this.fes();
            this.nqh = erz2.getPosition();
            return;
        }
        if (erz2.hqo() == 7) {
            this.nqj = erz2;
            this.fet();
            return;
        }
        if (erz2.hqo() == 8) {
            this.nqj = erz2;
            this.fey();
            return;
        }
        if (erz2.hqo() == 9) {
            this.nqj = erz2;
            this.ffb();
            return;
        }
        if (erz2.hqo() == 11) {
            this.nqj = erz2;
            this.vtr();
            return;
        }
        this.fdb();
    }

    private void fet() {
        boolean bl;
        if (this.nqj == null) {
            nhv.aav(5, "SFUseObjectFO", "checkIfCarryingObeliskAndUseMount() RequestorInfoMessage is Null!! Failing here.");
            this.feo();
            return;
        }
        if (this.nqj.bxw()) {
            nhv.acx("SFUseObjectFO", "checkIfCarryingObeliskAndUseMount() Player is carrying an obelisk!");
            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CARRYING_OBELISK, null);
            this.feo();
            return;
        }
        SFGUID sFGUID = net.bmt(this.npy.hjk);
        this.feu();
        boolean bl2 = bl = this.nqe != null && !this.nqe.equals(sFGUID);
        if (!bl || this.wvn()) {
            this.fev();
            return;
        }
        this.aaa(SFAlignmentInteractionType.MOUNT_USE, sFGUID);
    }

    private void feu() {
        afw afw2;
        if (this.nqe != null) {
            nhv.acz("SFUseObjectFO", "setObjectOwnerGUID: GUID was not previously null!!");
        }
        if ((afw2 = this.npz.gvx().adk(2512)) == null) {
            return;
        }
        if (afw2.aoo() == null) {
            return;
        }
        this.nqe = afw2.aoo();
        nhv.brk("(post) owner: " + this.nqe.toOutString() + "self: " + net.bmt(this.npy.hjk).toOutString());
    }

    private void fev() {
        this.aaa(this.npy.SourceObjectGUID, 3, this.npz.getGUID(), this.TargetResourceType);
        this.fdb();
    }

    private boolean bqu(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        int n = sFGUID.getObjectSpaceGUID();
        return n < 50000 || n >= 0x100000;
    }

    private void aaj(erz erz2) {
        boolean bl;
        SFGUID sFGUID = erz2.azj();
        boolean bl2 = bl = sFGUID != null && this.nqe != null && sFGUID.getObjectSpaceGUID() == this.nqe.getObjectSpaceGUID();
        if (bl) {
            if (this.nqk == SFAlignmentInteractionType.PLAYER_GRAVE_USE) {
                this.few();
            } else {
                this.fex();
            }
            return;
        }
        this.aaa(this.nqk, net.bmt(this.npy.hjk));
    }

    private void aaa(SFAlignmentInteractionType sFAlignmentInteractionType, SFGUID sFGUID) {
        this.nqk = sFAlignmentInteractionType;
        this.MessageDelegator.abd(this.aqd(sFGUID));
    }

    private boolean ume() {
        SFVector3 sFVector3;
        SFVector3 sFVector32 = sFVector3 = this.npz.gdz() != null ? this.npz.gdz().gav() : null;
        if (sFVector3 == null) {
            sFVector3 = this.npy.TargetPosition;
        }
        if (sFVector3 == null) {
            return false;
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        return SFDarkfallConstants.byx(string);
    }

    private void umf() {
        if (this.npy.hjk == null) {
            nhv.aav(5, "SFUseObjectFO", "sendTutorialIslandExitRequest() No CauseObjectGUID - cannot resolve the requester's PSO.");
            return;
        }
        SFGUID sFGUID = net.bmt(this.npy.hjk);
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.GUID, sFGUID);
        gmk2.csm(1);
        gmk2.csn(21039);
        gmk2.bij(this.GUID);
        gmk2.bik(this.GUID);
        this.MessageDelegator.abd(gmk2);
    }

    private boolean abd(SFPhysicalObject sFPhysicalObject) {
        if (sFPhysicalObject == null || sFPhysicalObject.gdz() == null || sFPhysicalObject.gdz().gaw() == null) {
            return false;
        }
        return SFDarkfallConstants.ayl(SFDarkfallConfig.ajj(sFPhysicalObject.gdz().gaw()));
    }

    private boolean aaa(cxj cxj2) {
        if (cxj2 == null || cxj2.gdz() == null || cxj2.gdz().gav() == null) {
            return false;
        }
        String string = SFDarkfallConfig.ajj(cxj2.gdz().gav());
        return SFDarkfallConstants.ayl(string);
    }

    private boolean aab(cxj cxj2) {
        if (cxj2 == null || cxj2.gdz() == null || cxj2.gdz().gav() == null) {
            return false;
        }
        if (this.aaa(cxj2)) {
            return false;
        }
        if (cxj2 instanceof cxf && ((cxf)cxj2).xbo()) {
            nhv.acv("SFUseObjectFO", "isGraveOpenToAll() Owner died lawless or rogue, skipping the ownership check.");
            return true;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(cxj2.gdz().gav());
        if (!SFDarkfallAlignmentRules.aab(this.npy.afnz, sFGamelogicInfo$TileRating)) {
            return false;
        }
        nhv.acv("SFUseObjectFO", "isGraveOpenToAll() Grave in a lawless area, skipping the ownership check.");
        return true;
    }

    private boolean wvn() {
        if (this.npz == null || this.npz.gdz() == null || this.npz.gdz().gav() == null) {
            return false;
        }
        if (this.abd(this.npz)) {
            return false;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(this.npz.gdz().gav());
        if (!SFDarkfallAlignmentRules.aaa(this.npy.afnz, sFGamelogicInfo$TileRating)) {
            return false;
        }
        nhv.acv("SFUseObjectFO", "isVehicleOpenToAll() Vehicle in a lawless area, skipping the ownership check.");
        return true;
    }

    private ely aqd(SFGUID sFGUID) {
        ely ely2 = (ely)this.MessageDelegator.aap(23311, this.getGUID(), net.bpcj);
        ely2.afnx = sFGUID;
        ely2.afny = this.nqe;
        ely2.ana = this.nqk.ordinal();
        ely2.afnz = this.npy.afnz;
        return ely2;
    }

    private void aaa(elz elz2) {
        boolean bl = elz2.afob;
        switch (this.nqk) {
            case MOUNT_USE: {
                if (bl) {
                    this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_CANNOT_USE_OTHER_PLAYERS_ATTACHABLE_PEACEFUL_STANCE, new nly("mount"));
                    this.feo();
                    return;
                }
                this.fev();
                break;
            }
            case WARHULK_USE: {
                if (bl) {
                    this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_CANNOT_USE_OTHER_PLAYERS_ATTACHABLE_PEACEFUL_STANCE, new nly("warhulk"));
                    this.feo();
                    return;
                }
                this.ffa();
                break;
            }
            case BOAT_USE: {
                if (bl) {
                    this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_CANNOT_USE_OTHER_PLAYERS_ATTACHABLE_PEACEFUL_STANCE, new nly("ship or raft"));
                    this.feo();
                    return;
                }
                this.fez();
                break;
            }
            case PLAYER_GRAVE_USE: {
                if (bl) {
                    this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You cannot loot this corpse with your current PVP settings."));
                    this.fdb();
                    return;
                }
                this.few();
                break;
            }
            case MONSTER_GRAVE_USE: {
                if (bl) {
                    this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You cannot loot this corpse with your current PVP settings."));
                    this.fdb();
                    return;
                }
                this.fex();
                break;
            }
            default: {
                nhv.acz("SFUseObjectFO", "handleAlignmentObjectIllegalEventCheckResponseMessage: Unhandled tag " + this.nqk.name());
                this.fdb();
            }
        }
    }

    private void few() {
        cxj cxj2 = (cxj)this.npz;
        if (this.npy.SourceObjectGUID == null || cxj2 == null || cxj2.gdz() == null || cxj2.gdz().gav() == null) {
            this.fdb();
            return;
        }
        this.aaa(this.npy.SourceObjectGUID, cxj2.getGUID(), cxj2.gdz().gav());
        this.fdb();
    }

    private void fex() {
        cxj cxj2 = (cxj)this.npz;
        if (this.npy.SourceObjectGUID == null || cxj2 == null || cxj2.gdz() == null || cxj2.gdz().gav() == null) {
            this.fdb();
            return;
        }
        this.aaa(this.npy.SourceObjectGUID, cxj2.getGUID(), cxj2.gdz().gav());
        this.fdb();
    }

    private void fey() {
        boolean bl;
        if (this.nqj == null) {
            nhv.aav(5, "SFUseObjectFO", "checkIfCarryingObeliskAndUseSteeringWheel() RequestorInfoMessage is Null!! Failing here.");
            this.feo();
            return;
        }
        if (this.nqj.bxw()) {
            nhv.acx("SFUseObjectFO", "checkIfCarryingObeliskAndUseSteeringWheel() Player is carrying an obelisk!");
            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CARRYING_OBELISK, null);
            this.feo();
            return;
        }
        SFGUID sFGUID = net.bmt(this.npy.hjk);
        this.feu();
        boolean bl2 = bl = this.nqe != null && !this.nqe.equals(sFGUID);
        if (!bl || this.wvn()) {
            this.fez();
            return;
        }
        this.aaa(SFAlignmentInteractionType.BOAT_USE, sFGUID);
    }

    private void fez() {
        cys cys2 = (cys)this.npz;
        cyg cyg2 = (cyg)cys2.htz();
        this.aaa(this.npy.SourceObjectGUID, 1, cyg2.getGUID(), this.TargetResourceType);
        this.fdb();
    }

    private void ffa() {
        this.aaa(this.npy.SourceObjectGUID, 6, this.npz.getGUID(), this.nqc);
        this.fdb();
    }

    private void ffb() {
        boolean bl;
        if (this.nqj == null) {
            nhv.aav(5, "SFUseObjectFO", "checkIfCarryingObeliskAndUseWarhulk() RequestorInfoMessage is Null!! Failing here.");
            this.feo();
            return;
        }
        if (this.nqj.bxw()) {
            nhv.acx("SFUseObjectFO", "checkIfCarryingObeliskAndUseWarhulk() Player is carrying an obelisk!");
            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CARRYING_OBELISK, null);
            this.feo();
            return;
        }
        SFGUID sFGUID = net.bmt(this.npy.hjk);
        this.feu();
        boolean bl2 = bl = this.nqe != null && !this.nqe.equals(sFGUID);
        if (!bl || this.wvn()) {
            this.ffa();
            return;
        }
        this.aaa(SFAlignmentInteractionType.WARHULK_USE, sFGUID);
    }

    private void ffc() {
        if (this.nqj == null) {
            nhv.aav(5, "SFUseObjectFO", "checkAndPickUpObelisk() RequestorInfoMessage is Null!! Failing here.");
            this.fdb();
            return;
        }
        if (this.nqj.bxw()) {
            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CARRYING_OBELISK, null);
            this.fdb();
            return;
        }
        cxj cxj2 = (cxj)this.npz;
        if (this.npy.SourceObjectGUID == null || cxj2 == null || cxj2.gdz() == null || cxj2.gdz().gav() == null) {
            nhv.aav(5, "SFUseObjectFO", "checkAndPickUpObelisk() Something was unexpectedly null, failing!");
            this.fdb();
        }
        gol gol2 = (gol)this.MessageDelegator.aap(6152, this.GUID, net.bozo);
        gol2.dcl = this.npy.dcl;
        gol2.SourceObjectGUID = this.npy.SourceObjectGUID;
        gol2.ajmt = this.npy.njt;
        gol2.ajmu = this.nqc;
        gol2.bfa(this.npy.TargetObjectGUID);
        this.MessageDelegator.abd(gol2);
        this.fdb();
    }

    private void wvo() {
        if (this.nqd <= 0 || this.npy.hjk == null || this.npy.hjm <= 0) {
            return;
        }
        SFGUID sFGUID = net.bmt(this.npy.hjk);
        gms gms2 = (gms)this.MessageDelegator.aap(10253, this.GUID, sFGUID);
        gms2.bai(this.npy.hjm);
        gms2.baj(this.nqd);
        this.MessageDelegator.abd(gms2);
    }

    private void aaa(gom gom2) {
        assert (this.npy != null);
        if (gom2.nra == null) {
            this.fdb();
            return;
        }
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.npy.SourceObjectGUID;
        fnr2.TargetObjectGUID = this.npy.SourceObjectGUID;
        fnr2.nra = gom2.nra;
        fnr2.ahuw = true;
        this.MessageDelegator.abd(fnr2);
        this.aab(fnr2.nra);
        this.wvo();
        this.fdb();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < gom2.nra.length; ++i) {
            int n = gom2.nra[i].ResourceType;
            int n2 = gom2.nra[i].gjm;
            if (stringBuilder.length() == 0) {
                stringBuilder.append(n).append(":").append(n2);
                continue;
            }
            stringBuilder.append(",").append(n).append(":").append(n2);
        }
        nkl nkl2 = SFGamelogicInfo.ajt(this.npy.TargetPosition);
        String string = "Unknown";
        if (this.nqd > 0) {
            string = SFResourceConstants.bru(this.nqd).fjh();
        }
        String string2 = "INSERT INTO chest_key_log (`GameID`,`WorldID`,`CharacterID`,`Position`,`TileID`,`ChestName`,`Items`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.npy.SourceObjectGUID.getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj(this.npy.TargetPosition.toString()) + "," + SFStatsDatabaseObject.aoj(nkl2.skg()) + "," + SFStatsDatabaseObject.aoj(string) + "," + SFStatsDatabaseObject.aoj(stringBuilder.toString()) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
        this.nqd = -1;
    }

    private void aab(ddr[] ddrArray) {
        gol gol2 = this.nqg;
        if (gol2 == null) {
            nhv.acz("SFUseObjectFO", "notifyObeliskSystemManagerIfGettingObelisk: Null open chest request");
            return;
        }
        int n = 3;
        ddr ddr2 = ddrArray[0];
        afm afm2 = this.aab(4065, ddrArray[0].caq);
        SFGUID sFGUID = ((afw)afm2).aoo();
        int n2 = SFGamelogicInfo.sby().arm(ddr2.getResourceName());
        gcs gcs2 = (gcs)this.MessageDelegator.aap(30722, this.GUID, net.bpau);
        gcs2.chy(n);
        SFGUID sFGUID2 = net.bmt(this.npy.hjk);
        gcs2.avr(sFGUID);
        gcs2.avt(sFGUID2);
        gcs2.aeg(this.nqh);
        gcs2.aai(n2);
        this.MessageDelegator.abd(gcs2);
    }

    private afm aab(int n, afm[] afmArray) {
        assert (n > 0);
        assert (afmArray != null);
        int n2 = afmArray.length;
        for (int i = 0; i < n2; ++i) {
            if (afmArray[i] == null || afmArray[i].getType() != n) continue;
            return afmArray[i];
        }
        return null;
    }

    private void aaa(glj glj2) {
        if (glj2.sat > 0) {
            fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.GUID, glj2.aej());
            fwz2.ResourceType = glj2.sat;
            fwz2.gjm = 1;
            this.MessageDelegator.abd(fwz2);
        } else if (glj2.sat < 0) {
            this.fdb();
        } else {
            gln gln2 = (gln)this.MessageDelegator.aap(23046, this.GUID, glj2.aej());
            this.MessageDelegator.abd(gln2);
        }
    }

    private void aaa(glo glo2) {
        if (glo2.aak == null) {
            nhv.aav(5, "SFUseObjectFO", "handlePortalSpawnPositionResponse() SpawnPosition is null.");
        } else {
            gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, this.npy.SourceObjectGUID);
            gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
            gxm2.Position = glo2.aak;
            gxm2.akbr = true;
            this.MessageDelegator.abd(gxm2);
        }
        this.fdb();
    }

    private void aaa(qvi qvi2) {
        Cloneable cloneable;
        String string;
        if (!qvi2.bsg() || qvi2.aak == null) {
            if (this.npy != null && this.npy.hjk != null) {
                this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, null);
            }
            this.fdb();
            return;
        }
        if (nju.cjmg && nju.cjmn != null && !nju.cjmn.trim().equals("") && this.npy != null && this.npy.hjk != null) {
            SFGUID sFGUID = net.bmt(this.npy.hjk);
            aiq aiq2 = (aiq)this.MessageDelegator.kbw().kbs().aad(sFGUID);
            if (aiq2 != null && aiq2.cey(nju.cjmn)) {
                nhv.aav(3, "SFUseObjectFO", "handleBeneathTheRootsEnterResponse() returning " + String.valueOf(this.npy.hjk) + " to " + nju.cjmn);
                this.fdb();
                return;
            }
            nhv.aav(3, "SFUseObjectFO", "handleBeneathTheRootsEnterResponse() leaving the return for " + String.valueOf(this.npy.hjk) + " to STATUS_EXITED on the PSO node (no local PSO here).");
            this.fdb();
            return;
        }
        String string2 = qvi2.cjid != null ? qvi2.cjid.trim() : "";
        String string3 = string = qvi2.cjie != null ? qvi2.cjie.trim() : "";
        if (string2.equals("") && nju.cjmm != null) {
            string2 = nju.cjmm.trim();
        }
        if (string.equals("")) {
            string = "sat-1";
        }
        if (!string2.equals("") && this.npy != null && this.npy.hjk != null) {
            cloneable = net.bmt(this.npy.hjk);
            aiq aiq3 = (aiq)this.MessageDelegator.kbw().kbs().aad((SFGUID)cloneable);
            if (aiq3 == null) {
                qvp qvp2 = (qvp)this.MessageDelegator.aap(37123, this.GUID, (SFGUID)cloneable);
                qvp2.dqd = cloneable;
                qvp2.cjiz = 10;
                qvp2.cjic = qvi2.cjic;
                qvp2.cjid = string2;
                qvp2.cjie = string;
                this.MessageDelegator.abd(qvp2);
                nhv.aav(3, "SFUseObjectFO", "handleBeneathTheRootsEnterResponse() PSO for " + String.valueOf(this.npy.hjk) + " is on another node - handed the transfer to it (slot " + qvi2.cjic + ", satellite " + string + " at " + string2 + ").");
                this.fdb();
                return;
            }
            boolean bl = aiq3.aaa(string2, string, "btr-" + qvi2.cjic, qvi2.cjic);
            if (bl) {
                qvj qvj2 = (qvj)this.MessageDelegator.aap(37124, this.GUID, net.cjmc);
                qvj2.dqd = cloneable;
                qvj2.cjic = qvi2.cjic;
                qvj2.cjik = 2;
                qvj2.cjil = false;
                this.MessageDelegator.abd(qvj2);
                nhv.aav(3, "SFUseObjectFO", "handleBeneathTheRootsEnterResponse() transferring " + String.valueOf(this.npy.hjk) + " to instance " + string + " at " + string2 + " slot " + qvi2.cjic + "; released the live arena slot");
                this.fdb();
                return;
            }
            nhv.aav(4, "SFUseObjectFO", "handleBeneathTheRootsEnterResponse() transfer refused for " + String.valueOf(this.npy.hjk) + " - falling back to the local arena.");
        }
        cloneable = (gxm)this.MessageDelegator.aap(11052, this.GUID, this.npy.SourceObjectGUID);
        ((gxm)cloneable).aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        ((gxm)cloneable).Position = qvi2.aak;
        ((gxm)cloneable).akbr = true;
        this.MessageDelegator.abd((SFMessageBase)cloneable);
        this.fdb();
    }

    private void aaa(hbe hbe2) {
        block12: {
            block11: {
                if (hbe2.agn == 4) break block11;
                switch (hbe2.agn) {
                    case 5: {
                        if (this.npy.hjk != null) {
                            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_NOT_A_TELEPORTER_ENTRANCE, null);
                            break;
                        }
                        break block12;
                    }
                    case 3: {
                        if (this.npy.hjk != null) {
                            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_TELEPORTER_DEAD, null);
                            break;
                        }
                        break block12;
                    }
                    case 1: {
                        if (this.npy.hjk != null) {
                            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_TELEPORTER_WAITING, null);
                            break;
                        }
                        break block12;
                    }
                    case 2: {
                        if (this.npy.hjk != null) {
                            this.aae(this.npy.hjk, SFChatConstants$ChatNotificationType.NOTIFICATION_TELEPORTER_TELEPORTER_NO_ACCESS, null);
                            break;
                        }
                        break block12;
                    }
                }
                break block12;
            }
            if (hbe2.akfv != null) {
                gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, this.npy.SourceObjectGUID);
                gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
                gxm2.Position = hbe2.akfv;
                this.MessageDelegator.abd(gxm2);
            }
        }
        this.fdb();
    }

    private void aab(fxa fxa2) {
        if (!fxa2.aikt) {
            this.fdb();
            return;
        }
        gln gln2 = (gln)this.MessageDelegator.aap(23046, this.GUID, this.npz.getGUID());
        this.MessageDelegator.abd(gln2);
    }

    private void abe(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        fcx fcx2 = (fcx)this.MessageDelegator.aap(13890, this.GUID, sFGUID);
        fcx2.acom = true;
        fcx2.dgh = sFGUID2;
        this.MessageDelegator.abd(fcx2);
    }

    private void abf(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        fdl fdl2 = (fdl)this.MessageDelegator.aap(13884, this.GUID, sFGUID);
        fdl2.avf(true);
        fdl2.esz = sFGUID;
        fdl2.dgh = sFGUID2;
        this.MessageDelegator.abd(fdl2);
    }

    private void aaa(SFGUID sFGUID, int n, SFGUID sFGUID2, int n2) {
        fmn fmn2 = (fmn)this.MessageDelegator.aap(16900, this.GUID, sFGUID);
        fmn2.dhz = n;
        fmn2.dhy = sFGUID2;
        fmn2.dia = n2;
        fmn2.rkv = (cys)this.npz;
        this.MessageDelegator.abd(fmn2);
    }

    private void abg(SFGUID sFGUID, SFGUID sFGUID2) {
        exg exg2 = (exg)this.MessageDelegator.aap(18753, this.GUID, sFGUID);
        exg2.avt(sFGUID2);
        this.MessageDelegator.abd(exg2);
    }

    private void abh(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        fzy fzy2 = (fzy)this.MessageDelegator.aap(25860, this.GUID, sFGUID);
        fzy2.acom = true;
        fzy2.mvx = sFGUID2;
        this.MessageDelegator.abd(fzy2);
    }

    private void aaa(SFGUID sFGUID, SFSessionConstants$BankTypes sFSessionConstants$BankTypes, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (sFSessionConstants$BankTypes != null);
        assert (sFVector3 != null);
        gjz gjz2 = (gjz)this.MessageDelegator.aap(4865, this.GUID, sFGUID);
        gjz2.ajgc = sFSessionConstants$BankTypes.ordinal();
        gjz2.vpu = sFVector3;
        this.MessageDelegator.abd(gjz2);
    }

    private void aay(SFGUID sFGUID, int n) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
        ery2.nhn = n;
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        gkg gkg2 = (gkg)this.MessageDelegator.aap(4870, this.GUID, sFGUID);
        gkg2.sjl = sFGUID2;
        gkg2.vsj = sFVector3;
        this.MessageDelegator.abd(gkg2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, boolean bl) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        gki gki2 = (gki)this.MessageDelegator.aap(4872, this.GUID, sFGUID);
        gki2.vtm = sFGUID2;
        gki2.gkx = sFVector3;
        gki2.vtn = bl;
        this.MessageDelegator.abd(gki2);
    }

    private void ade(SFVector3 sFVector3) {
        int n = SFSpecialEffectConstants.ago("se_bindstone_ack");
        if (n < 0) {
            nhv.aav(5, "SFUseObjectFO", "startSpecialEffectBinding() SpecialEffect 'se_bindstone_ack' is invalid.");
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.adm(sFVector3);
        this.MessageDelegator.abd(gsk2);
    }
}

