// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAttachHandler;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.SFTerritoryResourceType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestAttackerLossCondition;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestWagerDivision;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SettingID;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$ValidationResult;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.webgate.Filters$PoliticFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class cux
extends cuu
implements cdu {
    private bgz rqz = null;
    private csk ret = null;
    private cgt rra = null;
    private final cud rrb;
    private bsk rrc = null;
    private cdp rev = null;
    private cpx opn = null;
    private cve rrd = null;
    private cuk rre = null;
    private dgi rrf = null;
    private rlu cnyb = null;
    private aiq egl = null;
    private ajs rrg = null;
    private cva rrh = null;
    private cue rri = null;
    private ajh rrj = null;
    private qsy chut = null;
    private Map iwd = ner.rzk();
    private SFGUID rex = null;
    private boolean rey = false;
    private boolean rez = false;
    private SFGUID ckjp = null;
    private int ckjq = 0;
    private boolean cnyc = false;
    private final rfi cnyd = new rfi(new cuy(this));
    private final Map cnye = ner.rzk();
    private double rrk = 0.0;
    private static final Random rrl = new Random();
    private static final int rrm = -600;
    private int nhc = 1;
    private Map rrn = null;
    private cua rro = null;
    private Map rrp;
    private int rrq = 0;
    private SFPlayerAttachHandler rrr;
    private afu rrs = null;
    private bse rrt = null;
    private static final int rru = -2;
    private static final int rrv = -3;
    private static final int rrw = -4;
    private static final int rrx = -5;
    private boolean rry = false;
    private SFVector3 rrz = null;
    private float rsa = 0.0f;
    private SFVector3 rsb = null;
    private SFGUID rsc = null;
    private SFGUID ckqf = null;
    private int rsd = 0;
    private final Map rse = ner.rzk();
    private int rsf = 0;
    private int rsg = 0;
    private int rsh = 0;
    private Map rsi = null;
    private Map rsj = null;
    private Map rsk = null;
    private Map rsl = null;
    private Map rsm = null;
    private Map rsn = null;
    private Map rso = null;
    private Map rsp = null;
    private Map rsq = null;
    private Map rsr = null;
    private Map rss = null;
    private Map rst = null;
    private Map rsu = null;
    private Map rsv = null;
    private Map rsw = null;
    private Map rsx = null;
    private Map rsy = null;
    private Map rsz = null;
    private Map rta = null;
    private feg rtb = null;
    private Set rtc = null;
    private int rtd = 0;
    private Map rte = null;
    private Map rtf = null;
    private Map rtg = null;
    private Map rth = null;
    private Map rti = null;
    private Map rtj = null;
    private Map rtk = null;
    private Map rtl = null;
    private Map rtm = null;
    private Map rtn = null;
    private fdx rto = null;
    private fdx rtp = null;
    private gro rtq = null;
    private static final String cnyf = "upgrade_not_on_tutorial_island";

    public cue hgn() {
        return this.rri;
    }

    public cux() {
        super(true);
        this.rqz = new bgz();
        this.ret = new csk(this);
        this.rrb = new cud(this);
        this.rev = new cdp();
        this.opn = new cpx();
        this.rre = new cuk(this);
        this.rrh = new cva(this);
        this.rrd = new cve(this);
        this.rri = new cue(this);
    }

    public final bgz hgo() {
        return this.rqz;
    }

    @Override
    public final csk hao() {
        return this.ret;
    }

    public final cgt hgp() {
        return this.rra;
    }

    public final void aaa(cgt cgt2) {
        this.rra = cgt2;
    }

    @Override
    public final cso hap() {
        return this.rrb;
    }

    @Override
    public final bsh gwl() {
        return this.rrc;
    }

    @Override
    public final cdl hag() {
        return this.rev;
    }

    @Override
    public final void aab(cdl cdl2) {
        this.rev = (cdp)cdl2;
    }

    @Override
    public final cps hcb() {
        return this.opn;
    }

    @Override
    public final void aaa(cps cps2) {
        this.opn = (cpx)cps2;
    }

    public final cuk hgq() {
        return this.rre;
    }

    public final dgi hgr() {
        return this.rrf;
    }

    @Override
    protected void afc(dhf dhf2) {
        if (this.egl != null && dhf2 != null && dhc.eqr(dhf2.aod())) {
            this.egl.vzr();
        }
    }

    @Override
    public final aiq bes() {
        return this.egl;
    }

    public final void aag(aiq aiq2) {
        this.egl = aiq2;
    }

    @Override
    public final ajr has() {
        return this.rrg;
    }

    public final SFSessionObjectPlayer hgs() {
        if (!(this.rrg instanceof SFSessionObjectPlayer)) {
            nhv.aav(5, "SFPlayerObjectServer", "getSessionObjectPlayer() SessionObject is not a sessionobjectplayer for " + String.valueOf(this.GUID));
            return null;
        }
        return (SFSessionObjectPlayer)this.rrg;
    }

    @Override
    public final void aaa(ajr ajr2) {
        this.rrg = (ajs)ajr2;
    }

    @Override
    public final cva hai() {
        return this.rrh;
    }

    private boolean gtw() {
        if (this.opn == null) {
            return true;
        }
        return this.opn.gtw();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.ret != null) {
            this.ret.doTick(sFGameTime);
        }
        this.rrc.abe(sFGameTime);
        this.rev.doTick(sFGameTime);
        if (this.rrf != null && this.gwi() && this.gdz() != null) {
            this.rrf.doTick(sFGameTime);
        }
        if (this.cnyb == null) {
            this.cnyb = new rlu(this);
        }
        this.cnyb.doTick(sFGameTime);
        if (this.rrk > 0.0 && this.egl != null && this.rrk < sFGameTime.TotalTime) {
            this.rrk = 0.0;
            mac mac2 = (mac)this.MessageDelegator.aaq(282, this.getGUID(), net.aal(this.getGUID(), this.egl.axt(), this.egl.getGUID().getObjectSpaceGUID()));
            mac2.ahae = false;
            mac2.aftq = 1;
            mac2.biuo = null;
            this.MessageDelegator.aab(mac2);
        }
    }

    public void aaa(SFMessageBase sFMessageBase, amm amm2) {
        if (this.rrp == null) {
            this.rrp = ner.rzk();
        }
        ++this.rrq;
        this.rrp.put(this.rrq, sFMessageBase);
        ged ged2 = (ged)this.MessageDelegator.aap(26884, this.getGUID(), net.bozf);
        ged2.nhn = this.rrq;
        ged2.dpi = amm2;
        this.MessageDelegator.abc(ged2);
    }

    private final void aab(gee gee2) {
        switch (gee2.nhn) {
            case -2: {
                this.aac(gee2);
                break;
            }
            case -3: {
                this.aad(gee2);
                break;
            }
            case -4: {
                this.aae(gee2);
                break;
            }
            default: {
                SFMessageBase sFMessageBase = (SFMessageBase)this.rrp.remove(gee2.nhn);
                this.aaa(sFMessageBase, gee2.dpi, gee2.aiww);
            }
        }
    }

    public void heb() {
        if (this.rrb == null) {
            return;
        }
        this.rrb.heb();
    }

    public void wgw() {
        if (this.rrb == null) {
            return;
        }
        this.rrb.wgw();
    }

    @Override
    public void aah(SFActiveSkill sFActiveSkill) {
        super.aah(sFActiveSkill);
        this.rre.aaa((djq)sFActiveSkill);
        if (sFActiveSkill != null && this.bes() != null && this.bes().vin() != null) {
            this.bes().vin().fck(sFActiveSkill.aod());
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        if (rrl.nextDouble() >= 0.5) {
            this.rrk = this.MessageDelegator.fcs().TotalTime + rrl.nextDouble() * 3600.0 + 1800.0;
        }
        assert (this.rev.foq() == null);
        assert (this.rev.fgb().fmd() == null);
        if (ResourceTree.adz(this.getResourceType(), SFResourceConstants.ucl)) {
            this.ret.aeq(this.MessageDelegator.fcs().TotalTime);
            this.ret.adh(352, 416);
            this.ret.adh(384, 448);
            this.ret.adh(400, 464);
            if (this.gvx().acw(1504)) {
                this.ret.gzp();
            }
        }
        this.rqz.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rqz);
        if (this.egl != null) {
            this.rqz.aac(this.egl.ays());
        }
        this.aam(1035, this.GUID, this.rqz.getGUID());
        if (this.egl == null) {
            String string = this.gvx().adm(1328);
            this.rrc = new bsk(this, string);
        } else {
            this.rrc = new bsk(this, this.egl.awb());
        }
        this.rrc.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rrc);
        ((cdx)this.rev.fgb()).aab(this.opn);
        this.opn.setGUID(this.MessageDelegator.kbu());
        this.opn.aaa(this);
        this.MessageDelegator.aaa(this.opn);
        this.aam(1034, this.GUID, this.opn.getGUID());
        this.rev.aab(this);
        this.rev.setObjectType(118);
        this.MessageDelegator.aaa(this.rev);
        this.aam(1032, this.GUID, this.rev.getGUID());
        for (dhf dhf2 : this.rcs.itf().values()) {
            this.MessageDelegator.aaa(dhf2);
        }
        this.rrb.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rrb);
        if (this.egl != null) {
            this.rev.fgb().akt(true);
            this.rev.fgb().akv(true);
        }
        this.rrf = new dgi();
        this.rrf.setGUID(this.MessageDelegator.kbu());
        this.rrf.aaw(this);
        this.MessageDelegator.aaa(this.rrf);
        this.rre.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rre);
        this.rre.hfd();
        this.rro = new cua(this);
        this.rrd.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rrd);
        this.rri.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.rri);
        if (this.egl != null) {
            this.rrj = new ajh(this);
            this.rrj.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.rrj);
            this.chut = new qsy(this);
            this.chut.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.chut);
        }
    }

    public final boolean hgt() {
        return this.egl == null && SFResourceConstants.buk(this.getResourceType());
    }

    public void hgu() {
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            this.gvx().aaa(2, afm2);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 282: {
                this.aaa((mac)sFMiddlewareMessage);
                break;
            }
            case 260: {
                this.aaa((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                this.aab((lzy)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(mac mac2) {
        int n;
        if (!mac2.ahae || mac2.biuo == null || mac2.aftq != 1) {
            return;
        }
        try {
            n = Integer.parseInt(mac2.biuo);
        }
        catch (NumberFormatException numberFormatException) {
            n = -1;
        }
        if (n != this.egl.azx().ordinal()) {
            SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
            sFMiddlewareLogMessage.aol = 0;
            sFMiddlewareLogMessage.dfe = this.egl.getGUID().getObjectSpaceGUID();
            sFMiddlewareLogMessage.biur = "AL " + n + " " + this.egl.azx().ordinal();
            sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Account);
            sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Account_SuspiciousEvent);
            this.MessageDelegator.aab(sFMiddlewareLogMessage);
        }
    }

    private void aaa(SFMessageBase sFMessageBase, amm amm2, aml[] amlArray) {
        switch (sFMessageBase.kov()) {
            case 16640: {
                this.rro.aaa((fei)sFMessageBase, amm2, amlArray);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
            }
        }
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "receiveMessage() MessageDelegator is null.");
            return;
        }
        switch (sFMessageBase.kov()) {
            case 5120: 
            case 20480: {
                this.rrb.receiveMessage(sFMessageBase);
                return;
            }
            case 16896: {
                if (this.egl != null) {
                    this.egl.receiveMessage(sFMessageBase);
                }
                return;
            }
            case 4864: 
            case 18432: {
                this.rrf.receiveMessage(sFMessageBase);
                return;
            }
            case 22784: {
                this.rqz.receiveMessage(sFMessageBase);
                return;
            }
            case 34304: {
                if (this.rri != null) {
                    this.rri.receiveMessage(sFMessageBase);
                }
                return;
            }
        }
        switch (sFMessageBase.kor()) {
            case 10760: {
                this.aaa((eoh)sFMessageBase);
                break;
            }
            case 13966: {
                if (this.rrj == null) break;
                this.rrj.aaa((fdf)sFMessageBase);
                break;
            }
            case 1028: {
                if (((gde)sFMessageBase).nhn == this.egl.getGUID().getObjectSpaceGUID()) {
                    this.aab((gde)sFMessageBase);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            case 2305: 
            case 2313: 
            case 2315: {
                SFGUID sFGUID = net.acu(net.bpdb, this.rrg.asi().getNodeID());
                sFMessageBase.bfa(sFGUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 13062: {
                this.aab((gsl)sFMessageBase);
                break;
            }
            case 9222: {
                this.aaa((fox)sFMessageBase);
                break;
            }
            case 11010: {
                this.aaa((gyf)sFMessageBase);
                break;
            }
            case 11052: {
                if (this.rrg == null) {
                    return;
                }
                this.rrg.receiveMessage(sFMessageBase);
                break;
            }
            case 11062: {
                this.rrg.receiveMessage(sFMessageBase);
                break;
            }
            case 11048: {
                this.aaa((gzh)sFMessageBase);
                break;
            }
            case 11078: {
                this.aaa((gxx)sFMessageBase);
                break;
            }
            case 4354: {
                this.aaa((hbn)sFMessageBase);
                break;
            }
            case 4357: {
                this.aaa((hbt)sFMessageBase);
                break;
            }
            case 18734: {
                this.aaa((ews)sFMessageBase);
                break;
            }
            case 26632: {
                this.aaa((gbr)sFMessageBase);
                break;
            }
            case 26633: {
                this.aad((gbs)sFMessageBase);
                break;
            }
            case 26885: {
                this.aab((gee)sFMessageBase);
                break;
            }
            case 26888: {
                this.aaa((gem)sFMessageBase);
                break;
            }
            case 26889: {
                this.aaa((gek)sFMessageBase);
                break;
            }
            case 26634: 
            case 26635: 
            case 26636: {
                if (this.rrr == null) {
                    this.rrr = new SFPlayerAttachHandler(this);
                    this.rrr.setGUID(this.MessageDelegator.kbu());
                    this.MessageDelegator.aaa(this.rrr);
                }
                sFMessageBase.bfa(this.rrr.getGUID());
                this.MessageDelegator.abg(sFMessageBase);
                break;
            }
            case 8002: {
                if (this.rro == null) break;
                this.rro.aaa((fxs)sFMessageBase);
                break;
            }
            case 13826: {
                this.aab((fah)sFMessageBase);
                break;
            }
            case 18756: {
                this.aaa((exb)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 13846: {
                this.aab((fbe)sFMessageBase);
                break;
            }
            case 13844: {
                this.aab((fci)sFMessageBase);
                break;
            }
            case 18703: {
                this.aaa((ewm)sFMessageBase);
                break;
            }
            case 18721: {
                this.aaa((ewx)sFMessageBase);
                break;
            }
            case 11034: {
                this.aah((gxy)sFMessageBase);
                break;
            }
            case 18738: {
                this.aaa((ewq)sFMessageBase);
                break;
            }
            case 18719: {
                this.aab((evn)sFMessageBase);
                break;
            }
            case 24850: {
                this.aaa((fnf)sFMessageBase);
                break;
            }
            case 24846: {
                this.aaa((fnd)sFMessageBase);
                break;
            }
            case 8003: {
                this.aaa((fxf)sFMessageBase);
                break;
            }
            case 8004: {
                this.aab((fxg)sFMessageBase);
                break;
            }
            case 6171: {
                this.aab((qan)sFMessageBase);
                break;
            }
            case 18763: {
                this.aab((pzr)sFMessageBase);
                break;
            }
            case 34569: {
                this.aab((qaj)sFMessageBase);
                break;
            }
            case 9250: {
                this.rrd.receiveMessage(sFMessageBase);
                break;
            }
            case 2332: {
                etw etw2 = (etw)sFMessageBase;
                if (etw2.jth == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN.ordinal()) {
                    if (this.egl != null && this.egl.auz() != null) {
                        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.egl.auz());
                        euj2.aaf(etw2.ehp());
                        euj2.agbe = etw2.agbe;
                        euj2.agbe[etw2.agbe.length - 1] = new nmc(this.egl.awb());
                        this.MessageDelegator.abd(euj2);
                        break;
                    }
                    SFGUID sFGUID = net.aal(net.bpdb, sFMessageBase.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
                    euj euj3 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
                    euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_NO_CLAN);
                    this.MessageDelegator.abd(euj3);
                    break;
                }
                if (etw2.jth == SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal()) {
                    if (this.egl != null && this.egl.azj() != null) {
                        euj euj4 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.egl.azj());
                        euj4.aaf(etw2.ehp());
                        euj4.agbe = etw2.agbe;
                        euj4.agbe[etw2.agbe.length - 1] = new nmc(this.egl.awb());
                        this.MessageDelegator.abd(euj4);
                        break;
                    }
                    SFGUID sFGUID = net.aal(net.bpdb, sFMessageBase.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
                    euj euj5 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
                    euj5.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY);
                    this.MessageDelegator.abd(euj5);
                    break;
                }
                nhv.aav(5, "SFPlayerObjectServer", "receiveMessage() : CASE -> SFCHAT_GLOBAL_NOTIFICATION_MESSAGE :: Unhandled Notification Sub-Type Received! Sub-Type: " + etw2.jth);
                assert (false);
                break;
            }
            case 11115: {
                this.aaa((gzj)sFMessageBase);
                break;
            }
            case 16661: {
                this.aaa((fdx)sFMessageBase);
                break;
            }
            case 13936: {
                this.aaa((faq)sFMessageBase);
                break;
            }
            case 20010: {
                this.aaa((ffo)sFMessageBase);
                break;
            }
            case 20012: {
                this.aaa((fgg)sFMessageBase);
                break;
            }
            case 20014: {
                this.aaa((fhi)sFMessageBase);
                break;
            }
            case 20016: {
                this.aaa((ffg)sFMessageBase);
                break;
            }
            case 20019: {
                this.aaa((fgz)sFMessageBase);
                break;
            }
            case 20021: {
                this.aaa((fgx)sFMessageBase);
                break;
            }
            case 20023: {
                this.aaa((fgj)sFMessageBase);
                break;
            }
            case 24852: {
                this.aaa((fmp)sFMessageBase);
                break;
            }
            case 4633: {
                this.aaa((grm)sFMessageBase);
                break;
            }
            case 4635: {
                this.aaa((gro)sFMessageBase);
                break;
            }
            case 4636: {
                this.aaa((grp)sFMessageBase);
                break;
            }
            case 7976: {
                this.aaa((fwo)sFMessageBase);
                break;
            }
            case 11807: {
                this.aab((qwy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(exb exb2) {
        exa exa2 = (exa)this.rsr.remove(exb2.hqo());
        if (exa2 == null) {
            return;
        }
        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(exb2.kqb() ? "Ownership change successful" : "Ownership change failed"));
    }

    private void aab(qwy qwy2) {
        if (this.rev == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleRepairItemsExecuteMessage() InventoryManager is null.");
            return;
        }
        cdb cdb2 = this.rev.fgb();
        if (!(cdb2 instanceof cdx)) {
            nhv.aav(5, "SFPlayerObjectServer", "handleRepairItemsExecuteMessage() Inventory is not a SFInventoryPlayerServer.");
            return;
        }
        ((cdx)cdb2).aaa(qwy2);
    }

    private void aaa(fwo fwo2) {
        if (fwo2.rjq == 8) {
            this.bkb(fwo2.ResourceType);
        } else {
            super.receiveMessage(fwo2);
        }
    }

    private void aab(gsl gsl2) {
        SFSpecialEffectConfig sFSpecialEffectConfig;
        nhv.aav(0, "SFPlayerObjectServer", "[GMSOUND] PO.handleGmSound() entry, type=" + (gsl2.ajth != null ? gsl2.ajth.SpecialEffectType : -999));
        if (gsl2.ajth == null) {
            nhv.aav(5, "SFPlayerObjectServer", "[GMSOUND] PO DROP: SpecialEffectConfig is null.");
            return;
        }
        if (this.egl == null || this.rrg == null) {
            nhv.aav(5, "SFPlayerObjectServer", "[GMSOUND] PO DROP: no session (PSO=" + (this.egl != null) + " SO=" + (this.rrg != null) + ").");
            return;
        }
        int n = this.egl.axt();
        SFGUID sFGUID = net.aal(net.bpfw, n, this.egl.getGUID().getObjectSpaceGUID());
        nhv.aav(0, "SFPlayerObjectServer", "[GMSOUND] PO ClientNodeID=" + n + " ClientEffectManagerGUID=" + String.valueOf(sFGUID));
        if (gsl2.ajth.SpecialEffectType == -1) {
            if (this.ckqf == null) {
                return;
            }
            gsl2.hjp = this.ckqf;
            this.ckqf = null;
            gsl2.bfa(sFGUID);
            this.MessageDelegator.abd(gsl2);
            return;
        }
        if (this.gdz() == null) {
            nhv.aav(5, "SFPlayerObjectServer", "[GMSOUND] PO DROP: no meshobject.");
            return;
        }
        if (this.ckqf != null) {
            sFSpecialEffectConfig = new SFSpecialEffectConfig();
            sFSpecialEffectConfig.SpecialEffectType = -1;
            sFSpecialEffectConfig.TargetObjectGUID = this.GUID;
            sFSpecialEffectConfig.TargetPosition = this.gdz().gav();
            gsl gsl3 = (gsl)this.MessageDelegator.aap(13062, this.GUID, sFGUID);
            gsl3.ajth = sFSpecialEffectConfig;
            gsl3.hjp = this.ckqf;
            this.MessageDelegator.abd(gsl3);
            this.ckqf = null;
        }
        gsl2.hjp = this.ckqf = this.MessageDelegator.azx(net.bowl);
        sFSpecialEffectConfig = gsl2.ajth;
        sFSpecialEffectConfig.ConfigType = 0;
        sFSpecialEffectConfig.StartTime = this.MessageDelegator.fcs().TotalTime;
        sFSpecialEffectConfig.TargetObjectGUID = this.MessageDelegator.azx(net.bowl);
        sFSpecialEffectConfig.TargetPosition = this.gdz().gav();
        gsl2.bfa(sFGUID);
        nhv.aav(0, "SFPlayerObjectServer", "[GMSOUND] PO SEND to client: effectGUID=" + String.valueOf(this.ckqf) + " type=" + sFSpecialEffectConfig.SpecialEffectType + " to=" + String.valueOf(gsl2.ess()));
        this.MessageDelegator.abd(gsl2);
    }

    private void bkb(int n) {
        int n2;
        cdx cdx2 = (cdx)this.hag().fgb();
        cdi cdi2 = cdx2.fpf();
        int n3 = SFResourceConstants.buh(n);
        if (cdi2 != null && ((n2 = cdi2.getResourceType()) == n || n2 == n3)) {
            this.fpw();
            return;
        }
        cdi cdi3 = null;
        if (n3 != -1) {
            cdi3 = cdx2.fmk().bci(n3);
        }
        if (cdi3 == null) {
            cdi3 = cdx2.fmk().bci(n);
        }
        if (cdi3 == null) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(SFResourceConstants.brt(n) + " not in your inventory"));
            return;
        }
        this.awx(cdi3.getGUID());
    }

    private void awx(SFGUID sFGUID) {
        SFGUID sFGUID2 = this.rev.getGUID();
        fvo fvo2 = (fvo)this.MessageDelegator.aap(7959, this.GUID, sFGUID2);
        fvo2.ili = sFGUID;
        this.MessageDelegator.abd(fvo2);
    }

    private void fpw() {
        cdx cdx2 = (cdx)this.hag().fgb();
        cdx2.fpw();
    }

    @Override
    public final void han() {
        this.rre.hfc().han();
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.rrb.xat();
        this.MessageDelegator.aoi(this.rrb.getGUID());
        this.MessageDelegator.aoi(this.rrc.getGUID());
        if (this.rqz != null) {
            this.MessageDelegator.aoi(this.rqz.getGUID());
        }
        if (this.rrf != null) {
            this.rrf.ikb();
            this.MessageDelegator.aoi(this.rrf.getGUID());
        }
        if (this.rev != null) {
            this.MessageDelegator.aoi(this.rev.getGUID());
        }
        if (this.opn != null) {
            this.MessageDelegator.aoi(this.opn.getGUID());
        }
        if (this.rre != null) {
            this.MessageDelegator.aoi(this.rre.getGUID());
        }
        if (this.rri != null) {
            this.MessageDelegator.aoi(this.rri.getGUID());
        }
        if (this.rrj != null) {
            this.MessageDelegator.aoi(this.rrj.getGUID());
        }
        if (this.chut != null) {
            this.MessageDelegator.aoi(this.chut.getGUID());
        }
    }

    @Override
    public final void aaa(int n, boolean bl, gdw gdw2) {
        SFSessionObjectPlayer sFSessionObjectPlayer;
        if ((n & 0x80) > 0 && this.egl != null && this.egl.auz() != null) {
            gdw2.esz = this.egl.auz();
        }
        if ((n & 0x200) > 0 && this.rrg != null && (sFSessionObjectPlayer = this.hgs()) != null && sFSessionObjectPlayer.bet() != null) {
            gdw2.odh = sFSessionObjectPlayer.bet().getGUID();
        }
        super.aaa(n, bl, gdw2);
    }

    private void aaa(fox fox2) {
        if (fox2.hqo() == -1) {
            nhv.aav(5, "SFPlayerObjectServer", "getInventoryItemDropPosition() MessageTag is invalid.");
            return;
        }
        if (fox2.acji == null) {
            nhv.aav(5, "SFPlayerObjectServer", "getInventoryItemDropPosition() TargetGUID is null.");
            return;
        }
        if (this.egl == null) {
            nhv.aav(5, "SFPlayerObjectServer", "getInventoryItemDropPosition() PersistentSessionObject is null in " + String.valueOf(this.GUID));
            return;
        }
        boolean bl = this.egl.adt(fox2.acji);
        foy foy2 = (foy)this.MessageDelegator.aap(9223, this.GUID, fox2.aej());
        foy2.blt(fox2.hqo());
        foy2.ahww = bl;
        this.MessageDelegator.abc(foy2);
    }

    private void aaa(gyf gyf2) {
        cnw cnw2 = gyf2.qlu;
        if (cnw2 == null) {
            return;
        }
        if (gyf2.qjl == null) {
            return;
        }
        this.rpt.aad(gyf2.qjl);
        this.rpt.gos().aaa(cnw2, true, false);
    }

    private void aaa(gxx gxx2) {
        if (gxx2.akcd == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessagePayloadMessage() Payload is null.");
            return;
        }
        if (this.egl != null && !this.egl.azx().hasMessagePayloadAccess(gxx2.akcd)) {
            return;
        }
        switch (gxx2.akcd.kor()) {
            case 6162: {
                gxx2.akcd.bfa(net.bozr);
                break;
            }
            case 18725: {
                evi evi2 = (evi)gxx2.akcd;
                if (evi2.rjq == 10) {
                    this.clg(evi2.gql);
                    return;
                }
                SFGUID sFGUID = new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID());
                evi evi3 = (evi)this.MessageDelegator.aap(18725, this.GUID, sFGUID);
                evi3.rjq = evi2.rjq;
                evi3.gql = evi2.gql;
                this.MessageDelegator.abd(evi3);
                gxx2.akcd.bfa(net.bpcc);
                break;
            }
        }
        this.MessageDelegator.abd(gxx2.akcd);
    }

    private void clg(String string) {
        int n = rhb.cjm(string);
        if (n < 0) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("'" + string + "' is not a faction: use alfar, wolf, human or 1-3."));
            return;
        }
        if (net.cdvn == null) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Territory control is not configured on this server."));
            return;
        }
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.GUID, net.cdvn);
        rov.aaa(eon2, n);
        this.MessageDelegator.abd(eon2);
    }

    private void aaa(gzh gzh2) {
        SFVector3 sFVector3 = null;
        if (gzh2.xpk) {
            sFVector3 = rdm.aml(this.egl.ayl().bvy());
        } else if (gzh2.xpl) {
            sFVector3 = rdm.aml(this.egl.axv());
        } else {
            sFVector3 = this.egl.bae().bjl();
            if (sFVector3 == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSystemTeleportMessage() " + String.valueOf(this.GUID) + " has no house.");
                return;
            }
        }
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, this.rrg.getGUID());
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = sFVector3;
        gxm2.akbr = gzh2.akbr;
        this.rrg.receiveMessage(gxm2);
    }

    @Override
    public void aaf(afu afu2) {
        if (this.rrg == null) {
            return;
        }
        super.aaf(afu2);
        if (afu2.getType() == 352) {
            if (!this.gwi()) {
                return;
            }
            bse bse2 = this.aal(this.rrc.exz());
            if (this.dpd()) {
                if (SFAIConstants.jae || this.hgt()) {
                    this.aaa(afu2, bse2);
                } else {
                    this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
                }
            } else {
                SFGUID sFGUID = this.hgv();
                if (sFGUID != null) {
                    this.rrs = afu2;
                    this.rrt = bse2;
                    this.awy(sFGUID);
                } else {
                    this.aaa(afu2, bse2);
                }
            }
        }
    }

    private void aaa(eoh eoh2) {
        if (!this.aab(eoh2)) {
            this.aaa(this.rrs, this.rrt, 0.0f);
            nhv.acz("SFPlayerObjectServer", "handleAttributeValueResponseMessage(): Invalid message data" + String.valueOf(eoh2.gqd));
            return;
        }
        afu afu2 = (afu)eoh2.gqd;
        this.aaa(this.rrs, this.rrt, afu2.aom() / 100.0f);
        this.rrs = null;
        this.rrt = null;
    }

    private boolean aab(eoh eoh2) {
        if (eoh2.gqd == null) {
            return false;
        }
        return eoh2.gqd.getType() == 6752;
    }

    private bse aal(bse bse2) {
        if (bse2 != null && bse2.hjk != null && !bse2.hjk.equals(this.GUID)) {
            return bse2;
        }
        bse bse3 = this.rrc.bvc(this.GUID);
        if (bse3 == null) {
            return bse2;
        }
        return bse3;
    }

    private SFGUID hgv() {
        bse bse2 = this.rrc.exz();
        if (bse2 == null) {
            return null;
        }
        if (bse2.Type == 12) {
            return null;
        }
        if (bse2.Type == 13) {
            return null;
        }
        if (!(bse2 instanceof bsc)) {
            return null;
        }
        if (!SFResourceConstants.buq(bse2.hjl)) {
            return null;
        }
        if (!SFSkillConstants.bwn(((bsc)bse2).hjm)) {
            return null;
        }
        return net.bmt(bse2.hjk);
    }

    @Override
    public final void aad(afu afu2, float f) {
        super.aad(afu2, f);
        this.rre.aad(afu2, f);
        if (this.rri != null) {
            this.rri.aat(afu2.getType(), afu2.aom());
        }
    }

    public final void aab(SFTerritoryResourceType sFTerritoryResourceType, float f) {
        if (this.rri == null) {
            return;
        }
        this.rri.aaa(sFTerritoryResourceType, f);
    }

    @Override
    public void hfn() {
        this.rrd.hhl();
        super.hfn();
        if (this.rpt.gmz()) {
            assert (!this.rey);
            this.rey = true;
        } else {
            this.rrg.bea();
            this.cnyc = false;
            this.cnyd.reset();
        }
        this.ckjp = null;
        this.rcs.bzv(SFSkillConstants.vxx);
        this.iwd.clear();
        this.cnye.clear();
        this.hhc();
    }

    @Override
    public void aov(boolean bl) {
        assert (this.rex == null);
        this.rrd.hhl();
        super.aov(bl);
        float f = 10.0f;
        if (this.egl != null && !this.egl.awu()) {
            f = 1.0f;
        }
        if (f == 0.0f) {
            nhv.aav(5, "SFPlayerObjectServer", "handlePlayerObjectDying() DeathAnimationTimerLength is invalid.");
            this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            return;
        }
        this.ajj(f);
        if (this.rrf != null) {
            this.rrf.ikb();
        }
        this.rrg.adr(bl);
        this.hhc();
    }

    @Override
    public void hfo() {
        assert (this.rex == null);
        this.rrd.hhl();
        super.hfo();
        int n = 0;
        n = ddt.tyb ? 4 : 3;
        float f = cqq.bhi(n);
        if (f == 0.0f) {
            this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            return;
        }
        this.ajj(f);
        this.gvz().ans().apq();
        if (this.rrf != null) {
            this.rrf.ikb();
        }
        this.rrg.aaj(f);
        ((cdx)this.rev.fgb()).fpv();
        this.rcs.bzv(SFSkillConstants.vxx);
    }

    @Override
    public void hfp() {
        super.hfp();
        this.ckjp = null;
        this.cnyc = false;
        this.cnyd.reset();
        if (this.rrf != null) {
            this.rrf.ikb();
        }
    }

    public Map hgw() {
        return this.iwd;
    }

    public void hgx() {
        assert (this.rey);
        this.rrg.bea();
        this.cnyc = false;
        this.cnyd.reset();
        this.rey = false;
        this.rez = false;
    }

    public boolean xau() {
        return this.cnyc || this.xav();
    }

    private void adr(SFGUID sFGUID, int n) {
        if (this.ads(sFGUID, n) || this.xav()) {
            this.cnyc = true;
        }
    }

    private boolean ads(SFGUID sFGUID, int n) {
        if (sFGUID == null || sFGUID.equals(this.GUID) || n <= 0) {
            return false;
        }
        if (SFResourceConstants.buq(n)) {
            return true;
        }
        return SFResourceConstants.bus(n) && !sFGUID.equals(net.boys);
    }

    private boolean xav() {
        if (this.egl == null || this.egl.vin() == null) {
            return false;
        }
        return this.egl.vin().wiz();
    }

    public boolean woz() {
        return this.cnyd.woz();
    }

    public void adt(SFGUID sFGUID, int n) {
        if (!this.ads(sFGUID, n)) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        this.cnye.put(sFGUID, d);
        if (this.cnye.size() > 32) {
            rfi.aaa(this.cnye, d);
        }
    }

    private boolean xaw() {
        if (this.hgt()) {
            return false;
        }
        if (!SFGamelogicInfo.sey().wvs()) {
            return false;
        }
        return this.egl != null && this.egl.auz() != null;
    }

    void abq(int n, SFGUID sFGUID) {
        try {
            if (this.egl == null || this.egl.getGUID() == null) {
                this.cnyd.ack(n, false);
                return;
            }
            rfh rfh2 = new rfh(this.cnyd, n);
            SFGUID sFGUID2 = this.MessageDelegator.kbu();
            if (sFGUID2 != null) {
                rfh2.setGUID(sFGUID2);
                this.MessageDelegator.aaa(rfh2);
            }
            if (rfh2.getMessageDelegator() == null) {
                nhv.acz("SFPlayerObjectServer", "startAllyKillJudge() Could not add the judge for " + String.valueOf(sFGUID) + "; not an ally.");
                this.cnyd.ack(n, false);
                return;
            }
            rfh2.adp(net.bmt(sFGUID), this.egl.getGUID());
        }
        catch (RuntimeException runtimeException) {
            nhv.acz("SFPlayerObjectServer", "startAllyKillJudge() " + String.valueOf(runtimeException) + "; not an ally.");
            this.cnyd.ack(n, false);
        }
    }

    public boolean xax() {
        return this.rey;
    }

    @Override
    public void hfr() {
        this.ckjp = null;
        this.cnyc = false;
        this.cnyd.reset();
        super.hfr();
        aga aga2 = (aga)this.gvx().acx(352);
        aga2.acd(true);
        afu afu2 = this.gvx().adb(10416);
        if (afu2 == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handlePlayerObjectRevived() Could not find skill level attribute.");
            assert (false);
            aga2.aak(10.0f);
        } else {
            float f = 10.0f + afu2.aom() / 100.0f * 40.0f;
            aga2.aak(f);
        }
        if (this.rev.fgb() instanceof cdx) {
            ((cdx)this.rev.fgb()).fqa();
        }
        this.rrg.beb();
        this.hhc();
    }

    public final void hgy() {
        if (this.rpt.goy().gnk() != 2) {
            return;
        }
        if (this.rex == null) {
            return;
        }
        this.awr(this.rex);
        this.rex = null;
        this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
        this.vzj();
    }

    private void vzj() {
        if (this.ckjp != null) {
            this.rrc.aab(7, this.ckjp, this.ckjq);
            this.ckjp = null;
        } else {
            this.rrc.ayd(5);
        }
    }

    private void aaa(afu afu2, bse bse2) {
        this.aaa(afu2, bse2, 0.0f);
    }

    private void aaa(afu afu2, bse bse2, float f) {
        bsc bsc2;
        assert (afu2 != null);
        assert (afu2.getType() == 352);
        this.cnyd.reset();
        if (!this.xaw()) {
            this.cnyd.woy();
        }
        if (bse2 == null) {
            nhv.aav(5, "SFPlayerObjectServer", "checkLifeModeStatus() LastEventOccured is null.");
            nhv.aav(5, "SFPlayerObjectServer", "checkLifeModeStatus() Either a bug or someone changed the health through a chatcommand.");
            this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
            return;
        }
        this.adr(bse2.hjk, bse2.hjl);
        this.cnyd.acf(bse2.hjk, this.ads(bse2.hjk, bse2.hjl));
        this.cnyd.aaa(this.cnye, this.MessageDelegator.fcs().TotalTime, this.GUID);
        if (bse2.Type != 12 && bse2.Type != 13) {
            if (bse2 instanceof bsc) {
                if ((afu2.aom() <= 0.0f || ddt.twy || ddt.twz) && this.aaa(bsc2 = (bsc)bse2, f)) {
                    this.atg(SFSpecialEffectConstants.yew);
                    ((cdx)this.rev.fgb()).fpy();
                    this.rrc.aaa(5, bsc2);
                    this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
                    return;
                }
            } else {
                nhv.aav(5, "SFPlayerObjectServer", "checkLifeModeStatus(): Event " + String.valueOf(bse2) + " not an effectevent");
                assert (false);
            }
        }
        if (this.hha()) {
            if (bse2 instanceof bsc) {
                bsc2 = (bsc)bse2;
                this.rrc.aaa(17, bsc2);
                this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
            } else {
                this.rrc.aab(17, bse2.hjk, bse2.hjl);
                this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
            }
        } else if (this.hgz()) {
            if (bse2 instanceof bsc) {
                bsc2 = (bsc)bse2;
                this.rrc.aaa(5, bsc2);
                this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
            } else {
                this.rrc.aab(5, bse2.hjk, bse2.hjl);
                this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
            }
        } else {
            if (SFResourceConstants.buq(bse2.hjl) && bse2.hjk != null) {
                this.ckjp = bse2.hjk;
                this.ckjq = bse2.hjl;
            } else {
                this.ckjp = null;
            }
            if (bse2 instanceof bsc) {
                bsc2 = (bsc)bse2;
                this.rrc.aaa(6, bsc2);
                this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_ENTERED_GANKMODE);
            } else {
                this.rrc.aab(6, bse2.hjk, bse2.hjl);
                this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_ENTERED_GANKMODE);
            }
        }
    }

    private boolean aaa(bsc bsc2, float f) {
        boolean bl = false;
        if (!bl && f > 0.0f) {
            bl = niu.six().agu(f);
        }
        if (!bl) {
            return false;
        }
        nhv.acv("SFPlayerObjectServer", "doDecapitate(): Roll succeeded, but further checks must also pass");
        if (!SFResourceConstants.buq(bsc2.hjl)) {
            return false;
        }
        if (!kps.adz(bsc2.hjm, SFSkillConstants.wap)) {
            return false;
        }
        nhv.acv("SFPlayerObjectServer", "doDecapitate() This is skill: " + kps.dww(bsc2.hjm));
        if (this.rrg.bek()) {
            return false;
        }
        if (ddt.txg) {
            return false;
        }
        if (ddt.twy) {
            return true;
        }
        return true;
    }

    private void awy(SFGUID sFGUID) {
        eog eog2 = (eog)this.MessageDelegator.aap(10759, this.getGUID(), sFGUID);
        eog2.AttributeType = 6752;
        this.MessageDelegator.abc(eog2);
    }

    private boolean aad(bsc bsc2) {
        if (!SFResourceConstants.buq(bsc2.hjl)) {
            return false;
        }
        if (!kps.adz(bsc2.hjm, SFSkillConstants.waf) && !kps.adz(bsc2.hjm, SFSkillConstants.wah)) {
            return false;
        }
        if (this.rrg.bek()) {
            return false;
        }
        if (ddt.txg) {
            return false;
        }
        if (ddt.twz) {
            return true;
        }
        return niu.six().agu(0.1f);
    }

    private boolean hgz() {
        if (this.egl != null && !this.egl.awu()) {
            return true;
        }
        if (this.rpt.goy().gnk() == 5) {
            return true;
        }
        if (this.rrg.bek()) {
            return true;
        }
        if (ddt.txf) {
            return true;
        }
        if (ddt.txg) {
            return false;
        }
        return niu.six().agu(0.0f);
    }

    private boolean hha() {
        return !this.rpt.goy().goj();
    }

    private int aoz(boolean bl) {
        if (SFResourceConstants.buj(this.getResourceType())) {
            if (bl) {
                return SFSpecialEffectConstants.ycy;
            }
            return SFSpecialEffectConstants.yfa;
        }
        if (bl) {
            return SFSpecialEffectConstants.ycz;
        }
        return SFSpecialEffectConstants.yey;
    }

    public void atg(int n) {
        assert (n > 0);
        if (this.gdz() == null) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setTargetObjectGUID(this.gdz().getGUID());
        gsk2.adm(this.gdz().gav());
        this.MessageDelegator.abc(gsk2);
    }

    private void aaa(hbn hbn2) {
        if (hbn2.evk == null) {
            this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            this.rex = null;
            return;
        }
        this.rex = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        SFGUID sFGUID = hbt2.evk;
        if (sFGUID == null) {
            return;
        }
        if (!sFGUID.equals(this.rex)) {
            return;
        }
        this.rex = null;
        cnw cnw2 = this.rpt.goy();
        switch (cnw2.gnk()) {
            case 2: {
                this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
                this.vzj();
                break;
            }
            case 3: {
                this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected final void aaa(erv erv2) {
        switch (erv2.kor()) {
            case 12845: {
                this.rrg.receiveMessage(erv2);
                break;
            }
            case 12807: {
                this.aaa((esp)erv2);
                break;
            }
            case 12819: {
                this.aaa((ert)erv2);
                break;
            }
            case 12822: {
                this.aaa((etb)erv2);
                break;
            }
            case 12829: {
                this.aaa((eqx)erv2);
                break;
            }
            case 12831: {
                this.aaa((eqz)erv2);
                break;
            }
            default: {
                super.aaa(erv2);
            }
        }
    }

    private boolean aah(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (sFSkillExtension$ExtensionType == SFSkillExtension$ExtensionType.SIDE_STEP || this.egl == null || !this.egl.umg()) {
            return false;
        }
        return kps.adz(n, SFSkillConstants.wap) || kps.adz(n, SFSkillConstants.wad);
    }

    private void aaa(eqx eqx2) {
        Object object;
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = null;
        boolean bl = true;
        boolean bl2 = false;
        if (eqx2.SkillType <= 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() SkillType is invalid.");
            bl = false;
        } else if (eqx2.afvc < 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() ExtensionTypeOrdinal is invalid.");
            bl = false;
        } else if (!eqx2.afvd && (float)eqx2.asm <= 0.0f) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() Cost is invalid.");
            bl = false;
        } else {
            sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(eqx2.afvc);
            object = dho.byo(eqx2.SkillType);
            if (sFSkillExtension$ExtensionType == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() ExtensionTypeOrdinal is invalid.");
                bl = false;
            } else if (object == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() No skillextension found for skill '" + kps.dww(eqx2.SkillType) + "'");
                bl = false;
            } else if (!((SFSkillExtension)object).aad(sFSkillExtension$ExtensionType)) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() SkillExtension " + String.valueOf((Object)sFSkillExtension$ExtensionType) + " is not defined for skill '" + kps.dww(eqx2.SkillType) + "'");
                bl = false;
            } else if (eqx2.afvd && !this.rcs.aae(eqx2.SkillType, sFSkillExtension$ExtensionType)) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() Creature doesn't have extension for skill '" + kps.dww(eqx2.SkillType) + "' with extensiontype " + String.valueOf((Object)sFSkillExtension$ExtensionType));
                bl = false;
            } else if (!eqx2.afvd && this.rcs.aae(eqx2.SkillType, sFSkillExtension$ExtensionType)) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() Creature already has extension for skill '" + kps.dww(eqx2.SkillType) + "' with extensiontype " + String.valueOf((Object)sFSkillExtension$ExtensionType));
                bl = false;
            } else if (!eqx2.afvd && this.rcs.aan(dhd.aam(sFSkillExtension$ExtensionType))) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() Creature already has extensiontype " + String.valueOf((Object)dhd.aam(sFSkillExtension$ExtensionType)) + ", which cannot be combined with extensiontype " + String.valueOf((Object)sFSkillExtension$ExtensionType));
                bl = false;
            } else if (!eqx2.afvd && this.aah(eqx2.SkillType, sFSkillExtension$ExtensionType)) {
                bl = false;
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(cnyf));
            } else if (this.egl == null || this.egl.bas()) {
                // empty if block
            }
        }
        if (bl && sFSkillExtension$ExtensionType != null) {
            if (!eqx2.afvd) {
                bl = this.egl == null ? false : this.egl.azy().eyv(eqx2.asm);
                if (bl) {
                    this.rcs.aad(new SFSkillExtension(eqx2.SkillType, sFSkillExtension$ExtensionType));
                } else {
                    nhv.aav(5, "SFPlayerObjectServer", "handleCharacterBuySkillExtensionRequest() Finding and removing gold failed.");
                }
            } else {
                this.rcs.aaa(eqx2.SkillType, new SFSkillExtension$ExtensionType[]{sFSkillExtension$ExtensionType});
            }
        }
        object = (eqy)this.MessageDelegator.aap(12830, this.GUID, eqx2.aej());
        this.MessageDelegator.aab(eqx2, (SFMessageBase)object);
        ((eqy)object).afve = bl;
        ((eqy)object).drr = bl2;
        if (((eqy)object).afve) {
            ((eqy)object).afvf = eqx2.asm;
            if (this.bes() != null && this.gdz() != null) {
                this.bes().aaa(eqx2.SkillType, SFResourceConstants.ucs, this.gdz().gav());
            }
        }
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aaa(eqz eqz2) {
        Object object;
        int n;
        int n2;
        if (SFResourceConstants.vic == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleChangeVisualFeaturesRequest() : SFResourceConstants.BarberAppearanceData is null. Bad mojo. Skipping features-setting.");
            assert (false);
            return;
        }
        Map map2 = (Map)SFResourceConstants.vic.get(this.rrg.bdt());
        if (map2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleChangeVisualFeaturesRequest() : AppearanceData is null for CreatureResourceTyper = " + this.rrg.bdt() + ". Bad mojo. Skipping features-setting.");
            assert (false);
            return;
        }
        boolean bl = true;
        int n3 = 0;
        ArrayList arrayList = null;
        Object object2 = null;
        Object object3 = null;
        if (eqz2.afvg == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleChangeVisualFeaturesRequest() LayerTypeOrdinals array is null.");
            bl = false;
        } else if (eqz2.afvh == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleChangeVisualFeaturesRequest() ExtraTypes array is null.");
            bl = false;
        } else if (eqz2.afvg.length != eqz2.afvh.length) {
            nhv.aav(5, "SFPlayerObjectServer", "handleChangeVisualFeaturesRequest() LayerTypeOrdinals array have different length than ExtraTypes array.");
            bl = false;
        } else {
            arrayList = ner.rzj();
            n2 = eqz2.afvg.length;
            for (n = 0; n < n2; ++n) {
                SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.getLayerType(eqz2.afvg[n]);
                if (sFPaperdollConstants$LayerTypes == null) {
                    nhv.aav(5, "SFPlayerObjectServer", "handleChangeVisualFeaturesRequest() Invalid layertypeordinal provided: " + eqz2.afvg[n]);
                    bl = false;
                    continue;
                }
                if (sFPaperdollConstants$LayerTypes == SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) {
                    int n4 = SFDarkfallConstants.aar(this.getResourceType());
                    if (n4 <= 0) {
                        bl = false;
                        continue;
                    }
                    object = (SFColorRGBA[])SFResourceConstants.vid.get(n4);
                    if (object == null) {
                        nhv.aav(5, this.getClass().getSimpleName(), "handleChangeVisualFeaturesRequest() : Skin color array is null for Race = " + n4);
                        bl = false;
                        continue;
                    }
                    int n5 = eqz2.afvh[n];
                    if (n5 >= 0 && n5 < ((Object)object).length) {
                        object3 = object[n5];
                        n3 += 150;
                        continue;
                    }
                    nhv.aav(5, "SFCharacterCreatorDataConverter", "getCharacterDataFromXML() Error Mr.Robinson! Skin Color outside of valid values. Using bright white. SFColorRGBA.length = " + ((Object)object).length + ", Value = " + n5);
                    bl = false;
                    continue;
                }
                if (sFPaperdollConstants$LayerTypes == SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) {
                    int n6 = SFDarkfallConstants.aar(this.getResourceType());
                    if (n6 <= 0) {
                        bl = false;
                        continue;
                    }
                    object = (SFColorRGBA[])SFResourceConstants.vie.get(n6);
                    if (object == null) {
                        nhv.aav(5, this.getClass().getSimpleName(), "handleChangeVisualFeaturesRequest() : Hair color array is null for Race = " + n6);
                        bl = false;
                        continue;
                    }
                    int n7 = eqz2.afvh[n];
                    if (n7 >= 0 && n7 < ((Object)object).length) {
                        object2 = object[n7];
                        n3 += 150;
                        continue;
                    }
                    nhv.aav(5, "SFCharacterCreatorDataConverter", "getCharacterDataFromXML() Error Mr.Robinson! Hair Color outside of valid values. Using bright white. SFColorRGBA.length = " + ((Object)object).length + ", Value = " + n7);
                    bl = false;
                    continue;
                }
                nft nft2 = (nft)map2.get(sFPaperdollConstants$LayerTypes.ordinal());
                assert (nft2 != null);
                object = nft2.bszt[eqz2.afvh[n]];
                if (((String)object).length() == 0) {
                    cpf cpf2 = new cpf();
                    cpf2.ResourceType = -600;
                    cpf2.hdo = sFPaperdollConstants$LayerTypes;
                    arrayList.add(cpf2);
                    n3 += 150;
                    continue;
                }
                int n8 = SFGamelogicInfo.sby().arm((String)object);
                if (n8 <= 0) {
                    nhv.aav(5, "SFPlayerObjectServer", "handleChangeVisualFeaturesRequest() Invalid resourcetype provided: " + n8);
                    bl = false;
                    continue;
                }
                if (this.opn.aab(sFPaperdollConstants$LayerTypes, n8)) continue;
                cpf cpf3 = new cpf();
                cpf3.ResourceType = n8;
                cpf3.hdo = sFPaperdollConstants$LayerTypes;
                arrayList.add(cpf3);
                njb njb2 = (njb)ResourceTree.dxj(n8);
                if (njb2.sjg() == 0.0f) {
                    n3 += 150;
                    continue;
                }
                n3 = (int)((float)n3 + njb2.sjg());
            }
            if (!arrayList.isEmpty()) {
                if (n3 == 0) {
                    nhv.aav(5, "SFPlayerObjectServer", "handleChangeVisualFeaturesRequest() TotalCost is invalid.");
                    bl = false;
                } else {
                    bl = true;
                }
            }
        }
        if (bl) {
            n = 0;
            if (this.egl != null) {
                n = this.egl.azy().eyv(n3);
            }
            if (n != 0) {
                int n9 = arrayList.size();
                for (n2 = 0; n2 < n9; ++n2) {
                    cpf cpf4 = (cpf)arrayList.get(n2);
                    if (cpf4.ResourceType == -600) {
                        object = this.opn.gso();
                        cpf cpf5 = (cpf)object.get((Object)cpf4.hdo);
                        if (cpf5 == null) continue;
                        this.opn.aad(cpf5);
                        continue;
                    }
                    this.opn.aac(cpf4);
                }
                if (object3 != null) {
                    this.opn.aaj((SFColorRGBA)object3);
                }
                if (object2 != null) {
                    this.opn.aai((SFColorRGBA)object2);
                }
            } else {
                nhv.aav(5, "SFPlayerObjectServer", "handleChangeVisualFeaturesRequest() Could not find and remove enough gold.");
                bl = false;
            }
        }
        era era2 = (era)this.MessageDelegator.aap(12832, this.GUID, eqz2.aej());
        this.MessageDelegator.aab(eqz2, era2);
        era2.afvi = bl;
        if (era2.afvi) {
            era2.afvj = n3;
        }
        this.MessageDelegator.abd(era2);
    }

    private void aaa(ert ert2) {
        boolean bl = false;
        boolean bl2 = true;
        SFTrainingRule sFTrainingRule = null;
        if (ert2.SkillType <= 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCharacterLearnSkillRequest() SkillType is invalid.");
            bl2 = false;
        } else if (ert2.asm <= 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCharacterLearnSkillRequest() Cost is invalid.");
            bl2 = false;
        } else if (this.rcs.bzh(ert2.SkillType)) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCharacterLearnSkillRequest() Player " + String.valueOf(this.GUID) + " already contains skill '" + kps.dww(ert2.SkillType) + "'");
            bl2 = false;
        } else {
            sFTrainingRule = dho.byx(ert2.SkillType);
            if (sFTrainingRule == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCharacterLearnSkillRequest() No trainingrule found for skill '" + kps.dww(ert2.SkillType) + "'");
                bl2 = false;
            } else if (!dho.aaf(this, ert2.SkillType)) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCharacterLearnSkillRequest() One or more requirements are not met. Skill  '" + kps.dww(ert2.SkillType) + "'");
                bl2 = false;
            }
        }
        if (bl2 && !(bl2 = this.egl == null ? false : this.egl.azy().eyv(ert2.asm))) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCharacterLearnSkillRequest() Finding and removing gold failed.");
        }
        eru eru2 = (eru)this.MessageDelegator.aap(12820, this.GUID, ert2.aej());
        this.MessageDelegator.aab(ert2, eru2);
        eru2.afxi = bl2;
        eru2.drr = bl;
        if (eru2.afxi) {
            eru2.afvf = ert2.asm;
        }
        this.MessageDelegator.abd(eru2);
    }

    private void aaa(esp esp2) {
        if (esp2.afnb <= 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleSetObjectStateModeMessage() Mode is invalid.");
            return;
        }
        if (esp2.hdt <= 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleSetObjectStateModeMessage() ModeValue is invalid.");
            return;
        }
        if (esp2.hjk == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleSetObjectStateModeMessage() CauseObjectGUID is null.");
            return;
        }
        if (esp2.hjl <= 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleSetObjectStateModeMessage() CauseResourceType is invalid.");
            return;
        }
        block0 : switch (esp2.afnb) {
            case 3: {
                cnw cnw2 = this.rpt.goy();
                switch (esp2.hdt) {
                    case 1: {
                        if (esp2.SkillLevel <= 0.0f) {
                            nhv.aav(5, "SFPlayerObjectServer", "handleSetObjectStateModeMessage() SkillLevel is invalid.");
                            return;
                        }
                        if (cnw2.gnk() != 2) {
                            nhv.aav(5, "SFPlayerObjectServer", "handleSetObjectStateModeMessage() Player " + String.valueOf(this.GUID) + " is not in gankmode. Unable to revive him.");
                            return;
                        }
                        assert (this.rex != null);
                        this.awr(this.rex);
                        this.rex = null;
                        afu afu2 = this.gvx().adb(10416);
                        if (afu2 == null) {
                            afu2 = new afu();
                            afu2.setType(10416);
                            this.gvx().aab(afu2);
                        }
                        afu2.aak(esp2.SkillLevel);
                        this.rrc.aab(9, esp2.hjk, esp2.hjl);
                        this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_REVIVED);
                        break block0;
                    }
                    case 3: {
                        if (cnw2.gnk() != 2) {
                            nhv.aav(5, "SFPlayerObjectServer", "handleSetObjectStateModeMessage() Player " + String.valueOf(this.GUID) + " is not in gankmode. Unable to gank him.");
                            return;
                        }
                        assert (this.rex != null);
                        this.awr(this.rex);
                        this.rex = null;
                        this.adr(esp2.hjk, esp2.hjl);
                        this.cnyd.acf(esp2.hjk, this.ads(esp2.hjk, esp2.hjl));
                        this.rrc.aab(7, esp2.hjk, esp2.hjl);
                        this.rpt.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
                        break block0;
                    }
                }
                nhv.aav(5, "SFPlayerObjectServer", "handleSetObjectStateModeMessage() Invalid LifeModeValue provided: " + esp2.hdt);
                return;
            }
            default: {
                nhv.aav(5, "SFPlayerObjectServer", "handleSetObjectStateModeMessage() Invalid Mode provided: " + esp2.afnb);
                return;
            }
        }
    }

    private void aaa(etb etb2) {
        if (etb2.gte < 0.0f || etb2.gte > 1.0f) {
            nhv.aav(5, "SFPlayerObjectServer", "handleViewUpDownRotationMessage() ViewUpDownRotation is invalid.");
            return;
        }
        hek hek2 = (hek)this.MessageDelegator.aap(12046, this.GUID, net.boyy);
        hek2.afnn = 2;
        hek2.gte = etb2.gte;
        this.MessageDelegator.abd(hek2);
    }

    @Override
    protected void aaa(fei fei2) {
        switch (fei2.kor()) {
            case 16641: {
                if (this.rro != null) {
                    this.rro.aaa(fei2);
                    return;
                }
                this.aaa((fdv)fei2);
                break;
            }
            case 16642: {
                if (this.rro != null) {
                    this.rro.aaa(fei2);
                    return;
                }
                this.aaa((fdw)fei2);
                break;
            }
            case 16644: {
                if (this.rro != null) {
                    this.rro.aaa(fei2);
                    return;
                }
                this.aaa((fef)fei2);
                break;
            }
            case 16645: {
                if (this.rro == null) break;
                this.rro.aaa(fei2);
                return;
            }
            case 16659: {
                this.aab((feh)fei2);
                return;
            }
            case 16646: {
                if (this.rro != null) {
                    this.rro.aaa(fei2);
                    return;
                }
                this.aab((fek)fei2);
                break;
            }
            case 16647: {
                if (this.rro != null) {
                    this.rro.aaa(fei2);
                    return;
                }
                this.aaa((fel)fei2);
                break;
            }
            case 16648: {
                if (this.rro != null) {
                    this.rro.aaa(fei2);
                    return;
                }
                this.aaa((fem)fei2);
                break;
            }
            case 16649: {
                this.aaa((fen)fei2);
                break;
            }
            case 16650: {
                this.aaa((feo)fei2);
                break;
            }
            case 16651: {
                this.aaa((fep)fei2);
                break;
            }
            case 16655: 
            case 16656: 
            case 16657: {
                this.aab(fei2);
                break;
            }
            case 16658: {
                if (this.rro == null) break;
                this.rro.aaa(fei2);
                break;
            }
            default: {
                super.aaa(fei2);
            }
        }
    }

    private void aaa(fdv fdv2) {
        if (fdv2.agur <= 0) {
            return;
        }
        if (!this.egl.azx().hasCommandActionAccess(fdv2)) {
            return;
        }
        switch (fdv2.agur) {
            case 1: {
                float f = this.gvx().adf(352);
                float f2 = -5.0f;
                bsc bsc2 = new bsc();
                bsc2.Type = 2;
                bsc2.mrz = this.MessageDelegator.fcs().TotalTime;
                bsc2.hjk = this.GUID;
                bsc2.TargetObjectGUID = this.GUID;
                bsc2.hjl = this.getResourceType();
                bsc2.TargetResourceType = this.getResourceType();
                bsc2.AttributeType = 352;
                bsc2.hjm = SFSkillConstants.waa;
                bsc2.EffectType = bsb.mqo;
                bsc2.Magnitude = f2;
                this.rrc.aaa(bsc2.Type, bsc2);
                this.gvx().aac(352, f - (f + 5.0f));
                break;
            }
            case 2: {
                this.rrf.apu();
                break;
            }
            case 3: {
                fnk fnk2 = (fnk)this.MessageDelegator.aap(9242, this.GUID, this.MessageDelegator.getGUID());
                fnk2.hig = SFFunctionConstants.nis;
                fnk2.SourceObjectGUID = this.GUID;
                fnk2.TargetObjectGUID = this.GUID;
                fnk2.dho = this.gdz().getGUID();
                fnk2.Position = this.gdz().gav();
                fnk2.Radius = 2.0f;
                fnk2.ahty = 15.0;
                fnk2.nkm = new int[]{SFResourceConstants.ucl};
                fnk2.ahtz = 352;
                fnk2.ahub = 40.0f;
                this.MessageDelegator.abd(fnk2);
                break;
            }
            case 4: {
                cnw cnw2 = this.rpt.goy();
                if (cnw2.gnk() != 2) {
                    return;
                }
                foo foo2 = (foo)this.MessageDelegator.aap(9217, this.GUID, this.MessageDelegator.getGUID());
                foo2.hig = SFFunctionConstants.nhz;
                foo2.SourceObjectGUID = this.GUID;
                foo2.TargetObjectGUID = this.GUID;
                foo2.hjk = this.GUID;
                foo2.hjl = this.getResourceType();
                foo2.hjm = SFSkillConstants.vzk;
                this.MessageDelegator.abf(foo2);
                break;
            }
            case 5: {
                cnw cnw3 = this.rpt.goy();
                if (!cnw3.dpb() && !cnw3.goe()) {
                    return;
                }
                if (this.rrb.hdp() == null) {
                    return;
                }
                SFGUID sFGUID = this.rrb.hdp();
                eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
                eoc2.afrw = 3;
                eoc2.AttributeType = 352;
                this.MessageDelegator.abd(eoc2);
                break;
            }
            case 6: {
                if (fdv2.EffectType <= 0) {
                    return;
                }
                if (fdv2.Duration <= 0.0f) {
                    return;
                }
                fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
                fnp2.hig = SFFunctionConstants.nia;
                fnp2.SourceObjectGUID = this.GUID;
                fnp2.TargetObjectGUID = this.GUID;
                fnp2.hjk = this.GUID;
                fnp2.hjl = this.getResourceType();
                fnp2.hjm = SFSkillConstants.waa;
                fnp2.xsw = 0.0f;
                fnp2.Magnitude = fdv2.Magnitude > 0.0f ? fdv2.Magnitude : 15.0f;
                fnp2.Duration = fdv2.Duration;
                fnp2.ahui = 0.0f;
                fnp2.aaa(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
                fnp2.hjo = this.MessageDelegator.fcs().TickCount;
                fnp2.EffectType = fdv2.EffectType;
                if (ddt.txn) {
                    fnp2.hji |= 1;
                }
                if (ddt.txo) {
                    fnp2.hji |= 4;
                }
                fnp2.xku = ddt.txp ? 1 : (caw.adz(fdv2.EffectType, bsb.mpo) ? 3 : 2);
                fnp2.EffectDuration = fdv2.Duration;
                fnp2.SourcePosition = this.gdz().gav();
                this.MessageDelegator.abf(fnp2);
                break;
            }
            case 7: {
                SFSessionObjectPlayer sFSessionObjectPlayer = this.hgs();
                if (sFSessionObjectPlayer == null) {
                    nhv.aav(5, "SFPlayerObjectServer", "handleCommandActionMessage() SessionObject is not a sessionobjectplayer for " + String.valueOf(this.GUID));
                    return;
                }
                this.hgs().aal(120.0);
                break;
            }
            case 8: {
                float f = -15.0f;
                bsc bsc3 = new bsc();
                bsc3.Type = 2;
                bsc3.mrz = this.MessageDelegator.fcs().TotalTime;
                bsc3.hjk = this.GUID;
                bsc3.TargetObjectGUID = this.GUID;
                bsc3.hjl = this.getResourceType();
                bsc3.TargetResourceType = this.getResourceType();
                bsc3.AttributeType = 352;
                bsc3.hjm = SFSkillConstants.waa;
                bsc3.EffectType = bsb.mqo;
                bsc3.Magnitude = f;
                this.rrc.aaa(bsc3.Type, bsc3);
                this.gvx().aaa(bsc3.AttributeType, bsc3.Magnitude);
                break;
            }
            case 9: {
                fnp fnp3 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
                fnp3.hig = SFFunctionConstants.nia;
                fnp3.SourceObjectGUID = this.GUID;
                fnp3.TargetObjectGUID = this.GUID;
                fnp3.hjk = this.GUID;
                fnp3.hjl = this.getResourceType();
                fnp3.hjm = SFSkillConstants.waa;
                fnp3.xsw = 0.0f;
                fnp3.Magnitude = 15.0f;
                fnp3.Duration = -3.0;
                fnp3.ahui = 0.0f;
                fnp3.aaa(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
                fnp3.hjo = this.MessageDelegator.fcs().TickCount;
                fnp3.EffectType = bsb.mqo;
                fnp3.hji = 0;
                fnp3.xku = 1;
                fnp3.EffectDuration = -3.0;
                fnp3.SourcePosition = this.gdz().gav();
                this.MessageDelegator.abf(fnp3);
                break;
            }
            case 10: {
                cnw cnw4 = this.rpt.goy();
                if (cnw4.gnk() != 2) {
                    return;
                }
                foi foi2 = (foi)this.MessageDelegator.aap(9247, this.GUID, this.MessageDelegator.getGUID());
                foi2.hig = SFFunctionConstants.nib;
                foi2.SourceObjectGUID = this.GUID;
                foi2.TargetObjectGUID = this.GUID;
                foi2.hjk = this.GUID;
                foi2.hjl = this.getResourceType();
                foi2.hjm = SFSkillConstants.web;
                foi2.SkillLevel = this.rcs.bzw(SFSkillConstants.web);
                this.MessageDelegator.abf(foi2);
                break;
            }
            case 13: {
                this.rcs.itl();
                break;
            }
            case 14: {
                this.bes().axm().dwf();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(fdw fdw2) {
        if (fdw2.rjq <= 0) {
            return;
        }
        if (fdw2.dqb == null) {
            return;
        }
        if (!this.egl.azx().hasCommandAdminAccess(fdw2)) {
            return;
        }
        switch (fdw2.rjq) {
            case 1: {
                SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(fdw2.fne);
                if (sFPlayerAccessLevelType == null) {
                    return;
                }
                fni fni2 = (fni)this.MessageDelegator.aap(9244, this.GUID, this.MessageDelegator.getGUID());
                fni2.hig = SFFunctionConstants.niz;
                fni2.SourceObjectGUID = this.GUID;
                fni2.TargetObjectGUID = this.GUID;
                fni2.rjq = 1;
                fni2.dqb = fdw2.dqb;
                fni2.fne = fdw2.fne;
                this.MessageDelegator.abd(fni2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aab(fei fei2) {
        if (this.rra == null) {
            this.rra = new cgt();
            this.rra.setGUID(this.MessageDelegator.kbu());
            this.rra.aaf(this);
            this.MessageDelegator.aaa(this.rra);
        }
        this.rra.receiveMessage(fei2);
    }

    private void aaa(fef fef2) {
        if (fef2.nra == null) {
            return;
        }
        if (this.hgt()) {
            if (fef2.ConfigType != 1) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCommandEquipmentMessage() Monsters can only add items to their backpack!");
                return;
            }
        } else {
            if (!this.egl.azx().isGM()) {
                nhv.aav(5, "SFPlayerObjectServer", "handleCommandEquipmentMessage() Player " + String.valueOf(this.egl.getGUID()) + " isn't a GM - shouldn't get Equipment Message ");
                return;
            }
            if (!this.egl.azx().hasCommandEquipmentAccess(fef2)) {
                return;
            }
        }
        if (this.egl == null || this.egl.azx().ordinal() < SFPlayerAccessLevelType.MASTER.ordinal()) {
            for (int i = 0; i < fef2.nra.length; ++i) {
                SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.GUID, net.bovn);
                sFMiddlewareLogMessage.aol = this.hgt() ? 0 : this.egl.aei();
                sFMiddlewareLogMessage.dfe = net.bmw(this.GUID);
                sFMiddlewareLogMessage.gnq = fef2.nra[i].getResourceName();
                sFMiddlewareLogMessage.biur = Integer.toString(fef2.nra[i].gjm);
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Account);
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Account_EquipItems);
                this.MessageDelegator.aab(sFMiddlewareLogMessage);
            }
        }
        switch (fef2.ConfigType) {
            case 1: {
                this.aaa(this.GUID, fef2.nra, fef2.agxe, fef2.agxf);
                break;
            }
            case 2: {
                SFSessionObjectPlayer sFSessionObjectPlayer = this.hgs();
                if (sFSessionObjectPlayer == null) {
                    nhv.aav(5, "SFPlayerObjectServer", "handleCommandEquipmentMessage() SessionObject is not a sessionobjectplayer for " + String.valueOf(this.GUID));
                    return;
                }
                if (sFSessionObjectPlayer.bet() == null) {
                    nhv.aav(5, "SFPlayerObjectServer", "handleCommandEquipmentMessage() BankObject is null for sessionobject of " + String.valueOf(this.GUID));
                    return;
                }
                this.aaa(sFSessionObjectPlayer.bet().getGUID(), fef2.nra, fef2.agxe, fef2.agxf);
                break;
            }
            case 3: {
                SFGUID sFGUID = this.egl.auz();
                if (sFGUID == null) {
                    return;
                }
                this.aaa(sFGUID, fef2.nra, fef2.agxe, fef2.agxf);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(ews ews2) {
        feg feg2 = (feg)this.rrn.remove(ews2.nhn);
        if (feg2 == null) {
            return;
        }
        if (ews2.gql == null) {
            return;
        }
        if (ews2.gql != null && ews2.Position != null && ews2.gql.equalsIgnoreCase(feg2.agzy)) {
            if (feg2.ahab) {
                this.aeq(new SFVector3((double)(ews2.Position.x + 2.0f), (double)ews2.Position.y + 0.5, (double)(ews2.Position.z + 2.0f)));
            } else {
                fnt fnt2 = (fnt)this.MessageDelegator.aap(9245, this.GUID, this.getGUID().getOSGUID());
                fnt2.hig = SFFunctionConstants.njc;
                fnt2.SourceObjectGUID = this.getGUID();
                fnt2.TargetObjectGUID = this.getGUID();
                fnt2.rjq = 5;
                fnt2.dqb = "";
                fnt2.Position = new SFVector3(ews2.Position.x + 2.0f, ews2.Position.y + 4.0f, ews2.Position.z + 2.0f);
                this.MessageDelegator.abc(fnt2);
            }
        } else {
            SFGUID sFGUID = net.acu(net.bpdb, feg2.aej().getNodeID());
            this.aau(sFGUID, "Could not locate city '" + ews2.gql + "'");
        }
    }

    private void aab(gde gde2) {
        if (gde2.Position != null) {
            gde2.Position.x += 2.0f;
            gde2.Position.y += 0.5f;
            gde2.Position.z += 2.0f;
            this.aeq(gde2.Position);
        }
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (this.rry) {
            this.rry = false;
            this.aaf(mrn2);
            return;
        }
        if (mrn2.aghs != null && mrn2.aghs.length > 0) {
            SFVector3 sFVector3 = mrn2.aghs[0];
            sFVector3.y += 10.0f;
            this.aeq(sFVector3);
        } else {
            SFGUID sFGUID = net.acu(net.bpdb, this.egl.axt());
            this.aau(sFGUID, "Could not find ground level for wanted position");
        }
    }

    public void aep(SFVector3 sFVector3) {
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.GUID = this.MessageDelegator.kbu();
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(1);
        mhp2.dpo(2);
        sFVector3.y = 750.0f;
        mhp2.afs(sFVector3);
        mhp2.agl(new SFVector3(0.0f, -1.0f, 0.0f));
        mhp2.setLength(1000.0f);
        this.MessageDelegator.aaa(mhp2);
    }

    public void aeq(SFVector3 sFVector3) {
        SFGUID sFGUID = net.aal(this.getGUID(), this.egl.axt(), this.egl.getGUID().getObjectSpaceGUID());
        gbz gbz2 = (gbz)this.MessageDelegator.aap(26636, this.getGUID(), sFGUID);
        gbz2.Position = sFVector3;
        gbz2.Rotation = this.gdz() != null && this.gdz().gax() != null ? this.gdz().gax() : new nir(new SFVector3(0.0, 0.0, 0.0));
        this.MessageDelegator.abc(gbz2);
    }

    public void awz(SFGUID sFGUID) {
        gde gde2 = (gde)this.MessageDelegator.aap(1028, this.getGUID(), sFGUID);
        gde2.nhn = this.egl.getGUID().getObjectSpaceGUID();
        this.MessageDelegator.abc(gde2);
    }

    public void aaa(SFVector3 sFVector3, nir nir2, float f) {
        if (this.hgt()) {
            return;
        }
        this.rsb = sFVector3;
        this.rsa = f;
        this.rrz = nir.aaa(nir2, new SFVector3(0.0f, 0.0f, 1.0f));
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCameraInfoResponseForJump() : MessageDelegator is null");
            assert (false);
            return;
        }
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(this.rsb);
        mhp2.agl(this.rrz);
        mhp2.setLength(this.rsa);
        this.rry = true;
        this.MessageDelegator.aaa(mhp2);
    }

    private void aaf(mrn mrn2) {
        Object object;
        int n = 0;
        SFVector3 sFVector3 = null;
        boolean bl = true;
        if (mrn2.aghs != null && mrn2.aghs.length > 0) {
            object = this.gdz();
            if (object == null) {
                assert (false);
                return;
            }
            for (int i = 0; i < mrn2.aghs.length; ++i) {
                if (mrn2.bncs[i].equalsWithoutNodeID(((SFObject)object).getGUID())) continue;
                n = i;
                bl = false;
                break;
            }
        }
        if (bl) {
            sFVector3 = SFVector3.add(this.rsb, SFVector3.multiply(this.rrz, this.rsa));
        } else {
            sFVector3 = mrn2.aghs[n];
            object = new SFVector3(this.rsb);
            ((SFVector3)object).subtract(sFVector3);
            ((SFVector3)object).normalize();
            sFVector3.add((SFVector3)object);
        }
        if (sFVector3.isWithinBounds()) {
            this.aeq(sFVector3);
        } else {
            object = net.acu(net.bpdb, this.egl.axt());
            this.aau((SFGUID)object, "Target jump position is outside of the world bounds, cannot complete jump request!");
        }
    }

    public void aaa(boolean bl, String string, SFGUID sFGUID) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "enableNotificationsForAccountStatus() : MessageDelegator is null!");
            assert (false);
            return;
        }
        gel gel2 = (gel)this.MessageDelegator.aap(26887, this.GUID, net.bozf);
        gel2.aixb = bl ? 1 : 2;
        amm amm2 = new amm();
        amm2.ehv = string.contains(" ") ? 3 : 1;
        amm2.fah = string;
        gel2.aixc = amm2;
        gel2.nhn = this.rsd;
        this.rse.put(this.rsd++, gel2);
        this.MessageDelegator.abd(gel2);
        if (this.rsc == null) {
            this.rsc = net.aal(net.bpdb, sFGUID.getNodeID(), this.GUID.getObjectSpaceGUID());
        }
        if (bl) {
            this.aoo(string);
        }
    }

    private void aoo(String string) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "sendChatNotificationForOnOffLineStatus() : MessageDelegator is null!");
            assert (false);
            return;
        }
        ged ged2 = (ged)this.MessageDelegator.aap(26884, this.GUID, net.bozf);
        amm amm2 = new amm();
        amm2.ehv = string.contains(" ") ? 3 : 1;
        amm2.fah = string;
        ged2.dpi = amm2;
        ged2.nhn = -2;
        this.MessageDelegator.abd(ged2);
    }

    private void aac(gee gee2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleObjectInfoManagerLookupResponseMessagesForNotifiyCommand() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (gee2.aiww != null && gee2.aiww.length != 0) {
            for (int i = 0; i < gee2.aiww.length; ++i) {
                euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.rsc);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                euj2.agbe = gee2.dpi.fah.contains(" ") ? new nlg[]{new nly("Character: '" + gee2.aiww[i].aai + "' [ID: " + gee2.aiww[i].dbz.getObjectSpaceGUID() + "], Account: '" + gee2.aiww[i].aoo + "' [ID: " + gee2.aiww[i].aol + "] - Is " + (gee2.aiww[i].bla() ? "On" : "Off") + "-line")} : new nlg[]{new nly("Account: '" + gee2.aiww[i].aoo + "' [ID: " + gee2.aiww[i].aol + "], Character: '" + gee2.aiww[i].aai + "' [ID: " + gee2.aiww[i].dbz.getObjectSpaceGUID() + "] - Is " + (gee2.aiww[i].bla() ? "On" : "Off") + "-line")};
                this.MessageDelegator.abc(euj2);
            }
        }
    }

    private void aaa(gem gem2) {
        gel gel2 = (gel)this.rse.remove(gem2.nhn);
        if (gel2 == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleObjectInfoManagerSensorResponseMessage() : No Request With ID, " + gem2.nhn + ", Awaiting a Response!");
            assert (false);
            return;
        }
        block0 : switch (gem2.aixi) {
            case 3: {
                switch (gel2.aixc.ehv) {
                    case 1: {
                        this.aau(this.rsc, "No account could be found with the name, '" + gel2.aixc.fah + "', notification request is invalid!");
                        break block0;
                    }
                    case 3: {
                        this.aau(this.rsc, "No character could be found with the name, '" + gel2.aixc.fah + "', notification request is invalid!");
                        break block0;
                    }
                }
                nhv.aav(5, "SFPlayerObjectServer", "handleObjectInfoManagerSensorEventMessage() : Sensor response for an un-handled key-type, " + gel2.aixc.ehv + ", Received!");
                assert (false);
                return;
            }
            case 4: {
                this.aau(this.rsc, "Cannot execute enable command! Notifications have already been enabled for '" + gel2.aixc.fah + "'!");
                break;
            }
            case 5: {
                this.aau(this.rsc, "Cannot execute disable command! Notifications have not been enabled for '" + gel2.aixc.fah + "'!");
            }
        }
    }

    private void aaa(gek gek2) {
        switch (gek2.dpi.ehv) {
            case 1: {
                for (int i = 0; i < gek2.aiww.length; ++i) {
                    this.aat(this.rsc, "Account: '" + gek2.aiww[i].aoo + "' [ID: " + gek2.aiww[i].aol + "], Character: '" + gek2.aiww[i].aai + "' [ID: " + gek2.aiww[i].dbz.getObjectSpaceGUID() + "] - Is " + (gek2.aiww[i].bla() ? "On" : "Off") + "-line");
                }
                break;
            }
            case 3: {
                for (int i = 0; i < gek2.aiww.length; ++i) {
                    this.aat(this.rsc, "Character: '" + gek2.aiww[i].aai + "' [ID: " + gek2.aiww[i].dbz.getObjectSpaceGUID() + "], Account: '" + gek2.aiww[i].aoo + "' [ID: " + gek2.aiww[i].aol + "] - Is " + (gek2.aiww[i].bla() ? "On" : "Off") + "-line");
                }
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerObjectServer", "handleObjectInfoManagerSensorEventMessage() : Sensor event for an un-handled key-type, " + gek2.dpi.ehv + ", Received!");
                assert (false);
                return;
            }
        }
    }

    public void aaq(int n, SFGUID sFGUID) {
        SFMiddlewareLogMessage sFMiddlewareLogMessage;
        cej[] cejArray;
        Object object2;
        if ((n & 1) != 0) {
            object2 = (cec)this.hag().fgb();
            cejArray = ((cdb)object2).fmi().fqw();
            if (cejArray != null) {
                for (cej cej2 : cejArray) {
                    if (SFResourceConstants.bup(cej2.ResourceType)) continue;
                    sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
                    sFMiddlewareLogMessage.aol = this.egl.aei();
                    sFMiddlewareLogMessage.dfe = this.egl.getGUID().getObjectSpaceGUID();
                    sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Account);
                    sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Account_ClearItems);
                    sFMiddlewareLogMessage.gnq = "Backpack Wipe by " + sFGUID.getObjectSpaceGUID();
                    sFMiddlewareLogMessage.biur = cej2.ResourceType + " " + cej2.gjm;
                    this.MessageDelegator.aab(sFMiddlewareLogMessage);
                }
            }
            fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.getGUID(), this.hag().getGUID());
            fwo2.rjq = 2;
            this.MessageDelegator.abf(fwo2);
            fwo fwo3 = (fwo)this.MessageDelegator.aap(7976, this.getGUID(), this.hag().getGUID());
            fwo3.rjq = 3;
            this.MessageDelegator.abf(fwo3);
        }
        if ((n & 2) != 0) {
            object2 = (cec)((SFSessionObjectPlayer)this.has()).bet().hag().fgb();
            cejArray = ((cdb)object2).fmi().fqw();
            if (cejArray != null) {
                for (cej cej2 : cejArray) {
                    if (SFResourceConstants.bup(cej2.ResourceType)) continue;
                    sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
                    sFMiddlewareLogMessage.aol = this.egl.aei();
                    sFMiddlewareLogMessage.dfe = this.egl.getGUID().getObjectSpaceGUID();
                    sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Account);
                    sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Account_ClearItems);
                    sFMiddlewareLogMessage.gnq = "Bank Wipe by " + sFGUID.getObjectSpaceGUID();
                    sFMiddlewareLogMessage.biur = cej2.ResourceType + " " + cej2.gjm;
                    this.MessageDelegator.aab(sFMiddlewareLogMessage);
                }
            }
            fwo fwo4 = (fwo)this.MessageDelegator.aap(7976, this.getGUID(), ((SFSessionObjectPlayer)this.has()).bet().hag().getGUID());
            fwo4.rjq = 2;
            this.MessageDelegator.abf(fwo4);
        }
        if ((n & 0xC) != 0 && this.egl.bae() != null && this.egl.bae().bjh()) {
            object2 = (fxr)this.MessageDelegator.aap(8001, this.getGUID(), this.egl.bae().bjm());
            ((fxr)object2).aimg = n;
            ((fxr)object2).agms = sFGUID;
            this.MessageDelegator.abc((SFMessageBase)object2);
        }
    }

    private void aaa(gbr gbr2) {
        cdj[] cdjArray;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleMonitorItemListRequestMessage: MessageDelegator is null");
            return;
        }
        Object object = this.hag().fgb().fmi().fqw();
        if (object == null) {
            cdjArray = new cdj[]{};
        } else {
            cdjArray = new cdj[((cej[])object).length];
            for (int i = 0; i < ((cej[])object).length; ++i) {
                cdjArray[i] = new cdj();
                cdjArray[i].gjm = object[i].gjm;
                cdjArray[i].ResourceType = object[i].ResourceType;
            }
        }
        gbs gbs2 = (gbs)this.MessageDelegator.aap(26633, this.getGUID(), gbr2.pzh);
        gbs2.dqb = this.egl.awb();
        gbs2.blt(gbr2.hqo());
        gbs2.aisa = cdjArray;
        gbs2.aisb = 1;
        this.MessageDelegator.abc(gbs2);
        object = ((SFSessionObjectPlayer)this.has()).bet().hag().fgb().fmi().fqw();
        if (object == null) {
            cdjArray = new cdj[]{};
        } else {
            cdjArray = new cdj[((cej[])object).length];
            for (int i = 0; i < ((cej[])object).length; ++i) {
                cdjArray[i] = new cdj();
                cdjArray[i].gjm = object[i].gjm;
                cdjArray[i].ResourceType = object[i].ResourceType;
            }
        }
        gbs gbs3 = (gbs)this.MessageDelegator.aap(26633, this.getGUID(), gbr2.pzh);
        gbs3.dqb = this.egl.awb();
        gbs3.blt(gbr2.hqo());
        gbs3.aisa = cdjArray;
        gbs3.aisb = 2;
        this.MessageDelegator.abc(gbs3);
        object = ((SFSessionObjectPlayer)this.has()).beu().hag().fgb().fmi().fqw();
        if (object == null) {
            cdjArray = new cdj[]{};
        } else {
            cdjArray = new cdj[((cej[])object).length];
            for (int i = 0; i < ((cej[])object).length; ++i) {
                cdjArray[i] = new cdj();
                cdjArray[i].gjm = object[i].gjm;
                cdjArray[i].ResourceType = object[i].ResourceType;
            }
        }
        gbs gbs4 = (gbs)this.MessageDelegator.aap(26633, this.getGUID(), gbr2.pzh);
        gbs4.dqb = this.egl.awb();
        gbs4.blt(gbr2.hqo());
        gbs4.aisa = cdjArray;
        gbs4.aisb = 6;
        this.MessageDelegator.abc(gbs4);
        if (this.egl.auz() != null && !this.egl.auz().equals(SFGUID.RESERVED_GUID)) {
            object = (gbr)this.MessageDelegator.aap(26632, gbr2.aej(), this.egl.auz());
            ((gbt)object).blt(gbr2.hqo());
            ((gbr)object).pzh = gbr2.pzh;
            ((gbr)object).dqb = gbr2.dqb;
            this.MessageDelegator.abc((SFMessageBase)object);
        }
        if (this.egl.bae() != null && this.egl.bae().bjh()) {
            object = (gbr)this.MessageDelegator.aap(26632, gbr2.aej(), this.egl.bae().bjm());
            ((gbt)object).blt(gbr2.hqo());
            ((gbr)object).pzh = gbr2.pzh;
            ((gbr)object).dqb = gbr2.dqb;
            this.MessageDelegator.abc((SFMessageBase)object);
        }
    }

    public void aat(feg feg2) {
        if (feg2.agzy == null) {
            return;
        }
        feg2.agzy = feg2.agzy.trim();
        ewr ewr2 = (ewr)this.MessageDelegator.aap(18733, this.getGUID(), net.aagg);
        ewr2.nhn = this.nhc++;
        ewr2.gql = feg2.agzy;
        if (this.rrn == null) {
            this.rrn = ner.rzt();
        }
        this.rrn.put(ewr2.nhn, feg2);
        this.MessageDelegator.abc(ewr2);
    }

    private void aab(fek fek2) {
        if (fek2.rjq <= 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCommandPlayerMessage() OperationType is invalid..");
            return;
        }
        switch (fek2.rjq) {
            case 1: {
                if (fek2.dqb == null) {
                    nhv.aav(5, "SFPlayerObjectServer", "handleCommandPlayerMessage(SUMMON_PLAYER) PlayerName is null.");
                    return;
                }
                foq foq2 = (foq)this.MessageDelegator.aap(9248, this.GUID, this.MessageDelegator.getGUID());
                foq2.hig = SFFunctionConstants.nja;
                foq2.SourceObjectGUID = this.GUID;
                foq2.TargetObjectGUID = this.GUID;
                foq2.ahwr = fek2.dqb;
                this.MessageDelegator.abd(foq2);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerObjectServer", "handleCommandPlayerMessage() Invalid operationtype provided: " + fek2.rjq);
                return;
            }
        }
    }

    private void aaa(fel fel2) {
        if (!this.egl.azx().hasCommandPrintConfigAccess(fel2)) {
            return;
        }
        SFGUID sFGUID = net.acu(net.bpdb, fel2.aej().getNodeID());
        this.aat(sFGUID, "Gamelogic config options:");
        this.aat(sFGUID, "AUTO_PARRY = " + ddt.tww);
        this.aat(sFGUID, "AUTOSTACK_NEW_ITEMS = " + ddt.twx);
        this.aat(sFGUID, "DO_DECAPITATE = " + ddt.twy);
        this.aat(sFGUID, "DO_HEADBASH = " + ddt.twz);
        this.aat(sFGUID, "ENABLE_ADMIN_COMMANDS_IN_STANDALONE = " + ddt.txa);
        this.aat(sFGUID, "ENABLE_ANY_REGENERATION = " + this.ret.gzo());
        this.aat(sFGUID, "ENABLE_GLOBAL_REGENERATION = " + ddt.txb);
        this.aat(sFGUID, "ENABLE_HEALTH_REGENERATION = " + this.ret.big(352));
        this.aat(sFGUID, "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS = " + ddt.txd);
        this.aat(sFGUID, "ENTER_DEATH = " + ddt.txf);
        this.aat(sFGUID, "ENTER_GANKMODE = " + ddt.txg);
        this.aat(sFGUID, "OVERRIDE_CHARGING_TIMERS = " + ddt.txh);
        this.aat(sFGUID, "OVERRIDE_ENCHANTMENT_TIMER = " + ddt.txj);
        this.aat(sFGUID, "OVERRIDE_RECALL_TIMERS = " + ddt.txk);
        this.aat(sFGUID, "OVERRIDE_RESTART_BLOCKING_TIMERS = " + ddt.txl);
        this.aat(sFGUID, "OVERRIDE_TELEPORT_TIMERS = " + ddt.txm);
        this.aat(sFGUID, "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION = " + ddt.txn);
        this.aat(sFGUID, "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE = " + ddt.txo);
        this.aat(sFGUID, "PERFORM_EFFECT_USE_LAYER_STACKABLE = " + ddt.txp);
        this.aat(sFGUID, "SKIP_INVULNERABILITY_AFTER_SPAWNING = " + ddt.txw);
        this.aat(sFGUID, "TARGET_SELF = " + ddt.txx);
        this.aat(sFGUID, "USE_COMMON_WEAPON_PROPERTY_VALUES = " + ddt.txz);
        this.aat(sFGUID, "USE_SHORT_CORPSE_TIMER = " + ddt.tya);
        this.aat(sFGUID, "USE_SHORT_GANKMODE_TIMER = " + ddt.tyb);
        this.aat(sFGUID, "VISUALIZE_TARGET_HARVESTING = false");
        this.aat(sFGUID, "AI config options:");
        this.aat(sFGUID, "ENABLE_IDLE = " + SFAIConstants.jac);
        this.aat(sFGUID, "ENABLE_GLOBAL_DESPAWNING = " + SFAIConstants.jaa);
        this.aat(sFGUID, "ENABLE_GLOBAL_SPAWNING = " + SFAIConstants.jab);
        this.aat(sFGUID, "ENABLE_MONSTERS_ENTER_GANKMODE = " + SFAIConstants.jae);
        this.aat(sFGUID, "ENABLE_THREAT_TABLE = " + SFAIConstants.cdyo);
        this.aat(sFGUID, "ENABLE_GROUP_STRATEGY = " + SFAIConstants.cdyx);
        this.aat(sFGUID, "ENABLE_MOB_FEAR = " + SFAIConstants.cdyy);
        this.aat(sFGUID, "ENABLE_ANTI_CIRCLE_TURN = " + SFAIConstants.cdzd);
    }

    private void aaa(fem fem2) {
        if (fem2.ConfigType <= 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCommandSetConfigMessage() ConfigType is invalid.");
            return;
        }
        if (!this.egl.azx().hasCommandSetConfigAccess(fem2)) {
            return;
        }
        String string = null;
        switch (fem2.ConfigType) {
            case 1: {
                string = "AUTO_PARRY";
                ddt.tww = fem2.afmx;
                break;
            }
            case 2: {
                string = "AUTOSTACK_NEW_ITEMS";
                ddt.twx = fem2.afmx;
                break;
            }
            case 3: {
                string = "DO_DECAPITATE";
                ddt.twy = fem2.afmx;
                break;
            }
            case 4: {
                string = "DO_HEADBASH";
                ddt.twz = fem2.afmx;
                break;
            }
            case 5: {
                string = "ENABLE_ADMIN_COMMANDS_IN_STANDALONE";
                ddt.txa = fem2.afmx;
                break;
            }
            case 6: {
                string = "ENABLE_ANY_REGENERATION";
                this.ret.aog(fem2.afmx);
                break;
            }
            case 7: {
                string = "ENABLE_GLOBAL_REGENERATION";
                ddt.txb = fem2.afmx;
                break;
            }
            case 8: {
                string = "ENABLE_HEALTH_REGENERATION";
                this.ret.aab(352, fem2.afmx, "COMMAND");
                break;
            }
            case 9: {
                string = "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS";
                ddt.txd = fem2.afmx;
                break;
            }
            case 10: {
                string = "ENTER_DEATH";
                ddt.txf = fem2.afmx;
                break;
            }
            case 11: {
                string = "ENTER_GANKMODE";
                ddt.txg = fem2.afmx;
                break;
            }
            case 12: {
                string = "OVERRIDE_CHARGING_TIMERS";
                ddt.txh = fem2.afmx;
                break;
            }
            case 13: {
                string = "OVERRIDE_ENCHANTMENT_TIMER";
                ddt.txj = fem2.afmx;
                break;
            }
            case 14: {
                string = "OVERRIDE_RECALL_TIMERS";
                ddt.txk = fem2.afmx;
                break;
            }
            case 15: {
                string = "OVERRIDE_RESTART_BLOCKING_TIMERS";
                ddt.txl = fem2.afmx;
                break;
            }
            case 16: {
                string = "OVERRIDE_TELEPORT_TIMERS";
                ddt.txm = fem2.afmx;
                break;
            }
            case 17: {
                string = "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION";
                ddt.txn = fem2.afmx;
                break;
            }
            case 18: {
                string = "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE";
                ddt.txo = fem2.afmx;
                break;
            }
            case 19: {
                string = "PERFORM_EFFECT_USE_LAYER_STACKABLE";
                ddt.txp = fem2.afmx;
                break;
            }
            case 20: {
                string = "SKIP_INVULNERABILITY_AFTER_SPAWNING";
                ddt.txw = fem2.afmx;
                break;
            }
            case 21: {
                string = "TARGET_SELF";
                ddt.txx = fem2.afmx;
                break;
            }
            case 22: {
                string = "USE_COMMON_WEAPON_PROPERTY_VALUES";
                ddt.txz = fem2.afmx;
                break;
            }
            case 23: {
                string = "USE_SHORT_CORPSE_TIMER";
                ddt.tya = fem2.afmx;
                break;
            }
            case 24: {
                string = "USE_SHORT_GANKMODE_TIMER";
                ddt.tyb = fem2.afmx;
                break;
            }
            case 25: {
                string = "VISUALIZE_TARGET_HARVESTING";
                break;
            }
            case 33: {
                string = "ENABLE_IDLE";
                SFAIConstants.jac = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(33, fem2.afmx);
                break;
            }
            case 30: {
                string = "ENABLE_BATTLE_ROYAL";
                SFAIConstants.izz = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(30, fem2.afmx);
                break;
            }
            case 31: {
                string = "ENABLE_GLOBAL_DESPAWNING";
                SFAIConstants.jaa = fem2.afmx;
                if (SFAIConstants.jaa) {
                    SFAIConstants.jab = false;
                }
                if (SFDarkfallConfig.sah()) break;
                this.aao(31, fem2.afmx);
                break;
            }
            case 32: {
                string = "ENABLE_GLOBAL_SPAWNING";
                SFAIConstants.jab = fem2.afmx;
                if (SFAIConstants.jab) {
                    SFAIConstants.jaa = false;
                }
                if (SFDarkfallConfig.sah()) break;
                this.aao(32, fem2.afmx);
                break;
            }
            case 34: {
                string = "ENABLE_MONSTERS_CHATTER";
                SFAIConstants.jad = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(34, fem2.afmx);
                break;
            }
            case 35: {
                string = "ENABLE_MONSTERS_ENTER_GANKMODE";
                SFAIConstants.jae = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(35, fem2.afmx);
                break;
            }
            case 42: {
                string = "ENABLE_THREAT_TABLE";
                SFAIConstants.cdyo = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(42, fem2.afmx);
                break;
            }
            case 43: {
                string = "ENABLE_GROUP_STRATEGY";
                SFAIConstants.cdyx = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(43, fem2.afmx);
                break;
            }
            case 44: {
                string = "ENABLE_MOB_FEAR";
                SFAIConstants.cdyy = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(44, fem2.afmx);
                break;
            }
            case 45: {
                string = "ENABLE_ANTI_CIRCLE_TURN";
                SFAIConstants.cdzd = fem2.afmx;
                if (SFDarkfallConfig.sah()) break;
                this.aao(45, fem2.afmx);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerObjectServer", "handleCommandSetConfigMessage() Invalid configtype provided: " + fem2.ConfigType);
                return;
            }
        }
    }

    private void aaa(fen fen2) {
        if (this.hgt()) {
            return;
        }
        if (fen2.ahbw <= 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCommandSetNameMessage() NameType is invalid.");
            return;
        }
        if (fen2.Name == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCommandSetNameMessage() Name is null.");
            return;
        }
        if (!this.egl.azx().hasCommandSetNameAccess(fen2)) {
            return;
        }
        switch (fen2.ahbw) {
            case 1: {
                this.egl.acw(fen2.Name);
                break;
            }
            case 2: {
                this.egl.acx(fen2.Name);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerObjectServer", "handleCommandSetNameMessage() Invalid nametype provided: " + fen2.ahbw);
                return;
            }
        }
    }

    private void aaa(feo feo2) {
        if (feo2.pti <= 0) {
            return;
        }
        if (!this.egl.azx().hasCommandSetPropertyAccess(feo2)) {
            return;
        }
        String string = null;
        switch (feo2.pti) {
            case 1: {
                string = "AI_GLOBAL_RESPAWN_DELAY";
                SFAIConstants.izv = feo2.afnf;
                if (SFDarkfallConfig.sah()) break;
                this.aas(1, feo2.afnf);
                break;
            }
            case 2: {
                string = "INVENTORY_MAX_WEIGHT";
                SFInventoryConstants.omf = !this.egl.bas() ? feo2.afnf : 350.0f;
                this.rev.fgb().ahi(SFInventoryConstants.omf);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerObjectServer", "handleCommandSetPropertyMessage() Invalid propertytype provided: " + feo2.pti);
                return;
            }
        }
    }

    private void aaa(fep fep2) {
        if (fep2.agvg <= 0) {
            return;
        }
        if (!this.egl.azx().hasCommandSpecialEffectAccess(fep2)) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.rcs.isy().getGUID(), net.bpfx);
        gsk2.SpecialEffectType = fep2.SpecialEffectType;
        gsk2.StartTime = 0.0;
        gsk2.ajti = true;
        gsk2.TargetPosition = this.gdz().gav();
        gsk2.ajtk = 0;
        switch (fep2.agvg) {
            case 1: {
                gsk2.TargetObjectGUID = null;
                break;
            }
            case 2: {
                gsk2.TargetObjectGUID = this.gdz().getGUID();
                break;
            }
            default: {
                return;
            }
        }
        this.MessageDelegator.abd(gsk2);
    }

    public void aau(feg feg2) {
        Set set2;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleClanCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (feg2.dqb == null || feg2.dqb.length() == 0) {
            nhv.aav(5, "SFPlayerObjectServer", "handleClanCommandMessage() : No clan name provided!");
            assert (false);
            return;
        }
        if (this.rsj == null) {
            this.rsj = ner.rzk();
        }
        if ((set2 = (Set)this.rsj.get(feg2.dqb.toLowerCase())) == null) {
            set2 = ner.rzl();
            set2.add(feg2);
            this.rsj.put(feg2.dqb.toLowerCase(), set2);
        } else {
            for (Object object : set2) {
                if (((feg)object).rjq != feg2.rjq) continue;
                return;
            }
            set2.add(feg2);
        }
        if (this.rsi == null) {
            this.rsi = ner.rzk();
        }
        if (!this.rsi.containsValue(feg2.dqb.toLowerCase())) {
            Object object;
            String string = "SELECT ClanGUID FROM clan_names WHERE ClanName = " + this.aoj(feg2.dqb) + " AND GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx;
            this.rsi.put(this.rsf, feg2.dqb.toLowerCase());
            object = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
            ((mam)object).blg("Darkfall_Read");
            ((mam)object).dmf(this.rsf++);
            ((mam)object).blh(string);
            this.MessageDelegator.aab((SFMiddlewareMessage)object);
        }
    }

    private String aoj(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('\'');
        for (int i = 0; i < string.length(); ++i) {
            if (string.charAt(i) == '\'') {
                stringBuilder.append("\\'");
                continue;
            }
            if (string.charAt(i) == '\\') {
                stringBuilder.append("\\\\");
                continue;
            }
            stringBuilder.append(string.charAt(i));
        }
        stringBuilder.append('\'');
        return stringBuilder.toString();
    }

    private void aaa(man man2) {
        String string;
        feg feg2;
        feg feg3;
        cts cts2;
        String string2;
        String string3 = string2 = this.rsi == null ? null : (String)this.rsi.remove(man2.qqw());
        if (string2 != null) {
            Set set2 = (Set)this.rsj.remove(string2);
            if (set2 == null || set2.isEmpty()) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : No commands waiting for clan GUID look-up for indicated clan name! Clan Name: " + string2);
                assert (false);
                return;
            }
            noo noo2 = man2.qrc();
            if (man2.qrc().lrj() != 0) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : SQL result message indicates an error occurred! Error Code: " + noo2.lrj());
                assert (false);
                return;
            }
            if (man2.qrc().sql().length == 0) {
                for (feg feg4 : set2) {
                    SFGUID sFGUID = net.aal(net.bpdb, feg4.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
                    this.aau(sFGUID, feg4.agzy + " Command Invalid! No clan could be found matching the supplied name, '" + string2 + "'!");
                }
                return;
            }
            SFGUID sFGUID = null;
            noj noj2 = noo2.sql()[0].sqn()[0];
            try {
                sFGUID = SFGUID.fromLong(Long.parseLong(noj2.toString()));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (sFGUID == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : Unable to parse GUID returned from the database! GUID Field: " + noj2.toString());
                assert (false);
                return;
            }
            for (feg feg5 : set2) {
                this.aaa(sFGUID, feg5);
            }
            return;
        }
        cts cts3 = cts2 = this.rss == null ? null : (cts)this.rss.get(man2.qqw());
        if (cts2 != null) {
            cts2.abh(man2);
            if (cts2.hda()) {
                this.rss.remove(man2.qqw());
                this.aaa(net.aal(net.bpdb, cts2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID()), cts2.hdb());
            }
            return;
        }
        feg feg6 = feg3 = this.rsz == null ? null : (feg)this.rsz.remove(man2.qqw());
        if (feg3 != null) {
            noo noo3 = man2.qrc();
            if (man2.qrc().lrj() != 0) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : SQL result message indicates an error occurred! Error Code: " + noo3.lrj());
                assert (false);
                return;
            }
            if (man2.qrc().sql().length == 0) {
                SFGUID sFGUID = net.aal(net.bpdb, feg3.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
                this.aau(sFGUID, "No clan could be found matching the supplied name, '" + feg3.dqb + "'!");
                return;
            }
            SFGUID sFGUID = null;
            noj noj3 = noo3.sql()[0].sqn()[0];
            try {
                sFGUID = SFGUID.fromLong(Long.parseLong(noj3.toString()));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (sFGUID == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : Unable to parse GUID returned from the database! GUID Field: " + noj3.toString());
                assert (false);
                return;
            }
            if (this.rta == null) {
                this.rta = ner.rzk();
            }
            this.rta.put(this.rsg, feg3);
            gbr gbr2 = (gbr)this.MessageDelegator.aap(26632, this.GUID, sFGUID);
            gbr2.pzh = this.GUID;
            gbr2.dqb = feg3.dqb;
            gbr2.nhn = this.rsg++;
            this.MessageDelegator.abd(gbr2);
            return;
        }
        feg feg7 = feg2 = this.rtm == null ? null : (feg)this.rtm.remove(man2.qqw());
        if (feg2 != null) {
            SFGUID sFGUID = net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
            noo noo4 = man2.qrc();
            if (man2.qrc().lrj() != 0) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : SQL result message indicates an error occurred! Error Code: " + noo4.lrj());
                this.aau(sFGUID, "Announcement Message Failed with SQL Error !");
                assert (false);
                return;
            }
            this.aat(sFGUID, "Announcement Added successfully");
            String string4 = feg2.agzy == null ? "" : feg2.agzy;
            String string5 = and.aee(string4);
            int n = net.bmw(this.GUID);
            String string6 = "SELECT AnnouncementID FROM darkfall.announcement WHERE CharacterID=" + n + " AND Message='" + string5 + "' AND Active=1 ORDER BY AnnouncementID DESC LIMIT 1";
            if (this.rtn == null) {
                this.rtn = ner.rzk();
            }
            this.rtn.put(this.rsf, string4);
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string6);
            mam2.dmf(this.rsf++);
            this.MessageDelegator.aab(mam2);
            return;
        }
        String string7 = string = this.rtn == null ? null : (String)this.rtn.remove(man2.qqw());
        if (string != null) {
            if (man2.qrc().lrj() != 0) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : Announcement fetch failed with SQL error: " + man2.qrc().lrj());
                return;
            }
            if (man2.qrc().sql() == null || man2.qrc().sql().length == 0) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : Announcement fetch returned no rows; row will appear on next scheduled scan.");
                return;
            }
            int n = 0;
            noj[] nojArray = man2.qrc().sql()[0].sqn();
            if (nojArray == null || nojArray.length == 0 || nojArray[0] == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : Announcement fetch returned a row with no fields.");
                return;
            }
            try {
                n = Integer.parseInt(nojArray[0].toString());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (n <= 0) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : Failed to parse AnnouncementID for live broadcast.");
                return;
            }
            env env2 = (env)this.MessageDelegator.aap(29698, this.GUID, net.bozb);
            env2.bgp = n;
            env2.dfe = net.bmw(this.GUID);
            env2.bgq = System.currentTimeMillis();
            env2.ahu = string;
            this.MessageDelegator.abd(env2);
            eva eva2 = (eva)this.MessageDelegator.aap(2346, this.GUID, net.bozb);
            eva2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal();
            eva2.agbr = string;
            this.MessageDelegator.abc(eva2);
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleSQLResultMessage() : No query-awaiting-result found that matches the context of the received result message! ResultContext: " + man2.qqw());
        assert (false);
    }

    private void aaa(SFGUID sFGUID, feg feg2) {
        switch (feg2.rjq) {
            case 31: {
                this.aab(sFGUID, feg2);
                break;
            }
            case 32: {
                this.aac(sFGUID, feg2);
                break;
            }
            case 33: {
                this.aad(sFGUID, feg2);
                break;
            }
            case 34: {
                this.aae(sFGUID, feg2);
                break;
            }
        }
    }

    private void aab(SFGUID sFGUID, feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "processClanInfoCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.rsk == null) {
            this.rsk = ner.rzk();
        }
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, sFGUID);
        fag2.nhn = this.rsg;
        fag2.acom = true;
        this.rsk.put(this.rsg++, new ctu(feg2.dqb, sFGUID, feg2.aej()));
        this.MessageDelegator.abd(fag2);
    }

    private void aac(SFGUID sFGUID, feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "processClanMembersCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.rsl == null) {
            this.rsl = ner.rzk();
        }
        ctv ctv2 = new ctv(feg2.dqb, sFGUID, feg2.aej(), feg2.agzz, (int)feg2.ahaa);
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, sFGUID);
        fag2.nhn = this.rsg;
        fag2.acom = true;
        this.rsl.put(this.rsg++, ctv2);
        this.MessageDelegator.abd(fag2);
    }

    private void aad(SFGUID sFGUID, feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "processClanRelationsCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.rsm == null) {
            this.rsm = ner.rzk();
        }
        ctw ctw2 = new ctw(feg2.dqb, sFGUID, feg2.aej());
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, sFGUID);
        fag2.nhn = this.rsg;
        fag2.acom = true;
        this.rsm.put(this.rsg++, ctw2);
        this.MessageDelegator.abd(fag2);
    }

    private void aae(SFGUID sFGUID, feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "processClanHoldingsCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.rsn == null) {
            this.rsn = ner.rzk();
        }
        if (this.rso == null) {
            this.rso = ner.rzk();
        }
        ctt ctt2 = new ctt(feg2.dqb, sFGUID, feg2.aej());
        ctt2.bjh(this.rsg);
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, sFGUID);
        fag2.acom = true;
        fag2.nhn = this.rsg;
        ewl ewl2 = (ewl)this.MessageDelegator.aap(18702, this.GUID, sFGUID);
        ewl2.acom = true;
        ewl2.agha = true;
        ewl2.nhn = this.rsg;
        this.rsn.put(this.rsg++, ctt2);
        this.MessageDelegator.abd(fag2);
        this.MessageDelegator.abd(ewl2);
    }

    private void aab(fah fah2) {
        ctr ctr2;
        ctt ctt2;
        ctw ctw2;
        ctv ctv2;
        ctu ctu2;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleClanInfoResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        ctu ctu3 = ctu2 = this.rsk == null ? null : (ctu)this.rsk.get(fah2.hqo());
        if (ctu2 != null) {
            ctu2.aaf(fah2);
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, fah2.ees());
            ery2.acom = true;
            ery2.nhn = fah2.hqo();
            this.MessageDelegator.abd(ery2);
            return;
        }
        ctv ctv3 = ctv2 = this.rsl == null ? null : (ctv)this.rsl.get(fah2.hqo());
        if (ctv2 != null) {
            ctv2.aaf(fah2);
            fbd fbd2 = (fbd)this.MessageDelegator.aap(13845, this.GUID, ctv2.auz());
            fbd2.blt(fah2.hqo());
            fbd2.acom = true;
            fbd2.afxf = ctv2.hcx();
            fbd2.afxe = ctv2.hcw();
            fbd2.aggz = SFDarkfallConfig$SortSearchBy.RANK.ordinal();
            fbd2.ablp = "desc";
            fbd2.dqd = this.GUID;
            this.MessageDelegator.abd(fbd2);
            return;
        }
        ctw ctw3 = ctw2 = this.rsm == null ? null : (ctw)this.rsm.get(fah2.hqo());
        if (ctw2 != null) {
            boolean bl = ctw2.hdh() == null;
            ctw2.aaf(fah2);
            if (bl) {
                fch fch2 = (fch)this.MessageDelegator.aap(13843, this.GUID, ctw2.auz());
                fch2.dqd = ctw2.hdh();
                fch2.afxf = 500;
                fch2.afxe = 0;
                fch2.agqw = true;
                fch2.aboi = Filters$PoliticFilters.ALLIED.ordinal();
                fch2.acom = true;
                fch2.nhn = fah2.hqo();
                this.MessageDelegator.abd(fch2);
            }
            if (ctw2.hda()) {
                this.rsm.remove(fah2.hqo());
                this.aaa(net.aal(net.bpdb, ctw2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID()), ctw2.hdg());
            }
            return;
        }
        ctt ctt3 = ctt2 = this.rsn == null ? null : (ctt)this.rsn.get(fah2.hqo());
        if (ctt2 != null) {
            ctt2.aaf(fah2);
            if (ctt2.hda()) {
                this.rsn.remove(fah2.hqo());
                this.aaa(net.aal(net.bpdb, ctt2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID()), ctt2.hdg());
            }
            return;
        }
        ctr ctr3 = ctr2 = this.rst == null ? null : (ctr)this.rst.get(fah2.hqo());
        if (ctr2 != null) {
            ctr2.aaf(fah2);
            evm evm2 = (evm)this.MessageDelegator.aap(18718, this.GUID, ctr2.bod());
            evm2.acom = true;
            evm2.aget = SFClanAccessLevelType.SupremeGeneral.ordinal();
            evm2.ages = ctr2.hcz();
            evm2.ager = ctr2.ees();
            evm2.afxf = ctr2.hcx();
            evm2.afxe = ctr2.hcw();
            if (this.rsu == null) {
                this.rsu = ner.rzk();
            }
            this.rsu.put(ctr2.bod(), fah2.hqo());
            this.MessageDelegator.abd(evm2);
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleClanInfoResponseMessage() : No request found awaiting received response! Message Tag: " + fah2.hqo() + ", Clan Name: " + fah2.awc());
        assert (false);
    }

    private void aaa(erz erz2) {
        ctr ctr2;
        nhz nhz2;
        ctu ctu2;
        ctu ctu3 = ctu2 = this.rsk == null ? null : (ctu)this.rsk.get(erz2.hqo());
        if (ctu2 != null) {
            ctu2.aae(erz2);
            if (ctu2.hda()) {
                this.rsk.remove(erz2.hqo());
                this.aaa(net.aal(net.bpdb, ctu2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID()), ctu2.hdg());
            }
            return;
        }
        nhz nhz3 = nhz2 = this.rso == null ? null : (nhz)this.rso.remove(erz2.hqo());
        if (nhz2 != null) {
            erz2.blt((Integer)nhz2.bszv);
            ((ctt)nhz2.bszw).aae(erz2);
            if (((ctt)nhz2.bszw).hda()) {
                this.rsn.remove(((ctt)nhz2.bszw).hdf());
                this.aaa(net.aal(net.bpdb, ((ctt)nhz2.bszw).hcy().getNodeID(), this.GUID.getObjectSpaceGUID()), ((ctt)nhz2.bszw).hdg());
            }
            return;
        }
        ctr ctr3 = ctr2 = this.rst == null ? null : (ctr)this.rst.get(erz2.hqo());
        if (ctr2 != null) {
            ctr2.aae(erz2);
            if (ctr2.hda()) {
                this.rst.remove(erz2.hqo());
                SFGUID sFGUID = net.aal(net.bpdb, ctr2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID());
                this.aaa(sFGUID, ctr2.hdb());
            }
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleCharacterNamedPropertiesResponseMessage() : No request found awaiting response! Message Tag: " + erz2.hqo() + ", Character GUID: " + String.valueOf(erz2.aek()));
        assert (false);
    }

    private void aab(fbe fbe2) {
        ctv ctv2;
        ctv ctv3 = ctv2 = this.rsl == null ? null : (ctv)this.rsl.get(fbe2.hqo());
        if (ctv2 != null) {
            ctv2.aaa(fbe2);
            if (ctv2.hda()) {
                this.rsl.remove(fbe2.hqo());
                this.aaa(net.aal(net.bpdb, ctv2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID()), ctv2.hdg());
            }
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleClanMembersResponseMessage() : No request found awaiting response! Message Tag: " + fbe2.hqo());
        assert (false);
    }

    private void aab(fci fci2) {
        ctw ctw2;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleClanPoliticsResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        ctw ctw3 = ctw2 = this.rsm == null ? null : (ctw)this.rsm.get(fci2.nhn);
        if (ctw2 != null) {
            fbh fbh2;
            SFGUID[] sFGUIDArray = ctw2.aaa(fci2);
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                fbh2 = (fag)this.MessageDelegator.aap(13825, this.GUID, sFGUIDArray[i]);
                fbh2.acom = true;
                fbh2.nhn = fci2.nhn;
                this.MessageDelegator.abd(fbh2);
            }
            SFClanPoliticsTypes sFClanPoliticsTypes = ctw2.hdj();
            if (sFClanPoliticsTypes != null) {
                fbh2 = (fch)this.MessageDelegator.aap(13843, this.GUID, ctw2.auz());
                ((fch)fbh2).dqd = ctw2.hdh();
                ((fch)fbh2).afxf = 500;
                ((fch)fbh2).afxe = 0;
                ((fch)fbh2).agqw = true;
                ((fch)fbh2).aboi = sFClanPoliticsTypes.ordinal();
                ((fch)fbh2).acom = true;
                ((fch)fbh2).nhn = fci2.nhn;
                this.MessageDelegator.abd(fbh2);
            } else if (ctw2.hda()) {
                this.rsm.remove(fci2.hqo());
                this.aaa(net.aal(net.bpdb, ctw2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID()), ctw2.hdg());
            }
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleClanPoliticsResponseMessage() : No request found awaiting response! Message Tag: " + fci2.nhn);
        assert (false);
    }

    private void aaa(ewm ewm2) {
        ctt ctt2;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCityInformationResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        ctt ctt3 = ctt2 = this.rsn == null ? null : (ctt)this.rsn.get(ewm2.hqo());
        if (ctt2 != null) {
            ctt2.aab(ewm2);
            if (ewm2.aghe != null) {
                for (int i = 0; i < ewm2.aghe.length; ++i) {
                    eww eww2 = (eww)this.MessageDelegator.aap(18720, this.GUID, ewm2.aghe[i]);
                    eww2.acom = true;
                    eww2.aft = 2;
                    eww2.blt(this.rsh);
                    this.rso.put(this.rsh++, new nhz(i, ctt2));
                    this.MessageDelegator.abd(eww2);
                }
            }
            if (ctt2.hda()) {
                this.rsn.remove(ewm2.hqo());
                this.aaa(net.aal(net.bpdb, ctt2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID()), ctt2.hdg());
            }
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleCityInformationResponseMessage() : No request found awaiting response! Message Tag: " + ewm2.nhn);
        assert (false);
    }

    private void aaa(ewx ewx2) {
        nhz nhz2;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCityInformationResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        nhz nhz3 = nhz2 = this.rso == null ? null : (nhz)this.rso.get(ewx2.hqo());
        if (nhz2 != null) {
            int n = ewx2.hqo();
            ewx2.blt((Integer)nhz2.bszv);
            ((ctt)nhz2.bszw).aab(ewx2);
            if (ewx2.kzm != null) {
                ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, ewx2.kzm);
                ery2.acom = true;
                ery2.nhn = n;
                this.MessageDelegator.abd(ery2);
            }
            if (((ctt)nhz2.bszw).hda()) {
                this.rso.remove(ewx2.hqo());
                this.rsn.remove(((ctt)nhz2.bszw).hdf());
                this.aaa(net.aal(net.bpdb, ((ctt)nhz2.bszw).hcy().getNodeID(), this.GUID.getObjectSpaceGUID()), ((ctt)nhz2.bszw).hdg());
            }
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleCityMayorResponseMessage() : No request found awaiting response! Message Tag: " + ewx2.hqo());
        assert (false);
    }

    public void aav(feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleClanCityOwnerCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.rsp == null) {
            this.rsp = ner.rzk();
        }
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.GUID, net.aagg);
        ewp2.nhn = this.rsg;
        ewp2.acom = true;
        this.rsp.put(this.rsg++, feg2);
        this.MessageDelegator.abd(ewp2);
    }

    public void aaw(feg feg2) {
        if (this.rsq == null) {
            this.rsq = ner.rzk();
        }
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.GUID, net.aagg);
        ewp2.nhn = this.rsg;
        ewp2.acom = true;
        this.rsq.put(this.rsg++, feg2);
        this.MessageDelegator.abd(ewp2);
    }

    private void aaa(ewq ewq2) {
        nhz nhz2;
        fdx fdx2;
        ctr ctr2;
        feg feg2;
        feg feg3 = feg2 = this.rsp == null ? null : (feg)this.rsp.remove(ewq2.nhn);
        if (feg2 != null) {
            Set set2 = ner.rzl();
            if (feg2.ahab) {
                for (var4_6 = 0; var4_6 < ewq2.aghr.length; ++var4_6) {
                    if (!ewq2.aghr[var4_6].matches(feg2.dqb)) continue;
                    set2.add(var4_6);
                }
            } else {
                for (var4_6 = 0; var4_6 < ewq2.aghr.length; ++var4_6) {
                    if (!ewq2.aghr[var4_6].toLowerCase().contains(feg2.dqb.toLowerCase())) continue;
                    set2.add(var4_6);
                }
            }
            if (set2.isEmpty()) {
                this.aau(net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID()), "No cities can be found that match the supplied " + (feg2.ahab ? "search string! Search String: " : "name! City Name: ") + feg2.dqb);
            } else {
                Object object = "";
                for (int i = 0; i < 50; ++i) {
                    object = (String)object + "=";
                }
                String[] stringArray = new String[set2.size() + 3];
                int n = 0;
                stringArray[n++] = object;
                stringArray[n++] = "Cities and owners that match " + (feg2.ahab ? "search string" : "city name") + ", '" + feg2.dqb + "':";
                for (Integer n2 : set2) {
                    stringArray[n++] = "City: " + ewq2.aghr[n2] + ", Current Owner: " + (String)(ewq2.aghv[n2].isEmpty() ? "No Owner!" : "'" + ewq2.aghv[n2] + "'");
                }
                stringArray[n++] = object;
                this.aaa(net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID()), stringArray);
            }
            return;
        }
        feg feg4 = feg2 = this.rsq == null ? null : (feg)this.rsq.remove(ewq2.nhn);
        if (feg2 != null) {
            for (int i = 0; i < ewq2.aghr.length; ++i) {
                if (!ewq2.aghr[i].equalsIgnoreCase(feg2.dqb)) continue;
                SFGUID sFGUID = ewq2.aght[i];
                exa exa2 = (exa)this.MessageDelegator.aap(18755, this.getGUID(), sFGUID);
                exa2.ckj(feg2.agzz);
                this.MessageDelegator.abd(exa2);
                if (this.rsr == null) {
                    this.rsr = ner.rzk();
                }
                this.rsr.put(ewq2.nhn, exa2);
                return;
            }
            this.aau(net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID()), "No cities can be found that match the supplied name! City Name: " + feg2.dqb);
            return;
        }
        ctr ctr3 = ctr2 = this.rst == null ? null : (ctr)this.rst.get(ewq2.nhn);
        if (ctr2 != null) {
            ctr2.aab(ewq2);
            if (ctr2.hda()) {
                SFGUID sFGUID = net.aal(net.bpdb, ctr2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID());
                this.rst.remove(ewq2.nhn);
                switch (ctr2.hcv()) {
                    case 1: {
                        this.aau(sFGUID, "No city found with the name, '" + ctr2.dxa() + "'!");
                        break;
                    }
                    case 2: {
                        this.aau(sFGUID, "The city, '" + ctr2.dxa() + "', is a neutral city!");
                    }
                }
            } else {
                fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, ctr2.hcz());
                fag2.acom = true;
                fag2.nhn = ewq2.nhn;
                this.MessageDelegator.abd(fag2);
            }
            return;
        }
        fdx fdx3 = fdx2 = this.rtf == null ? null : (fdx)this.rtf.remove(ewq2.nhn);
        if (fdx2 != null) {
            for (int i = 0; i < ewq2.aghr.length; ++i) {
                if (fdx2.dxa().compareToIgnoreCase(ewq2.aghr[i]) != 0) continue;
                this.aaa(fdx2, ewq2.aghw[i].equals(net.boys) ? null : ewq2.aghw[i], ewq2.aght[i]);
                return;
            }
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("No city found matching the name '" + fdx2.dxa() + "'!"));
            return;
        }
        nhz nhz3 = nhz2 = this.rtg == null ? null : (nhz)this.rtg.remove(ewq2.nhn);
        if (nhz2 != null) {
            for (int i = 0; i < ewq2.aghr.length; ++i) {
                if (((fdx)nhz2.bszv).dxa().compareToIgnoreCase(ewq2.aghr[i]) != 0) continue;
                this.aaa((fdx)nhz2.bszv, (SFGUID)nhz2.bszw, ewq2.aght[i]);
                return;
            }
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("No city found matching the name '" + ((fdx)nhz2.bszv).dxa() + "'!"));
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleCityListResponseMessage() : No request found awaiting response! Message Tag: " + ewq2.nhn);
        assert (false);
    }

    public void aax(feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleClanCityHistoryCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        cts cts2 = new cts(feg2.dqb, feg2.aej());
        if (this.rss == null) {
            this.rss = ner.rzk();
        }
        this.rss.put(this.rsf, cts2);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(cts2.hdc());
        mam2.dmf(this.rsf);
        mam mam3 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam3.blg("Darkfall_Read");
        mam3.blh(cts2.hdd());
        mam3.dmf(this.rsf++);
        this.MessageDelegator.aab(mam2);
        this.MessageDelegator.aab(mam3);
    }

    public void aay(feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleClanCityHistoryCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.rst == null) {
            this.rst = ner.rzk();
        }
        ctr ctr2 = new ctr(feg2.dqb, feg2.aej(), feg2.agzz, (int)feg2.ahaa);
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.GUID, net.aagg);
        ewp2.nhn = this.rsg;
        ewp2.acom = true;
        this.rst.put(this.rsg++, ctr2);
        this.MessageDelegator.abd(ewp2);
    }

    private void aab(evn evn2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleCityBindedPlayersListResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        Integer n = this.rsu == null ? null : (Integer)this.rsu.remove(evn2.aej());
        ctr ctr2 = null;
        if (n != null) {
            ctr2 = (ctr)this.rst.get(n);
        }
        if (ctr2 != null && n != null) {
            ctr2.aaa(evn2);
            for (SFGUID sFGUID : evn2.agev) {
                ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
                ery2.acom = true;
                ery2.nhn = n;
                this.MessageDelegator.abd(ery2);
            }
            if (ctr2.hda()) {
                this.rst.remove(n);
                SFGUID sFGUID = net.aal(net.bpdb, ctr2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID());
                this.aaa(sFGUID, ctr2.hdb());
            }
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleCityBindedPlayersListResponseMessage() : No request found awaiting response! Message fromGUID: " + String.valueOf(evn2.aej()));
        assert (false);
    }

    public void aaz(feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handlePlayerBindstoneCommandMessages() : MessageDelegator is null!");
            assert (false);
            return;
        }
        switch (feg2.rjq) {
            case 38: {
                if (this.rsv == null) {
                    this.rsv = ner.rzk();
                }
                if (this.rsv.containsKey(feg2.dqb.toLowerCase())) {
                    return;
                }
                this.rsv.put(feg2.dqb.toLowerCase(), feg2);
                amm amm2 = new amm();
                amm2.ehv = 3;
                amm2.fah = feg2.dqb;
                ged ged2 = (ged)this.MessageDelegator.aap(26884, this.GUID, net.bozf);
                ged2.acom = true;
                ged2.dpi = amm2;
                ged2.nhn = -3;
                this.MessageDelegator.abd(ged2);
                break;
            }
            case 40: {
                SFGUID sFGUID;
                SFGUID sFGUID2 = sFGUID = this.rsw == null ? null : (SFGUID)this.rsw.remove(feg2.agzz);
                if (sFGUID == null) {
                    nhv.aav(5, "SFPlayerObjectServer", "handlePlayerBindstoneCommandMessages()>Case:BINDSTONE_NAME_RESPONSE : No bindstone name request found for received response! Response Tag: " + feg2.agzz + ", Message Player Name: " + feg2.dqb);
                    assert (false);
                    return;
                }
                SFGUID sFGUID3 = net.aal(net.bpdb, sFGUID.getNodeID(), this.GUID.getObjectSpaceGUID());
                this.aat(sFGUID3, "Player '" + feg2.dqb + "' is currently " + (String)(feg2.agzy == null ? "not bound to a bindstone!" : "bound to bindstone '" + feg2.agzy + "'"));
                break;
            }
        }
    }

    private void aad(gee gee2) {
        feg feg2;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleObjectInfoManagerLookupResponseMessagesForBindstoneQueries() : MessageDelegator is null!");
            assert (false);
            return;
        }
        feg feg3 = feg2 = this.rsv == null ? null : (feg)this.rsv.remove(gee2.dpi.fah.toLowerCase());
        if (feg2 == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleObjectInfoManagerLookupResponseMessagesForBindstoneQueries() : No player lookup request issued for received player data! Lookup String Key Data: " + gee2.dpi.fah + ", Message Tag: " + gee2.nhn);
            assert (false);
            return;
        }
        if (gee2.aiww == null || gee2.aiww.length == 0) {
            SFGUID sFGUID = net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
            this.aau(sFGUID, "No player found with the name, '" + feg2.dqb + "'!");
        } else {
            if (this.rsw == null) {
                this.rsw = ner.rzk();
            }
            this.rsw.put(this.rsg, feg2.aej());
            feg2.dqb = gee2.aiww[0].aai;
            feg2.bfa(gee2.aiww[0].dbz);
            feg2.aal(this.GUID);
            feg2.rjq = 39;
            feg2.agzz = this.rsg++;
            this.MessageDelegator.abd(feg2);
        }
    }

    public void aba(feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handlePlayerInventoryGameMasterMessages() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (feg2.rjq == 41) {
            int n = SFGamelogicInfo.sby().arm(feg2.agzy);
            if (n < 0) {
                SFGUID sFGUID = net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
                this.aau(sFGUID, "Resource, '" + feg2.agzy + ", is unrecognised!");
                return;
            }
        } else if (feg2.rjq == 42) {
            if (!(feg2.agzy == null || feg2.agzy.equals("all") || feg2.agzy.equals("backpack") || feg2.agzy.equals("bank") || feg2.agzy.equals("clanvault") || feg2.agzy.equals("housevault") || feg2.agzy.equals("housevendor"))) {
                SFGUID sFGUID = net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
                this.aau(sFGUID, "Source inventory parameter, '" + feg2.agzy + "', is unrecognised!");
                this.aau(sFGUID, "Must be either 'all', 'bank', 'clanvault', 'housevault' or 'housevendor'!");
                return;
            }
        } else {
            nhv.aav(5, "SFPlayerObjectServer", "handlePlayerInventoryGameMasterMessage() : Unhandled game master message operation type received! OperationType: " + feg2.rjq);
            assert (false);
            return;
        }
        if (this.rsx == null) {
            this.rsx = ner.rzk();
        }
        if (this.rsx.containsKey(feg2.dqb.toLowerCase())) {
            return;
        }
        this.rsx.put(feg2.dqb.toLowerCase(), feg2);
        amm amm2 = new amm();
        amm2.ehv = 3;
        amm2.fah = feg2.dqb;
        ged ged2 = (ged)this.MessageDelegator.aap(26884, this.GUID, net.bozf);
        ged2.dpi = amm2;
        ged2.nhn = -4;
        this.MessageDelegator.abd(ged2);
    }

    private void aae(gee gee2) {
        feg feg2;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleObjectInfoManagerLookupResponseMessagesForInventoryQueriesAndLists() : MessageDelegator is null!");
            assert (false);
            return;
        }
        feg feg3 = feg2 = this.rsx == null ? null : (feg)this.rsx.remove(gee2.dpi.fah.toLowerCase());
        if (feg2 == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleObjectInfoManagerLookupResponseMessagesForInventoryQueriesAndLists() : No player lookup request issued for received player data! Lookup String Key Data: " + gee2.dpi.fah + ", Message Tag: " + gee2.nhn);
            assert (false);
            return;
        }
        if (gee2.aiww == null || gee2.aiww.length == 0) {
            SFGUID sFGUID = net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
            this.aau(sFGUID, "No player found with the name, '" + feg2.dqb + "'!");
            return;
        }
        if (!gee2.aiww[0].bla()) {
            SFGUID sFGUID = net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
            this.aau(sFGUID, "Player, '" + gee2.aiww[0].aai + "', is off-line! Command is only valid for on-line players!");
            return;
        }
        if (this.rsy == null) {
            this.rsy = ner.rzk();
        }
        cty cty2 = new cty(feg2, gee2);
        this.rsy.put(this.rsg, cty2);
        fxf fxf2 = (fxf)this.MessageDelegator.aap(8003, this.GUID, cty2.hdl());
        fxf2.blt(this.rsg++);
        this.MessageDelegator.abd(fxf2);
    }

    private void aaa(fxf fxf2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleInvetoriesCountRequestGameMasterMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        fxf2.cpf(1);
        fxf2.cpf(2);
        if (this.egl.auz() != null && !this.egl.auz().equals(SFGUID.RESERVED_GUID)) {
            fxf2.cpf(4);
        }
        if (this.egl.bae() != null && this.egl.bae().bjh()) {
            fxf2.bfa(this.egl.bae().bjm());
            this.MessageDelegator.abd(fxf2);
        } else {
            fxg fxg2 = (fxg)this.MessageDelegator.aap(8004, this.GUID, fxf2.aej());
            fxg2.cph(fxf2.lel());
            fxg2.blt(fxf2.hqo());
            this.MessageDelegator.abd(fxg2);
        }
    }

    private void aab(fxg fxg2) {
        cty cty2;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleInvetoriesCountResponseGameMasterMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        cty cty3 = cty2 = this.rsy == null ? null : (cty)this.rsy.get(fxg2.hqo());
        if (cty2 == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleInventoriesCountResponseGameMasterMessage() : No request found for received inventories count message! Message Tag: " + fxg2.hqo());
            assert (false);
            return;
        }
        cty2.aaa(fxg2);
        if (cty2.hda()) {
            this.rsy.remove(fxg2.hqo());
            SFGUID sFGUID = net.aal(net.bpdb, cty2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID());
            this.aaa(sFGUID, cty2.hdb());
        } else {
            gbr gbr2 = (gbr)this.MessageDelegator.aap(26632, this.GUID, cty2.hdl());
            gbr2.pzh = this.GUID;
            gbr2.nhn = fxg2.hqo();
            gbr2.dqb = cty2.hdk();
            this.MessageDelegator.abd(gbr2);
        }
    }

    private void aad(gbs gbs2) {
        feg feg2;
        cty cty2;
        cty cty3 = cty2 = this.rsy == null ? null : (cty)this.rsy.get(gbs2.nhn);
        if (cty2 != null) {
            cty2.aac(gbs2);
            if (cty2.hda()) {
                this.rsy.remove(gbs2.nhn);
                SFGUID sFGUID = net.aal(net.bpdb, cty2.hcy().getNodeID(), this.GUID.getObjectSpaceGUID());
                this.aaa(sFGUID, cty2.hdb());
            }
            return;
        }
        feg feg3 = feg2 = this.rta == null ? null : (feg)this.rta.remove(gbs2.nhn);
        if (feg2 != null) {
            cdj[] cdjArray = gbs2.aisa;
            Map map2 = ner.rzk();
            for (int i = 0; i < cdjArray.length; ++i) {
                if (map2.containsKey(cdjArray[i].ResourceType)) {
                    ((cdj)map2.get((Object)Integer.valueOf((int)cdjArray[i].ResourceType))).gjm += cdjArray[i].gjm;
                    continue;
                }
                map2.put(cdjArray[i].ResourceType, cdjArray[i]);
            }
            cdjArray = map2.values().toArray(new cdj[map2.size()]);
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            SFGUID sFGUID = net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
            switch (feg2.rjq) {
                case 43: {
                    int n = sFListItemTree.arm(feg2.agzy);
                    int n2 = -1;
                    for (int i = 0; i < cdjArray.length; ++i) {
                        if (cdjArray[i].ResourceType != n) continue;
                        n2 = i;
                        break;
                    }
                    if (n2 < 0) {
                        this.aat(sFGUID, "Item, '" + feg2.agzy + "', could not be found in the clan vault of '" + feg2.dqb + "'!");
                        break;
                    }
                    this.aat(sFGUID, "Item, '" + feg2.agzy + "', found in clan vault of '" + feg2.dqb + "', they have x" + cdjArray[n2].gjm + "!");
                    break;
                }
                case 44: {
                    int n;
                    boolean bl = false;
                    int n3 = cdjArray.length - 1;
                    while (!bl) {
                        bl = true;
                        for (int i = 0; i < n3; ++i) {
                            if (sFListItemTree.dww(cdjArray[i].ResourceType).compareTo(sFListItemTree.dww(cdjArray[i + 1].ResourceType)) <= 0) continue;
                            cdj cdj2 = cdjArray[i];
                            cdjArray[i] = cdjArray[i + 1];
                            cdjArray[i + 1] = cdj2;
                            bl = false;
                        }
                        --n3;
                    }
                    Object object = "";
                    for (n = 0; n < 50; ++n) {
                        object = (String)object + "=";
                    }
                    n = 0;
                    String[] stringArray = new String[cdjArray.length == 0 ? 4 : cdjArray.length + 3];
                    stringArray[n++] = object;
                    stringArray[n++] = "Clan Vault Contents List for '" + feg2.dqb + "':";
                    if (cdjArray.length == 0) {
                        stringArray[n++] = "... Clan vault is empty!";
                    } else {
                        for (cdj cdj3 : cdjArray) {
                            stringArray[n++] = "- '" + sFListItemTree.dww(cdj3.ResourceType) + "' x" + cdj3.gjm;
                        }
                    }
                    stringArray[n++] = object;
                    this.aaa(sFGUID, stringArray);
                    break;
                }
            }
            return;
        }
        nhv.aav(5, "SFPlayerObjectServer", "handleMonitorItemListResponseMessage() : No request found for received response message! Message Tag: " + gbs2.nhn + ", Player Name: '" + gbs2.dqb + "'");
        assert (false);
    }

    public void abb(feg feg2) {
        int n;
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleClanInventoryGameMasterMessages() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (feg2.rjq == 43 && (n = SFGamelogicInfo.sby().arm(feg2.agzy)) < 0) {
            SFGUID sFGUID = net.aal(net.bpdb, feg2.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
            this.aau(sFGUID, "Supplied resource name, '" + feg2.agzy + "', is invalid!");
            return;
        }
        String string = "SELECT ClanGUID FROM clan_names WHERE ClanName = " + this.aoj(feg2.dqb) + " AND GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx;
        if (this.rsz == null) {
            this.rsz = ner.rzk();
        }
        this.rsz.put(this.rsf, feg2);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.dmf(this.rsf++);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    public void abc(feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleListSeaFortressInfoGameMasterMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.rtb != null) {
            return;
        }
        this.rtb = feg2;
        fne fne2 = (fne)this.MessageDelegator.aap(24849, this.GUID, net.aagg);
        this.MessageDelegator.abd(fne2);
    }

    private void aaa(fnf fnf2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleFortressSystemListResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.rtb == null) {
            nhv.aav(5, "SFPlayerObjectServer", "handleFortressSystemListResponseMessage() : Sea-fortress list response message received, but no request command is awaiting processing! Response GUID: " + String.valueOf(fnf2.aej()));
            assert (false);
            return;
        }
        if (fnf2.fux == null) {
            SFGUID sFGUID = net.aal(net.bpdb, this.rtb.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
            this.aau(sFGUID, "No sea-fortresses are loaded!");
            this.rtb = null;
            if (this.rtc != null) {
                this.rtc.clear();
            }
        } else {
            switch (this.rtb.rjq) {
                case 45: {
                    this.rtb.agzz = fnf2.fux.length;
                    for (SFGUID sFGUID : fnf2.fux) {
                        fnc fnc2 = (fnc)this.MessageDelegator.aap(24845, this.GUID, sFGUID);
                        this.MessageDelegator.abd(fnc2);
                    }
                    break;
                }
                case 49: {
                    for (int i = 0; i < fnf2.aghr.length; ++i) {
                        if (fnf2.aghr[i].compareToIgnoreCase(this.rtb.agzy) != 0) continue;
                        fmo fmo2 = (fmo)this.MessageDelegator.aap(24851, this.GUID, fnf2.fux[i]);
                        fmo2.coi(this.rtb.agzz);
                        this.MessageDelegator.abd(fmo2);
                        return;
                    }
                    SFGUID sFGUID = net.aal(net.bpdb, this.rtb.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
                    this.aau(sFGUID, "No sea-fortress found with the name '" + this.rtb.agzy + "' could be found!!!");
                    break;
                }
                default: {
                    nhv.aav(5, this.getClass().getSimpleName(), "handleSeaFortressSystemListResponseMessage() : Unexpected message command type!!! GM Message OperationType = " + this.rtb.rjq);
                    assert (false);
                    this.rtb = null;
                    if (this.rtc == null) break;
                    this.rtc.clear();
                }
            }
        }
    }

    private void aaa(fnd fnd2) {
        if (this.rtc == null) {
            this.rtc = ner.rzl();
        }
        this.rtc.add(fnd2);
        if (this.rtb.agzz == this.rtc.size()) {
            int n;
            fnd[] fndArray = this.rtc.toArray(new fnd[this.rtc.size()]);
            boolean bl = false;
            int n2 = fndArray.length - 1;
            while (!bl) {
                bl = true;
                for (int i = 0; i < n2; ++i) {
                    if (fndArray[i].lzo.compareTo(fndArray[i + 1].lzo) <= 0) continue;
                    fnd fnd3 = fndArray[i];
                    fndArray[i] = fndArray[i + 1];
                    fndArray[i + 1] = fnd3;
                    bl = false;
                }
                --n2;
            }
            Object object = "";
            for (n = 0; n < 50; ++n) {
                object = (String)object + "=";
            }
            n = 0;
            String[] stringArray = new String[this.rtb.agzz * 3 + 2];
            stringArray[n++] = object;
            for (fnd fnd3 : fndArray) {
                stringArray[n++] = "Fortress: '" + fnd3.lzo + "'...";
                stringArray[n++] = "- Current Clan Owner: " + (String)(fnd3.ngj == null ? "*No Current Owner!*" : "'" + fnd3.ngj + "'");
                stringArray[n++] = "- Remaining Invulnerability Time: " + (fnd3.ahtu <= 0.0 ? "Vulnerable Now!" : SFGameTime.getFormattedDateStringFromSeconds(fnd3.ahtu));
            }
            stringArray[n++] = object;
            SFGUID sFGUID = net.aal(net.bpdb, this.rtb.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
            this.aaa(sFGUID, stringArray);
            this.rtb = null;
            this.rtc.clear();
        }
    }

    public void abd(feg feg2) {
        this.abc(feg2);
    }

    private void aab(feh feh2) {
        if (feh2.ahae) {
            this.aac(feh2);
            return;
        }
        if (this.egl == null || !this.egl.azx().isGM()) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleHoldingMaintenanceCommand() : access denied");
            return;
        }
        feh feh3 = (feh)this.MessageDelegator.aap(16659, this.GUID, net.bpcc);
        feh3.gql = feh2.gql;
        feh3.ahac = feh2.ahac;
        feh3.ahad = feh2.ahad;
        this.MessageDelegator.abd(feh3);
        SFGUID sFGUID = new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID());
        feh feh4 = (feh)this.MessageDelegator.aap(16659, this.GUID, sFGUID);
        feh4.gql = feh2.gql;
        feh4.ahac = feh2.ahac;
        feh4.ahad = feh2.ahad;
        this.MessageDelegator.abd(feh4);
    }

    private void aac(feh feh2) {
        Object object;
        String string;
        if (this.egl == null) {
            return;
        }
        if (feh2.ahaf <= 0.0) {
            string = "Holding '" + feh2.gql + "' has no active maintenance (not currently owned).";
        } else {
            object = new SimpleDateFormat("HH:mm:ss dd/MM/yyyy").format(new Date((long)feh2.ahaf));
            string = "Holding '" + feh2.gql + "' next maintenance: " + (String)object;
        }
        object = net.aal(net.bpdb, this.egl.axt(), this.egl.getGUID().getObjectSpaceGUID());
        this.aat((SFGUID)object, string);
    }

    private void aab(qan qan2) {
        if (qan2.ahae) {
            if (this.egl == null) {
                return;
            }
            String string = qan2.alhz != null ? qan2.alhz : "No node vault status available";
            SFGUID sFGUID = net.aal(net.bpdb, this.egl.axt(), this.egl.getGUID().getObjectSpaceGUID());
            this.aat(sFGUID, string);
            return;
        }
        if (this.egl == null || !this.egl.azx().isGM()) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleNodeVaultStatusCommand() : access denied");
            return;
        }
        qan qan3 = (qan)this.MessageDelegator.aap(6171, this.GUID, net.ccta);
        qan3.ccrn = qan2.ccrn != null && !qan2.ccrn.trim().isEmpty() ? qan2.ccrn : "status";
        qan3.ccoz = qan2.ccoz;
        this.MessageDelegator.abc(qan3);
    }

    private void aab(pzr pzr2) {
        if (pzr2.ahae) {
            if (this.egl == null) {
                return;
            }
            String string = pzr2.alhz != null ? pzr2.alhz : "No city buff status available";
            SFGUID sFGUID = net.aal(net.bpdb, this.egl.axt(), this.egl.getGUID().getObjectSpaceGUID());
            this.aat(sFGUID, string);
            return;
        }
        if (this.egl == null || !this.egl.azx().isGM()) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleCityBuffGMCommand() : access denied");
            return;
        }
        pzr pzr3 = (pzr)this.MessageDelegator.aap(18763, this.GUID, net.cdax);
        pzr3.ccrn = pzr2.ccrn != null && !pzr2.ccrn.trim().isEmpty() ? pzr2.ccrn : "status";
        pzr3.gql = pzr2.gql;
        pzr3.ccql = pzr2.ccql;
        this.MessageDelegator.abc(pzr3);
    }

    private void aab(qaj qaj2) {
        if (qaj2.ahae) {
            if (this.egl == null) {
                return;
            }
            String string = qaj2.alhz != null ? qaj2.alhz : "No clan task status available";
            SFGUID sFGUID = net.aal(net.bpdb, this.egl.axt(), this.egl.getGUID().getObjectSpaceGUID());
            this.aat(sFGUID, string);
            return;
        }
        if (this.egl == null || !this.egl.azx().isGM()) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleClanTaskGMCommand() : access denied");
            return;
        }
        String string = qaj2.ccrn != null && !qaj2.ccrn.trim().isEmpty() ? qaj2.ccrn : "status";
        qaj qaj3 = (qaj)this.MessageDelegator.aap(34569, this.GUID, net.cday);
        qaj3.ccrn = string;
        qaj3.fjk = qaj2.fjk;
        qaj3.ccsd = qaj2.ccsd;
        this.MessageDelegator.abc(qaj3);
        SFGUID sFGUID = new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID());
        qaj qaj4 = (qaj)this.MessageDelegator.aap(34569, this.GUID, sFGUID);
        qaj4.ccrn = string;
        qaj4.fjk = qaj2.fjk;
        qaj4.ccsd = qaj2.ccsd;
        this.MessageDelegator.abd(qaj4);
    }

    private void aaa(fmp fmp2) {
        if (this.rtb == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleFortressSystemAdjustInvulnerabilityTimerResponseMessage() : Sea-fortress timer adjust response message received, but no request command is awaiting processing! Response GUID: " + String.valueOf(fmp2.aej()));
            assert (false);
            return;
        }
        SFGUID sFGUID = net.aal(net.bpdb, this.rtb.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
        if (fmp2.bsg()) {
            this.aat(sFGUID, "Invulnerability timer for sea-fortress '" + this.rtb.agzy + "' has been adjusted and will now go vulnerable in " + SFGameTime.getFormattedDateStringFromSeconds(fmp2.lbr()) + "!");
        } else {
            switch (fmp2.kph()) {
                case 2: {
                    this.aau(sFGUID, "Cannot set the invulnerability timer for sea-fortress '" + this.rtb.agzy + "' since it is currently rubble!");
                    break;
                }
                case 1: {
                    this.aau(sFGUID, "Cannot set the invulnerability timer for sea-fortress '" + this.rtb.agzy + "' since it is already vulnerable!");
                    break;
                }
                default: {
                    this.aau(sFGUID, "Cannot set the invulnerability timer for sea-fortress '" + this.rtb.agzy + "'!");
                }
            }
        }
        this.rtb = null;
    }

    private void aaa(grm grm2) {
        int n;
        float[] fArray = new float[grm2.lmn().length];
        for (n = 0; n < fArray.length; ++n) {
            fArray[n] = SFSkillConstants.aaa(grm2.lmn()[n]);
        }
        if (grm2.lmp()) {
            for (n = 0; n < fArray.length; ++n) {
                nhv.aav(2, this.getClass().getSimpleName(), "handleSkillXPGainModifierPrintRequestMessage() : Modifier Value for Category '" + String.valueOf((Object)grm2.lmn()[n]) + "' is " + fArray[n]);
            }
        }
        if (grm2.lmq()) {
            String[] stringArray = new String[fArray.length];
            for (int i = 0; i < fArray.length; ++i) {
                stringArray[i] = "Skill XP-Gain Modifier Value for Category '" + String.valueOf((Object)grm2.lmn()[i]) + "' is " + fArray[i];
            }
            SFGUID sFGUID = net.aal(net.bpdb, this.egl == null ? grm2.aej().getNodeID() : this.egl.axt(), this.GUID.getObjectSpaceGUID());
            this.aaa(sFGUID, stringArray);
        }
        if (grm2.lmo()) {
            grn grn2 = (grn)this.MessageDelegator.aap(4634, this.GUID, grm2.aej());
            this.MessageDelegator.aab(grm2, grn2);
            grn2.aaa(grm2.lmn(), fArray);
            this.MessageDelegator.abd(grn2);
        }
    }

    private void aaa(gro gro2) {
        if (this.rtq != null) {
            Object object;
            if (gro2.lmq()) {
                object = net.aal(net.bpdb, this.egl == null ? gro2.aej().getNodeID() : this.egl.axt(), this.GUID.getObjectSpaceGUID());
                this.aau((SFGUID)object, "Another Skill XP-Gain Modifiers Set Command is Currently Being Processed!!!");
            }
            if (gro2.lms()) {
                object = new float[gro2.lmn().length];
                for (int i = 0; i < ((float[])object).length; ++i) {
                    object[i] = SFSkillConstants.aaa(gro2.lmn()[i]);
                }
                int[] nArray = new int[((float[])object).length];
                int[] nArray2 = new int[((float[])object).length];
                for (int i = 0; i < ((float[])object).length; ++i) {
                    nArray[i] = 1;
                    nArray2[i] = 0;
                }
                grp grp2 = (grp)this.MessageDelegator.aap(4636, this.GUID, gro2.aej());
                this.MessageDelegator.aab(gro2, grp2);
                grp2.aaa(gro2.lmn(), (float[])object, (float[])object, nArray2, nArray);
                grp2.awd("Another Skill XP-Gain Modifiers Set Command is Currently Being Processed!!!");
                this.MessageDelegator.abd(grp2);
            }
            return;
        }
        this.rtq = gro2;
        gro gro3 = (gro)gro2.clone();
        gro3.aal(this.GUID);
        gro3.bfa(net.aagg);
        gro3.ayp(false);
        gro3.aam(true);
        this.MessageDelegator.abd(gro3);
    }

    private void aaa(grp grp2) {
        String[] stringArray;
        if (this.rtq == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSkillXPGainModifierSetResponseMessage() : No Request Waiting for Received Response!!!... Response = " + String.valueOf(grp2));
            assert (false);
            return;
        }
        if (this.rtq.lmq()) {
            stringArray = new String[grp2.ezv() == null ? grp2.lmn().length : grp2.lmn().length + 1];
            for (int i = 0; i < grp2.lmn().length; ++i) {
                stringArray[i] = "Skill XP-Gain Modifier Value for Category '" + String.valueOf((Object)grp2.lmn()[i]) + "' ";
                if (grp2.lmv()[i] > 0) {
                    int n = i;
                    stringArray[n] = stringArray[n] + "was successfully changed, from " + grp2.lmt()[i] + " to " + grp2.lmu()[i] + ", " + grp2.lmv()[i] + " time" + (grp2.lmv()[i] == 1 ? "" : "s");
                }
                if (grp2.lmv()[i] > 0 && grp2.lmw()[i] > 0) {
                    int n = i;
                    stringArray[n] = stringArray[n] + "and ";
                }
                if (grp2.lmw()[i] <= 0) continue;
                int n = i;
                stringArray[n] = stringArray[n] + "failed to be changed" + (String)(grp2.lmv()[i] > 0 ? ", from " + grp2.lmt()[i] + " to " + grp2.lmu()[i] + ", " : " ") + grp2.lmw()[i] + " time" + (grp2.lmw()[i] == 1 ? "" : "s");
            }
            if (grp2.ezv() != null) {
                stringArray[stringArray.length - 1] = "Error String :: " + grp2.ezv();
            }
            SFGUID sFGUID = net.aal(net.bpdb, this.egl == null ? this.rtq.aej().getNodeID() : this.egl.axt(), this.GUID.getObjectSpaceGUID());
            this.aaa(sFGUID, stringArray);
        }
        if (this.rtq.lms()) {
            stringArray = (String[])grp2.clone();
            stringArray.bfa(this.rtq.aej());
            this.MessageDelegator.abd((SFMessageBase)stringArray);
        }
        this.rtq = null;
    }

    private void aaa(SFGUID sFGUID, String[] stringArray) {
        if (sFGUID == null || stringArray == null) {
            return;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            this.aat(sFGUID, stringArray[i]);
        }
    }

    private void aah(gxy gxy2) {
        switch (gxy2.akci) {
            case 13825: {
                ctx ctx2;
                ctx ctx3 = ctx2 = this.rsk == null ? null : (ctx)this.rsk.remove(gxy2.akcj);
                if (ctx2 == null) {
                    ctx ctx4 = ctx2 = this.rsm == null ? null : (ctx)this.rsm.remove(gxy2.akcj);
                }
                if (ctx2 != null) break;
                nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessageSendingErrorMessages() : No clan information request issued for received failed-message context/tag! Failed Message Tag: " + gxy2.akcj);
                assert (false);
                return;
            }
            case 12812: {
                ctx ctx5;
                ctx ctx6 = ctx5 = this.rsk == null ? null : (ctx)this.rsk.remove(gxy2.akcj);
                if (ctx5 == null) {
                    nhz nhz2;
                    nhz nhz3 = nhz2 = this.rso == null ? null : (nhz)this.rso.remove(gxy2.akcj);
                    if (nhz2 != null) {
                        ctx5 = (ctx)nhz2.bszw;
                    }
                }
                if (ctx5 != null) break;
                nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessageSendingErrorMessages() : No character named properties request issued for received failed-message context/tag! Message Tag: " + gxy2.akcj);
                assert (false);
                return;
            }
            case 13845: {
                ctv ctv2;
                ctv ctv3 = ctv2 = this.rsl == null ? null : (ctv)this.rsl.remove(gxy2.akcj);
                if (ctv2 != null) break;
                nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessageSendingErrorMessages() : No clan members request issued for received failed-message context/tag! Failed Message Tag: " + gxy2.akcj);
                assert (false);
                return;
            }
            case 13843: {
                ctw ctw2;
                ctw ctw3 = ctw2 = this.rsm == null ? null : (ctw)this.rsm.remove(gxy2.akcj);
                if (ctw2 != null) break;
                nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessageSendingErrorMessages() : No clan politics request issued for received failed-message context/tag! Failed Message Tag: " + gxy2.akcj);
                assert (false);
                return;
            }
            case 18702: {
                ctt ctt2;
                ctt ctt3 = ctt2 = this.rsn == null ? null : (ctt)this.rsn.remove(gxy2.akcj);
                if (ctt2 != null) break;
                nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessageSendingErrorMessages() : No city information request issued for received failed-message context/tag! Failed Message Tag: " + gxy2.akcj);
                assert (false);
                return;
            }
            case 18720: {
                nhz nhz4;
                ctt ctt4 = null;
                nhz nhz5 = nhz4 = this.rso == null ? null : (nhz)this.rso.remove(gxy2.akcj);
                if (nhz4 != null) {
                    ctt4 = (ctt)nhz4.bszw;
                }
                if (ctt4 != null && nhz4 != null) break;
                nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessageSendingErrorMessages() : No city mayor request issued for received failed-message context/tag! Failed Message Tag: " + gxy2.akcj);
                assert (false);
                return;
            }
            case 18737: {
                feg feg2 = this.rsp == null ? null : (feg)this.rsp.remove(gxy2.akcj);
                ctr ctr2 = null;
                if (feg2 == null) {
                    ctr ctr3 = ctr2 = this.rst == null ? null : (ctr)this.rst.remove(gxy2.akcj);
                }
                if (feg2 != null || ctr2 != null) break;
                nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessageSendingErrorMessages() : No city list request issued for received failed-message context/tag! Failed Message Tag: " + gxy2.akcj);
                assert (false);
                return;
            }
            case 18718: {
                Integer n;
                Integer n2 = n = this.rsu == null ? null : (Integer)this.rsu.remove(gxy2.lpe());
                if (n == null) {
                    nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessageSendingErrorMessages() : No bindstone list request issued for recieved toGUID! Failed toGUID: " + String.valueOf(gxy2.lpe()));
                    assert (false);
                    return;
                }
                ctr ctr4 = (ctr)this.rst.remove(n);
                break;
            }
            default: {
                super.receiveMessage(gxy2);
            }
        }
    }

    private void aab(lzy lzy2) {
        if (lzy2.bium instanceof fag) {
            ctx ctx2;
            fag fag2 = (fag)lzy2.bium;
            ctx ctx3 = ctx2 = this.rsk == null ? null : (ctx)this.rsk.remove(fag2.nhn);
            if (ctx2 == null) {
                ctx ctx4 = ctx2 = this.rsm == null ? null : (ctx)this.rsm.remove(fag2.nhn);
            }
            if (ctx2 == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleMiddlewareDeliveryErrorMessage() : No clan information request issued for received failed-message context/tag! Failed Message Tag: " + fag2.nhn);
                assert (false);
                return;
            }
        } else if (lzy2.bium instanceof ery) {
            ctx ctx5;
            ery ery2 = (ery)lzy2.bium;
            ctx ctx6 = ctx5 = this.rsk == null ? null : (ctx)this.rsk.remove(ery2.nhn);
            if (ctx5 == null) {
                nhz nhz2;
                nhz nhz3 = nhz2 = this.rso == null ? null : (nhz)this.rso.remove(ery2.nhn);
                if (nhz2 != null) {
                    ctx5 = (ctx)nhz2.bszw;
                }
            }
            if (ctx5 == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleMiddlewareDeliveryErrorMessage() : No character named properties request issued for received failed-message context/tag! Failed Message Tag: " + ery2.nhn);
                assert (false);
                return;
            }
        } else if (lzy2.bium instanceof fbd) {
            ctv ctv2;
            fbd fbd2 = (fbd)lzy2.bium;
            ctv ctv3 = ctv2 = this.rsl == null ? null : (ctv)this.rsl.remove(fbd2.hqo());
            if (ctv2 == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleMiddlewareDeliveryErrorMessage() : No clan members request issued for received failed-message context/tag! Failed Message Tag: " + fbd2.hqo());
                assert (false);
                return;
            }
        } else if (lzy2.bium instanceof fch) {
            ctw ctw2;
            fch fch2 = (fch)lzy2.bium;
            ctw ctw3 = ctw2 = this.rsm == null ? null : (ctw)this.rsm.remove(fch2.nhn);
            if (ctw2 == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleMiddlewareDeliveryErrorMessage() : No clan politics request issued for received failed-message context/tag! Failed Message Tag: " + fch2.nhn);
                assert (false);
                return;
            }
        } else if (lzy2.bium instanceof ewl) {
            ctt ctt2;
            ewl ewl2 = (ewl)lzy2.bium;
            ctt ctt3 = ctt2 = this.rsn == null ? null : (ctt)this.rsn.remove(ewl2.nhn);
            if (ctt2 == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleMiddlewareDeliveryErrorMessage() : No city information request issued for received failed-message context/tag! Failed Message Tag: " + ewl2.nhn);
                assert (false);
                return;
            }
        } else if (lzy2.bium instanceof eww) {
            nhz nhz4;
            eww eww2 = (eww)lzy2.bium;
            ctt ctt4 = null;
            nhz nhz5 = nhz4 = this.rso == null ? null : (nhz)this.rso.remove(eww2.hqo());
            if (nhz4 != null) {
                ctt4 = (ctt)nhz4.bszw;
            }
            if (ctt4 == null || nhz4 == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleMiddlewareDeliveryErrorMessage() : No city mayor request issued for received failed-message context/tag! Failed Message Tag: " + eww2.hqo());
                assert (false);
                return;
            }
        } else if (lzy2.bium instanceof ewp) {
            ewp ewp2 = (ewp)lzy2.bium;
            feg feg2 = this.rsp == null ? null : (feg)this.rsp.remove(ewp2.nhn);
            ctr ctr2 = null;
            if (feg2 == null) {
                ctr ctr3 = ctr2 = this.rst == null ? null : (ctr)this.rst.remove(ewp2.nhn);
            }
            if (feg2 == null && ctr2 == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleMiddlewareDeliveryErrorMessage() : No request issued for received failed-message context/tag! Failed Message Tag: " + ewp2.nhn);
                assert (false);
                return;
            }
        } else if (lzy2.bium instanceof evm) {
            Integer n;
            evm evm2 = (evm)lzy2.bium;
            Integer n2 = n = this.rsu == null ? null : (Integer)this.rsu.remove(evm2.ess());
            if (n == null) {
                nhv.aav(5, "SFPlayerObjectServer", "handleSystemMessageSendingErrorMessages() : No bindstone list request issued for recieved toGUID! Failed toGUID: " + String.valueOf(evm2.ess()));
                assert (false);
                return;
            }
            ctr ctr4 = (ctr)this.rst.remove(n);
        }
        super.receiveMiddlewareMessage(lzy2);
    }

    public void aaa(feg feg2, aml aml2) {
        if (this.rte == null) {
            this.rte = ner.rzk();
        }
        this.rte.put(this.rtd, new nhz(feg2, aml2));
        gzi gzi2 = (gzi)this.MessageDelegator.aap(11114, this.GUID, aml2.dbz);
        gzi2.cdz(feg2.rjq == 48 ? 0 : 1);
        gzi2.azd(feg2.ahab);
        gzi2.blt(this.rtd++);
        this.MessageDelegator.abd(gzi2);
    }

    private void aaa(gzj gzj2) {
        nhz nhz2;
        nhz nhz3 = nhz2 = this.rte == null ? null : (nhz)this.rte.remove(gzj2.hqo());
        if (nhz2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSystemTrialAccountStatusResponseMessage() : No request found for received message tag!!! MessageTag: " + gzj2.hqo());
            assert (false);
            return;
        }
        SFGUID sFGUID = net.aal(net.bpdb, ((feg)nhz2.bszv).aej().getNodeID(), this.GUID.getObjectSpaceGUID());
        this.aat(sFGUID, "Trial account status for '" + ((aml)nhz2.bszw).aai + "' " + (((feg)nhz2.bszv).rjq == 48 ? "is " : "has been set to ") + gzj2.lpo());
    }

    private void aaa(faq faq2) {
        fdx fdx2;
        fdx fdx3 = fdx2 = this.rtf == null ? null : (fdx)this.rtf.remove(faq2.hqo());
        if (fdx2 != null) {
            for (int i = 0; i < faq2.kuu().length; ++i) {
                if (fdx2.awc().compareToIgnoreCase(faq2.kuu()[i]) != 0) continue;
                this.aaa(fdx2, faq2.btb()[i]);
                return;
            }
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("No clan found matching the name '" + fdx2.awc() + "'!"));
            return;
        }
        nhv.aav(5, this.getClass().getSimpleName(), "handleClanListResponseMessage() : No request found awaiting response! Message Tag: " + faq2.hqo());
        assert (false);
    }

    private void aab(fdx fdx2) {
        boolean bl;
        String string;
        boolean bl2;
        if (net.cdvn == null) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Territory control is not configured on this server."));
            return;
        }
        boolean bl3 = bl2 = fdx2.kwz() == 14;
        if (bl2) {
            String string2 = string = this.gdz() == null ? null : SFDarkfallConfig.ajj(this.gdz().gaw());
            if (string == null) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Could not resolve the tile you are standing on."));
                return;
            }
        } else {
            string = fdx2.dxa();
        }
        fdx fdx3 = (fdx)this.MessageDelegator.aap(16661, this.GUID, net.cdvn);
        fdx3.cma(fdx2.kwz());
        boolean bl4 = bl = !bl2 && "runeconquest".equals(fdx2.aqc());
        fdx3.ach(bl2 ? "me" : (bl ? "runeconquest" : "status"));
        fdx3.aev(string);
        this.MessageDelegator.abd(fdx3);
    }

    private void aaa(fdx fdx2) {
        switch (fdx2.kwz()) {
            case 0: 
            case 1: 
            case 5: 
            case 7: 
            case 9: {
                if (this.rtf == null) {
                    this.rtf = ner.rzk();
                }
                this.rtf.put(this.rsg, fdx2);
                ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.GUID, net.aagg);
                ewp2.nhn = this.rsg++;
                this.MessageDelegator.abd(ewp2);
                break;
            }
            case 4: 
            case 6: 
            case 8: 
            case 10: 
            case 11: {
                if (this.rtf == null) {
                    this.rtf = ner.rzk();
                }
                this.rtf.put(this.rsg, fdx2);
                fap fap2 = (fap)this.MessageDelegator.aap(13935, this.GUID, net.aagg);
                fap2.blt(this.rsg++);
                this.MessageDelegator.abd(fap2);
                break;
            }
            case 3: {
                SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(fdx2.kxa());
                String string = SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID);
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Conquest Config Setting '" + fdx2.kxa() + "' = " + string));
                break;
            }
            case 13: 
            case 14: {
                this.aab(fdx2);
                break;
            }
            case 2: {
                Object object;
                if (this.rto != null) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A set configuration setting command is currently being processed... you must wait for that request to be completed before issuing another!"));
                    return;
                }
                SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(fdx2.kxa());
                switch (sFClanConquestConfig$SettingID.getDataType()) {
                    case TIMER: {
                        object = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fdx2.kxc());
                        if (object == SFClanConquestConfig$ValidationResult.VALIDATED) break;
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Value '" + fdx2.kxc() + "' is not valid for the setting '" + fdx2.kxa() + "'... Reason = " + String.valueOf(object)));
                        return;
                    }
                    case FLOAT: {
                        object = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fdx2.aom());
                        if (object == SFClanConquestConfig$ValidationResult.VALIDATED) break;
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Value '" + fdx2.aom() + "' is not valid for the setting '" + fdx2.kxa() + "'... Reason = " + String.valueOf(object)));
                        return;
                    }
                    case INTEGER: {
                        object = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fdx2.kxb());
                        if (object == SFClanConquestConfig$ValidationResult.VALIDATED) break;
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Value '" + fdx2.kxb() + "' is not valid for the setting '" + fdx2.kxa() + "'... Reason = " + String.valueOf(object)));
                        return;
                    }
                    case BOOLEAN: {
                        object = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fdx2.aoa());
                        if (object == SFClanConquestConfig$ValidationResult.VALIDATED) break;
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Value '" + fdx2.aoa() + "' is not valid for the setting '" + fdx2.kxa() + "'... Reason = " + String.valueOf(object)));
                        return;
                    }
                    case STRING: {
                        object = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fdx2.aqc());
                        if (object == SFClanConquestConfig$ValidationResult.VALIDATED) break;
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Value '" + fdx2.aqc() + "' is not valid for the setting '" + fdx2.kxa() + "'... Reason = " + String.valueOf(object)));
                        return;
                    }
                    case INTEGER_ARRAY: {
                        SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult;
                        object = fdx2.aqc().split(",");
                        int[] nArray = new int[((String[])object).length];
                        for (int i = 0; i < ((String[])object).length; ++i) {
                            try {
                                nArray[i] = Integer.parseInt((String)object[i]);
                                continue;
                            }
                            catch (NumberFormatException numberFormatException) {
                                nArray = null;
                                break;
                            }
                        }
                        if ((sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, nArray)) == SFClanConquestConfig$ValidationResult.VALIDATED) break;
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Value '" + fdx2.aqc() + "' is not valid for the setting '" + fdx2.kxa() + "'... Reason = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult)));
                        return;
                    }
                    case ENUMERATION: {
                        SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult;
                        object = SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseByName(fdx2.aqc());
                        if (object == null) {
                            object = SFClanConquestConfig$SFClanConquestWagerDivision.getWagerDivisionByName(fdx2.aqc());
                        }
                        if (object == null) {
                            object = SFClanConquestConfig$SFClanConquestAttackerLossCondition.getLossConditionByName(fdx2.aqc());
                        }
                        if ((sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, (Enum)object)) == SFClanConquestConfig$ValidationResult.VALIDATED) break;
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Value '" + fdx2.aqc() + "' is not valid for the setting '" + fdx2.kxa() + "'... Reason = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult)));
                        return;
                    }
                }
                this.rto = fdx2;
                object = (fgw)this.MessageDelegator.aap(20020, this.GUID, net.aagg);
                ((fgw)object).auy(fdx2.kxa());
                ((fgw)object).agg(fdx2.kxc());
                ((fgw)object).cmb(fdx2.kxb());
                ((fgw)object).aak(fdx2.aom());
                ((fgw)object).acc(fdx2.aoa());
                ((fgw)object).ach(fdx2.aqc());
                this.MessageDelegator.abd((SFMessageBase)object);
                break;
            }
            case 12: {
                if (this.rtp != null) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A conquest list command is currently being processed... you must wait for that request to be completed before issuing another!"));
                    return;
                }
                this.rtp = fdx2;
                fgi fgi2 = (fgi)this.MessageDelegator.aap(20022, this.GUID, net.aagg);
                this.MessageDelegator.abd(fgi2);
                break;
            }
            default: {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("Unknown command received!"));
                nhv.aav(5, this.getClass().getSimpleName(), "handleCommandConquestMessage() : Unrecognised command type received!... Command Message = " + String.valueOf(fdx2));
                assert (false);
                break;
            }
        }
    }

    private void aaa(fdx fdx2, SFGUID sFGUID) {
        block0 : switch (fdx2.kwz()) {
            case 8: 
            case 10: 
            case 11: {
                if (fdx2.dxa() != null) {
                    if (this.rtg == null) {
                        this.rtg = ner.rzk();
                    }
                    this.rtg.put(this.rsg, new nhz(fdx2, sFGUID));
                    ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.GUID, net.aagg);
                    ewp2.nhn = this.rsg++;
                    this.MessageDelegator.abd(ewp2);
                    break;
                }
                switch (fdx2.kwz()) {
                    case 8: {
                        if (this.rth != null && this.rth.containsKey(sFGUID)) {
                            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A challenge abort request for '" + fdx2.awc() + "' is currently being processed... you must wait for that request to be completed before issuing another!"));
                            return;
                        }
                        if (this.rth == null) {
                            this.rth = ner.rzk();
                        }
                        this.rth.put(sFGUID, fdx2);
                        ffm ffm2 = (ffm)this.MessageDelegator.aap(20009, this.GUID, sFGUID);
                        this.MessageDelegator.abd(ffm2);
                        break block0;
                    }
                    case 10: 
                    case 11: {
                        if (this.rti != null && this.rti.containsKey(sFGUID)) {
                            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A GUI monitor request for '" + fdx2.awc() + "' is currently being processed... you must wait for that request to be completed before issuing another!"));
                            return;
                        }
                        if (this.rti == null) {
                            this.rti = ner.rzk();
                        }
                        this.rti.put(sFGUID, fdx2);
                        fgf fgf2 = (fgf)this.MessageDelegator.aap(20011, this.GUID, sFGUID);
                        fgf2.awq(fdx2.kwz() == 10);
                        fgf2.agk(this.egl.axt());
                        this.MessageDelegator.abd(fgf2);
                        break block0;
                    }
                }
                break;
            }
            case 4: {
                if (this.rtj != null && this.rtj.containsKey(sFGUID)) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A status request for '" + fdx2.awc() + "' is currently being processed... you must wait for that request to be completed before issuing another!"));
                    return;
                }
                if (this.rtj == null) {
                    this.rtj = ner.rzk();
                }
                this.rtj.put(sFGUID, fdx2);
                fhh fhh2 = (fhh)this.MessageDelegator.aap(20013, this.GUID, sFGUID);
                this.MessageDelegator.abd(fhh2);
                break;
            }
            case 6: {
                fgk fgk2 = (fgk)this.MessageDelegator.aap(20024, this.GUID, net.bpgk);
                fgk2.ahp(sFGUID);
                fgk2.acy(fdx2.awc());
                this.MessageDelegator.abd(fgk2);
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Your request to log the challenge history of the clan '" + fdx2.awc() + "' has been sent to the stats server for processing, the result will appear in the stats server's log!"));
                break;
            }
        }
    }

    private void aaa(fdx fdx2, SFGUID sFGUID, SFGUID sFGUID2) {
        switch (fdx2.kwz()) {
            case 8: 
            case 9: {
                if (sFGUID == null) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("City '" + fdx2.dxa() + "' is neutral!"));
                    return;
                }
                if (this.rth != null && this.rth.containsKey(sFGUID)) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A challenge abort request for '" + fdx2.awc() + "' is currently being processed... you must wait for that request to be completed before issuing another!"));
                    return;
                }
                if (this.rth == null) {
                    this.rth = ner.rzk();
                }
                this.rth.put(sFGUID, fdx2);
                ffm ffm2 = (ffm)this.MessageDelegator.aap(20009, this.GUID, sFGUID);
                ffm2.als(sFGUID2);
                this.MessageDelegator.abd(ffm2);
                break;
            }
            case 10: 
            case 11: {
                if (this.rti != null && this.rti.containsKey(sFGUID)) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A GUI monitor request for '" + fdx2.awc() + "' is currently being processed... you must wait for that request to be completed before issuing another!"));
                    return;
                }
                if (this.rti == null) {
                    this.rti = ner.rzk();
                }
                this.rti.put(sFGUID, fdx2);
                fgf fgf2 = (fgf)this.MessageDelegator.aap(20011, this.GUID, sFGUID);
                fgf2.awq(fdx2.kwz() == 10);
                fgf2.agk(this.egl.axt());
                fgf2.als(sFGUID2);
                this.MessageDelegator.abd(fgf2);
                break;
            }
            case 5: {
                if (sFGUID == null) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("City '" + fdx2.dxa() + "' is neutral!"));
                    return;
                }
                if (this.rtj != null && this.rtj.containsKey(sFGUID)) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A status request for '" + fdx2.awc() + "' is currently being processed... you must wait for that request to be completed before issuing another!"));
                    return;
                }
                if (this.rtj == null) {
                    this.rtj = ner.rzk();
                }
                this.rtj.put(sFGUID, fdx2);
                fhh fhh2 = (fhh)this.MessageDelegator.aap(20013, this.GUID, sFGUID);
                fhh2.als(sFGUID2);
                this.MessageDelegator.abd(fhh2);
                break;
            }
            case 0: {
                if (sFGUID == null) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("City '" + fdx2.dxa() + "' is neutral!"));
                    return;
                }
                if (this.rtk != null && this.rtk.containsKey(sFGUID)) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A timer adjust request for '" + fdx2.awc() + "' is currently being processed... you must wait for that request to be completed before issuing another!"));
                    return;
                }
                if (this.rtk == null) {
                    this.rtk = ner.rzk();
                }
                this.rtk.put(sFGUID, fdx2);
                fff fff2 = (fff)this.MessageDelegator.aap(20015, this.GUID, sFGUID);
                fff2.als(sFGUID2);
                fff2.agh(fdx2.kxc());
                this.MessageDelegator.abd(fff2);
                break;
            }
            case 1: {
                if (sFGUID == null) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("City '" + fdx2.dxa() + "' is neutral!"));
                    return;
                }
                if (this.rtl != null && this.rtl.containsKey(sFGUID)) {
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("A set grace period request for '" + fdx2.awc() + "' is currently being processed... you must wait for that request to be completed before issuing another!"));
                    return;
                }
                if (this.rtl == null) {
                    this.rtl = ner.rzk();
                }
                this.rtl.put(sFGUID, fdx2);
                fgy fgy2 = (fgy)this.MessageDelegator.aap(20018, this.GUID, sFGUID);
                fgy2.als(sFGUID2);
                fgy2.agp(fdx2.kxc());
                this.MessageDelegator.abd(fgy2);
                break;
            }
            case 7: {
                fgk fgk2 = (fgk)this.MessageDelegator.aap(20024, this.GUID, net.bpgk);
                fgk2.als(sFGUID2);
                fgk2.aev(fdx2.dxa());
                this.MessageDelegator.abd(fgk2);
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Your request to log the challenge history of the city '" + fdx2.dxa() + "' has been sent to the stats server for processing, the result will appear in the stats server's log!"));
                break;
            }
        }
    }

    private void aaa(ffo ffo2) {
        fdx fdx2;
        fdx fdx3 = fdx2 = this.rth == null ? null : (fdx)this.rth.remove(ffo2.aej());
        if (fdx2 != null) {
            String string = "The conquest abort request for '" + fdx2.awc() + "'" + (String)(fdx2.dxa() == null ? " " : " in the challenge for '" + fdx2.dxa() + "' ");
            if (ffo2.kpl()) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + "has been completed successfully!"));
            } else {
                switch (ffo2.kph()) {
                    case 0: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string + "could not be completed successfully!"));
                        break;
                    }
                    case 1: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string + "failed because the clan is not in a challenge!"));
                        break;
                    }
                    case 2: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string + "failed because the caln is not in a challenge for that city!"));
                    }
                }
            }
            return;
        }
        nhv.aav(5, this.getClass().getSimpleName(), "handleConquestClanChallengeAbortResponseMessage() : No request found awaiting response! Message: " + String.valueOf(ffo2));
        assert (false);
    }

    private void aaa(fgg fgg2) {
        fdx fdx2;
        fdx fdx3 = fdx2 = this.rti == null ? null : (fdx)this.rti.remove(fgg2.aej());
        if (fdx2 != null) {
            String string = "The conquest GUI monitor " + (fdx2.kwz() == 10 ? "enable" : "disable") + " request for '" + fdx2.awc() + "'" + (String)(fdx2.dxa() == null ? " " : " in the challenge for '" + fdx2.dxa() + "' ");
            if (fgg2.kpl()) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + "has been completed successfully!"));
                if (fdx2.kwz() == 10) {
                    this.egl.azi().agn(fgg2.aej());
                }
            } else {
                switch (fgg2.kph()) {
                    case 0: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string + "could not be completed successfully!"));
                        break;
                    }
                    case 1: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string + "failed because the clan is not in a challenge!"));
                        break;
                    }
                    case 2: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string + "failed because the caln is not in a challenge for that city!"));
                        break;
                    }
                    case 3: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string + "failed because there is no monitor enabled for the clan!"));
                        break;
                    }
                    case 4: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc(string + "failed because there is no monitor enabled for that city!"));
                    }
                }
            }
            return;
        }
        nhv.aav(5, this.getClass().getSimpleName(), "handleConquestGUIMonitorResponseMessage() : No request found awaiting response! Message: " + String.valueOf(fgg2));
        assert (false);
    }

    private void aaa(fhi fhi2) {
        fdx fdx2;
        fdx fdx3 = fdx2 = this.rtj == null ? null : (fdx)this.rtj.remove(fhi2.aej());
        if (fdx2 != null) {
            boolean bl = fdx2.dxa() != null;
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Conquest status for " + (bl ? fdx2.dxa() : fdx2.awc()) + "..."));
            if (fhi2.kze().length == 0) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(" - No Conquest" + (bl ? "" : "s") + " Active!"));
            } else {
                for (bon bon2 : fhi2.kze()) {
                    String string = " - " + (bl ? "Defender Clan: " + bon2.elm() : (bon2.getType() == 0 ? "Attacking " : "Defending ") + bon2.dxa()) + " - ";
                    String string2 = "Phase: " + (String)(bon2.elf() ? "Siege-Stone Placement " : SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseFromOrdinal(bon2.ele()).name() + " ") + " - Time Remaining: " + SFClanConquestConfig.adg(bon2.elg() - (this.MessageDelegator.fcs().TotalTime - bon2.elh()));
                    this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + string2));
                    if (!bl) continue;
                    for (int i = 0; i < bon2.eln().length; ++i) {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(" -- Attacker " + (i + 1) + ": " + bon2.eln()[i]));
                    }
                }
            }
            return;
        }
        nhv.aav(5, this.getClass().getSimpleName(), "handleConquestStatusResponseMessage() : No request found awaiting response! Message: " + String.valueOf(fhi2));
        assert (false);
    }

    private void aaa(ffg ffg2) {
        fdx fdx2;
        fdx fdx3 = fdx2 = this.rtk == null ? null : (fdx)this.rtk.remove(ffg2.aej());
        if (fdx2 != null) {
            String string = "Adjust timer command for " + fdx2.dxa() + " ";
            if (ffg2.bsg()) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + "completed!"));
            } else {
                switch (ffg2.kph()) {
                    case 0: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + "failed for an unspecified reason!"));
                        break;
                    }
                    case 1: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + "failed because the city is not currently being challenged!"));
                        break;
                    }
                    case 4: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + "failed because there is not enough time left on the current phase timer (10s minimum!) to be certain that all attackers would received the instruction before their phase changed!"));
                    }
                }
            }
            return;
        }
        nhv.aav(5, this.getClass().getSimpleName(), "handleConquestAdjustTimerResponseMessage() : No request found awaiting response! Message: " + String.valueOf(ffg2));
        assert (false);
    }

    private void aaa(fgz fgz2) {
        fdx fdx2;
        fdx fdx3 = fdx2 = this.rtl == null ? null : (fdx)this.rtl.remove(fgz2.aej());
        if (fdx2 != null) {
            String string = "Set grace period command for " + fdx2.dxa() + " ";
            if (fgz2.bsg()) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + "completed!"));
            } else {
                switch (fgz2.kph()) {
                    case 0: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + "failed for an unspecified reason!"));
                        break;
                    }
                    case 2: {
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + "failed because the city is currently being challenged!"));
                    }
                }
            }
            return;
        }
        nhv.aav(5, this.getClass().getSimpleName(), "handleConquestSetGracePeriodResponseMessage() : No request found awaiting response! Message: " + String.valueOf(fgz2));
        assert (false);
    }

    private void aaa(fgx fgx2) {
        if (this.rto == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestSetConfigurationSettingResponseMessage() : No request found awaiting response! Message: " + String.valueOf(fgx2));
            assert (false);
            return;
        }
        if (fgx2.kpl()) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("The value of " + this.rto.kxa() + " has been changed on all game-logic servers!"));
        } else {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nmc("The request to set the value of " + this.rto.kxa() + " failed!"));
        }
        this.rto = null;
    }

    private void aaa(fgj fgj2) {
        if (this.rtp == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestListResponseMessage() : No request found awaiting response! Message: " + String.valueOf(fgj2));
            assert (false);
            return;
        }
        if (fgj2.kze().length == 0) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("There are currently no active challenges!"));
        } else {
            bon[] bonArray = fgj2.kze();
            int n = bonArray.length - 1;
            boolean bl = false;
            while (!bl) {
                bl = true;
                for (int i = 0; i < n; ++i) {
                    if (bonArray[i].dxa().compareToIgnoreCase(bonArray[i + 1].dxa()) <= 0) continue;
                    bon bon2 = bonArray[i];
                    bonArray[i] = bonArray[i + 1];
                    bonArray[i + 1] = bon2;
                    bl = false;
                }
                --n;
            }
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Current active challenges (" + fgj2.kze().length + "):"));
            for (bon bon3 : bonArray) {
                String string = " - City: " + bon3.dxa() + " - Defender Clan: " + bon3.elm() + " - Attackers: " + bon3.eln().length;
                String string2 = " - Phase: " + SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseFromOrdinal(bon3.ele()).name() + " - Time Remaining: " + SFClanConquestConfig.adg(bon3.elg() - (this.MessageDelegator.fcs().TotalTime - bon3.elh()));
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string + string2));
            }
        }
        this.rtp = null;
    }

    private void aao(int n, boolean bl) {
        assert (this.Initialized);
        assert (n > 0);
        ele ele2 = (ele)this.MessageDelegator.aap(13322, this.GUID, net.bozn);
        ele2.ConfigType = n;
        ele2.afmx = bl;
        this.MessageDelegator.abd(ele2);
        SFGUID sFGUID = net.acu(net.bozn, 65534);
        ele2 = (ele)this.MessageDelegator.aap(13322, this.GUID, sFGUID);
        ele2.ConfigType = n;
        ele2.afmx = bl;
        this.MessageDelegator.abd(ele2);
    }

    private void aas(int n, float f) {
        assert (this.Initialized);
        assert (n > 0);
        ell ell2 = (ell)this.MessageDelegator.aap(13326, this.GUID, net.bozn);
        ell2.pti = n;
        ell2.afnf = f;
        this.MessageDelegator.abd(ell2);
        SFGUID sFGUID = net.acu(net.bozn, 65534);
        ell2 = (ell)this.MessageDelegator.aap(13326, this.GUID, sFGUID);
        ell2.pti = n;
        ell2.afnf = f;
        this.MessageDelegator.abd(ell2);
    }

    public void aad(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFChatConstants$ChatNotificationType != null);
        SFGUID sFGUID = net.acu(net.bpdb, this.hbg().axt());
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aat(SFGUID sFGUID, String string) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (string != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    private void aau(SFGUID sFGUID, String string) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (string != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(SFGUID sFGUID, ddr[] ddrArray, boolean bl, boolean bl2) {
        assert (sFGUID != null);
        assert (ddrArray != null);
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, sFGUID.getOSGUID());
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.GUID;
        fnr2.TargetObjectGUID = sFGUID;
        fnr2.nra = ddrArray;
        fnr2.agxe = bl;
        fnr2.agxf = bl2;
        if (ddt.twx) {
            fnr2.ahuw = true;
        }
        this.MessageDelegator.abd(fnr2);
    }

    private void aaa(int n, String string, boolean bl) {
        assert (n > 0);
        assert (string != null);
        fnt fnt2 = (fnt)this.MessageDelegator.aap(9245, this.GUID, this.MessageDelegator.getGUID());
        fnt2.SourceObjectGUID = this.GUID;
        fnt2.TargetObjectGUID = this.GUID;
        fnt2.rjq = n;
        fnt2.dqb = string;
        if (n == 2) {
            fnt2.hig = SFFunctionConstants.nix;
            fnt2.ahve = bl;
        } else if (n == 3) {
            fnt2.hig = SFFunctionConstants.niy;
            fnt2.egp = bl;
        } else {
            fnt2.hig = SFFunctionConstants.njb;
        }
        this.MessageDelegator.abd(fnt2);
    }

    public void abe(feg feg2) {
        this.abf(feg2);
    }

    private void abf(feg feg2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFPlayerObjectServer", "addAnnouncement() : MessageDelegator is null!");
            assert (false);
            return;
        }
        int n = net.bmw(this.GUID);
        String string = feg2.agzy == null ? "" : and.aee(feg2.agzy);
        String string2 = "INSERT INTO darkfall.announcement (CharacterID, Message) VALUES(" + n + ", '" + string + "')";
        if (this.rtm == null) {
            this.rtm = ner.rzk();
        }
        this.rtm.put(this.rsf, feg2);
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string2);
        mam2.dmf(this.rsf++);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public final void aaf(cej cej2) {
        if (this.egl != null) {
            this.egl.aaa(cej2);
            this.egl.esi(cej2.ResourceType);
            this.egl.ago(((cec)this.rev.fgb()).fqc());
            if (ResourceTree.adz(cej2.ResourceType, SFResourceConstants.vfy) && this.egl.baj() != null) {
                this.egl.baj().aac(cej2);
            }
        }
    }

    @Override
    public final void aaa(cej cej2, int n) {
        if (this.egl != null) {
            this.egl.aaa(cej2);
            qki.aac(this.egl, cej2.ResourceType);
            owi.aar(this.egl);
        }
    }

    @Override
    public final void aab(cej cej2, int n) {
        if (this.egl != null) {
            this.egl.aaa(cej2);
            this.egl.esi(cej2.ResourceType);
        }
    }

    @Override
    public final void aag(cej cej2) {
        if (this.egl != null) {
            this.egl.aaa(cej2);
            if (ResourceTree.adz(cej2.ResourceType, SFResourceConstants.vfy) && this.egl.baj() != null) {
                this.egl.baj().aad(cej2);
            }
            qki.aac(this.egl, cej2.ResourceType);
            owi.aar(this.egl);
        }
        this.rev.fos().asm(cej2.GUID);
    }

    @Override
    public void aaa(gbe gbe2) {
        switch (gbe2.kor()) {
            case 5377: {
                gbd gbd2 = (gbd)gbe2;
                if (gbd2.airo) {
                    super.aaa(gbe2);
                    break;
                }
                baa[] baaArray = gbd2.airp;
                if (baaArray == null) {
                    return;
                }
                for (baa baa2 : baaArray) {
                }
                break;
            }
            case 5379: {
                gbh gbh2 = (gbh)gbe2;
                if (gbh2.airo) {
                    super.aaa(gbe2);
                    break;
                }
                SFGUID[] sFGUIDArray = gbh2.nlw;
                if (sFGUIDArray == null) {
                    return;
                }
                for (SFGUID sFGUID : sFGUIDArray) {
                }
                break;
            }
            default: {
                super.aaa(gbe2);
            }
        }
    }

    public void aah(aml aml2) {
        if (this.rrr == null) {
            this.rrr = new SFPlayerAttachHandler(this);
            this.rrr.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.rrr);
        }
        this.rrr.aae(aml2);
    }

    public void hhb() {
        if (this.rrr == null) {
            this.rrr = new SFPlayerAttachHandler(this);
            this.rrr.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.rrr);
        }
        this.rrr.bbz();
    }

    @Override
    public boolean dpd() {
        return this.hgt();
    }

    public void apa(boolean bl) {
        if (!bl) {
            this.iwd.clear();
        }
    }

    public void aab(SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag) {
        if (sFDarkfallConstants$PvpFlag.isLawful()) {
            this.iwd.clear();
        }
    }

    public void bdy(float f) {
        if (f <= 0.0f || this.gdz() == null || !this.fnf()) {
            return;
        }
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = SFFunctionConstants.nia;
        fnp2.SourceObjectGUID = this.GUID;
        fnp2.TargetObjectGUID = this.GUID;
        fnp2.hjk = this.GUID;
        fnp2.hjl = this.getResourceType();
        fnp2.hjm = SFSkillConstants.waa;
        fnp2.xsw = 0.0f;
        fnp2.Magnitude = f;
        fnp2.Duration = -3.0;
        fnp2.ahui = 0.0f;
        fnp2.aaa(SFSkillConstants$HitLocationTypes.NO_HIT);
        fnp2.hjo = this.MessageDelegator.fcs().TickCount;
        fnp2.EffectType = bsb.mqo;
        fnp2.hji = 0;
        fnp2.xku = 1;
        fnp2.EffectDuration = -3.0;
        fnp2.SourcePosition = this.gdz().gav();
        this.MessageDelegator.abf(fnp2);
    }

    public boolean fnf() {
        if (this.rpt == null) {
            return false;
        }
        cnw cnw2 = this.rpt.goy();
        if (cnw2 == null) {
            return false;
        }
        return cnw2.fnf();
    }

    private void hhc() {
        if (this.egl == null) {
            return;
        }
        ait ait2 = this.egl.bbh();
        if (ait2 == null) {
            return;
        }
        ait2.bbw();
    }

    @Override
    public /* synthetic */ dge hfl() {
        return this.hgr();
    }
}

