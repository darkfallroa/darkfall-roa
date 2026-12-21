// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.security.SecureRandom;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.bson.Document;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFAlignmentHandler;
import spenefett.gamelogic.framework.clientcontrol.SFCharacterConnectionManager;
import spenefett.gamelogic.framework.clientcontrol.SFExternalObjectInfo;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.clientcontrol.market.SFPlayerMarketManager;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.territory.SFContestFriendlyFire;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeAction;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeCondition;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.framework.store.server.SFStoreManagerServer;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class aiq
extends cgf
implements cgj,
ntf {
    public mcw dqj = new mcw();
    private static final int dqk = 1;
    private static final int dql = 2;
    private static final int dqm = 3;
    private static final int dqn = 4;
    private static final int dqo = 5;
    private static final double dqp = 300.0;
    private final SFCharacterConnectionManager dqq = new SFCharacterConnectionManager();
    public static final double dqr = 65.0;
    public static final double dqs = 600.0;
    public static final double dqt = 1800.0;
    private static final boolean dqu = true;
    public static final int dqv = Integer.MAX_VALUE;
    public static final int dqw = 0x7FFFFFFE;
    public static final int dqx = 0x7FFFFFFD;
    public static final int inh = 0x7FFFFFFC;
    private long dqy = 0L;
    private String dqz = "";
    private String dra = "";
    private String drb = "";
    private int drc = 0;
    private int drd = 0;
    private List dre = ner.rzj();
    private final List drf = ner.rzj();
    private final Map tzl = ner.rzk();
    private boolean tzm = false;
    private int cfwy = 0;
    private long drg = 0L;
    private long drh = 0L;
    private long dri = 0L;
    private long drj = 0L;
    private int drk = 0;
    private String drl = "";
    private int drm = 0;
    private int drn = 3;
    private int dro = 1;
    private int drp = 0;
    private SFPlayerAccessLevelType drq = SFPlayerAccessLevelType.PLAYER;
    private boolean drr = false;
    private int drs = 0;
    private long drt = 0L;
    private int dru = 0;
    private long drv = 0L;
    private long drw = 0L;
    private int drx = 1;
    private int dry = 1;
    private SFGUID del;
    private SFGUID drz = null;
    private cux dsa;
    private boolean cizk = false;
    private int cizl = -1;
    private float cizm = 1.0f;
    private double cizn = 0.0;
    private static final double cizo = 1.0;
    private final List dsb = ner.dwb((int)3);
    private int dcl;
    private SFGUID dgi;
    private boolean dsc = false;
    private boolean dsd = false;
    private mbe dse;
    private SFGUID bbgd = null;
    private boolean bbgi = false;
    private SFGUID bbgj = null;
    private SFGUID cdow = null;
    private long cgkv = 0L;
    private final Set cglg = ner.rzl();
    private static final int cglh = 256;
    private static final SecureRandom chkt = new SecureRandom();
    private String chku = "";
    private mcj dsf;
    private final SFExternalObjectInfo dsg = new SFExternalObjectInfo();
    private int dsh;
    private bgw[] dsi = null;
    private alr dsj = null;
    private final dio dsk;
    private final dze dsl;
    private final rcu clja;
    private final rln cfwz;
    private final rse cgkh;
    private final SFPlayerMarketManager dsm;
    private final aln dsn;
    private final alk dso;
    private final ajd dsp;
    private final aja dsq;
    private final SFAlignmentHandler dsr;
    private final ais dss;
    private final aim dst;
    private final aix dsu;
    private final qdk nwd;
    private final kwv cgki;
    private ajc dsv = null;
    private final ajf dsw;
    private final eap dsx;
    private final qta chub;
    private final rny cgkj;
    private final rjc cgkk = new rjc(this);
    private final rjo cgkl = new rjo(this);
    private final rjm cgkm = new rjm(this);
    private final rkf cgkn = new rkf(this);
    private final SFStoreManagerServer dsy;
    private final eaz dsz;
    private final afi dta;
    private final arw dtb;
    private final aua dtc;
    private final aiu dtd;
    private final ali dte;
    private boolean dtf = true;
    private clh dtg;
    private double dth;
    private final aqw dti;
    private final ara dtj;
    private aqz dtk;
    private aqv dtl;
    private final alj dtm;
    private final als dtn;
    private final asc dto;
    private final arx dtp;
    private final qbl cdeb;
    private final asa dtq;
    private final aru dtr;
    private final ait dts;
    private final alp dtt;
    private final arn dtu;
    private ami dtv;
    private final ari dtw = null;
    private final arj dtx;
    private final ary dty;
    private final alx dtz;
    private final qwn cjmx;
    private final rbw jjr;
    private final pzj cchd;
    private static final double cdec = 60.0;
    private Set cded = Collections.emptySet();
    private SFGUID cdee = null;
    private SFGUID cdef = null;
    private double cdeg = 0.0;
    private final axb dua;
    private final alq dub;
    private final List duc = ner.rzj();
    private final Map dud = ner.rzk();
    private int due = 0;
    private int aol;
    private String duf;
    private String dfh = "";
    private String cezp = "";
    private final List dug = ner.dwb((int)2);
    private final Map duh = ner.rzk();
    private int dui = 0;
    private final Map duj = ner.rzk();
    private int duk = 0;
    private boolean dul;
    private nkj dum;
    private nkj dun;
    private nkj duo;
    private int dup = 0;
    private final int duq = SFDarkfallConfig.bpjo;
    private int dur = 0;
    private int dus = 0;
    private SFGameTime dut;
    private boolean duu = false;
    private final LinkedList duv = ner.rzo();
    private final LinkedList duw = ner.rzo();
    private SFGUID dux = null;
    private long duy = 0L;
    private long duz = -1L;
    private long dva = 0L;
    private nkj dvb = null;
    private Map dvc = ner.rzk();
    private final rky cgko = new rky();
    private static final long cgtx = 60000L;
    private static final AtomicLong cgyq = new AtomicLong(0L);
    private static final AtomicInteger cgzk = new AtomicInteger(0);
    private boolean dvd = false;
    private boolean dve = false;
    private boolean dvf = false;
    private double dvg = 0.0;
    private int dvh = 0;
    private boolean dvi = true;
    private SFGUID dvj = null;
    private boolean dvk = false;
    private boolean dvl = false;
    private int dvm = 0;
    private double dvn = 0.0;
    public boolean dvo = false;
    private SFDarkfallConstants.RespawnTypes dvp = SFDarkfallConstants.RespawnTypes.Bindstone;
    private boolean dvq = false;
    private boolean dvr = false;
    private double dvs = 0.0;
    private nkj dvt;
    private boolean dvu = false;
    private boolean dvv = false;
    private double dvw = 180.0;
    private static final int cizp = 0;
    private static final int cizq = 1;
    private static final int cizr = 2;
    private int cizs = 0;
    private String cizt = "";
    private String cizu = "";
    private int cizv = -1;
    private SFVector3 cizw = null;
    private boolean cizx = false;
    private boolean cjqs = false;
    private String cizy = "";
    private boolean cizz = false;
    private String chay = null;
    private String chaz = null;
    private long chba = 0L;
    private long chbz = 0L;
    private static final long chdf = 2000L;
    private static final long chdg = 120000L;
    private long cjaa = 0L;
    private boolean cjab = false;
    private qwj cizj = null;
    private static final int cjqk = 1900;
    private static final int cjqp = 40;
    private static final double chdh = 3.1536E8;
    private static final double chdv = 3.1536E7;
    private static final double chdw = 1.0;
    private double chdx = 0.0;
    private final List chdz = ner.rzj();
    private int cheh = 0;
    private double chej = 0.0;
    private static final double chel = 5.0;
    private final Map chem = ner.rzk();
    private int chep = 0;
    private final Set chey = ner.rzl();
    private static final double chez = 1.0;
    private double chgh = 0.0;
    private final Set chgi = ner.rzl();
    private final Set chgj = ner.rzl();
    private int chgk = 0;
    private double chgl = 0.0;
    private SFGUID dvx;
    private bxc dvy;
    private double dvz = 0.0;
    private double dwa = 0.0;
    boolean dwb = false;
    private static final Set chgn = Collections.synchronizedSet(new HashSet());

    public aiq() {
        this.dsk = new dio(this);
        this.dsl = new dze(this);
        this.clja = new rcu(this);
        this.cfwz = new rln(this);
        this.cgkh = new rse(this);
        this.dsm = new SFPlayerMarketManager(this);
        this.dti = new aqw(this);
        this.dtj = new ara(this);
        this.dsr = new SFAlignmentHandler(this);
        this.dss = new ais(this);
        this.dsp = new ajd(this);
        this.dsq = new aja(this);
        this.dso = new alk(this);
        this.dsn = new aln(this);
        this.dtm = new alj(this);
        this.dtn = new als(this);
        this.dto = new asc(this);
        this.dtp = new arx(this);
        this.cdeb = new qbl(this);
        this.dtq = new asa(this);
        this.dtr = new aru(this);
        this.dts = new ait(this);
        this.dtt = new alp(this);
        this.dtu = new arn(this);
        this.dst = new aim(this);
        this.dub = new alq(this);
        this.dtx = new arj(this);
        this.dty = new ary(this);
        this.dsw = new ajf(this);
        this.dsx = new eap(this);
        this.chub = new qta(this);
        this.cgkj = new rny(this);
        this.dsy = new SFStoreManagerServer(this);
        this.dsz = new eaz(this);
        this.dta = new afj(this);
        this.dtz = alx.evr ? new alx(this) : null;
        this.cjmx = this.dtz != null ? new qwn(this) : null;
        this.jjr = this.dtz != null ? new rbw(this) : null;
        this.cchd = new pzj(this);
        this.dua = new axb(this);
        this.dsu = new aix(this);
        this.nwd = new qdk(this);
        this.cgki = new kwv(this);
        this.dsj = new alr(this);
        this.dtb = new arw(this);
        this.dtc = new aua(this);
        this.dtd = new aiu(this);
        this.dte = new ali(this);
        this.drq = SFDarkfallConfig.sah() ? SFPlayerAccessLevelType.ADMIN : SFPlayerAccessLevelType.PLAYER;
    }

    public void initialize() {
        if (this.Initialized) {
            assert (false) : "Already initialized!";
            return;
        }
        super.initialize();
        this.dgi = new SFGUID(this.GUID.getNodeID(), this.GUID.getObjectSpaceGUID(), 51);
        this.dua.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dua);
        this.dsv = new ajc(this.MessageDelegator, this);
        this.dsl.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dsl);
        this.clja.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.clja);
        this.cfwz.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.cfwz);
        this.cgkh.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.cgkh);
        this.dsn.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dsn);
        this.dso.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dso);
        this.dti.setMessageDelegator(this.MessageDelegator);
        this.dtj.setMessageDelegator(this.MessageDelegator);
        this.dtp.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dtp);
        this.dtq.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dtq);
        this.dtq.bzf();
        this.dub.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dub);
        this.dtt.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dtt);
        this.dtu.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dtu);
        this.dst.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dst);
        this.dtx.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dtx);
        this.dty.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dty);
        this.dsw.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dsw);
        this.dsx.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dsx);
        this.dsy.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dsy);
        this.dta.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dta);
        this.dto.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dto);
        this.dsz.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dsz);
        this.dsz.kir();
        this.dtc.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dtc);
        this.dtd.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dtd);
        this.dte.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dte);
        this.dsu.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dsu);
        this.nwd.setMessageDelegator(this.MessageDelegator);
        this.dtb.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dtb);
        this.avf();
        this.avg();
        this.ave();
        this.avh();
        if (SFDarkfallConfig.sah()) {
            this.avc();
            this.avd();
            ahv ahv2 = new ahv(4, 4L);
            this.aaa(ahv2);
            return;
        }
        if (this.agn(4) == null) {
            fyk fyk2 = (fyk)this.MessageDelegator.aap(18945, this.GUID, net.bozp);
            fyk2.ehv = 4;
            this.MessageDelegator.abd((SFMessageBase)fyk2);
            return;
        }
    }

    public mcw auv() {
        mcw mcw2 = new mcw();
        mcw2.aaa(this.dqj);
        mcw2.aad(this.drg);
        mcw2.aaa(this.drh);
        mcw2.aab(this.dri);
        mcw2.aac(this.drj);
        mcw2.age(this.drk);
        mcw2.aae(this.drv);
        mcw2.agr(this.drs);
        mcw2.afb(this.aqf());
        mcw2.ahp(this.auz());
        mcw2.acy(this.awc());
        mcw2.dml(this.ava());
        mcw2.avd(this.avb());
        mcw2.agd(this.drc);
        mcw2.agg(this.drd);
        int[] nArray = new int[this.dre.size()];
        for (int i = 0; i < this.dre.size(); ++i) {
            nArray[i] = (Integer)this.dre.get(i);
        }
        mcw2.aab(nArray);
        if (!this.aww()) {
            mcw2.aaa(this.dti);
        }
        this.dqj.qsp();
        return mcw2;
    }

    public void cleanUp() {
        super.cleanUp();
        if (this.dso != null) {
            this.MessageDelegator.aoi(this.dso.getGUID());
        }
        if (this.dtx != null) {
            this.MessageDelegator.aoi(this.dtx.getGUID());
        }
        this.abm((SFObject)this.dua);
        this.abm((SFObject)this.dsl);
        this.abm((SFObject)this.clja);
        this.abm((SFObject)this.cfwz);
        this.abm((SFObject)this.cgkh);
        this.abm((SFObject)this.dsn);
        this.abm((SFObject)this.dtp);
        this.abm((SFObject)this.dtq);
        this.abm((SFObject)this.dub);
        this.abm((SFObject)this.dtt);
        this.abm((SFObject)this.dtu);
        this.abm((SFObject)this.dst);
        this.abm((SFObject)this.dty);
        this.abm((SFObject)this.dsw);
        this.abm((SFObject)this.dsx);
        this.abm((SFObject)this.dsy);
        this.abm((SFObject)this.dta);
        this.abm((SFObject)this.dto);
        this.abm((SFObject)this.dsz);
        this.abm((SFObject)this.dtc);
        this.abm((SFObject)this.dtd);
        this.abm((SFObject)this.dte);
        this.abm((SFObject)this.dtw);
        this.abm((SFObject)this.dsu);
        this.abm((SFObject)this.dtb);
        this.abm((SFObject)this.dtm);
        this.abm((SFObject)this.dtr);
        this.abm((SFObject)this.dtn);
        this.abm((SFObject)this.dts);
        this.abm((SFObject)this.dtl);
        this.abm((SFObject)this.dtk);
        this.abm((SFObject)this.dtj);
        this.abm((SFObject)this.dti);
        gen gen2 = (gen)this.MessageDelegator.aap(26882, this.getGUID(), net.bozf);
        gen2.dbz = this.GUID;
        this.MessageDelegator.abc((SFMessageBase)gen2);
        gen2 = (gen)this.MessageDelegator.aap(26882, this.getGUID(), net.aagg);
        gen2.dbz = this.GUID;
        this.MessageDelegator.abc((SFMessageBase)gen2);
    }

    private void abm(SFObject sFObject) {
        if (sFObject != null && sFObject.getGUID() != null) {
            this.MessageDelegator.aoi(sFObject.getGUID());
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        qvz qvz2;
        long l;
        SFSessionObjectPlayer sFSessionObjectPlayer;
        this.dsk.doTick(sFGameTime);
        if (this.clja != null) {
            this.clja.doTick(sFGameTime);
        }
        if (this.cfwz != null) {
            this.cfwz.doTick(sFGameTime);
        }
        if (this.cgkh != null) {
            this.cgkh.doTick(sFGameTime);
        }
        this.viw();
        this.cgki.bgf();
        this.cgkk.aeg(System.currentTimeMillis());
        this.cgkl.adf(System.currentTimeMillis());
        this.cgkm.adf(System.currentTimeMillis());
        this.cgkn.adf(System.currentTimeMillis());
        if (this.cdeb != null) {
            this.cdeb.vly();
            this.cdeb.wgl();
        }
        if (this.dve && this.dvf && sFGameTime.TotalTime - this.dvg > 30.0) {
            this.dvf = false;
            cuq.aao((cux)this.dsa);
            cuq.aaq((cux)this.dsa);
            cuq.aap((cux)this.dsa);
        }
        if (this.awu()) {
            this.dsu.doTick(sFGameTime);
        }
        if (this.dul) {
            // empty if block
        }
        this.dsr.doTick(sFGameTime);
        if (this.cizk) {
            this.ade(sFGameTime);
        }
        if (this.duo != null && this.duo.aip(sFGameTime.TotalTime)) {
            this.aaq(sFGameTime);
        }
        if (this.dvb != null && this.dvb.aip(sFGameTime.TotalTime)) {
            this.axc();
            this.dvb.aiq(sFGameTime.TotalTime);
        }
        if (this.dsa != null && this.dsa.has() instanceof SFSessionObjectPlayer) {
            sFSessionObjectPlayer = (SFSessionObjectPlayer)this.dsa.has();
            sFSessionObjectPlayer.akv(sFGameTime.TotalTime);
            sFSessionObjectPlayer.als(sFGameTime.TotalTime);
        }
        if (this.dvt != null && this.dvt.aip(sFGameTime.TotalTime) && this.dqq.aro()) {
            this.avp();
            this.dvu = false;
        }
        if (this.dvt != null && this.dsa.hfk().goy().gnk() == 2) {
            this.avp();
        }
        if (this.dum != null && this.dum.aip(sFGameTime.TotalTime)) {
            if (this.duu) {
                nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("doTick() Logout timer has timed out. Awaiting parking response for " + String.valueOf(this.GUID)));
                this.dum.aiq(sFGameTime.TotalTime);
            } else {
                nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("doTick() Parking response received for " + String.valueOf(this.GUID) + ". Finishing logout."));
                this.dum = null;
                this.acx(true);
            }
            return;
        }
        if (this.dun != null && this.dun.aip(sFGameTime.TotalTime)) {
            this.dun = null;
            this.auy();
            return;
        }
        if (this.dut == null) {
            this.dut = sFGameTime;
        } else if (sFGameTime.TotalTime - this.dut.TotalTime >= 1.0 && this.dti.bul()) {
            this.dut = sFGameTime;
            this.dti.btp();
        }
        if (this.dti.bul() && !this.dti.bum()) {
            this.dti.btm();
        }
        if (!this.duv.isEmpty()) {
            this.aaf(sFGameTime.TotalTime);
        }
        if (!this.duw.isEmpty()) {
            this.aag(sFGameTime.TotalTime);
        }
        if (this.dtv != null) {
            if (!ami.ezo) {
                this.dtv.bks();
            } else {
                this.dtv.doTick(sFGameTime);
            }
        }
        if (this.dtz != null && this.awu()) {
            this.dtz.doTick(sFGameTime);
        }
        if (this.cjmx != null && this.awu()) {
            this.cjmx.afj(this.dtz.umr());
        }
        if (this.jjr != null && this.awu()) {
            this.jjr.aak(this.dtz.umr(), sFGameTime.TotalTime);
        }
        if (this.cchd != null && this.awu()) {
            this.cchd.doTick(sFGameTime);
        }
        this.uvw();
        if (this.awu()) {
            this.ada(sFGameTime);
        }
        if (nju.cjmg && this.cizj != null && this.cizj.vti() && this.awu() && (l = System.currentTimeMillis()) >= this.cjaa) {
            long l2 = Math.max(15000L, nju.cjmk / 4L);
            this.cjaa = l + l2;
            this.cizj.cjlv = l;
            qvz2 = (qvz)this.MessageDelegator.aap(7230, this.getGUID(), net.tzr);
            qvz2.dfe = this.cizj.dfe;
            qvz2.cjji = false;
            qvz2.cjjh = this.cizj;
            this.MessageDelegator.abd((SFMessageBase)qvz2);
        }
        if (this.cjab && this.awu() && this.dsa != null && this.dsa.hfk() != null && !this.dsa.hfk().goy().gob()) {
            boolean bl;
            int n = this.dsa.hfk().goy().gnk();
            boolean bl2 = bl = n == 4 || this.dsa.hfk().goy().fnf();
            if (bl) {
                this.cjab = false;
                if (!this.cey(nju.cjmn)) {
                    nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("arena death: could not start the return home for character " + this.GUID.getObjectSpaceGUID() + " - it stays on this instance."));
                }
            }
        }
        if (this.dsx != null) {
            this.dsx.doTick(sFGameTime);
        }
        if (this.dvd) {
            this.auw();
        }
        this.uzx();
        if (this.awu() && this.dsa != null) {
            afs afs2;
            sFSessionObjectPlayer = this.dsa.hbg();
            if (sFSessionObjectPlayer != null) {
                if (!sFSessionObjectPlayer.aes(SFSkillConstants.vxu, SFSkillConstants.vxu)) {
                    long l3 = this.drv + this.drw * 1000L;
                    long l4 = this.MessageDelegator.kbz().getTimeInMillis();
                    if (l4 < l3) {
                        double d = this.drw + this.drv / 1000L - l4 / 1000L;
                        sFSessionObjectPlayer.aac(SFSkillConstants.vxu, d, SFSkillConstants.vxu);
                    }
                }
                this.aaa((djf)sFSessionObjectPlayer);
            }
            this.uzy();
            this.vcj();
            if (this.axp() != null && (afs2 = this.axp().acz(1301)) != null && afs2.aoa() && !this.dwb) {
                String[] stringArray = SFConfirmationDialogConstants.meh;
                bpy bpy2 = new bpy(this.GUID, this.MessageDelegator.fcs().TotalTime + 30.0, "You have the option to reset your alignment ONCE. Do you wish to reset it now? You will not have this option the next time you log in!", stringArray);
                bpy2.Title = "";
                qvz2 = net.aal((SFGUID)net.nlu, (int)this.dcl, (int)this.GUID.getObjectSpaceGUID());
                ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, (SFGUID)qvz2);
                ffc2.ahcr = bpy2;
                this.MessageDelegator.abd((SFMessageBase)ffc2);
                this.dwb = true;
            }
        }
        if (this.dvm > 0 && sFGameTime.TotalTime > this.dvn + 3.0) {
            this.dvn = sFGameTime.TotalTime;
            this.dvm = 0;
            this.avv();
        }
    }

    private void auw() {
        nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getName(), (String)"showQuestTrainerWelcomeMessage() Advisor is not enabled.");
        this.dvd = false;
    }

    private void aaq(SFGameTime sFGameTime) {
        if (this.duo != null) {
            this.duo.aiq(sFGameTime.TotalTime);
        }
        if (this.dsa == null || this.dsa.gdz() == null) {
            return;
        }
        SFVector3 sFVector3 = this.dsa.gdz().gav();
        int n = 0;
        if (sFVector3 == null) {
            return;
        }
        if (sFVector3.getY() <= SFDarkfallConfig.bpki.y) {
            this.aac(this.dcl, "Player below world.");
        }
        if ((n = sFVector3.getY() < -1000.0f ? 1 : SFDarkfallConfig.ajp((SFVector3)sFVector3)) == this.dup) {
            return;
        }
        this.dup = n;
        flp flp2 = (flp)this.MessageDelegator.aap(1801, this.GUID, net.bpfe);
        flp2.cnz(2);
        flp2.axh(this.axt());
        flp2.axr(this.dup);
        this.MessageDelegator.abd((SFMessageBase)flp2);
    }

    private void acx(boolean bl) {
        this.dvv = false;
        this.avo();
        if (this.dsa == null) {
            this.MessageDelegator.aoi(this.dgi);
            this.axy();
            SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.dlr);
            if (sFObject instanceof ahz) {
                ((ahz)sFObject).adg(this.del, this.getGUID());
            }
            nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("finishClientLogout() CharacterObject == null. Doing cleanup from PSO " + String.valueOf((Object)this)));
            return;
        }
        ((SFSessionObjectPlayer)this.dsa.has()).adu(bl);
    }

    private void auy() {
    }

    private void aaa(ghx ghx2) {
        aqc aqc2;
        if (!this.dqq.arq()) {
            return;
        }
        if (ghx2.agf && ghx2.dse == null) {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handlePersistenceManagerLoadCharacterResponseMessage() : LoadOK, but CharacterData == null.");
            assert (false);
            return;
        }
        if (!ghx2.agf) {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handlePersistenceManagerLoadCharacterResponseMessage() LoadOK = false for PSO = " + String.valueOf(this.GUID) + ". Force-logging out character."));
            this.aac(this.dcl, "Could not load character");
            this.avp();
            return;
        }
        this.aaa(ghx2.dse, ghx2.ajcu);
        if (this.dsu != null && (aqc2 = ghx2.ajcv) != null) {
            this.dsu.aaa(aqc2.bsn(), aqc2.bso(), aqc2.bsp(), aqc2.bsq(), aqc2.bsr());
        }
    }

    public void aaa(mbe mbe2, mcj mcj2) {
        if (this.dsa != null) assert (false) : "CharacterObject is not null. CharacterObjectGUID = " + String.valueOf(this.dsa.getGUID());
        ++this.dur;
        if (mbe2 != null) {
            this.dse = mbe2;
            this.bbgd = mbe2.bbgd;
            if (this.bbgd != null) {
                this.cglg.add(this.bbgd);
            }
        }
        if (mcj2 != null) {
            this.dsf = mcj2;
        }
        if (this.agn(4) == null) {
            this.dul = true;
            return;
        }
        if (this.MessageDelegator.aad(this.dgi) != null) {
            this.avp();
            return;
        }
        ahv[] ahvArray = this.dsb.toArray(new ahv[this.dsb.size()]);
        this.aaa(ahvArray);
        ahvArray = this.dsb.toArray(new ahv[this.dsb.size()]);
        this.aaa(this.del, ahvArray);
        if (this.dsc) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("createSessionWithCharacterData(): Use session running on login for " + String.valueOf(this.GUID) + " - setting to false"));
            this.ada(false);
        }
        if (this.dsg != null) {
            this.adv(this.dsg.dhy);
            this.dsg.reset();
        }
        SFSessionObjectPlayer sFSessionObjectPlayer = new SFSessionObjectPlayer();
        this.adb(false);
        sFSessionObjectPlayer.setGUID(this.dgi);
        sFSessionObjectPlayer.acs(this.del);
        sFSessionObjectPlayer.aab(this);
        sFSessionObjectPlayer.acw(net.acu((SFGUID)this.GUID.getOSGUID(), (int)this.axt()));
        sFSessionObjectPlayer.ahm(this.drp);
        sFSessionObjectPlayer.aax(this.wgs());
        sFSessionObjectPlayer.aaa(new nir());
        sFSessionObjectPlayer.adj(this.dqz + " " + this.dra);
        sFSessionObjectPlayer.adh("xml-files/server/persistence/" + this.dqz);
        sFSessionObjectPlayer.ago(this.drx);
        sFSessionObjectPlayer.agp(this.dry);
        sFSessionObjectPlayer.adq(!SFDarkfallConfig.sah());
        this.MessageDelegator.aaa((SFObject)sFSessionObjectPlayer);
        assert (sFSessionObjectPlayer.isInitialized()) : "SFSessionObjectPlayer not added to OS. waeh waeh waeh";
        gxf gxf2 = (gxf)this.MessageDelegator.aap(11018, this.GUID, net.bozn);
        gxf2.eeq = this.del;
        gxf2.eeu = false;
        this.MessageDelegator.abc((SFMessageBase)gxf2);
        sFSessionObjectPlayer.bev();
    }

    private void aaa(ahv[] ahvArray) {
        assert (ahvArray != null);
        gza gza2 = (gza)this.MessageDelegator.aap(11066, this.GUID, net.bozn);
        gza2.eeq = this.del;
        gza2.eeu = false;
        gza2.dgh = this.GUID;
        gza2.dmr = ahvArray;
        this.MessageDelegator.abd((SFMessageBase)gza2);
        SFGUID sFGUID = net.acu((SFGUID)net.bozn, (int)65534);
        gza2 = (gza)this.MessageDelegator.aap(11066, this.GUID, sFGUID);
        gza2.eeq = this.del;
        gza2.eeu = false;
        gza2.dgh = this.GUID;
        gza2.dmr = ahvArray;
        this.MessageDelegator.abd((SFMessageBase)gza2);
    }

    public SFGUID auz() {
        return this.dtl.auz();
    }

    public float egb(int n) {
        if (this.dtz == null) {
            return 1.0f;
        }
        return qbx.aaa((int)n, (int)this.dtz.umr(), (SFGUID)this.auz(), (int)this.bbc().ordinal(), (Set)this.cded, (float)qbx.aak((SFGamelogicInfo.TileRating)this.dtz.bjz()));
    }

    public float eqd(int n) {
        if (this.dtz == null) {
            return 1.0f;
        }
        return qbx.aaa((int)n, (int)this.dtz.umr(), (SFGUID)this.auz(), (int)this.bbc().ordinal(), (Set)this.cded);
    }

    public int erb(int n) {
        if (this.dtz == null) {
            return 0;
        }
        return qbx.aab((int)n, (int)this.dtz.umr(), (SFGUID)this.auz(), (int)this.bbc().ordinal(), (Set)this.cded, (float)qbx.aak((SFGamelogicInfo.TileRating)this.dtz.bjz()));
    }

    private void ada(SFGameTime sFGameTime) {
        boolean bl;
        SFGUID sFGUID = this.auz();
        if (sFGUID == null || sFGUID.equals((Object)net.boys)) {
            if (!this.cded.isEmpty()) {
                this.cded = Collections.emptySet();
            }
            this.cdee = null;
            this.cdef = null;
            this.cdeg = 0.0;
            return;
        }
        boolean bl2 = bl = !sFGUID.equals((Object)this.cdef);
        if (!bl) {
            this.cdeg -= sFGameTime.FrameTime;
            if (this.cdeg > 0.0) {
                return;
            }
        }
        this.cdeg = 60.0;
        this.cdef = sFGUID;
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), sFGUID);
        this.MessageDelegator.abd((SFMessageBase)fag2);
    }

    private void aai(fah fah2) {
        SFGUID sFGUID = this.auz();
        if (sFGUID == null || fah2.auz() == null || !sFGUID.equals((Object)fah2.auz())) {
            return;
        }
        SFGUID[] sFGUIDArray = fah2.usc();
        HashSet<SFGUID> hashSet = new HashSet<SFGUID>();
        if (sFGUIDArray != null) {
            for (SFGUID sFGUID2 : sFGUIDArray) {
                if (sFGUID2 == null) continue;
                hashSet.add(sFGUID2);
            }
        }
        this.cded = hashSet;
        this.cdee = sFGUID;
    }

    public int ava() {
        return this.dtl.ayj().ordinal();
    }

    public int avb() {
        return SFClanRole.encode((EnumSet)this.dtl.ayk());
    }

    public void aaa(aqz aqz2) {
        assert (!this.Initialized);
        this.dtk = aqz2;
    }

    public void aaa(aqv aqv2) {
        assert (!this.Initialized);
        this.dtl = aqv2;
    }

    public void avc() {
        assert (this.dtl != null);
        assert (this.dtl.getGUID() == null);
        this.dtl.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.dtl);
    }

    public void avd() {
        if (this.dtk != null && this.dtk.getGUID() == null) {
            this.dtk.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dtk);
            this.dtk.bvs();
        }
    }

    public void ave() {
        if (this.dtn != null && this.dtn.getGUID() == null) {
            this.dtn.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dtn);
        }
    }

    public void avf() {
        if (this.dtm != null && this.dtm.getGUID() == null) {
            this.dtm.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dtm);
        }
    }

    private void avg() {
        if (this.dtr != null && this.dtr.getGUID() == null) {
            this.dtr.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dtr);
        }
    }

    private void avh() {
        if (this.dts != null && this.dts.getGUID() == null) {
            this.dts.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dts);
        }
    }

    public void aaq(int n, int n2) {
        if (this.dtj != null && this.dtj.getGUID() == null) {
            this.dtj.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dtj);
            this.dtj.aiv(n);
            this.dtj.akb(n2);
            this.dtj.bwk();
            this.dtj.bwf();
            this.dsx.kil();
        }
    }

    public void aaw(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        assert (this.dtk == null);
        this.dtk = new aqz(this);
        this.dtk.abg(sFVector3);
        this.dtk.abh(sFVector3);
    }

    public boolean avi() {
        if (this.dtk == null) {
            return false;
        }
        return this.dtk.bvw();
    }

    private void avj() {
        if (!this.dtj.isInitialized()) {
            this.dtj.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dtj);
            this.dsx.kil();
        }
    }

    private void avk() {
        if (!this.dti.isInitialized()) {
            this.dti.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dti);
            this.dti.btl();
        } else {
            this.dti.btn();
            this.dti.btq();
            this.dti.bts();
        }
    }

    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                if (((man)sFMiddlewareMessage).qqw() == 1) {
                    this.aaj((man)sFMiddlewareMessage);
                    break;
                }
                if (((man)sFMiddlewareMessage).qqw() == 4) {
                    this.aai((man)sFMiddlewareMessage);
                    break;
                }
                if (((man)sFMiddlewareMessage).qqw() == 5 || ((man)sFMiddlewareMessage).qqw() == 2) break;
                if (rjm.exr((int)((man)sFMiddlewareMessage).qqw())) {
                    this.cgkm.acm((man)sFMiddlewareMessage);
                    break;
                }
                if (rjo.exs((int)((man)sFMiddlewareMessage).qqw())) {
                    this.cgkl.acn((man)sFMiddlewareMessage);
                    break;
                }
                if (rjc.exn((int)((man)sFMiddlewareMessage).qqw())) {
                    this.cgkk.acl((man)sFMiddlewareMessage);
                    break;
                }
                if (rjw.aaa((ekm)this.MessageDelegator, (SFMiddlewareMessage)sFMiddlewareMessage, (String)("player " + String.valueOf(this.getGUID())))) break;
                if (qdk.ehg((int)((man)sFMiddlewareMessage).qqw())) {
                    this.nwd.aab(qdk.ehh((int)((man)sFMiddlewareMessage).qqw()), (man)sFMiddlewareMessage);
                    break;
                }
                this.dsm.aah((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        ekp ekp2;
        if (sFMessageBase instanceof ekp) {
            ekp2 = (ekp)sFMessageBase;
            if (ekp2.hqo() == Integer.MAX_VALUE) {
                this.dsn.receiveMessage(sFMessageBase);
                return;
            }
            if (ekp2.hqo() == 0x7FFFFFFE) {
                this.dsr.receiveMessage(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.kov()) {
            case 13312: {
                if (sFMessageBase.kor() != 13339 || this.cdeb == null) break;
                ekp2 = (rdj)sFMessageBase;
                this.cdeb.acq(ekp2.gqi, ekp2.cdwt);
                return;
            }
            case 33280: {
                this.dtd.receiveMessage(sFMessageBase);
                return;
            }
            case 32768: {
                this.dte.receiveMessage(sFMessageBase);
                return;
            }
            case 29952: {
                if (sFMessageBase.kor() == 29972) {
                    this.aaa((gai)sFMessageBase);
                    return;
                }
                this.dsm.receiveMessage(sFMessageBase);
                return;
            }
            case 19968: {
                this.dsn.receiveMessage(sFMessageBase);
                return;
            }
            case 34304: {
                if (this.awu() && this.axi() != null && this.aek() != null) {
                    if (this.jjr != null && this.dtz != null && sFMessageBase.kor() == 34306) {
                        this.jjr.erz(this.dtz.umr());
                    }
                    this.axi().receiveMessage(sFMessageBase);
                }
                return;
            }
            case 2304: {
                this.dss.aae((eun)sFMessageBase);
                return;
            }
            case 33792: {
                if (sFMessageBase.kor() == 33794) {
                    ekp2 = net.acu((SFGUID)net.bozd, (int)this.axt());
                    sFMessageBase.bfa((SFGUID)ekp2);
                    this.MessageDelegator.abd(sFMessageBase);
                }
                return;
            }
            case 20992: {
                this.aaa((feu)sFMessageBase);
                return;
            }
            case 28160: {
                this.dsx.receiveMessage(sFMessageBase);
                return;
            }
            case 28416: {
                this.dsy.receiveMessage(sFMessageBase);
                return;
            }
            case 29696: {
                this.dta.receiveMessage(sFMessageBase);
                return;
            }
            case 22784: {
                if (this.dsa != null) {
                    this.dsa.receiveMessage(sFMessageBase);
                }
                return;
            }
            case 5376: {
                this.aaa((gbe)sFMessageBase);
                return;
            }
            case 17408: {
                assert (this.dtk != null);
                this.dtk.receiveMessage(sFMessageBase);
                return;
            }
            case 18688: {
                if (sFMessageBase.kor() == 18768) {
                    this.aaa((qsk)sFMessageBase);
                    return;
                }
                if (this.bbgi && sFMessageBase.kor() == 18738) {
                    this.aac((ewq)sFMessageBase);
                    return;
                }
                if (sFMessageBase.kor() == 18765) {
                    this.aaa((qsn)sFMessageBase);
                    return;
                }
                if (sFMessageBase.kor() == 18766) {
                    this.aaa((qsl)sFMessageBase);
                    return;
                }
                if (sFMessageBase.kor() == 18764) {
                    this.aaa((qso)sFMessageBase);
                    return;
                }
                if (sFMessageBase.kor() == 18767) {
                    this.aaa((qsm)sFMessageBase);
                    return;
                }
                assert (this.dso.isInitialized());
                this.dso.receiveMessage(sFMessageBase);
                return;
            }
            case 34560: {
                if (sFMessageBase.kor() == 34561) {
                    this.aaa((qak)sFMessageBase);
                } else if (sFMessageBase.kor() == 34562) {
                    this.aaa((qai)sFMessageBase);
                } else if (sFMessageBase.kor() == 34563) {
                    this.aaa((qah)sFMessageBase);
                } else if (sFMessageBase.kor() == 34564) {
                    this.aaa((qaf)sFMessageBase);
                } else if (sFMessageBase.kor() == 34565) {
                    this.aaa((qae)sFMessageBase);
                } else if (sFMessageBase.kor() == 34566) {
                    this.aaa((qag)sFMessageBase);
                } else if (sFMessageBase.kor() == 34567) {
                    this.aaa((qad)sFMessageBase);
                } else if (sFMessageBase.kor() == 34570) {
                    this.aaa((rsk)sFMessageBase);
                }
                return;
            }
            case 25600: {
                assert (this.dtq != null);
                this.dtq.receiveMessage(sFMessageBase);
                return;
            }
            case 26112: {
                assert (this.dtt != null);
                this.dtt.receiveMessage(sFMessageBase);
                return;
            }
            case 26368: {
                assert (this.dtu != null);
                this.dtu.receiveMessage(sFMessageBase);
                return;
            }
            case 23296: {
                this.dsr.receiveMessage(sFMessageBase);
                return;
            }
            case 10752: {
                this.aaa((eoa)sFMessageBase);
                break;
            }
            case 33536: {
                if (sFMessageBase.kor() == 33544) {
                    this.aaa((fzm)sFMessageBase);
                }
                return;
            }
            case 10240: 
            case 19712: {
                this.dsp.aad(sFMessageBase);
                return;
            }
            case 23808: {
                this.dtn.receiveMessage(sFMessageBase);
                return;
            }
            case 27136: {
                this.dty.receiveMessage(sFMessageBase);
                return;
            }
            case 11034: {
                ekp2 = (gxy)sFMessageBase;
                int n = ekp2.lpb();
                switch (n) {
                    case 16897: {
                        nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("receiveMessage() Activate request for " + String.valueOf(ekp2.akcl) + " failed."));
                        fmh fmh2 = (fmh)this.MessageDelegator.aap(16898, ekp2.akcl, this.GUID);
                        fmh2.agf = false;
                        fmh2.xkh = this.dsg.dhx == SFExternalObjectInfo.States.STATE_PENDING_ATTACHING;
                        this.aaa(fmh2);
                        break;
                    }
                    default: {
                        nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"receiveMessage() Unhandled message could not be delivered.");
                        nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("receiveMessage() " + ekp2.toString()));
                    }
                }
                return;
            }
            case 17920: {
                this.dsq.aaa((gga)sFMessageBase);
                return;
            }
            case 8192: {
                if (sFMessageBase.kor() == 8196) {
                    this.aaa((hfr)sFMessageBase);
                    return;
                }
                if (sFMessageBase.kor() == 8195) {
                    this.aaa((hfq)sFMessageBase);
                    return;
                }
                this.aac(sFMessageBase);
                return;
            }
            case 34048: {
                this.dtb.receiveMessage(sFMessageBase);
                return;
            }
        }
        block35 : switch (sFMessageBase.kor()) {
            case 12846: {
                ekp2 = (esz)sFMessageBase;
                if ((ekp2.afzq & esz.afzp) > 0) {
                    this.dsk.isq();
                    return;
                }
            }
            case 12858: {
                this.clja.receiveMessage(sFMessageBase);
                return;
            }
            case 12860: {
                this.cfwz.receiveMessage(sFMessageBase);
                return;
            }
            case 12843: {
                this.dsl.receiveMessage(sFMessageBase);
                return;
            }
            case 24584: {
                this.dtp.receiveMessage(sFMessageBase);
                return;
            }
            case 526: {
                this.dtz.receiveMessage(sFMessageBase);
                break;
            }
            case 10757: {
                this.aaa((eof)sFMessageBase);
                break;
            }
            case 11786: 
            case 11788: {
                this.dsp.aad(sFMessageBase);
                break;
            }
            case 11078: {
                if (this.dsa == null) break;
                this.dsa.receiveMessage(sFMessageBase);
                break;
            }
            case 6146: 
            case 12813: {
                this.dsj.receiveMessage(sFMessageBase);
                break;
            }
            case 11787: {
                if (!this.dsq.bdd()) {
                    return;
                }
                ekp2 = (fuh)sFMessageBase;
                ekp2.bfa(ekp2.jik);
                ekp2.jik = this.dsq.bdc().GUID;
                this.MessageDelegator.abd((SFMessageBase)ekp2);
                break;
            }
            case 12842: {
                this.aaa((esy)sFMessageBase);
                break;
            }
            case 12812: {
                this.aaa((ery)sFMessageBase);
                break;
            }
            case 12825: {
                this.aaa((err)sFMessageBase);
                break;
            }
            case 12827: {
                this.aaa((esn)sFMessageBase);
                break;
            }
            case 7981: {
                this.aaa((fwz)sFMessageBase);
                break;
            }
            case 7993: {
                this.aaa((fwu)sFMessageBase);
                break;
            }
            case 7955: {
                this.aaa((fww)sFMessageBase);
                break;
            }
            case 7956: {
                if (this.cgkm.aab((fwx)sFMessageBase) || this.cgkj == null) break;
                this.cgkj.aac((fwx)sFMessageBase);
                break;
            }
            case 7940: 
            case 7949: 
            case 7952: 
            case 7953: 
            case 7964: {
                this.aaa((fwj)sFMessageBase);
                break;
            }
            case 7976: {
                this.aaa((fwo)sFMessageBase);
                break;
            }
            case 8001: {
                this.aaa((fxr)sFMessageBase);
                break;
            }
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            case 14081: {
                if (this.chub == null) break;
                this.chub.aac((gbc)sFMessageBase);
                break;
            }
            case 4638: {
                if (this.chub == null) break;
                this.chub.aaa((rai)sFMessageBase);
                break;
            }
            case 7685: {
                this.aaa((gpw)sFMessageBase);
                break;
            }
            case 16898: {
                this.aaa((fmh)sFMessageBase);
                break;
            }
            case 16899: {
                this.ayh();
                break;
            }
            case 16900: {
                this.aaa((fmn)sFMessageBase);
                break;
            }
            case 13958: {
                if (this.auz() == null || !this.auz().equals((Object)((fbn)sFMessageBase).abab)) {
                    return;
                }
                sFMessageBase.bfa(net.bpgo);
                sFMessageBase.aal(this.GUID);
                this.MessageDelegator.abc(sFMessageBase);
                break;
            }
            case 13956: {
                if (this.auz() == null || !this.auz().equals((Object)((fdg)sFMessageBase).abab)) {
                    return;
                }
                if (!this.ayk().contains(SFClanRole.AUDITOR)) {
                    return;
                }
                sFMessageBase.bfa(net.bpgo);
                sFMessageBase.aal(this.GUID);
                this.MessageDelegator.abc(sFMessageBase);
                break;
            }
            case 13949: {
                sFMessageBase.bfa(net.bpgo);
                sFMessageBase.aal(this.GUID);
                this.MessageDelegator.abc(sFMessageBase);
                break;
            }
            case 12844: 
            case 13950: 
            case 13957: 
            case 13959: 
            case 18703: {
                SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                sFMessageBase.bfa(sFGUID);
                sFMessageBase.aal(this.GUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 13877: {
                SFGUID sFGUID = this.dtl.auz();
                if (sFGUID == null) {
                    return;
                }
                ((fcj)sFMessageBase).ahp(sFGUID);
                ((fcj)sFMessageBase).acy(this.dtl.awc());
                ((fcj)sFMessageBase).clq(this.dtl.avb());
                sFMessageBase.bfa(sFGUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 13962: {
                ezt ezt2 = (ezt)this.MessageDelegator.aap(13963, this.getGUID(), sFMessageBase.aej());
                ezt2.agnf = SFDarkfallAlignmentRules.enq(this.ayu());
                ezt2.agne = this.bbc().ordinal();
                if (this.umg()) {
                    ezt2.agnd = "clan_create_error_tutorial_island";
                } else if (this.auz() != null) {
                    ezt2.agnd = "clan_create_error_already_in_clan";
                }
                this.MessageDelegator.aab(sFMessageBase, (SFMessageBase)ezt2);
                this.MessageDelegator.abd((SFMessageBase)ezt2);
                break;
            }
            case 13826: {
                this.aai((fah)sFMessageBase);
                break;
            }
            case 13825: 
            case 13845: {
                SFGUID sFGUID = this.auz();
                if (sFGUID == null) {
                    fah fah2 = (fah)this.MessageDelegator.aap(13826, this.getGUID(), sFMessageBase.aej());
                    fah2.aku(SFGUID.DUMMY_GUID);
                    fah2.ahp(SFGUID.DUMMY_GUID);
                    fah2.acy("");
                    fah2.aax(new String[0]);
                    this.MessageDelegator.aab(sFMessageBase, (SFMessageBase)fah2);
                    this.MessageDelegator.abd((SFMessageBase)fah2);
                    return;
                }
                sFMessageBase.bfa(sFGUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 13964: {
                SFGUID sFGUID = this.auz();
                if (sFGUID == null) {
                    return;
                }
                fdk fdk2 = (fdk)sFMessageBase;
                if (fdk2.agtj && fdk2.gta == null && this.dsa != null && this.dsa.gdz() != null && this.dsa.gdz().gav() != null) {
                    fdk2.gta = this.dsa.gdz().gav();
                }
                sFMessageBase.aal(this.getGUID());
                sFMessageBase.bfa(sFGUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 13831: 
            case 30209: {
                if (sFMessageBase.kor() == 13831 && this.umg()) {
                    ezp ezp2 = (ezp)this.MessageDelegator.aap(13832, this.GUID, net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID()));
                    ezp2.ckt(10);
                    this.MessageDelegator.abd((SFMessageBase)ezp2);
                    break;
                }
                sFMessageBase.aal(this.getGUID());
                sFMessageBase.bfa(net.bpgo);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 13918: {
                SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                sFMessageBase.bfa(sFGUID);
                sFMessageBase.aal(this.GUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 13832: {
                SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                sFMessageBase.bfa(sFGUID);
                sFMessageBase.aal(this.GUID);
                this.MessageDelegator.abd(sFMessageBase);
                this.uld();
                break;
            }
            case 13827: 
            case 13829: 
            case 13833: 
            case 13876: 
            case 13895: 
            case 13917: {
                this.dtl.receiveMessage(sFMessageBase);
                break;
            }
            case 18744: {
                this.aaa((ext)sFMessageBase);
                break;
            }
            case 18180: {
                this.aaa((ffd)sFMessageBase);
                break;
            }
            case 11050: {
                this.aaa((gzp)sFMessageBase);
                break;
            }
            case 11087: {
                this.aaa((gyv)sFMessageBase);
                break;
            }
            case 11062: {
                this.aaa((gvk)sFMessageBase);
                break;
            }
            case 11064: {
                this.aaa((gyu)sFMessageBase);
                break;
            }
            case 18946: {
                this.aaa((fyl)sFMessageBase);
                break;
            }
            case 18947: {
                this.aaa((fyj)sFMessageBase);
                break;
            }
            case 18948: {
                this.aaa((fyo)sFMessageBase);
                break;
            }
            case 3585: {
                this.aaa((gta)sFMessageBase);
                break;
            }
            case 5635: {
                this.aaa((gdv)sFMessageBase);
                break;
            }
            case 13887: {
                this.aaa((fcm)sFMessageBase);
                break;
            }
            case 13966: {
                if (this.awu() && this.axi() != null && this.aek() != null) {
                    this.axi().receiveMessage(sFMessageBase);
                }
                return;
            }
            case 13892: {
                if (this.dsa == null) {
                    return;
                }
                if (this.dsa.hgr() == null) {
                    return;
                }
                this.dsa.hgr().receiveMessage(sFMessageBase);
                break;
            }
            case 11034: {
                this.aab((gxy)sFMessageBase);
                break;
            }
            case 11070: {
                this.aaa((gyt)sFMessageBase);
                break;
            }
            case 7223: {
                this.dsm.receiveMessage(sFMessageBase);
                break;
            }
            case 7182: {
                this.aaa((ghx)sFMessageBase);
                break;
            }
            case 7186: {
                this.aab((giv)sFMessageBase);
                break;
            }
            case 7231: {
                this.aaa((qwa)sFMessageBase);
                break;
            }
            case 11076: {
                this.aaa((gvs)sFMessageBase);
                break;
            }
            case 11082: {
                if (((gwj)sFMessageBase).lon()) {
                    this.sgq();
                    break;
                }
                this.avp();
                break;
            }
            case 5639: {
                this.dsq.receiveMessage(sFMessageBase);
                break;
            }
            case 13898: {
                this.aaa((ezz)sFMessageBase);
                break;
            }
            case 16645: {
                this.aai((feg)sFMessageBase);
                break;
            }
            case 24587: {
                this.aaa((hba)sFMessageBase);
                break;
            }
            case 4624: {
                this.aaa((gqm)sFMessageBase);
                break;
            }
            case 13908: 
            case 13910: 
            case 13912: {
                this.dub.receiveMessage(sFMessageBase);
                break;
            }
            case 13945: {
                this.aaa((fak)sFMessageBase);
                break;
            }
            case 26625: {
                this.aaa((gbn)sFMessageBase);
                return;
            }
            case 11102: {
                this.aaa((gvm)sFMessageBase);
                break;
            }
            case 26632: {
                this.aac(sFMessageBase);
                return;
            }
            case 13923: {
                this.dst.receiveMessage(sFMessageBase);
                break;
            }
            case 26634: {
                this.aaa((gbx)sFMessageBase);
                break;
            }
            case 26635: {
                this.aaa((gby)sFMessageBase);
                break;
            }
            case 26636: {
                this.aaa((gbz)sFMessageBase);
                break;
            }
            case 11109: {
                this.aaa((gvy)sFMessageBase);
                break;
            }
            case 11111: {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"receiveMessage() Advisor is not active");
                break;
            }
            case 12833: 
            case 12835: 
            case 12847: 
            case 12848: 
            case 12849: 
            case 12850: 
            case 12851: 
            case 12852: 
            case 12854: 
            case 12855: 
            case 12856: {
                this.dsw.receiveMessage(sFMessageBase);
                break;
            }
            case 7200: {
                this.aaa((gij)sFMessageBase);
                break;
            }
            case 3078: 
            case 3079: {
                if (this.dtu == null) {
                    assert (false);
                    return;
                }
                this.dtu.receiveMessage(sFMessageBase);
                return;
            }
            case 11113: {
                this.aaa((gvu)sFMessageBase);
                break;
            }
            case 27393: 
            case 27395: {
                this.dsu.receiveMessage(sFMessageBase);
                break;
            }
            case 35073: {
                this.nwd.aaa((qec)sFMessageBase);
                break;
            }
            case 35075: {
                this.nwd.aaa((qea)sFMessageBase);
                break;
            }
            case 11114: {
                this.aaa((gzi)sFMessageBase);
                break;
            }
            case 524: {
                switch (((gpk)sFMessageBase).lls()) {
                    case 1: {
                        this.dtz.aef(((gpk)sFMessageBase).llu());
                        SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                        sFMessageBase.bfa(sFGUID);
                        this.MessageDelegator.abd(sFMessageBase);
                        break block35;
                    }
                    case 0: {
                        this.dtz.bjx();
                        SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                        sFMessageBase.bfa(sFGUID);
                        this.MessageDelegator.abd(sFMessageBase);
                        break block35;
                    }
                }
                break;
            }
            case 523: {
                switch (((gox)sFMessageBase).lls()) {
                    case 1: {
                        this.dtz.aeg(((gox)sFMessageBase).llt());
                        SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                        sFMessageBase.bfa(sFGUID);
                        this.MessageDelegator.abd(sFMessageBase);
                        break block35;
                    }
                    case 0: {
                        this.dtz.bjy();
                        SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                        sFMessageBase.bfa(sFGUID);
                        this.MessageDelegator.abd(sFMessageBase);
                        break block35;
                    }
                }
                break;
            }
            case 527: {
                gpe gpe2 = (gpe)sFMessageBase;
                if (this.dtz == null) break;
                this.dtz.aaa(gpe2);
                break;
            }
            case 12836: {
                SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                sFMessageBase.bfa(sFGUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 12838: {
                SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                sFMessageBase.bfa(sFGUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 37123: {
                String string;
                if (!aiq.bqr(sFMessageBase.aej())) {
                    nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("receiveMessage() : refusing a BTR status message from " + String.valueOf(sFMessageBase.aej()) + " for " + this.awb() + " -- only a server node may send it."));
                    break;
                }
                qvp qvp2 = (qvp)sFMessageBase;
                switch (qvp2.cjiz) {
                    case 2: {
                        this.brf(azk.env((int)qvp2.cjic));
                        break;
                    }
                    case 3: 
                    case 4: {
                        this.brf(azk.env((int)qvp2.cjic));
                        this.cizk = true;
                        this.cizl = qvp2.cjic;
                        this.cizm = qvp2.cjjb;
                        break;
                    }
                    case 5: {
                        this.cizk = false;
                        break;
                    }
                    case 10: {
                        String string2;
                        string = qvp2.cjid != null ? qvp2.cjid.trim() : "";
                        String string3 = string2 = qvp2.cjie != null ? qvp2.cjie.trim() : "";
                        if (string.equals("") && nju.cjmm != null) {
                            string = nju.cjmm.trim();
                        }
                        if (string2.equals("")) {
                            string2 = "sat-1";
                        }
                        if (string.equals("")) break;
                        int n = qvp2.cjic;
                        if (this.aaa(string, string2, "btr-" + n, n)) {
                            qvj qvj2 = (qvj)this.MessageDelegator.aap(37124, this.GUID, net.cjmc);
                            qvj2.dqd = qvp2.dqd;
                            qvj2.cjic = n;
                            qvj2.cjik = 2;
                            qvj2.cjil = false;
                            this.MessageDelegator.abd((SFMessageBase)qvj2);
                            nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("STATUS_TRANSFER_TO_INSTANCE character " + this.GUID.getObjectSpaceGUID() + " -> " + string2 + " at " + string + " slot " + n + "; released the live arena slot"));
                            break;
                        }
                        nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("STATUS_TRANSFER_TO_INSTANCE could not start the transfer for character " + this.GUID.getObjectSpaceGUID()));
                        break;
                    }
                    case 8: {
                        this.vne();
                        this.cizk = false;
                        if (!nju.cjmg || nju.cjmn == null || nju.cjmn.trim().equals("") || this.cey(nju.cjmn)) break;
                        nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("STATUS_EXITED could not start the return home for character " + this.GUID.getObjectSpaceGUID()));
                        break;
                    }
                    case 9: {
                        this.vne();
                        this.cizk = false;
                        if (!nju.cjmg || nju.cjmn == null || nju.cjmn.trim().equals("")) break;
                        this.cjab = true;
                        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("STATUS_DIED character " + this.GUID.getObjectSpaceGUID() + " died in the arena - returning home once respawned."));
                        break;
                    }
                    case 7: {
                        this.vne();
                        this.cizk = false;
                        break;
                    }
                }
                string = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
                sFMessageBase.bfa((SFGUID)string);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 12839: {
                this.dsz.receiveMessage(sFMessageBase);
                break;
            }
            case 12841: {
                this.aaa((esw)sFMessageBase);
                break;
            }
            case 11115: {
                this.dua.receiveMessage(sFMessageBase);
                break;
            }
            case 6174: {
                qhh qhh2 = (qhh)sFMessageBase;
                if (qhh2.ajmt != null) {
                    qhh2.ajmt = net.abd((int)this.GUID.getNodeID(), (SFGUID)qhh2.ajmt);
                }
                sFMessageBase.bfa(net.bozo);
                sFMessageBase.aal(this.GUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 6175: {
                SFGUID sFGUID = null;
                if (this.axi() != null && this.axi().hbg() != null) {
                    sFGUID = this.axi().hbg().ity();
                }
                if (sFGUID == null) break;
                sFMessageBase.bfa(sFGUID);
                sFMessageBase.aal(this.GUID);
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gvy gvy2) {
        if (gvy2.ajzd == null || gvy2.stv == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleSystemCheckPlayerRequestMessage() PSOGUID=" + String.valueOf(gvy2.ajzd) + " SourcePSOGUID=" + String.valueOf(gvy2.stv)));
            gvz gvz2 = (gvz)this.MessageDelegator.aap(11110, this.getGUID(), gvy2.aej());
            this.MessageDelegator.aab((SFMessageBase)gvy2, (SFMessageBase)gvz2);
            gvz2.ajzf = false;
            this.MessageDelegator.abd((SFMessageBase)gvz2);
            return;
        }
        if (gvy2.ajze == 1) {
            SFGUID sFGUID = this.azj();
            if (sFGUID == null || sFGUID.equals((Object)net.boys)) {
                gvz gvz3 = (gvz)this.MessageDelegator.aap(11110, this.getGUID(), gvy2.aej());
                this.MessageDelegator.aab((SFMessageBase)gvy2, (SFMessageBase)gvz3);
                gvz3.ajzf = false;
                this.MessageDelegator.abd((SFMessageBase)gvz3);
                return;
            }
            gvy2.bfa(sFGUID);
            gvy2.aal(gvy2.aej());
            this.MessageDelegator.abd((SFMessageBase)gvy2);
            return;
        }
        if (gvy2.ajze == 0) {
            if (this.auz() == null || this.auz().equals((Object)net.boys)) {
                gvz gvz4 = (gvz)this.MessageDelegator.aap(11110, this.getGUID(), gvy2.aej());
                this.MessageDelegator.aab((SFMessageBase)gvy2, (SFMessageBase)gvz4);
                gvz4.ajzf = false;
                this.MessageDelegator.abd((SFMessageBase)gvz4);
                return;
            }
            gvy2.bfa(this.auz());
            gvy2.aal(gvy2.aej());
            this.MessageDelegator.abd((SFMessageBase)gvy2);
            return;
        }
        assert (false);
        gvz gvz5 = (gvz)this.MessageDelegator.aap(11110, this.getGUID(), gvy2.aej());
        this.MessageDelegator.aab((SFMessageBase)gvy2, (SFMessageBase)gvz5);
        gvz5.ajzf = false;
        this.MessageDelegator.abd((SFMessageBase)gvz5);
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 1029: {
                this.aaa((mrw)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aac(SFMessageBase sFMessageBase) {
        if (this.dsa == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("forwardToPlayerObject() PlayerObject is null for PSO " + String.valueOf(this.GUID)));
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("forwardToPlayerObject() Ignoring: " + String.valueOf(sFMessageBase)));
            return;
        }
        if (this.dsa.isCleanedUp()) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("forwardToPlayerObject() PlayerObject has been cleaned up for PSO " + String.valueOf(this.GUID)));
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("forwardToPlayerObject() Ignoring: " + String.valueOf(sFMessageBase)));
            return;
        }
        this.dsa.receiveMessage(sFMessageBase);
    }

    public void avl() {
        this.cjqs = false;
        if (SFDarkfallConfig.sah()) {
            this.dqq.ars();
        }
        assert (this.aww()) : "Character is not logged out. State = " + String.valueOf(this.dqq.arn());
        this.dqq.aru();
    }

    public boolean vud() {
        return this.cjqs;
    }

    public void pri() {
        this.cjqs = true;
        if (nju.cjmj) {
            this.reo();
        }
    }

    public void reo() {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.tzr);
        if (sFObject instanceof amp) {
            ((amp)sFObject).eus(this.getGUID().getObjectSpaceGUID());
        } else {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("requestRelease() no persistence manager on this node for character " + this.getGUID().getObjectSpaceGUID() + " - PSO stays resident."));
        }
    }

    public boolean avm() {
        return this.dqq.arr();
    }

    public SFCharacterConnectionManager.States avn() {
        return this.dqq.arn();
    }

    public void avo() {
        this.dvt = null;
        this.dvs = 0.0;
        if (!this.dvu) {
            this.aaa("Camping Cancelled!", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
        }
    }

    private void sgq() {
        SFActiveSkill sFActiveSkill;
        if (this.dvv || this.dum != null || this.dqq.arr() || !this.dqq.aro()) {
            nhv.aav((int)3, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("cancelClientLogoutRequest() [#478] cancel for " + String.valueOf(this.GUID) + " arrived past the camp stage (State=" + String.valueOf(this.dqq.arn()) + ", LogoutTimer=" + (this.dum != null) + ") - logout continues"));
            return;
        }
        if (this.dvt == null && !this.dvu) {
            return;
        }
        nhv.aav((int)2, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("cancelClientLogoutRequest() [#478] cancelling camp for " + String.valueOf(this.GUID)));
        if (this.dsa != null && this.dsa.had() != null && (sFActiveSkill = this.dsa.had().bzi(SFSkillConstants.vyq)) != null && sFActiveSkill.iml()) {
            this.dsa.had().aaa(SFSkillConstants.vyq, null);
        }
        if (this.dvt != null) {
            this.avo();
        }
    }

    public boolean err(int n) {
        String string;
        Object object;
        boolean bl = this.dqq.arr() || this.dum != null;
        boolean bl2 = this.dqq.arp();
        boolean bl3 = false;
        if (bl || bl2) {
            object = "character is " + String.valueOf(this.dqq.arn()) + " (LogoutTimer=" + (this.dum != null) + ")";
            string = "Your connection was restored after your character had started logging out. Please log in again. Reason: #478";
        } else {
            object = this.ukc();
            if (object == null) {
                return true;
            }
            string = "Your character's state changed while you were disconnected. Please log in again in a minute.";
            bl3 = true;
        }
        if (n <= 0) {
            if (bl3) {
                nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("acceptClientResume() [#486] resume for " + String.valueOf(this.GUID) + " looks unresumable: " + (String)object + ", but the resume carries no client NodeID so the client cannot be told - resuming anyway"));
                return true;
            }
            nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("acceptClientResume() [#478] resume for " + String.valueOf(this.GUID) + " refused: " + (String)object + ", but the resume carries no client NodeID - NOT disconnecting anyone"));
            return false;
        }
        if (this.dcl != 0 && n != this.dcl) {
            if (bl3) {
                nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("acceptClientResume() [#486] resume for " + String.valueOf(this.GUID) + " looks unresumable: " + (String)object + ", but the resumed client node " + n + " is not this PSO's (" + this.dcl + ") so it cannot be told - resuming anyway"));
                return true;
            }
            nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("acceptClientResume() [#478] resume for " + String.valueOf(this.GUID) + " refused: " + (String)object + ", and the resumed client node " + n + " is not this PSO's (" + this.dcl + ") - NOT disconnecting either"));
            return false;
        }
        nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("acceptClientResume() [#478] resume for " + String.valueOf(this.GUID) + " refused: " + (String)object + " - disconnecting client node " + n + " so it relogs cleanly"));
        this.aac(n, string);
        return false;
    }

    private String ukc() {
        if (!this.dqq.aro()) {
            return null;
        }
        if (this.dsa == null || this.dsa.hfk() == null || this.dsa.hfk().goy() == null) {
            return null;
        }
        int n = this.dsa.hfk().goy().gnk();
        if (n == 1 || n == 2) {
            return null;
        }
        if (n == 3) {
            return null;
        }
        SFSessionObjectPlayer sFSessionObjectPlayer = null;
        if (this.dsa.has() instanceof SFSessionObjectPlayer) {
            sFSessionObjectPlayer = (SFSessionObjectPlayer)this.dsa.has();
        }
        if (sFSessionObjectPlayer != null && sFSessionObjectPlayer.bek()) {
            return null;
        }
        if ((n == 4 || n == 5) && sFSessionObjectPlayer != null && (sFSessionObjectPlayer.wkw() || sFSessionObjectPlayer.wku())) {
            return null;
        }
        return "character is not alive (LifeMode=" + n + " " + (n > 0 ? this.dsa.hfk().goy().gns() : "unset") + ", " + (sFSessionObjectPlayer != null ? sFSessionObjectPlayer.wkx() : "no player session object") + ") and nothing the resume re-sends can bring the client back in step";
    }

    public void umh() {
        if (this.dsa == null) {
            return;
        }
        if (this.dsa.hap() instanceof cud) {
            ((cud)this.dsa.hap()).xar();
        }
        if (this.dsa.has() instanceof SFSessionObjectPlayer) {
            SFSessionObjectPlayer sFSessionObjectPlayer = (SFSessionObjectPlayer)this.dsa.has();
            sFSessionObjectPlayer.wks();
            sFSessionObjectPlayer.wkt();
        }
    }

    public boolean aad(double d) {
        double d2 = this.MessageDelegator.fcs().TotalTime;
        this.dvt = new nkj(d2, d);
        this.dvu = true;
        return true;
    }

    private boolean aae(double d) {
        if (this.dvs >= this.dvw) {
            return false;
        }
        double d2 = this.MessageDelegator.fcs().TotalTime;
        if (this.dsa.hfk().goy().gni() == 1) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"addToCampingTimer() player logging out while falling, adding 3 minute to logout timer.");
            d += this.dvw;
            this.dvs = this.dvw;
        }
        if (d > this.dvw) {
            d = this.dvw;
            this.dvs = this.dvw;
        }
        this.dvt = new nkj(d2, d);
        if (this.dvy != null) {
            this.dvy.agx((float)d);
        }
        return true;
    }

    public boolean aaa(String string, String string2, String string3, int n) {
        if (this.cizs != 0) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("beginInstanceTransfer() a transfer is already in flight for character " + this.getGUID().getObjectSpaceGUID()));
            return false;
        }
        if (string == null || string.trim().equals("")) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("beginInstanceTransfer() no satellite address for character " + this.getGUID().getObjectSpaceGUID()));
            return false;
        }
        if (!this.awu()) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("beginInstanceTransfer() character " + this.getGUID().getObjectSpaceGUID() + " is not logged in"));
            return false;
        }
        this.cizt = string;
        this.cizy = string2 != null ? string2 : "";
        this.cizu = string3 != null ? string3 : "";
        this.cizv = n;
        this.cizw = null;
        if (this.dsa != null && this.dsa.gdz() != null && this.dsa.gdz().gav() != null) {
            this.cizw = new SFVector3(this.dsa.gdz().gav());
        }
        if (this.cizw == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("beginInstanceTransfer() cannot read a return position for character " + this.getGUID().getObjectSpaceGUID() + " - aborting rather than transferring a character we cannot bring back."));
            this.vnd();
            return false;
        }
        this.cizs = 1;
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("beginInstanceTransfer() character " + this.getGUID().getObjectSpaceGUID() + " -> " + this.cizt + " match=" + this.cizu + " slot=" + this.cizv + "; saving before the lease is stamped"));
        giu giu2 = (giu)this.MessageDelegator.aap(7185, this.getGUID(), net.tzr);
        giu2.dfe = this.getGUID().getObjectSpaceGUID();
        giu2.ajes = true;
        this.MessageDelegator.abc((SFMessageBase)giu2);
        return true;
    }

    public void chw(String string) {
        this.chay = string;
    }

    public void chx(String string) {
        this.chaz = string;
        this.chba = 0L;
        this.chbz = System.currentTimeMillis() + 120000L;
    }

    private void uvw() {
        if (this.chaz == null) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l > this.chbz) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("runPendingGMFollow() " + this.awb() + " never reached the world - dropped the teleport to " + this.chaz));
            this.chaz = null;
            return;
        }
        if (!(this.awu() && this.dsa != null && this.dsa.has() instanceof SFSessionObjectPlayer && ((SFSessionObjectPlayer)this.dsa.has()).wkr())) {
            this.chba = 0L;
            return;
        }
        if (this.chba == 0L) {
            this.chba = l;
        }
        if (l < this.chba + 2000L) {
            return;
        }
        String string = this.chaz;
        this.chaz = null;
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), this.dsa.getGUID());
        feg2.rjq = 4;
        feg2.dqb = string;
        feg2.ahab = true;
        feg2.agzz = 1;
        this.MessageDelegator.abd((SFMessageBase)feg2);
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("runPendingGMFollow() " + this.awb() + " teleporting to " + string));
    }

    public boolean cey(String string) {
        if (this.cizs != 0) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("beginReturnToLive() a transfer is already in flight for character " + this.getGUID().getObjectSpaceGUID()));
            return false;
        }
        if (string == null || string.trim().equals("")) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("beginReturnToLive() no live address for character " + this.getGUID().getObjectSpaceGUID()));
            return false;
        }
        if (!this.awu()) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("beginReturnToLive() character " + this.getGUID().getObjectSpaceGUID() + " is not logged in"));
            return false;
        }
        this.cizz = true;
        this.cizt = string;
        this.cizs = 1;
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("beginReturnToLive() character " + this.getGUID().getObjectSpaceGUID() + " -> " + string + "; saving before the lease flips to RETURNING"));
        giu giu2 = (giu)this.MessageDelegator.aap(7185, this.getGUID(), net.tzr);
        giu2.dfe = this.getGUID().getObjectSpaceGUID();
        giu2.ajes = true;
        this.MessageDelegator.abc((SFMessageBase)giu2);
        return true;
    }

    public void aab(qwj qwj2) {
        this.cizj = qwj2;
    }

    public qwj vnb() {
        return this.cizj;
    }

    private void aab(giv giv2) {
        qwj qwj2;
        if (this.cizs != 1) {
            return;
        }
        if (giv2.fte != null && !giv2.fte.trim().equals("")) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleTransferCharacterSaved() save FAILED for character " + this.getGUID().getObjectSpaceGUID() + " (" + giv2.fte + ") - transfer ABORTED, character stays on this cluster."));
            this.vnd();
            return;
        }
        this.cizs = 2;
        if (this.cizz) {
            qwj2 = this.cizj != null ? this.cizj : new qwj();
            qwj2.dfe = this.getGUID().getObjectSpaceGUID();
            qwj2.acio = "RETURNING";
            qwj2.cjlv = System.currentTimeMillis();
            if (this.cizj == null) {
                nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("handleTransferCharacterSaved() character " + qwj2.dfe + " is returning with no arrival lease - returnPosition is unknown, live will fall back to its normal spawn."));
            }
            if (this.chay != null) {
                qwj2.cjlq = this.chay;
            }
        } else {
            qwj2 = new qwj();
            qwj2.dfe = this.getGUID().getObjectSpaceGUID();
            qwj2.cjak = this.cizy;
            qwj2.cjlp = this.cizt;
            qwj2.cjlq = this.cizu;
            qwj2.cjby = this.cizv;
            qwj2.cjlr = this.cizw.getX();
            qwj2.cjls = this.cizw.getY();
            qwj2.cjlt = this.cizw.getZ();
            qwj2.cjlu = -1;
            qwj2.acio = "ENTERING";
            qwj2.cjlv = System.currentTimeMillis();
            qwj2.cjlw = System.currentTimeMillis();
        }
        qvz qvz2 = (qvz)this.MessageDelegator.aap(7230, this.getGUID(), net.tzr);
        qvz2.dfe = qwj2.dfe;
        qvz2.cjji = false;
        qvz2.cjjh = qwj2;
        this.MessageDelegator.abd((SFMessageBase)qvz2);
    }

    private void aaa(qwa qwa2) {
        if (this.cizs != 2) {
            return;
        }
        if (!qwa2.agf) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleTransferLeaseWritten() lease write FAILED for character " + this.getGUID().getObjectSpaceGUID() + " - transfer ABORTED, character stays on this cluster."));
            this.vnd();
            return;
        }
        String string = this.vnc();
        qwb qwb2 = (qwb)this.MessageDelegator.aap(11126, this.getGUID(), this.asi());
        qwb2.cjjp = this.cizt;
        qwb2.cjjq = string;
        qwb2.dfe = this.getGUID().getObjectSpaceGUID();
        qwb2.agoz = this.cizz ? 2 : 1;
        qwb2.vsz();
        this.MessageDelegator.abc((SFMessageBase)qwb2);
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("handleTransferLeaseWritten() character " + this.getGUID().getObjectSpaceGUID() + (this.cizz ? " returning to " : " leased to ") + this.cizt + "; sending transfer and logging out"));
        this.cizx = true;
        this.pri();
        this.vnd();
        this.avp();
    }

    private String vnc() {
        String string = "inst-" + this.getGUID().getObjectSpaceGUID() + "-" + System.currentTimeMillis();
        String string2 = "-n" + this.axt();
        StringBuilder stringBuilder = new StringBuilder(string);
        while (stringBuilder.length() + string2.length() < 40) {
            stringBuilder.append('0');
        }
        String string3 = stringBuilder.toString() + string2;
        String string4 = "REPLACE INTO login_tokens (GameID,WorldID,AccountID,State,Start,Expiry,clientIP,Token,HWID) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.aol + ",0,UNIX_TIMESTAMP(),UNIX_TIMESTAMP()+1900,'','" + string3 + "','" + (this.cezp.matches("[0-9a-fA-F]+") ? this.cezp : "") + "')";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string4);
        this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
        return string3;
    }

    private void vnd() {
        this.cizs = 0;
        this.cizt = "";
        this.cizy = "";
        this.cizu = "";
        this.cizv = -1;
        this.cizw = null;
        this.cizz = false;
        this.chay = null;
    }

    private void avp() {
        SFGUID sFGUID;
        if (this.dsa != null && this.dsa.hfk() != null && !this.cizx && !this.dsa.hfk().goy().gob() && this.dvt == null && this.awu() && this.dsa.hfk().goy().gnk() != 2 && this.dsa.hfk().goy().fnf() && this.dvy == null && this.dsa != null) {
            if (this.dsg.dhy != null) {
                this.dsg.dhx = SFExternalObjectInfo.States.STATE_PENDING_DETATCH_LOGOUT;
                this.aaf(this.dsg.dhy, false);
                return;
            }
            this.dsa.heb();
            this.dsa.had().itl();
            this.dsa.hfk().goy().anr(false);
            grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.dsa.getGUID());
            grh2.SkillType = SFSkillConstants.vyq;
            grh2.hjo = 1;
            this.MessageDelegator.abd((SFMessageBase)grh2);
            return;
        }
        this.dvv = true;
        this.avo();
        this.add(false);
        double d = this.MessageDelegator.fcs().TotalTime;
        this.duo = null;
        if (this.dqq.arr()) {
            nhv.aav((int)3, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("startClientLogout() : Character " + String.valueOf((Object)this) + " Already Logging out."));
            return;
        }
        if (this.dum != null) {
            nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("startClientLogout() : Timer Already Started for " + String.valueOf((Object)this) + " CharacterState = [" + String.valueOf(this.dqq.arn()) + "]. CurrentTime = " + d));
            return;
        }
        if (!this.dqq.aro()) {
            nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("startClientLogout() : Incomplete login for " + String.valueOf((Object)this) + " State = " + String.valueOf(this.dqq.arn()) + ". Dropping logout timer and finishing logout right now."));
            this.acx(false);
            return;
        }
        if (this.dsu != null) {
            this.dsu.bch();
        }
        this.dqq.arv();
        double d2 = 65.0;
        if (this.dvt != null) {
            d2 = this.dvt.ais(d);
        }
        if (this.cizx) {
            this.cizx = false;
            d2 = 0.0;
            nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("startClientLogout() sanctioned instance exit for character " + this.getGUID().getObjectSpaceGUID() + " - camp timer bypassed"));
        }
        this.dum = new nkj(d, d2);
        this.dsa.hgr().ikb();
        if (this.dsa.hfk().goy().gnk() == 2) {
            this.dsa.hgy();
        }
        this.dsa.heb();
        gxu gxu2 = (gxu)this.MessageDelegator.aap(11024, this.GUID, this.del);
        gxu2.aza(true);
        this.MessageDelegator.abc((SFMessageBase)gxu2);
        if (this.dtq != null) {
            this.dtq.bxt();
        }
        if (this.dtr != null) {
            this.dtr.bxt();
        }
        if (this.dsa != null && this.dsa.gdz() != null) {
            if (!this.dsa.hfk().goy().fnf()) {
                return;
            }
            sFGUID = this.dsa.gdz().gau();
            if (sFGUID == null) {
                return;
            }
            this.adn(sFGUID);
        }
        this.dvu = false;
        this.avq();
        if (this.dsa != null && this.dsa.gdz() != null) {
            sFGUID = this.dsa.gdz().gaw();
            String string = "INSERT INTO disconnect_log (`GameID`,`WorldID`,`AccountID`,`CharacterID`,`Position`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.aol + "," + this.getGUID().getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj((String)sFGUID.toString()) + ")";
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string);
            this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
        }
    }

    private void avq() {
        if (this.axn() != null && this.axn().itf() != null && this.drp != 0) {
            Map map = this.axn().itf();
            Collection collection = map.values();
            ArrayList arrayList = ner.rzj();
            for (dhf dhf2 : collection) {
                if (!SFSkillConstants.bwx(dhf2.aod()) || SFSkillConstants.aed(dhf2.aod(), this.drp)) continue;
                arrayList.add(dhf2.aod());
            }
            Iterator<Object> iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                int n = (Integer)iterator.next();
                this.axn().bzk(n);
            }
        }
    }

    private void aaa(mrw mrw2) {
        this.duu = false;
        if (!mrw2.bndi) {
            this.dtk.aeq(false);
            return;
        }
        if (this.dsa != null && this.dsa.gdz() != null) {
            this.dsa.gdz().adp(mrw2.bndj);
            this.dsa.gdz().aah(mrw2.bndk);
        }
        this.dtk.aeq(true);
        this.dtk.abi(mrw2.bndj);
    }

    private void adn(SFGUID sFGUID) {
        miy miy2 = (miy)this.MessageDelegator.aae(1040);
        miy2.afs = this.GUID;
        miy2.ajnu = true;
        miy2.eer = sFGUID;
        this.MessageDelegator.aaa((mfr)miy2);
        this.duu = true;
    }

    private void aab(gxy gxy2) {
        if (SFMessageBase.chr((int)gxy2.akci) == 33280) {
            this.dtd.handleSystemMessageSendingErrorMessage(gxy2);
        } else if (SFMessageBase.chr((int)gxy2.akci) == 17920) {
            this.dsq.aad(gxy2);
        } else if (gxy2.akci == 16897) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"handleMessageSendingErrorMessage(): ExternalObjectActivateRequestMessage failed. Setting use session running to false");
            this.ada(false);
            if (this.dsg != null) {
                this.adv(this.dsg.dhy);
                this.dsg.reset();
            }
        } else {
            nhv.acy((String)"SFPersistentSessionObject", (String)("handleMessageSendingErrorMessage() Invalid failedmessagetype provided: " + String.valueOf(gxy2)));
        }
    }

    private void aaa(gyt gyt2) {
        SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType((int)gyt2.fne);
        if (sFPlayerAccessLevelType == null) {
            return;
        }
        this.aac(sFPlayerAccessLevelType);
    }

    private void aaa(gdv gdv2) {
        gdw gdw2 = (gdw)this.MessageDelegator.aap(5636, this.GUID, gdv2.aej());
        this.MessageDelegator.aab((SFMessageBase)gdv2, (SFMessageBase)gdw2);
        gdw2.aiwq = gdv2.aiwq;
        if ((gdv2.lib() & 1) > 0 && this.dsa != null) {
            gdw2.nla = this.dsa.getGUID();
        }
        if ((gdv2.lib() & 2) > 0 && this.dsa != null && this.dsa.gdz() != null) {
            gdw2.dho = this.dsa.gdz().getGUID();
        }
        if ((gdv2.lib() & 0x40) > 0 && this.dsa != null) {
            gdw2.aiws = this.dsa.hbg().ity();
        }
        this.MessageDelegator.abd((SFMessageBase)gdw2);
    }

    private void aaa(gvs gvs2) {
        gvt gvt2 = (gvt)this.MessageDelegator.aap(11077, this.getGUID(), gvs2.aej());
        gvt2.cqyy = gvs2.cqyy;
        this.MessageDelegator.aab((SFMessageBase)gvs2, (SFMessageBase)gvt2);
        if (this.awu() && this.axi() != null && this.axi().gdz() != null) {
            gvt2.Position = this.axi().gdz().gav();
        }
        this.MessageDelegator.abd((SFMessageBase)gvt2);
    }

    private void aaa(gpw gpw2) {
        this.avc();
        this.avd();
        if (gpw2.fjt > 0 && gpw2.dfe > 0) {
            this.aaq(gpw2.dfe, gpw2.fjt);
        }
        this.dqq.ars();
        if (gpw2.ajof) {
            if (this.dtl != null) {
                this.dtl.bju();
            } else {
                nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handleSessionPSOAllRestoredMessage() : PlayerClanPersistenceInfo is null. Not notifying persistence that character is deleted!");
            }
            return;
        }
        if (!nju.cjmg && ahz.pes() && ahz.aap((aiq)this)) {
            this.pri();
        }
    }

    private void avr() {
        this.agc(0);
    }

    public void agc(int n) {
        if (n == 0) {
            if (this.dtl != null) {
                this.dtl.bju();
            }
            if (this.dtn != null) {
                this.dtn.bju();
            }
            if (this.dtj != null) {
                this.dtj.bwj();
            }
            this.agw(0);
            return;
        }
        this.agw(n);
    }

    public boolean isReadyToRun() {
        boolean bl = !this.dqq.arw();
        return bl;
    }

    private void aaa(ext ext2) {
        SFGUID sFGUID = this.auz();
        if (sFGUID == null) {
            return;
        }
        ext2.bfa(sFGUID);
        this.MessageDelegator.abd((SFMessageBase)ext2);
    }

    private void aaa(ffd ffd2) {
        if (ffd2.ahcs == null) {
            return;
        }
        SFGUID sFGUID = ffd2.ahcs.mfc;
        if (this.dsp.aef(sFGUID)) {
            this.dsp.aac(ffd2);
            return;
        }
        if (this.dsq.aed(sFGUID)) {
            this.dsq.aab(ffd2);
            return;
        }
        if (this.dtd.adz(sFGUID)) {
            this.dtd.aab(ffd2);
            return;
        }
        if (this.dtk != null && this.dtk.brw(sFGUID)) {
            this.dtk.aaf(ffd2);
            return;
        }
        if (this.dwb) {
            if (ffd2.ahcs instanceof bqb) {
                this.dwb = false;
                return;
            }
            int n = ((bqa)ffd2.ahcs).mfe;
            SFConfirmationDialogConstants.ButtonTypes buttonTypes = SFConfirmationDialogConstants.ButtonTypes.getRecallButtonType((int)n);
            switch (air.dwd[buttonTypes.ordinal()]) {
                case 1: {
                    afs afs2 = this.dsa.gvx().acz(1301);
                    if (afs2 == null || !afs2.aoa()) break;
                    this.dsr.aqv();
                    afs2.acc(false);
                    break;
                }
                case 2: {
                    afs afs3 = this.dsa.gvx().acz(1301);
                    if (afs3 == null) break;
                    afs3.acc(false);
                    break;
                }
            }
            this.dwb = false;
            return;
        }
        assert (false) : "Response Unhandled";
    }

    protected void aaa(nmc nmc2, SFChatConstants.ChatNotificationType chatNotificationType) {
        if (this.dsa == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), this.dsa.getGUID());
        euj2.aaf(chatNotificationType);
        if (nmc2 != null) {
            euj2.agbe = new nlg[]{nmc2};
        }
        euj2.jth = chatNotificationType.ordinal();
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    public void aaa(SFGUID sFGUID, String string, SFChatConstants.ChatNotificationType chatNotificationType) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(chatNotificationType);
        euj2.agbe = new nlg[]{new nly(string)};
        euj2.jth = 0;
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    public void aaa(String string, SFChatConstants.ChatNotificationType chatNotificationType) {
        if (this.dsa == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), this.dsa.getGUID());
        euj2.aaf(chatNotificationType);
        euj2.agbe = new nlg[]{new nly(string)};
        euj2.jth = chatNotificationType.ordinal();
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    public void aab(SFChatConstants.ChatNotificationType chatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(chatNotificationType);
        etw2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd((SFMessageBase)etw2);
    }

    public void aab(SFChatConstants.ChatNotificationType chatNotificationType) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(chatNotificationType);
        etw2.agbe = null;
        this.MessageDelegator.abd((SFMessageBase)etw2);
    }

    public void aac(SFChatConstants.ChatNotificationType chatNotificationType, nlg ... nlgArray) {
        if (this.dsa == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), this.dsa.getGUID());
        euj2.aaf(chatNotificationType);
        euj2.agbe = nlgArray != null && nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    public void abd(SFChatConstants.ChatNotificationType chatNotificationType, nlg ... nlgArray) {
        if (this.dsa == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), this.dsa.getGUID());
        euj2.aaf(chatNotificationType);
        euj2.agbe = nlgArray;
        euj2.jth = chatNotificationType.ordinal();
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    public void aac(SFChatConstants.ChatNotificationType chatNotificationType) {
        if (this.dsa == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), this.dsa.getGUID());
        euj2.aaf(chatNotificationType);
        euj2.agbe = null;
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    public boolean ado(SFGUID sFGUID) {
        return this.duc.contains(sFGUID);
    }

    public boolean aab(SFGUID sFGUID, String string, boolean bl) {
        return this.aaa(sFGUID, string, bl, true);
    }

    public boolean aaa(SFGUID sFGUID, String string, boolean bl, boolean bl2) {
        boolean bl3 = false;
        if (!this.duc.contains(sFGUID)) {
            bl3 = this.duc.add(sFGUID);
        }
        if (bl3) {
            String string2 = "Replace Into player_ignore_list (`GameID`,`WorldID`,`CharacterID`,`TargetCharacterID`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.getGUID().getObjectSpaceGUID() + "," + sFGUID.getObjectSpaceGUID() + ")";
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string2);
            this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
            this.avs();
            if (bl2) {
                this.aaf(sFGUID, string, true);
            }
            this.dsw.aac(sFGUID, string, bl);
        }
        return bl3;
    }

    private void avs() {
        if (!SFGamelogicServerStatus.atr().ats()) {
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[this.duc.size()];
        for (int i = 0; i < this.duc.size(); ++i) {
            sFGUIDArray[i] = (SFGUID)this.duc.get(i);
        }
        this.dqj.aax(sFGUIDArray);
        this.avt();
    }

    public void avt() {
        if (!this.awy()) {
            return;
        }
        giu giu2 = (giu)this.MessageDelegator.aap(7185, this.getGUID(), net.tzr);
        giu2.dfe = this.getGUID().getObjectSpaceGUID();
        giu2.ajes = false;
        this.MessageDelegator.abc((SFMessageBase)giu2);
    }

    public boolean adp(SFGUID sFGUID) {
        boolean bl = false;
        if (!this.duc.contains(sFGUID)) {
            bl = this.duc.add(sFGUID);
        }
        if (bl && SFGamelogicServerStatus.atr().ats()) {
            SFGUID[] sFGUIDArray = new SFGUID[this.duc.size()];
            for (int i = 0; i < this.duc.size(); ++i) {
                sFGUIDArray[i] = (SFGUID)this.duc.get(i);
            }
            this.dqj.aax(sFGUIDArray);
        }
        return bl;
    }

    public boolean adq(SFGUID sFGUID) {
        return this.duc.remove(sFGUID);
    }

    private void aaf(SFGUID sFGUID, String string, boolean bl) {
        try {
            SFGUID sFGUID2 = net.acu((SFGUID)net.bpdb, (int)this.axt());
            eve eve2 = (eve)this.MessageDelegator.aap(2325, sFGUID2, net.bozb);
            if (eve2 == null) {
                return;
            }
            (eve2.agdq = new bil()).deo = string == null ? "" : string;
            eve2.agdq.dbz = sFGUID;
            eve2.agdq.fnw = "";
            if (bl) {
                eve2.aft = 1;
                eve2.agdq.jrc = 15;
            } else {
                eve2.aft = 2;
            }
            this.MessageDelegator.abc((SFMessageBase)eve2);
        }
        catch (Throwable throwable) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("sendChatIgnoreUpdate() failed: " + throwable.getMessage()));
        }
    }

    public boolean adr(SFGUID sFGUID) {
        return this.acc(sFGUID, true);
    }

    public boolean acc(SFGUID sFGUID, boolean bl) {
        boolean bl2 = this.duc.remove(sFGUID);
        if (bl2) {
            String string = "Delete From player_ignore_list Where `GameID`=" + SFDarkfallConfig.abkw + " And `WorldID`=" + SFDarkfallConfig.abkx + " And `CharacterID`=" + this.getGUID().getObjectSpaceGUID() + " And `TargetCharacterID`=" + sFGUID.getObjectSpaceGUID();
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string);
            this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
            this.avs();
            if (bl) {
                this.aaf(sFGUID, null, false);
            }
        }
        return bl2;
    }

    private void aaa(esy esy2) {
        if (esy2.afzo <= 0) {
            return;
        }
        this.ags(esy2.afzo);
    }

    private void aaa(ery ery2) {
        erz erz2 = (erz)this.MessageDelegator.aap(12813, this.getGUID(), ery2.aej());
        this.MessageDelegator.aab((SFMessageBase)ery2, (SFMessageBase)erz2);
        erz2.acy(this.awc());
        erz2.ahp(this.dtl.auz());
        erz2.cjr(this.dtl.ayj().ordinal());
        erz2.avd(this.dtl.avb());
        erz2.cjs(this.drq.ordinal());
        if (this.dsq.bdd()) {
            erz2.azo(this.dsq.bdc().GUID);
            erz2.cjq(this.dsq.bdc().fxn);
        }
        if (this.axi() != null && this.axi().gdz() != null) {
            SFVector3 sFVector3 = this.axi().gdz().gaw();
            erz2.setPosition(sFVector3);
        }
        erz2.acz(this.aws());
        erz2.acw(this.avw());
        erz2.acx(this.avy());
        erz2.ada(this.awt());
        erz2.afb(this.dsr.aqf());
        erz2.cjp(this.avu());
        erz2.avl(this.ayv());
        erz2.agh(this.drm);
        erz2.agl(this.drn);
        erz2.agm(this.dro);
        erz2.aid(this.awu());
        erz2.agk(this.axt());
        erz2.aam(this.aek());
        erz2.adc(this.drr);
        erz2.avu(this.isLawful());
        if (ery2.hqo() > 0) {
            erz2.bmn(ery2.hqo());
        } else {
            erz2.bmn(this.axk());
        }
        erz2.agr(this.drs);
        erz2.avt(false);
        if (this.axi() != null && this.axi().gvx() != null) {
            erz2.ave(this.axi().gvx().adj(11104));
            erz2.cjo(this.axi().gvx().adj(4064));
            erz2.arl(this.axi().gvx().adf(6800));
        }
        if (this.dtd != null) {
            erz2.aac(this.dtd.bbf());
        } else {
            erz2.aac(new azk(SFDuelMemberStatus.NONE.ordinal(), null, this.GUID));
        }
        this.MessageDelegator.abd((SFMessageBase)erz2);
    }

    public int avu() {
        if (this.axp() == null) {
            return SFGamelogicInfo.TileRating.LAWLESS.ordinal();
        }
        return this.axp().adj(9843);
    }

    private void aaa(err err2) {
        SFGUID sFGUID;
        if (this.duc.isEmpty()) {
            ers ers2 = (ers)this.MessageDelegator.aap(12826, this.getGUID(), err2.aej());
            ers2.afxh = null;
            this.MessageDelegator.abd((SFMessageBase)ers2);
            return;
        }
        int n = err2.afxe;
        if (n > this.duc.size()) {
            n = 0;
        }
        int n2 = 0;
        n2 = err2.afxf + n <= this.duc.size() ? err2.afxf : err2.afxf - (err2.afxf - (this.duc.size() - n));
        SFGUID[] sFGUIDArray = new SFGUID[n2];
        int n3 = 0;
        SFGUID[] sFGUIDArray2 = new SFGUID[this.duc.size()];
        Iterator iterator = this.duc.iterator();
        while (iterator.hasNext()) {
            sFGUIDArray2[n3] = sFGUID = (SFGUID)iterator.next();
            ++n3;
        }
        try {
            System.arraycopy(sFGUIDArray2, n, sFGUIDArray, 0, sFGUIDArray.length);
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            sFGUIDArray = null;
            this.duc.clear();
        }
        catch (ArrayStoreException arrayStoreException) {
            sFGUIDArray = null;
            this.duc.clear();
        }
        catch (NullPointerException nullPointerException) {
            sFGUIDArray = null;
            this.duc.clear();
        }
        sFGUID = (ers)this.MessageDelegator.aap(12826, this.getGUID(), err2.aej());
        sFGUID.afxh = sFGUIDArray;
        sFGUID.afxg = this.duc.size();
        this.MessageDelegator.abd((SFMessageBase)sFGUID);
    }

    private void aaa(esn esn2) {
        int n = esn2.aft;
        boolean bl = net.bozb.equals((Object)esn2.aej());
        SFGUID[] sFGUIDArray = esn2.afyn;
        String[] stringArray = esn2.afym;
        if (sFGUIDArray == null || stringArray == null || stringArray.length != sFGUIDArray.length) {
            assert (false);
            return;
        }
        eso eso2 = (eso)this.MessageDelegator.aap(12828, this.getGUID(), esn2.aej());
        eso2.ackz = new int[sFGUIDArray.length];
        switch (n) {
            case 0: {
                for (int i = 0; i < sFGUIDArray.length; ++i) {
                    if (this.duc.contains(sFGUIDArray[i])) {
                        eso2.ackz[i] = SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST.ordinal();
                        continue;
                    }
                    boolean bl2 = this.aab(sFGUIDArray[i], stringArray[i], true);
                    eso2.ackz[i] = bl2 ? SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST.ordinal() : SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST.ordinal();
                }
                this.MessageDelegator.abd((SFMessageBase)eso2);
                break;
            }
            case 1: {
                for (int i = 0; i < sFGUIDArray.length; ++i) {
                    SFGUID sFGUID = sFGUIDArray[i];
                    if (this.acc(sFGUID, !bl)) {
                        eso2.ackz[i] = SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST.ordinal();
                        this.dsw.aei(sFGUID);
                        continue;
                    }
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleCharacterSetIgnorePlayerStateRequestMessage() Player " + String.valueOf(sFGUID) + " Is Not In Ignored List"));
                    eso2.ackz[i] = SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_NOT_IN_IGNORED_LIST.ordinal();
                }
                this.MessageDelegator.abd((SFMessageBase)eso2);
            }
        }
    }

    private void aaa(fwj fwj2) {
        if (this.awu()) {
            assert (this.dsa != null) : "Can not be null.";
            this.aac((SFMessageBase)fwj2);
        } else {
            int n = fwj2.kor();
            switch (n) {
                case 7953: {
                    fvy fvy2 = (fvy)fwj2;
                    fvz fvz2 = (fvz)this.MessageDelegator.aap(7954, this.getGUID(), fvy2.aej());
                    this.MessageDelegator.aab((SFMessageBase)fvy2, (SFMessageBase)fvz2);
                    fvz2.orf = null;
                    this.MessageDelegator.abd((SFMessageBase)fvz2);
                    break;
                }
                case 7964: {
                    fwq fwq2 = (fwq)fwj2;
                    fwr fwr2 = (fwr)this.MessageDelegator.aap(7965, this.getGUID(), fwq2.aej());
                    this.MessageDelegator.aab((SFMessageBase)fwq2, (SFMessageBase)fwr2);
                    fwr2.ResourceTypes = fwq2.ResourceTypes;
                    fwr2.ahtg = fwq2.ahtg;
                    fwr2.aike = true;
                    this.MessageDelegator.abd((SFMessageBase)fwr2);
                    break;
                }
                case 7952: {
                    break;
                }
                case 7949: {
                    break;
                }
            }
        }
    }

    private void aaa(fwo fwo2) {
        if (this.awu()) {
            assert (this.dsa != null) : "Can not be null.";
            this.aac((SFMessageBase)fwo2);
        }
    }

    private void aaa(fwz fwz2) {
        boolean bl = true;
        if (this.awu() && this.dsa != null) {
            if (!this.dsa.hfk().goy().fnf()) {
                bl = false;
            }
        } else {
            bl = false;
        }
        if (bl && fwz2.aiks) {
            bl = this.dsa.has() != null && this.dsa.has() instanceof SFSessionObjectPlayer ? ((SFSessionObjectPlayer)this.dsa.has()).bet() != null && ((SFSessionObjectPlayer)this.dsa.has()).bet().hag() != null : false;
        }
        if (!bl) {
            fxa fxa2 = (fxa)this.MessageDelegator.aap(7982, this.getGUID(), fwz2.aej());
            this.MessageDelegator.aab((SFMessageBase)fwz2, (SFMessageBase)fxa2);
            fxa2.aikt = false;
            fxa2.ResourceType = fwz2.ResourceType;
            fxa2.gjm = 0;
            this.MessageDelegator.abd((SFMessageBase)fxa2);
            return;
        }
        if (!fwz2.aiks) {
            this.dsa.receiveMessage((SFMessageBase)fwz2);
        } else {
            SFSessionObjectPlayer sFSessionObjectPlayer = (SFSessionObjectPlayer)this.dsa.has();
            sFSessionObjectPlayer.bet().hag().receiveMessage((SFMessageBase)fwz2);
        }
    }

    private void aaa(fwu fwu2) {
        boolean bl = true;
        if (this.awu() && this.dsa != null) {
            if (!this.dsa.hfk().goy().fnf()) {
                bl = false;
            }
        } else {
            bl = false;
        }
        if (!bl) {
            return;
        }
        this.dsa.receiveMessage((SFMessageBase)fwu2);
    }

    private void aaa(gij gij2) {
        fwx fwx2 = (fwx)this.duj.remove(gij2.nhn);
        if (fwx2 == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handlePersistenceManagerReimburseItemResponseMessage: No pending message for tag " + gij2.nhn));
            return;
        }
        fwx2.aikq = gij2.agf;
        this.MessageDelegator.abc((SFMessageBase)fwx2);
    }

    private void aaa(int n, int n2, afn afn2, int n3, SFGUID sFGUID, int n4) {
        if (!SFGamelogicInfo.sby().dxh(n)) {
            return;
        }
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("addItemToReimbursementList: RT " + n + " Q " + n3));
        afm[] afmArray = afn2.caq;
        mcc mcc2 = new mcc();
        mcc2.ili = this.MessageDelegator.kbu();
        mcc2.gpe = -1;
        mcc2.bjcy = -1;
        mcc2.gpd = 0;
        mcc2.gjm = n3;
        mcc2.bjcx = SFGamelogicInfo.sby().dww(n);
        mcc2.hij = n2;
        mcc2.gph = true;
        mcc2.caq = afmArray;
        fwx fwx2 = (fwx)this.MessageDelegator.aap(7956, this.GUID, sFGUID);
        fwx2.nhn = n4;
        fwx2.aikq = false;
        fwx2.ResourceTypes = new int[]{n};
        fwx2.ahtg = new int[]{n3};
        gii gii2 = (gii)this.MessageDelegator.aap(7199, this.getGUID(), net.tzr);
        gii2.nhn = this.duk;
        gii2.dfe = this.getGUID().getObjectSpaceGUID();
        gii2.fpb = mcc2;
        this.MessageDelegator.abc((SFMessageBase)gii2);
        this.duj.put(this.duk, fwx2);
        ++this.duk;
    }

    public void aaa(fww fww2) {
        SFSessionObjectPlayer sFSessionObjectPlayer;
        if (!this.dqq.aro() && this.dsa == null) {
            if (fww2.ResourceTypes == null) {
                nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handleInventoryResourceCreateRequest() : Message.ResourceTypes == null");
                assert (false);
                return;
            }
            if (fww2.aikn == null) {
                fww2.aikn = new int[fww2.ResourceTypes.length];
                for (int i = 0; i < fww2.ResourceTypes.length; ++i) {
                    fww2.aikn[i] = SFResourceConstants.vii;
                }
            }
            if (fww2.ResourceTypes.length != 1) {
                nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleInventoryResourceCreateRequest() : Size of resourceTypes is invalid: Message.ResourceTypes.length = " + fww2.ResourceTypes.length));
                assert (false);
                return;
            }
            afn afn2 = null;
            afn2 = fww2.aiko == null ? new afn() : fww2.aiko[0];
            int n = 0;
            if (fww2.ahtg != null) {
                n = fww2.ahtg[0];
            }
            this.aaa(fww2.ResourceTypes[0], fww2.aikn[0], afn2, n, fww2.aej(), fww2.hqo());
            return;
        }
        boolean bl = true;
        if (fww2.ResourceTypes == null) {
            bl = false;
        } else if (fww2.ahtg == null) {
            bl = false;
        }
        if (!bl && fww2.aej() != null) {
            fwx fwx2 = (fwx)this.MessageDelegator.aap(7956, this.GUID, fww2.aej());
            this.MessageDelegator.aab((SFMessageBase)fww2, (SFMessageBase)fwx2);
            fwx2.aikq = false;
            fwx2.ResourceTypes = fww2.ResourceTypes;
            fwx2.ahtg = fww2.ahtg;
            this.MessageDelegator.abd((SFMessageBase)fwx2);
            return;
        }
        ++this.dui;
        this.duh.put(this.dui, fww2);
        ddr[] ddrArray = new ddr[fww2.ResourceTypes.length];
        int n = fww2.ResourceTypes.length;
        for (int i = 0; i < n; ++i) {
            ddrArray[i] = new ddr();
            ddrArray[i].ResourceType = fww2.ResourceTypes[i];
            ddrArray[i].gjm = fww2.ahtg[i];
            if (fww2.aiko == null) continue;
            ddrArray[i].caq = fww2.aiko[i].caq;
        }
        SFGUID sFGUID = fww2.aikp ? ((sFSessionObjectPlayer = this.dsa.hgs()) == null ? this.dsa.getGUID() : sFSessionObjectPlayer.bet().getGUID()) : this.dsa.getGUID();
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.nhn = this.dui;
        fnr2.ahvp = 8;
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.GUID;
        fnr2.TargetObjectGUID = sFGUID;
        fnr2.nra = ddrArray;
        fnr2.ahuw = true;
        this.MessageDelegator.abd((SFMessageBase)fnr2);
    }

    private void aaa(fxr fxr2) {
        fxs fxs2;
        if (this.axi() != null) {
            this.axi().aaq(fxr2.aimg, fxr2.agms);
            fxs2 = (fxs)this.MessageDelegator.aap(8002, this.getGUID(), fxr2.aej());
            fxs2.aimg = fxr2.aimg;
            fxs2.fft = true;
            fxs2.dqb = this.awb();
        } else {
            fxs2 = (fxs)this.MessageDelegator.aap(8002, this.getGUID(), fxr2.aej());
            fxs2.aimg = fxr2.aimg;
            fxs2.fft = false;
            fxs2.dqb = this.awb();
        }
        this.MessageDelegator.abc((SFMessageBase)fxs2);
    }

    private void aaa(gqm gqm2) {
        if (this.axi() == null) {
            return;
        }
        this.axi().receiveMessage((SFMessageBase)gqm2);
    }

    private void aaa(fnl fnl2) {
        fww fww2 = (fww)this.duh.remove(fnl2.nhn);
        if (fww2 == null) {
            return;
        }
        fwx fwx2 = (fwx)this.MessageDelegator.aap(7956, this.GUID, fww2.aej());
        this.MessageDelegator.aab((SFMessageBase)fww2, (SFMessageBase)fwx2);
        fwx2.aikq = fnl2.ahuc;
        fwx2.ResourceTypes = fww2.ResourceTypes;
        fwx2.ahtg = fww2.ahtg;
        this.MessageDelegator.abd((SFMessageBase)fwx2);
    }

    public void aaa(float f, int n, SFGUID sFGUID) {
    }

    public void aab(float f, int n, SFGUID sFGUID) {
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, int n, int n2, int n3) {
        this.aaa(SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_GANK.ordinal(), sFGUID, sFGUID2, sFGUID3, n, n2, sFVector3);
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, int n, int n2, boolean bl, int n3) {
        this.cgkk.aaa(sFGUID, bl, sFVector3);
        this.aaa(SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_GANK.ordinal(), sFGUID, sFGUID2, sFGUID3, n, n2, sFVector3);
        if (bl) {
            return;
        }
        this.aaa(true, sFGUID, sFGUID2, sFVector3, n, n2);
        this.dsx.bfn(sFGUID);
        this.aab(sFGUID2, sFGUID, 1);
    }

    public void aaa(ddr[] ddrArray, int n) {
        for (ddr ddr2 : ddrArray) {
            if (!SFResourceConstants.bqx((int)ddr2.ResourceType)) continue;
            cej cej2 = new cej();
            cej2.ResourceType = ddr2.ResourceType;
            cej2.gjm = ddr2.gjm;
            cej2.GUID = SFGUID.DUMMY_GUID;
            gtk gtk2 = (gtk)this.MessageDelegator.aap(3595, this.GUID, net.bpgk);
            gtk2.dbz = this.getGUID();
            gtk2.mvz = this.axi().gdz().gaw();
            gtk2.ajvl = cej2;
            gtk2.ajvm = n;
            this.MessageDelegator.abd((SFMessageBase)gtk2);
        }
    }

    public void aaa(int n, SFGUID sFGUID, SFVector3 sFVector3, int n2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n2 > 0);
        gtw gtw2 = (gtw)this.MessageDelegator.aap(3592, this.getGUID(), net.bpgk);
        gtw2.afoe = this.GUID;
        gtw2.afof = this.auz();
        gtw2.ajvz = n;
        gtw2.ajwa = this.drp;
        gtw2.ajvo = sFVector3;
        gtw2.anq = n2;
        this.MessageDelegator.abd((SFMessageBase)gtw2);
        this.dsx.aab(n2, sFVector3, sFGUID);
        List list = this.dti.aac(n2, sFVector3, 0);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, n2, sFVector3, SFQuestDefinition.QuestTypes.KILL_QUEST, -1);
        }
    }

    public void aaa(int n, SFGUID sFGUID, SFVector3 sFVector3, int n2, boolean bl) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n2 > 0);
        if (sFGUID.equals((Object)this.getGUID())) {
            return;
        }
        this.chub.bss(sFGUID);
        int n3 = this.aab(n, sFGUID, sFVector3, n2, bl);
        if (n3 < 0) {
            return;
        }
        boolean bl2 = this.axp().ada(4102);
        if (bl && !bl2 || bl && this.bas()) {
            return;
        }
        boolean bl3 = sFGUID != null && this.dsq.bdd() && !net.boys.equals((Object)this.azj());
        this.dsx.erd(n2);
        boolean bl4 = false;
        if (bl3) {
            this.cgko.aab(aiq.bsm(sFGUID), (Object)new qzx(n2, sFVector3, n), this.MessageDelegator.fcs().TotalTime);
        } else if (!bl || SFResourceConstants.fdj((int)n2)) {
            if (this.cgko.aaa(aiq.bsm(sFGUID), this.MessageDelegator.fcs().TotalTime)) {
                bl4 = true;
                this.dsx.aaa(n2, sFVector3, n, 0);
                if (this.cgkj != null) {
                    this.cgkj.aoy(n2, 0);
                }
            } else {
                aiq.chy("notifyMonsterKill() " + this.awb() + " victim " + n2 + " - no longer in a party, but the party already credited this kill; not credited again");
            }
        }
        int n4 = 1;
        if (this.dsq.bdd() && this.dsq.bdc() != null) {
            n4 = this.dsq.bdc().fxn;
        }
        if (n4 < 1) {
            n4 = 1;
        }
        if (n4 > 15) {
            n4 = 15;
        }
        n4 = rmw.aok((int)n4, (int)rmw.fcw((int)n3));
        int n5 = rmw.aoi((int)n4, (int)rmw.fcv((int)n3));
        this.chub.aaa(n2, sFVector3, bl, n5);
        if (this.cgkj != null) {
            this.cgkj.aac(n2, bl, n5);
        }
        this.chub.aaa(n2, sFGUID, sFVector3, bl, n5);
        gtr gtr2 = (gtr)this.MessageDelegator.aap(3589, this.getGUID(), net.bpgk);
        gtr2.afoe = this.GUID;
        gtr2.afof = this.auz();
        gtr2.ajvz = n;
        gtr2.ajwa = this.drp;
        gtr2.ajvo = sFVector3;
        gtr2.anq = n2;
        this.MessageDelegator.abd((SFMessageBase)gtr2);
        this.cgki.eul(n2);
        if (bl4) {
            this.aab(n2, sFVector3, 0);
        }
        if (!bl) {
            this.aaa(1, sFVector3, n2);
        }
    }

    public void aaa(SFGUID sFGUID, int n, SFVector3 sFVector3, int n2, int n3, boolean bl) {
        int n4;
        if (sFVector3 == null || n <= 0 || n3 < 0) {
            return;
        }
        if (sFGUID != null && (n4 = this.cgko.aab(aiq.bsm(sFGUID), this.MessageDelegator.fcs().TotalTime)) != 0) {
            aiq.chy("notifyPartyKillCredit() " + this.awb() + " victim " + n + " rank " + n3 + (n4 == 1 ? " - the party answered after the fallback credited the kill, dropped" : (n4 == 3 ? " - the kill was credited alone (out of the party when it was paid), dropped" : " - the party answered this kill twice, dropped")));
            return;
        }
        this.dsx.aaa(n, sFVector3, n2, n3);
        if (this.cgkj != null) {
            this.cgkj.aoy(n, n3);
        }
        this.aab(n, sFVector3, n3);
    }

    public void acn(String string, int n) {
        long l;
        if (string == null || n < 0) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyMasteryKillShare() for " + this.awb() + " dropped: victim key '" + string + "', count " + n));
            return;
        }
        try {
            l = Long.parseLong(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyMasteryKillShare() victim key is not a number: '" + string + "'"));
            return;
        }
        rla rla2 = this.cgko.aaa(l, n, this.MessageDelegator.fcs().TotalTime);
        if (rla2.cnpj == 1) {
            this.aaa((kwu)rla2.cnpk, "its share count arrived");
        } else if (rla2.cnpj == 2) {
            aiq.chy("notifyMasteryKillShare() " + this.awb() + " - a count of " + n + " came after its kill was paid without one (the AI node was more than 2.0 s behind), dropped");
        } else if (rla2.cnpj == 3) {
            aiq.chy("notifyMasteryKillShare() " + this.awb() + " - a second count for one kill, dropped");
        }
    }

    private int aab(int n, SFGUID sFGUID, SFVector3 sFVector3, int n2, boolean bl) {
        int n3 = this.cgko.aaa(aiq.bsm(sFGUID), (Object)new kwu(n, sFGUID, sFVector3, n2, bl), this.MessageDelegator.fcs().TotalTime);
        if (n3 == -2) {
            aiq.chy("notifyMonsterKill() " + this.awb() + " - a second kill event for victim " + n2 + ", dropped");
        } else if (n3 == -1) {
            // empty if block
        }
        return n3;
    }

    private void aaa(kwu kwu2, String string) {
        try {
            this.aaa(kwu2.ajvz, kwu2.ckpk, kwu2.ajvo, kwu2.chhz, kwu2.msa);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("replayMonsterKill() " + this.awb() + " victim " + kwu2.chhz + " (" + string + ") failed: " + String.valueOf(runtimeException)));
            nhv.aad((String)"SFPersistentSessionObject", (Throwable)runtimeException);
        }
    }

    private static void chy(String string) {
        long l;
        long l2 = System.currentTimeMillis();
        if (l2 < (l = cgyq.get()) || !cgyq.compareAndSet(l, l2 + 60000L)) {
            cgzk.incrementAndGet();
            return;
        }
        int n = cgzk.getAndSet(0);
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)(string + (String)(n > 0 ? " (and " + n + " kill-credit notice(s) held back since the last)" : "")));
    }

    private static long bsm(SFGUID sFGUID) {
        return rmw.bwl((SFGUID)sFGUID);
    }

    private void viw() {
        if (this.cgko.isEmpty()) {
            return;
        }
        rlb rlb2 = this.cgko.amf(this.MessageDelegator.fcs().TotalTime);
        if (rlb2 == null) {
            return;
        }
        for (qzx qzx2 : rlb2.cnpm) {
            aiq.chy("sweepPendingPartyKillCredits() " + this.awb() + " victim " + qzx2.chwv + " - no party answer in 5.0 s, credited at rank 0 (a stale party snapshot, a member who left, or a lagging party node)");
            try {
                this.dsx.aaa(qzx2.chwv, qzx2.chww, qzx2.chwx, 0);
                if (this.cgkj != null) {
                    this.cgkj.aoy(qzx2.chwv, 0);
                }
                this.aab(qzx2.chwv, qzx2.chww, 0);
            }
            catch (RuntimeException runtimeException) {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("sweepPendingPartyKillCredits() " + this.awb() + " victim " + qzx2.chwv + " failed: " + String.valueOf(runtimeException)));
                nhv.aad((String)"SFPersistentSessionObject", (Throwable)runtimeException);
            }
        }
        for (qzx qzx2 : rlb2.cnpl) {
            aiq.chy("sweepPendingPartyKillCredits() " + this.awb() + " victim " + qzx2.chhz + (qzx2.msa ? " (assist)" : " (killer)") + " paid with no share count after 2.0 s - a kill no spawnpoint saw, or a lagging AI node");
            this.aaa((kwu)qzx2, "no share count came");
        }
    }

    private void aab(int n, SFVector3 sFVector3, int n2) {
        List list = this.dti.aac(n, sFVector3, n2);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, n, sFVector3, SFQuestDefinition.QuestTypes.KILL_QUEST, -1);
        }
    }

    public qta vin() {
        return this.chub;
    }

    public rny uvx() {
        return this.cgkj;
    }

    public rjc uvy() {
        return this.cgkk;
    }

    public rjm uvz() {
        return this.cgkm;
    }

    public rkf uwa() {
        return this.cgkn;
    }

    public rjo uxq() {
        return this.cgkl;
    }

    public void aae(nlg[] nlgArray) {
        if (this.MessageDelegator == null) {
            return;
        }
        SFGUID sFGUID = net.aal((SFGUID)net.bpdb, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd((SFMessageBase)euj2);
    }

    public void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, int n2, int n3, int n4) {
        boolean bl;
        if (this.axp() != null && !(bl = this.axp().ada(4102))) {
            return;
        }
        this.aaa(SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_KILL.ordinal(), sFGUID, sFGUID2, sFGUID3, n2, n3, sFVector3);
        this.aab(sFGUID2, sFGUID, 0);
    }

    public void aab(int n, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, int n2, int n3, int n4) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n3 > 0);
        if (!sFGUID.equals((Object)this.getGUID())) {
            this.aaa(SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_KILL.ordinal(), sFGUID, sFGUID2, sFGUID3, n2, n3, sFVector3);
            this.aab(sFGUID2, sFGUID, 0);
            List list = this.dti.aac(n3, sFVector3, 0);
            if (list != null && !list.isEmpty()) {
                this.aaa(list, n3, sFVector3, SFQuestDefinition.QuestTypes.KILL_QUEST, -1);
            }
            this.dsx.aab(n, sFGUID, sFGUID2, sFVector3, n2, n3);
        }
        this.aaa(n, sFGUID, sFGUID2, sFVector3, n2, n3);
    }

    public boolean umg() {
        if (rep.wmp()) {
            return true;
        }
        if (this.dsa == null || this.dsa.gdz() == null) {
            return false;
        }
        SFVector3 sFVector3 = this.dsa.gdz().gaw();
        String string = sFVector3 != null ? SFDarkfallConfig.ajj((SFVector3)sFVector3) : null;
        return string != null && SFDarkfallConstants.ayl((String)string);
    }

    public boolean uyx() {
        return this.umg() || this.vud() && ahz.aap((aiq)this);
    }

    private void aaa(djf djf2) {
        double d = this.MessageDelegator.fcs().TotalTime;
        if (d < this.chdx) {
            return;
        }
        this.chdx = d + 1.0;
        if (this.dsa == null || this.dsa.gdz() == null || this.dti == null) {
            return;
        }
        SFVector3 sFVector3 = this.dsa.gdz().gaw();
        String string = sFVector3 != null ? SFDarkfallConfig.ajj((SFVector3)sFVector3) : null;
        boolean bl = string != null && SFDarkfallConstants.ayl((String)string);
        this.aaa(djf2, SFSkillConstants.vxu, bl);
        this.aaa(djf2, SFSkillConstants.vxt, bl && !this.dti.evd(SFSkillConstants.vxt));
    }

    private void aaa(djf djf2, int n, boolean bl) {
        boolean bl2;
        double d = djf2.aow(n, n);
        double d2 = this.MessageDelegator.fcs().TotalTime;
        boolean bl3 = bl2 = d >= 0.0 && d - d2 > 3.1536E7;
        if (bl && d < 0.0) {
            djf2.aac(n, 3.1536E8, n);
        } else if (!bl && bl2) {
            djf2.aeu(n, n);
            if (this.chub != null) {
                this.chub.etu(n);
            }
        }
    }

    public void abo(int n, int n2, int n3) {
        if (n <= 0 || this.dsa == null || this.dsa.hbg() == null) {
            return;
        }
        djf djf2 = this.dsa.hbg();
        double d = djf2.aow(n, n);
        double d2 = this.MessageDelegator.fcs().TotalTime;
        if (d < 0.0 || d - d2 > 3.1536E7) {
            return;
        }
        djf2.aeu(n, n);
        if (this.chub != null) {
            this.chub.etu(n);
        }
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("resetSkillCooldownForQuestStep() Quest " + n2 + " step " + n3 + " cleared " + Math.round(d - d2) + "s of cooldown on skill " + n + " for " + String.valueOf(this.getGUID())));
    }

    public void aml(int n, int n2) {
        List list = this.dti.aaa(SFSkillConstants.vyd, n, null, n2);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, n, null, SFQuestDefinition.QuestTypes.USE_SKILL_ON_OBJECT_QUEST, SFSkillConstants.vyd);
        }
    }

    public void amm(int n, int n2) {
        List list = this.dti.aab(n, n2, null);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, n2, null, SFQuestDefinition.QuestTypes.USE_SKILL_ON_OBJECT_QUEST, n);
        }
    }

    public void amn(int n, int n2) {
        List list = this.dti.aaa(n, n2, null, -1, true);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, n2, null, SFQuestDefinition.QuestTypes.USE_SKILL_ON_OBJECT_QUEST, n);
        }
    }

    public void esg(int n) {
        if (SFSkillConstants.copv <= 0 || n <= 0) {
            return;
        }
        List list = this.dti.aaa(SFSkillConstants.copv, n, null, -1, false, true);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, n, null, SFQuestDefinition.QuestTypes.USE_SKILL_ON_OBJECT_QUEST, SFSkillConstants.copv);
        }
    }

    public void esh(int n) {
        if (SFResourceConstants.conx <= 0 || n <= 0) {
            return;
        }
        this.aab(SFResourceConstants.conx, null, 0);
    }

    public void aaa(int n, int n2, SFVector3 sFVector3) {
        if (SFResourceConstants.egh((int)n2)) {
            return;
        }
        this.dsx.aaa(n, n2, sFVector3);
        List list = this.dti.aab(n, n2, sFVector3);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, n2, sFVector3, SFQuestDefinition.QuestTypes.USE_SKILL_ON_OBJECT_QUEST, n);
        }
        if (SFGamelogicInfo.sbz().adz(n, SFSkillConstants.vyf)) {
            this.ads(new SFGUID(0, 0, n2));
        }
    }

    public void aaa(cej cej2) {
        List list = this.dti.ajk(cej2.ResourceType);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, cej2.ResourceType, null, SFQuestDefinition.QuestTypes.GATHER_QUEST, 0);
            return;
        }
        if (!this.awy()) {
            return;
        }
        if (SFResourceConstants.erm((int)cej2.ResourceType) || SFResourceConstants.fdl((int)cej2.ResourceType)) {
            ++this.dvm;
        }
        if (cej2.ResourceType == SFResourceConstants.uei) {
            ++this.dvm;
        }
        if (cej2.ResourceType == SFResourceConstants.uef) {
            ++this.dvm;
        }
        if (cej2.ResourceType == SFResourceConstants.ueg) {
            ++this.dvm;
        }
    }

    private void avv() {
        giu giu2 = (giu)this.MessageDelegator.aap(7185, this.getGUID(), net.tzr);
        giu2.dfe = this.getGUID().getObjectSpaceGUID();
        giu2.ajes = true;
        this.MessageDelegator.abc((SFMessageBase)giu2);
    }

    protected void uzw() {
        cux cux2 = this.axi();
        if (cux2 == null || cux2.hag() == null) {
            return;
        }
        cdb cdb2 = cux2.hag().fgb();
        if (cdb2 instanceof cdx) {
            ((cdx)cdb2).wvx();
        }
    }

    protected void aad(int n, boolean bl) {
        List list = this.dti.ajk(n);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, n, null, SFQuestDefinition.QuestTypes.GATHER_QUEST, bl ? 1 : 0);
            return;
        }
    }

    public void aab(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2) {
        ArrayList arrayList = ner.rzj();
        arrayList.add(new nlc((Object)sFGUID, (Object)sFGUID2, (Object)0));
        this.aaa(arrayList, n, null, SFQuestDefinition.QuestTypes.CREATE_OBJECT_QUEST, n2);
    }

    public void esi(int n) {
        if (this.dti == null || !this.awu() || owi.abc((cux)this.axi())) {
            return;
        }
        this.dti.evb(n);
    }

    public void aaa(cej cej2, int n, SFVector3 sFVector3) {
        List list = this.dti.aaz(cej2.ResourceType, cej2.gjm);
        if (list != null && !list.isEmpty()) {
            this.aaa(list, cej2.ResourceType, null, SFQuestDefinition.QuestTypes.CREATE_OBJECT_QUEST, cej2.gjm);
        }
        this.dsx.aaa(cej2.ResourceType, cej2.gjm, n, sFVector3);
        gtk gtk2 = (gtk)this.MessageDelegator.aap(3595, this.GUID, net.bpgk);
        gtk2.dbz = this.getGUID();
        gtk2.mvz = sFVector3;
        gtk2.ajvl = cej2;
        gtk2.ajvm = n;
        this.MessageDelegator.abd((SFMessageBase)gtk2);
    }

    private void aaa(List list, int n, SFVector3 sFVector3, SFQuestDefinition.QuestTypes questTypes, int n2) {
        if (!this.awu() || this.aek() == null) {
            nfw nfw2 = new nfw((Object)questTypes, (Object)n, (Object)n2, (Object)sFVector3);
            if (!this.dvc.containsKey(nfw2)) {
                this.dvc.put(nfw2, list);
            }
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() PSOGUID             : " + String.valueOf(this.getGUID())));
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterGUID       : " + String.valueOf(this.aek())));
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterLoggedIn   : " + this.awu()));
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() ResourceType        : " + n));
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() Position            : " + String.valueOf(sFVector3)));
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() QuestType           : " + questTypes.name()));
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() AdditionalParameter : " + n2));
            return;
        }
        switch (air.dwe[questTypes.ordinal()]) {
            case 1: {
                for (nlc nlc2 : list) {
                    gmf gmf2 = (gmf)this.MessageDelegator.aap(10249, this.getGUID(), (SFGUID)nlc2.bszw);
                    gmf2.arp((SFGUID)nlc2.bszv);
                    gmf2.csk(n);
                    gmf2.aam(this.aek());
                    this.MessageDelegator.abd((SFMessageBase)gmf2);
                }
                break;
            }
            case 2: {
                for (nlc nlc3 : list) {
                    SFGUID sFGUID = (SFGUID)nlc3.bszv;
                    SFGUID sFGUID2 = (SFGUID)nlc3.bszw;
                    gms gms2 = (gms)this.MessageDelegator.aap(10253, this.getGUID(), sFGUID2);
                    gms2.arp(sFGUID);
                    gms2.bai(n2);
                    gms2.baj(n);
                    gms2.aam(this.aek());
                    this.MessageDelegator.abd((SFMessageBase)gms2);
                }
                break;
            }
            case 3: {
                if (this.dsa == null || this.dsa.hag() == null || this.dsa.hag().fgb() == null || this.dsa.hag().fgb().fmk() == null) {
                    nfw nfw3 = new nfw((Object)questTypes, (Object)n, (Object)n2, (Object)sFVector3);
                    if (!this.dvc.containsKey(nfw3)) {
                        this.dvc.put(nfw3, list);
                    }
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"notifyVendors() Inventory is not ready.");
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() PSOGUID             : " + String.valueOf(this.getGUID())));
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterGUID       : " + String.valueOf(this.aek())));
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterLoggedIn   : " + this.awu()));
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() ResourceType        : " + n));
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() Position            : " + String.valueOf(sFVector3)));
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() QuestType           : " + questTypes.name()));
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() AdditionalParameter : " + n2));
                    return;
                }
                for (nlc nlc4 : list) {
                    SFGUID sFGUID = (SFGUID)nlc4.bszv;
                    SFGUID sFGUID3 = (SFGUID)nlc4.bszw;
                    int n3 = this.dsa.hag().fgb().fmk().aai(((Integer)nlc4.bszx).intValue(), true);
                    gmb gmb2 = (gmb)this.MessageDelegator.aap(10255, this.getGUID(), sFGUID3);
                    gmb2.arp(sFGUID);
                    gmb2.csi(n);
                    gmb2.csh(n3);
                    gmb2.aye(n2 == 1);
                    gmb2.aam(this.aek());
                    this.MessageDelegator.abd((SFMessageBase)gmb2);
                }
                break;
            }
            case 4: {
                for (nlc nlc5 : list) {
                    SFGUID sFGUID = (SFGUID)nlc5.bszv;
                    SFGUID sFGUID4 = (SFGUID)nlc5.bszw;
                    glv glv2 = (glv)this.MessageDelegator.aap(10257, this.getGUID(), sFGUID4);
                    glv2.arp(sFGUID);
                    glv2.cse(n);
                    glv2.csf(n2);
                    glv2.aam(this.aek());
                    this.MessageDelegator.abd((SFMessageBase)glv2);
                }
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() Invalid QuestType   : " + questTypes.name()));
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() PSOGUID             : " + String.valueOf(this.getGUID())));
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterGUID       : " + String.valueOf(this.aek())));
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterLoggedIn   : " + this.awu()));
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() ResourceType        : " + n));
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() Position            : " + String.valueOf(sFVector3)));
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() AdditionalParameter : " + n2));
                assert (false);
                break;
            }
        }
    }

    private boolean ads(SFGUID sFGUID) {
        block2: {
            if (!this.awu() || this.aek() == null) {
                return false;
            }
            Collection collection = this.dti.ahq(sFGUID);
            if (collection == null) {
                return false;
            }
            Iterator iterator = collection.iterator();
            if (!iterator.hasNext()) break block2;
            nhz nhz2 = (nhz)iterator.next();
            gmp gmp2 = (gmp)this.MessageDelegator.aap(10246, this.getGUID(), (SFGUID)nhz2.bszw);
            gmp2.arp((SFGUID)nhz2.bszv);
            gmp2.bil(sFGUID);
            gmp2.aam(this.aek());
            this.MessageDelegator.abd((SFMessageBase)gmp2);
        }
        return true;
    }

    public boolean adt(SFGUID sFGUID) {
        return this.ads(sFGUID);
    }

    public boolean aaa(SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        if (sFTriggerVolumeDefinition == null) {
            return false;
        }
        if (!this.awu() || this.dsa == null || this.dsa.gdz() == null) {
            return false;
        }
        if (this.aac(sFTriggerVolumeDefinition)) {
            return false;
        }
        SFVector3 sFVector3 = this.dsa.gdz().gav();
        if (!sFTriggerVolumeDefinition.anm(sFVector3)) {
            return false;
        }
        if (!this.aab(sFTriggerVolumeDefinition)) {
            return false;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        boolean bl = false;
        for (int i = 0; i < sFTriggerVolumeDefinition.cqlk.size(); ++i) {
            SFTriggerVolumeAction sFTriggerVolumeAction = (SFTriggerVolumeAction)sFTriggerVolumeDefinition.cqlk.get(i);
            if (sFTriggerVolumeAction != null && sFTriggerVolumeAction.cqkq > 0.0f) {
                this.chdz.add(new kgh(sFTriggerVolumeDefinition, sFTriggerVolumeAction, d + (double)sFTriggerVolumeAction.cqkq, this.cheh));
                bl = true;
                continue;
            }
            if (!this.aaa(sFTriggerVolumeDefinition, sFTriggerVolumeAction, sFVector3)) continue;
            bl = true;
        }
        return bl;
    }

    private boolean aab(SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        for (int i = 0; i < sFTriggerVolumeDefinition.cqlj.size(); ++i) {
            if (this.aaa((SFTriggerVolumeCondition)sFTriggerVolumeDefinition.cqlj.get(i))) continue;
            return false;
        }
        return true;
    }

    private boolean aaa(SFTriggerVolumeCondition sFTriggerVolumeCondition) {
        if (sFTriggerVolumeCondition == null || sFTriggerVolumeCondition.cqkz == null) {
            return false;
        }
        switch (air.chgo[sFTriggerVolumeCondition.cqkz.ordinal()]) {
            case 1: {
                int n = this.dti.euz(sFTriggerVolumeCondition.ajkl);
                if (n < 0) {
                    return false;
                }
                return sFTriggerVolumeCondition.cqla < 0 || n == sFTriggerVolumeCondition.cqla;
            }
            case 2: {
                return this.dti.eva(sFTriggerVolumeCondition.ajkl);
            }
            case 3: {
                return !this.dti.eva(sFTriggerVolumeCondition.ajkl);
            }
            case 4: {
                int n = SFGamelogicInfo.sby().arm(sFTriggerVolumeCondition.ResourceName);
                if (n <= 0) {
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("matchesTriggerVolumeCondition() Unknown ResourceName [" + sFTriggerVolumeCondition.ResourceName + "]"));
                    return false;
                }
                if (this.dsa.hag() == null || this.dsa.hag().fgb() == null || this.dsa.hag().fgb().fmk() == null) {
                    return false;
                }
                int n2 = this.dsa.hag().fgb().fmk().aai(n, true);
                return n2 >= sFTriggerVolumeCondition.Amount;
            }
        }
        nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("matchesTriggerVolumeCondition() Unhandled condition type " + sFTriggerVolumeCondition.cqkz.name()));
        return false;
    }

    private boolean aaa(SFTriggerVolumeDefinition sFTriggerVolumeDefinition, SFTriggerVolumeAction sFTriggerVolumeAction, SFVector3 sFVector3) {
        if (sFTriggerVolumeAction == null || sFTriggerVolumeAction.cqkn == null) {
            return false;
        }
        switch (air.chgp[sFTriggerVolumeAction.cqkn.ordinal()]) {
            case 1: {
                return this.aaa(sFTriggerVolumeAction, sFVector3);
            }
            case 2: {
                return this.aaa(sFTriggerVolumeDefinition, sFTriggerVolumeAction);
            }
            case 3: {
                return this.aab(sFTriggerVolumeAction, sFVector3);
            }
            case 4: {
                return this.aab(sFTriggerVolumeDefinition, sFTriggerVolumeAction);
            }
            case 5: {
                return this.aab(sFTriggerVolumeDefinition, sFTriggerVolumeAction, sFVector3);
            }
            case 6: {
                return this.aae(sFTriggerVolumeDefinition);
            }
            case 7: {
                return this.aac(sFTriggerVolumeDefinition, sFTriggerVolumeAction);
            }
        }
        nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("runTriggerVolumeAction() Unhandled action type " + sFTriggerVolumeAction.cqkn.name()));
        return false;
    }

    private boolean aaa(SFTriggerVolumeAction sFTriggerVolumeAction, SFVector3 sFVector3) {
        int n;
        int n2;
        if (sFVector3 == null) {
            return false;
        }
        SFGUID sFGUID = this.dsa.gdz().getGUID();
        if (sFGUID == null) {
            return false;
        }
        boolean bl = false;
        int n3 = n2 = sFTriggerVolumeAction.Name != null ? SFSpecialEffectConstants.ago((String)sFTriggerVolumeAction.Name) : -1;
        if (n2 > 0) {
            gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfx);
            gsk2.setSpecialEffectType(n2);
            gsk2.setSourceObjectGUID(sFGUID);
            gsk2.setTargetObjectGUID(sFGUID);
            gsk2.adm(sFVector3);
            gsk2.adl(sFVector3);
            gsk2.ctm(1);
            this.MessageDelegator.abd((SFMessageBase)gsk2);
            bl = true;
        } else if (sFTriggerVolumeAction.Name != null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("startTriggerVolumeSpecialEffect() Unknown effect [" + sFTriggerVolumeAction.Name + "]"));
        }
        int n4 = n = sFTriggerVolumeAction.cqko != null ? SFSpecialEffectConstants.ago((String)sFTriggerVolumeAction.cqko) : -1;
        if (n > 0) {
            SFGUID sFGUID2 = null;
            if (this.dsa.hbg() != null) {
                sFGUID2 = this.dsa.hbg().ity();
            }
            if (sFGUID2 == null) {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("startTriggerVolumeSpecialEffect() No client GUID for [" + sFTriggerVolumeAction.cqko + "], skipping the client half."));
            } else {
                SFGUID sFGUID3 = this.MessageDelegator.azx(net.bowl);
                SFSpecialEffectConfig sFSpecialEffectConfig = new SFSpecialEffectConfig();
                sFSpecialEffectConfig.ConfigType = 3;
                sFSpecialEffectConfig.SpecialEffectType = n;
                sFSpecialEffectConfig.StartTime = this.MessageDelegator.fcs().TotalTime;
                sFSpecialEffectConfig.SourceObjectGUID = sFGUID;
                sFSpecialEffectConfig.SourcePosition = sFVector3;
                sFSpecialEffectConfig.TargetObjectGUID = sFGUID;
                sFSpecialEffectConfig.TargetPosition = sFVector3;
                SFGUID sFGUID4 = net.aal((SFGUID)net.bpfw, (int)sFGUID2.getNodeID(), (int)sFGUID2.getObjectSpaceGUID());
                gsl gsl2 = (gsl)this.MessageDelegator.aap(13062, this.getGUID(), sFGUID4);
                gsl2.ajth = sFSpecialEffectConfig;
                gsl2.hjp = net.aal((SFGUID)sFGUID3, (int)sFGUID2.getNodeID(), (int)sFGUID.getObjectSpaceGUID());
                this.MessageDelegator.abd((SFMessageBase)gsl2);
                bl = true;
            }
        }
        return bl;
    }

    private boolean aaa(SFTriggerVolumeDefinition sFTriggerVolumeDefinition, SFTriggerVolumeAction sFTriggerVolumeAction) {
        if (sFTriggerVolumeAction.ajkl < 0) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("completeTriggerVolumeQuestStep() Volume [" + sFTriggerVolumeDefinition.Name + "] names no QuestID"));
            return false;
        }
        SFGUID sFGUID = this.dti.aji(sFTriggerVolumeAction.ajkl);
        if (sFGUID == null) {
            return false;
        }
        SFGUID sFGUID2 = this.dti.buf(sFGUID);
        if (sFGUID2 == null) {
            return false;
        }
        return this.adt(sFGUID2);
    }

    private boolean aab(SFTriggerVolumeDefinition sFTriggerVolumeDefinition, SFTriggerVolumeAction sFTriggerVolumeAction) {
        if (sFTriggerVolumeAction.Name == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("notifyTriggerVolume() Volume [" + sFTriggerVolumeDefinition.Name + "] names no translation key"));
            return false;
        }
        this.aac(SFChatConstants.ChatNotificationType.NOTIFICATION_QUEST_TRIGGER_PROMPT, new nlg[]{new nmc(sFTriggerVolumeAction.Name)});
        return true;
    }

    private boolean aab(SFTriggerVolumeDefinition sFTriggerVolumeDefinition, SFTriggerVolumeAction sFTriggerVolumeAction, SFVector3 sFVector3) {
        if (sFTriggerVolumeAction.cqkr == null || sFVector3 == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("launchTriggerVolume() Volume [" + sFTriggerVolumeDefinition.Name + "] has no TargetX/Y/Z"));
            return false;
        }
        SFGUID sFGUID = null;
        if (this.dsa.hbg() != null) {
            sFGUID = this.dsa.hbg().ity();
        }
        if (sFGUID == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"launchTriggerVolume() No client physical GUID; not launching.");
            return false;
        }
        SFVector3 sFVector32 = rnm.aaa((SFVector3)sFVector3, (SFVector3)sFTriggerVolumeAction.cqkr, (float)sFTriggerVolumeAction.cqks, (float)sFTriggerVolumeAction.cqkt, (float)sFTriggerVolumeAction.cqku, (float)sFTriggerVolumeAction.cqkv);
        if (sFVector32 == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("launchTriggerVolume() No arc from " + String.valueOf(sFVector3) + " to " + String.valueOf(sFTriggerVolumeAction.cqkr) + " at " + sFTriggerVolumeAction.cqks + " degrees; not launching."));
            return false;
        }
        SFGUID sFGUID2 = net.aal((SFGUID)net.bpcl, (int)sFGUID.getNodeID(), (int)sFGUID.getObjectSpaceGUID());
        gqr gqr2 = (gqr)this.MessageDelegator.aap(4623, this.getGUID(), sFGUID2);
        gqr2.ajqx = sFVector32;
        gqr2.aom = sFGUID;
        gqr2.hjk = sFGUID;
        this.MessageDelegator.abd((SFMessageBase)gqr2);
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("launchTriggerVolume() Volume [" + sFTriggerVolumeDefinition.Name + "] launched " + String.valueOf(this.getGUID()) + " from " + String.valueOf(sFVector3) + " velocity " + String.valueOf(sFVector32) + " flight " + rnm.aae((SFVector3)sFVector32, (SFVector3)sFVector3, (SFVector3)sFTriggerVolumeAction.cqkr) + "s"));
        return true;
    }

    private boolean aab(SFTriggerVolumeAction sFTriggerVolumeAction, SFVector3 sFVector3) {
        if (sFTriggerVolumeAction.kym <= 0 || sFVector3 == null) {
            return false;
        }
        int n = SFGamelogicInfo.sby().arm(sFTriggerVolumeAction.ResourceName);
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("spawnTriggerVolumeMonsters() Unknown ResourceName [" + sFTriggerVolumeAction.ResourceName + "]"));
            return false;
        }
        if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucl)) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("spawnTriggerVolumeMonsters() [" + sFTriggerVolumeAction.ResourceName + "] is not a living creature"));
            return false;
        }
        SFGUID sFGUID = this.dsa.getGUID();
        if (sFGUID == null) {
            return false;
        }
        for (int i = 0; i < sFTriggerVolumeAction.kym; ++i) {
            SFVector3 sFVector32 = new SFVector3(sFVector3);
            if (sFTriggerVolumeAction.cqkp > 0.0f) {
                sFVector32 = SFVector3.random((SFVector3)sFVector3, (float)sFTriggerVolumeAction.cqkp);
            }
            fon fon2 = (fon)this.MessageDelegator.aap(9237, this.getGUID(), sFGUID.getOSGUID());
            fon2.hig = SFFunctionConstants.nit;
            fon2.SourceObjectGUID = sFGUID;
            fon2.TargetObjectGUID = sFGUID;
            fon2.ResourceType = n;
            fon2.DisplayName = SFGamelogicInfo.sby().dww(n);
            fon2.aak = sFVector32;
            this.MessageDelegator.abd((SFMessageBase)fon2);
        }
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("spawnTriggerVolumeMonsters() Spawned " + sFTriggerVolumeAction.kym + " x [" + sFTriggerVolumeAction.ResourceName + "] for " + String.valueOf(this.getGUID())));
        return true;
    }

    private boolean aac(SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        for (int i = 0; i < this.chdz.size(); ++i) {
            if (!((kgh)this.chdz.get((int)i)).chgy.Name.equals(sFTriggerVolumeDefinition.Name)) continue;
            return true;
        }
        return false;
    }

    private void uzx() {
        Object object;
        if (this.chdz.isEmpty()) {
            return;
        }
        boolean bl = this.awu() && this.dsa != null && this.dsa.gdz() != null;
        double d = this.MessageDelegator.fcs().TotalTime;
        ArrayList arrayList = ner.rzj();
        SFVector3 sFVector3 = this.chdz.iterator();
        while (sFVector3.hasNext()) {
            object = (kgh)sFVector3.next();
            if (!bl || ((kgh)object).chhy != this.cheh) {
                sFVector3.remove();
                continue;
            }
            if (!(((kgh)object).chhx <= d)) continue;
            arrayList.add(object);
            sFVector3.remove();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sFVector3 = this.dsa.gdz().gav();
        object = ner.rzk();
        for (int i = 0; i < arrayList.size(); ++i) {
            boolean bl2;
            kgh kgh2 = (kgh)arrayList.get(i);
            Boolean bl3 = (Boolean)object.get(kgh2.chgy.Name);
            if (bl3 == null) {
                bl3 = this.aaa(kgh2.chgy, sFVector3);
                object.put(kgh2.chgy.Name, bl3);
                if (!bl3.booleanValue()) {
                    nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("runPendingTriggerVolumeActions() Volume [" + kgh2.chgy.Name + "] dropped its delayed actions for " + String.valueOf(this.getGUID()) + ": the player has left it, or its conditions no longer hold"));
                    this.chey.remove(kgh2.chgy.Name);
                }
            }
            if (!bl3.booleanValue() || (bl2 = this.aaa(kgh2.chgy, kgh2.chhw, sFVector3)) || kgh2.chhw.cqkn != SFTriggerVolumeAction.Types.COMPLETE_QUEST_STEP) continue;
            object.put(kgh2.chgy.Name, Boolean.FALSE);
            this.chey.remove(kgh2.chgy.Name);
        }
    }

    private boolean aaa(SFTriggerVolumeDefinition sFTriggerVolumeDefinition, SFVector3 sFVector3) {
        if (sFVector3 == null || sFTriggerVolumeDefinition.Position == null) {
            return false;
        }
        float f = sFVector3.x - sFTriggerVolumeDefinition.Position.x;
        float f2 = sFVector3.y - sFTriggerVolumeDefinition.Position.y;
        float f3 = sFVector3.z - sFTriggerVolumeDefinition.Position.z;
        float f4 = sFTriggerVolumeDefinition.xqm();
        if (f * f + f2 * f2 + f3 * f3 > f4 * f4) {
            return false;
        }
        return this.aab(sFTriggerVolumeDefinition);
    }

    private void uzy() {
        boolean bl = this.chep != this.cheh;
        double d = this.MessageDelegator.fcs().TotalTime;
        if (!bl && d < this.chgh) {
            return;
        }
        if (bl && d - this.chej < 5.0) {
            return;
        }
        this.chgh = d + 1.0;
        List list = rrw.xqr();
        if (list.isEmpty() && this.chem.isEmpty()) {
            this.chep = this.cheh;
            this.chey.clear();
            return;
        }
        if (this.dsa == null || this.dsa.gdz() == null || this.dti == null) {
            return;
        }
        if (bl) {
            for (SFTriggerVolumeDefinition sFTriggerVolumeDefinition : this.chem.values()) {
                this.btt((SFGUID)sFTriggerVolumeDefinition);
            }
            this.chem.clear();
            this.chey.clear();
            this.chep = this.cheh;
        }
        for (int i = 0; i < list.size(); ++i) {
            SFTriggerVolumeDefinition sFTriggerVolumeDefinition;
            sFTriggerVolumeDefinition = (SFTriggerVolumeDefinition)list.get(i);
            boolean bl2 = this.aab(sFTriggerVolumeDefinition);
            if (!bl2) {
                this.chey.remove(sFTriggerVolumeDefinition.Name);
            }
            boolean bl3 = bl2 && !this.chey.contains(sFTriggerVolumeDefinition.Name);
            boolean bl4 = this.chem.containsKey(sFTriggerVolumeDefinition.Name);
            if (bl3 && !bl4) {
                SFGUID sFGUID = this.aaa(sFTriggerVolumeDefinition.cqlg, sFTriggerVolumeDefinition.cqli, true);
                if (sFGUID == null) continue;
                this.chem.put(sFTriggerVolumeDefinition.Name, sFGUID);
                nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("refreshTriggerVolumeBeacons() Volume [" + sFTriggerVolumeDefinition.Name + "] lit [" + sFTriggerVolumeDefinition.cqlg + "] at " + String.valueOf(sFTriggerVolumeDefinition.cqli) + " for " + String.valueOf(this.getGUID())));
                continue;
            }
            if (bl3 || !bl4) continue;
            this.aad(sFTriggerVolumeDefinition);
        }
    }

    private void aad(SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        SFGUID sFGUID = (SFGUID)this.chem.remove(sFTriggerVolumeDefinition.Name);
        if (sFGUID == null) {
            return;
        }
        if (sFTriggerVolumeDefinition.cqlh != null) {
            this.aaa(sFTriggerVolumeDefinition.cqlh, sFTriggerVolumeDefinition.cqli, false);
        }
        this.btt(sFGUID);
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("putOutTriggerVolumeBeacon() Volume [" + sFTriggerVolumeDefinition.Name + "] put out for " + String.valueOf(this.getGUID())));
    }

    private boolean aae(SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        if (sFTriggerVolumeDefinition.cqlg == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("dissipateTriggerVolumeBeacon() Volume [" + sFTriggerVolumeDefinition.Name + "] has no Beacon"));
            return false;
        }
        this.chey.add(sFTriggerVolumeDefinition.Name);
        this.aad(sFTriggerVolumeDefinition);
        return true;
    }

    private SFGUID aaa(String string, SFVector3 sFVector3, boolean bl) {
        if (string == null || sFVector3 == null || this.dsa == null || this.dsa.gdz() == null) {
            return null;
        }
        int n = SFSpecialEffectConstants.ago((String)string);
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("startClientSpecialEffectAt() Unknown effect [" + string + "]"));
            return null;
        }
        SFGUID sFGUID = this.vdy();
        SFGUID sFGUID2 = this.dsa.gdz().getGUID();
        if (sFGUID == null || sFGUID2 == null) {
            return null;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = new SFSpecialEffectConfig();
        sFSpecialEffectConfig.ConfigType = 34;
        sFSpecialEffectConfig.SpecialEffectType = n;
        sFSpecialEffectConfig.StartTime = this.MessageDelegator.fcs().TotalTime;
        sFSpecialEffectConfig.SourcePosition = new SFVector3(sFVector3);
        sFSpecialEffectConfig.TargetObjectGUID = net.bpgj;
        sFSpecialEffectConfig.TargetPosition = new SFVector3(sFVector3);
        sFSpecialEffectConfig.TargetObjectExistsInEngineOnly = true;
        if (bl) {
            sFSpecialEffectConfig.ConfigType |= 8;
            sFSpecialEffectConfig.Duration = -2.0;
        }
        SFGUID sFGUID3 = net.aal((SFGUID)this.MessageDelegator.azx(net.bowl), (int)sFGUID.getNodeID(), (int)sFGUID2.getObjectSpaceGUID());
        this.aaa(sFSpecialEffectConfig, sFGUID3, sFGUID);
        return sFGUID3;
    }

    private void btt(SFGUID sFGUID) {
        SFGUID sFGUID2 = this.vdy();
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = new SFSpecialEffectConfig();
        sFSpecialEffectConfig.SpecialEffectType = -1;
        sFSpecialEffectConfig.TargetObjectGUID = net.bpgj;
        sFSpecialEffectConfig.TargetPosition = new SFVector3();
        this.aaa(sFSpecialEffectConfig, sFGUID, sFGUID2);
    }

    private boolean aac(SFTriggerVolumeDefinition sFTriggerVolumeDefinition, SFTriggerVolumeAction sFTriggerVolumeAction) {
        if (sFTriggerVolumeAction.cqkr == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("moveTriggerVolumeClientProp() Volume [" + sFTriggerVolumeDefinition.Name + "] has no client-only prop to move"));
            return false;
        }
        this.chgi.add(sFTriggerVolumeAction);
        if (!this.aaa(sFTriggerVolumeAction, true, sFTriggerVolumeAction.Duration)) {
            return false;
        }
        this.chgj.add(sFTriggerVolumeAction);
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("moveTriggerVolumeClientProp() Volume [" + sFTriggerVolumeDefinition.Name + "] moved " + String.valueOf(sFTriggerVolumeAction.cqkr) + " for " + String.valueOf(this.getGUID())));
        return true;
    }

    private void vcj() {
        boolean bl = this.chgk != this.cheh;
        double d = this.MessageDelegator.fcs().TotalTime;
        if (!bl && d < this.chgl) {
            return;
        }
        if (bl && d - this.chej < 5.0) {
            return;
        }
        this.chgl = d + 1.0;
        List list = rrw.xqq();
        if (list.isEmpty() && this.chgj.isEmpty()) {
            this.chgk = this.cheh;
            return;
        }
        if (this.dsa == null || this.dti == null || this.vdy() == null) {
            return;
        }
        this.chgk = this.cheh;
        for (int i = 0; i < list.size(); ++i) {
            SFTriggerVolumeDefinition sFTriggerVolumeDefinition = (SFTriggerVolumeDefinition)list.get(i);
            for (int j = 0; j < sFTriggerVolumeDefinition.cqlk.size(); ++j) {
                boolean bl2;
                boolean bl3;
                SFTriggerVolumeAction sFTriggerVolumeAction = (SFTriggerVolumeAction)sFTriggerVolumeDefinition.cqlk.get(j);
                if (sFTriggerVolumeAction.cqkn != SFTriggerVolumeAction.Types.MOVE_OBJECT || sFTriggerVolumeAction.cqkr == null) continue;
                boolean bl4 = bl3 = sFTriggerVolumeAction.cqkw >= 0 && this.aaa(sFTriggerVolumeAction);
                boolean bl5 = this.chgi.contains(sFTriggerVolumeAction) ? sFTriggerVolumeAction.cqkw < 0 || bl3 : (bl2 = bl3);
                if (!bl2) {
                    this.chgi.remove(sFTriggerVolumeAction);
                }
                boolean bl6 = this.chgj.contains(sFTriggerVolumeAction);
                if (bl2 && (!bl6 || bl)) {
                    if (!this.aaa(sFTriggerVolumeAction, true, 0.0f)) continue;
                    this.chgj.add(sFTriggerVolumeAction);
                    continue;
                }
                if (bl2 || !bl6 || !this.aaa(sFTriggerVolumeAction, false, 0.0f)) continue;
                this.chgj.remove(sFTriggerVolumeAction);
            }
        }
    }

    private boolean aaa(SFTriggerVolumeAction sFTriggerVolumeAction) {
        if (this.dti.eva(sFTriggerVolumeAction.cqkw)) {
            return true;
        }
        int n = this.dti.euz(sFTriggerVolumeAction.cqkw);
        return n >= 0 && n >= sFTriggerVolumeAction.cqkx;
    }

    private boolean aaa(SFTriggerVolumeAction sFTriggerVolumeAction, boolean bl, float f) {
        SFGUID sFGUID = this.vdy();
        if (sFGUID == null || sFTriggerVolumeAction.cqkr == null) {
            return false;
        }
        SFVector3 sFVector3 = bl ? new SFVector3(sFTriggerVolumeAction.cqkr.x + sFTriggerVolumeAction.Offset.x, sFTriggerVolumeAction.cqkr.y + sFTriggerVolumeAction.Offset.y, sFTriggerVolumeAction.cqkr.z + sFTriggerVolumeAction.Offset.z) : new SFVector3(sFTriggerVolumeAction.cqkr);
        SFGUID sFGUID2 = net.aal((SFGUID)net.cxhx, (int)sFGUID.getNodeID(), (int)sFGUID.getObjectSpaceGUID());
        gdl gdl2 = (gdl)this.MessageDelegator.aap(1038, this.getGUID(), sFGUID2);
        gdl2.StartTime = this.MessageDelegator.fcs().TotalTime;
        gdl2.Duration = f;
        gdl2.StartPosition = new SFVector3(sFTriggerVolumeAction.cqkr);
        gdl2.pqb = new SFVector3(sFVector3);
        gdl2.EndPosition = sFVector3;
        gdl2.aivs = new nir(0.0f, 0.0f, 0.0f, 1.0f);
        gdl2.aivt = new nir(0.0f, 0.0f, 0.0f, 1.0f);
        this.MessageDelegator.abd((SFMessageBase)gdl2);
        return true;
    }

    private SFGUID vdy() {
        if (this.dsa == null || this.dsa.hbg() == null) {
            return null;
        }
        return this.dsa.hbg().ity();
    }

    private void aaa(SFSpecialEffectConfig sFSpecialEffectConfig, SFGUID sFGUID, SFGUID sFGUID2) {
        SFGUID sFGUID3 = net.aal((SFGUID)net.bpfw, (int)sFGUID2.getNodeID(), (int)sFGUID2.getObjectSpaceGUID());
        gsl gsl2 = (gsl)this.MessageDelegator.aap(13062, this.getGUID(), sFGUID3);
        gsl2.ajth = sFSpecialEffectConfig;
        gsl2.hjp = sFGUID;
        this.MessageDelegator.abd((SFMessageBase)gsl2);
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        if (this.auz() != null && this.auz() != net.boys && sFGUID != null && sFGUID != net.boys && !this.auz().equals((Object)sFGUID)) {
            fcl fcl2 = (fcl)this.MessageDelegator.aap(13886, this.getGUID(), this.auz());
            fcl2.avf(true);
            fcl2.nhn = this.due;
            fcl2.esz = sFGUID;
            this.MessageDelegator.abd((SFMessageBase)fcl2);
            this.dud.put(this.due, new nlc((Object)sFGUID, (Object)sFGUID2, (Object)n));
            ++this.due;
        }
    }

    private void aaa(fcm fcm2) {
        int n = fcm2.nhn;
        nlc nlc2 = (nlc)this.dud.get(n);
        if (nlc2 == null) {
            assert (false) : "Can Not Happen";
            return;
        }
        SFGUID sFGUID = (SFGUID)nlc2.bszv;
        SFGUID sFGUID2 = (SFGUID)nlc2.bszw;
        int n2 = (Integer)nlc2.bszx;
        if (fcm2.agrp != SFClanPoliticsTypes.ENEMY.ordinal()) {
            ezy ezy2 = (ezy)this.MessageDelegator.aap(13897, this.getGUID(), this.auz());
            ezy2.abpj = sFGUID2;
            ezy2.acom = true;
            ezy2.blt(n);
            this.MessageDelegator.abd((SFMessageBase)ezy2);
            return;
        }
        this.dud.remove(n);
        this.aaa(n2, sFGUID2, sFGUID);
    }

    private void aaa(ezz ezz2) {
        int n = ezz2.hqo();
        nlc nlc2 = (nlc)this.dud.remove(n);
        if (nlc2 == null) {
            assert (false) : "Can Not Happen";
            return;
        }
        SFGUID sFGUID = (SFGUID)nlc2.bszv;
        SFGUID sFGUID2 = (SFGUID)nlc2.bszw;
        int n2 = (Integer)nlc2.bszx;
        if (!ezz2.agnl) {
            return;
        }
        this.aaa(n2, sFGUID2, sFGUID);
    }

    private void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        int n2 = SFDarkfallConfig.abkw;
        int n3 = SFDarkfallConfig.abkx;
        String string = "'" + String.valueOf(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis())) + "'";
        long l = this.auz().getGUID();
        int n4 = this.getGUID().getObjectSpaceGUID();
        long l2 = sFGUID2.getGUID();
        int n5 = sFGUID.getObjectSpaceGUID();
        Object object = "";
        object = n == 0 ? "call updateClanMemberKillTables (" + n2 + "," + n3 + "," + string + "," + l + "," + n4 + "," + l2 + "," + n5 + ")" : "call updateClanMemberGankTables (" + n2 + "," + n3 + "," + string + "," + l + "," + n4 + "," + l2 + "," + n5 + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh((String)object);
        this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, int n, int n2) {
        this.aaa(SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_REVIVE.ordinal(), sFGUID, sFGUID2, sFGUID3, n, n2, sFVector3);
        this.aaa(false, sFGUID, sFGUID2, sFVector3, n, n2);
    }

    private void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n2, int n3, SFVector3 sFVector3) {
        int n4;
        if (sFVector3 == null) {
            nhv.acv((String)"SFPersistentSessionObject", (String)"sendAlignmentCheckMessage: eventPosition is null");
            n4 = SFGamelogicInfo.TileRating.LAWLESS.ordinal();
        } else {
            n4 = SFGamelogicInfo.ajq((SFVector3)sFVector3).ordinal();
        }
        int n5 = SFDarkfallConstants.aar((int)n3);
        if (n5 == 0) {
            return;
        }
        ema ema2 = (ema)this.MessageDelegator.aap(23297, this.GUID, net.bpcj);
        ema2.afoc = n;
        ema2.afoe = this.GUID;
        ema2.afof = this.dtl.auz();
        if (this.dsq.bdd()) {
            ema2.afog = this.dsq.bdc().GUID;
        }
        ema2.afoh = this.dsr.aqf();
        ema2.afoi = this.drn;
        ema2.afod = this.awb();
        ema2.afny = sFGUID;
        ema2.anr = sFGUID2;
        ema2.ann = sFGUID3;
        ema2.ant = n2;
        ema2.afoj = n5;
        ema2.afnz = n4;
        this.MessageDelegator.abd((SFMessageBase)ema2);
    }

    public String avw() {
        return this.dqz;
    }

    public nlg avx() {
        return new nmc(this.avw());
    }

    public void acw(String string) {
        if (SFGamelogicServerStatus.atr().ats() && !this.dqz.equals(string)) {
            this.dqj.acw(string);
        }
        this.dqz = string;
        if (this.Initialized && this.dsa != null) {
            this.azr();
        }
    }

    public String avy() {
        return this.dra;
    }

    public nlg avz() {
        return new nmc(this.avy());
    }

    public nlg awa() {
        return new nmc(this.avw() + " " + this.avy());
    }

    public void acx(String string) {
        if (SFGamelogicServerStatus.atr().ats() && !this.dra.equals(string)) {
            this.dqj.acx(string);
        }
        this.dra = string;
        if (this.Initialized && this.dsa != null) {
            this.azr();
        }
    }

    public final String awb() {
        return (this.dqz + " " + this.dra).trim();
    }

    public String awc() {
        return this.dtl.awc();
    }

    public void acy(String string) {
        if (string != null && !string.isEmpty()) {
            this.dtl.acy(string);
            this.dqj.bln(string);
        }
    }

    public int awd() {
        return this.drc;
    }

    public void agd(int n) {
        if (this.drc == n) {
            return;
        }
        if (this.dsz.chj(n) == 2) {
            return;
        }
        int n2 = this.dsz.ath("saint");
        int n3 = this.dsz.ath("villain");
        if (n2 != 0 && n == n2 && this.aqf() != 1000) {
            this.aae((Integer)n);
            return;
        }
        if (n3 != 0 && n == n3 && this.aqf() != -1000) {
            this.aae((Integer)n);
            return;
        }
        this.drc = n;
        if (this.Initialized && this.dsa != null) {
            this.azp();
        }
    }

    public boolean awe() {
        afx afx2 = this.axp().adi(4099);
        return afx2 == null || afx2.aop() < 20;
    }

    public boolean awf() {
        afx afx2 = this.axp().adi(4099);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(4099);
            afx2.aaa((afo)this.axp());
        }
        if (afx2.aop() >= 20) {
            return false;
        }
        afx2.aet(afx2.aop() + 1);
        return true;
    }

    public long awg() {
        return this.drh;
    }

    public void aaa(long l) {
        this.dqj.aaa(l);
        this.drh = l;
    }

    public long awh() {
        return this.dri;
    }

    public void aab(long l) {
        this.dqj.abv(l);
        this.dri = l;
    }

    public long awi() {
        return this.drj;
    }

    public void aac(long l) {
        this.dqj.abw(l);
        this.drj = l;
    }

    public int awj() {
        return this.drk;
    }

    public void age(int n) {
        this.drk = n;
    }

    public void awk() {
        if (this.drk < 4) {
            afx afx2;
            this.age(this.drk + 1);
            if (this.axp() != null && (afx2 = this.axp().adi(4101)) != null) {
                afx2.aet(this.drk);
            }
        }
        this.aac(System.currentTimeMillis());
    }

    public double awl() {
        if (this.dvx != null && this.MessageDelegator != null && this.axp() != null && this.axp().ans() != null && this.axp().ans().abs(this.dvx) != null) {
            double d;
            double d2 = this.MessageDelegator.fcs().TotalTime;
            agd agd2 = this.axp().ans().abs(this.dvx);
            if (agd2 != null && (d = agd2.StartTime + agd2.cyv.cil() - d2) >= 0.0) {
                return d;
            }
        }
        return 0.0;
    }

    public double vfi() {
        if (this.chub == null) {
            return 0.0;
        }
        return this.chub.xed();
    }

    public void aaa(bxc bxc2) {
        this.dvy = bxc2;
    }

    public void aaa(Boolean bl) {
        this.dvu = bl;
    }

    public void acy(boolean bl) {
        double d;
        azy azy2;
        float f;
        if (this.cdeb != null) {
            this.cdeb.vlx();
        }
        double d2 = this.MessageDelegator.fcs().TotalTime;
        float f2 = f = bl ? 60.0f : 30.0f;
        if (this.dvx != null && (azy2 = this.axp().ans().abs(this.dvx)) != null && (d = azy2.StartTime + azy2.cyv.cil() - d2) > (double)f) {
            return;
        }
        azy2 = new azy();
        azy2.aiu(this.getMessageDelegator().kbu());
        azy2.abc((double)f);
        azy2.aou(1);
        azy2.aov(0);
        azy2.aow(0);
        azy2.aiv(this.dsa.getGUID());
        azy2.aox(this.dsa.getResourceType());
        azy2.aoy(0);
        azy2.aoz(bsb.mqr);
        azy2.apa(1);
        azy2.aot(4102);
        azy2.afl(true);
        this.dvx = azy2.cik();
        this.axp().aaa((azx)azy2);
    }

    public void awm() {
        if (this.dvx == null) {
            return;
        }
        if (this.axp() == null) {
            return;
        }
        this.axp().abh(this.dvx);
        this.dvx = null;
    }

    public void awn() {
        if (this.MessageDelegator != null) {
            this.dvz = this.MessageDelegator.fcs().TotalTime + 600.0;
        }
    }

    public void awo() {
        if (this.MessageDelegator != null) {
            this.dwa = this.MessageDelegator.fcs().TotalTime + 1800.0;
        }
    }

    public long awp() {
        return this.drg;
    }

    public void aad(long l) {
        this.dqj.aad(l);
        this.drg = l;
    }

    public boolean agf(int n) {
        return this.axp().acr(n);
    }

    public boolean acv(int n) {
        return this.axp().acv(n);
    }

    public int awq() {
        return this.drd;
    }

    public void agg(int n) {
        if (this.drd == n) {
            return;
        }
        if (this.dsz.chj(n) == 1) {
            return;
        }
        this.drd = n;
        if (this.Initialized && this.dsa != null) {
            this.azp();
        }
    }

    public int[] awr() {
        int[] nArray = new int[this.dre.size()];
        for (int i = 0; i < this.dre.size(); ++i) {
            nArray[i] = (Integer)this.dre.get(i);
        }
        return nArray;
    }

    public void aab(int[] nArray) {
        for (int n : nArray) {
            this.dre.add(n);
        }
    }

    public boolean aaa(Integer n, String string) {
        if (this.dre.contains(n)) {
            return false;
        }
        this.dre.add(n);
        this.aac(SFChatConstants.ChatNotificationType.NOTIFICATION_TITLE_ADDED, new nlg[]{new nmc(string)});
        this.azq();
        return true;
    }

    public void aae(Integer n) {
        if (this.dre.remove(n)) {
            this.azq();
        }
    }

    public String aws() {
        return this.drl;
    }

    public void acz(String string) {
        this.drl = string;
    }

    public String awt() {
        return this.drb;
    }

    public void ada(String string) {
        this.drb = string;
    }

    public SFGUID aek() {
        if (this.dsa == null) {
            return null;
        }
        return this.dsa.getGUID();
    }

    public boolean awu() {
        return this.dqq.aro();
    }

    public boolean awv() {
        return this.dqq.arq();
    }

    public boolean aww() {
        return this.dqq.arp();
    }

    public SFCharacterConnectionManager.States awx() {
        return this.dqq.arn();
    }

    public boolean awy() {
        return this.dvl;
    }

    private void awz() {
        assert (this.axr() != null);
        this.axg();
        this.axf();
        if (this.awu()) {
            SFGUID sFGUID;
            this.dth = this.MessageDelegator.fcs().TotalTime;
            this.dtk.bjs();
            this.dtn.bjs();
            this.duy = this.MessageDelegator.kbz().getTimeInMillis();
            this.axa();
            if (this.dtv != null) {
                this.dtv.bjs();
            }
            if (this.dsx != null && this.dtf) {
                this.dsx.bko();
            }
            if (this.dsm != null && this.dtf) {
                this.dsm.bko();
            }
            this.uld();
            this.dsk.vzz();
            this.avq();
            this.dvl = true;
            this.vhz();
            int n = this.dti.buo();
            if (n != -1) {
                this.dti.ajt(-1);
                this.dti.aaf(n, true);
            }
            gyh gyh2 = (gyh)this.MessageDelegator.aap(11098, this.GUID, net.bozl);
            gyh2.dbz = this.GUID;
            gyh2.NodeID = this.axt();
            gyh2.agoz = 1;
            this.MessageDelegator.abd((SFMessageBase)gyh2);
            gyh gyh3 = (gyh)this.MessageDelegator.aap(11098, this.getGUID(), net.bpgu);
            gyh3.dbz = this.getGUID();
            gyh3.NodeID = this.axt();
            gyh3.agoz = 1;
            this.MessageDelegator.abd((SFMessageBase)gyh3);
            if (nju.cjmg) {
                sFGUID = (gyh)this.MessageDelegator.aap(11098, this.getGUID(), net.cjqd);
                sFGUID.dbz = this.getGUID();
                sFGUID.NodeID = this.axt();
                sFGUID.agoz = 1;
                this.MessageDelegator.abc((SFMessageBase)sFGUID);
            }
            sFGUID = this.auz();
            eps eps2 = (eps)this.MessageDelegator.aap(21514, this.getGUID(), net.bozk);
            eps2.dfe = this.getGUID().getObjectSpaceGUID();
            eps2.esz = sFGUID;
            if (sFGUID != null && sFGUID != SFGUID.RESERVED_GUID) {
                eps2.jph = this.ayj().toBoardMetaAccessLevel().ordinal();
            }
            eps2.FirstName = this.avw();
            eps2.LastName = this.avy();
            eps2.Race = this.axu();
            eps2.Gender = this.axw();
            eps2.dfh = this.azw();
            this.MessageDelegator.abd((SFMessageBase)eps2);
            this.azo();
            this.azm();
            this.dsz.xrh();
            String string = "SELECT AlignmentResetAllowed FROM darkfall.login_characters WHERE CharacterID = " + this.GUID.getObjectSpaceGUID();
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string);
            mam2.dmf(1);
            this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
        } else {
            gyh gyh4;
            this.dth = 0.0;
            this.axb();
            gyh gyh5 = (gyh)this.MessageDelegator.aap(11098, this.getGUID(), net.bpgu);
            gyh5.dbz = this.getGUID();
            gyh5.NodeID = this.axt();
            gyh5.agoz = 2;
            this.MessageDelegator.abd((SFMessageBase)gyh5);
            if (nju.cjmg) {
                gyh4 = (gyh)this.MessageDelegator.aap(11098, this.getGUID(), net.cjqd);
                gyh4.dbz = this.getGUID();
                gyh4.NodeID = this.axt();
                gyh4.agoz = 2;
                this.MessageDelegator.abc((SFMessageBase)gyh4);
            }
            gyh4 = (gyh)this.MessageDelegator.aap(11098, this.GUID, net.bozl);
            gyh4.dbz = this.GUID;
            gyh4.NodeID = this.axt();
            gyh4.agoz = 2;
            this.MessageDelegator.abd((SFMessageBase)gyh4);
            if (this.dtv != null) {
                this.dtv.bjr();
            }
            this.dvl = false;
            this.bbgi = false;
            this.bbgj = null;
            this.cdow = null;
            this.cgkv = 0L;
            this.chku = "";
            this.cglg.clear();
            String string = "UPDATE darkfall.login_characters SET AlignmentResetAllowed = 0 WHERE CharacterID = " + this.GUID.getObjectSpaceGUID();
            mam mam3 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam3.blg("Darkfall");
            mam3.blh(string);
            mam3.dmf(1);
            this.MessageDelegator.aab((SFMiddlewareMessage)mam3);
        }
        this.dtl.bce();
        this.dtc.bce();
        this.dtd.bce();
        this.dsw.ado(this.awu());
        if (this.dsu != null) {
            this.dsu.adk(this.awu());
        }
    }

    private void axa() {
        if (this.aol <= 0) {
            return;
        }
        this.dva = this.MessageDelegator.kbz().getTimeInMillis();
        this.dvb = new nkj(this.MessageDelegator.fcs().TotalTime, 300.0);
        String string = "SELECT total_seconds FROM account_playtime WHERE account_id = " + this.aol;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(4);
        this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
    }

    private void axb() {
        this.axc();
        this.dvb = null;
    }

    private void axc() {
        if (this.aol <= 0 || this.dva == 0L) {
            return;
        }
        long l = this.MessageDelegator.kbz().getTimeInMillis();
        long l2 = (l - this.dva) / 1000L;
        this.dva = l;
        if (l2 <= 0L) {
            return;
        }
        if (this.duz >= 0L) {
            this.duz += l2;
        }
        String string = "INSERT INTO account_playtime (account_id, total_seconds, last_updated) VALUES (" + this.aol + ", " + l2 + ", NOW()) ON DUPLICATE KEY UPDATE total_seconds = total_seconds + VALUES(total_seconds), last_updated = NOW()";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(5);
        this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
    }

    private void aai(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            if (noo2 != null) {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleAccountPlaytimeLoadResult() error code: " + noo2.lrj()));
            }
            return;
        }
        this.duz = noo2.sql() != null && noo2.sql().length > 0 && noo2.sql()[0].sqn() != null && noo2.sql()[0].sqn().length > 0 && noo2.sql()[0].sqn()[0] instanceof non ? ((non)noo2.sql()[0].sqn()[0]).sqj() : 0L;
    }

    public long axd() {
        long l;
        long l2 = l = this.duz < 0L ? 0L : this.duz;
        if (this.dva == 0L) {
            return l;
        }
        long l3 = (this.MessageDelegator.kbz().getTimeInMillis() - this.dva) / 1000L;
        if (l3 < 0L) {
            l3 = 0L;
        }
        return l + l3;
    }

    private void aaj(man man2) {
        Integer n;
        noo noo2 = man2.qrc();
        if (noo2.lrj() != 0) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleAlignmentResetSqlResult() error code: " + noo2.lrj()));
            return;
        }
        if (noo2.sql().length > 0 && (n = Integer.valueOf(((nom)noo2.sql()[0].sqn()[0]).getValue())) > 0) {
            if (this.axp() != null && this.aqf() < 0) {
                this.axp().aab(1301, true);
            }
            return;
        }
        if (this.axp() != null) {
            this.axp().aab(1301, false);
        }
    }

    public boolean axe() {
        if (ami.ezo && this.dtv != null && this.dtv.bkw() && this.dtv.bku() <= 79200.0) {
            return true;
        }
        return true;
    }

    private void axf() {
        if (!SFDarkfallConfig.sal()) {
            return;
        }
        int n = this.getGUID().getObjectSpaceGUID();
        int n2 = this.awu() ? SFDarkfallConfig.bpjq : SFDarkfallConfig.bpjs;
        String string = "'" + String.valueOf(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis())) + "'";
        String string2 = "Insert INTO login_character_state (`GameID` , `WorldID` , `CharacterID` , `State` , `Time_Change_State` ) VALUES ('" + SFDarkfallConfig.abkw + "', '" + SFDarkfallConfig.abkx + "','" + n + "', '" + n2 + "'," + string + ") On Duplicate Key Update State=" + n2 + ",Time_Change_State=" + string;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, net.bovo);
        mam2.blg("Darkfall");
        mam2.dmf(this.dsh);
        mam2.blh(string2);
        this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
        if (this.awu()) {
            mam2 = (mam)this.MessageDelegator.aaq(259, SFGUID.RESERVED_GUID, net.bovo);
            mam2.blg("Darkfall");
            mam2.dmf(0);
            mam2.blh("call characterLoggedIn(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + n + ")");
            this.MessageDelegator.aab((SFMiddlewareMessage)mam2);
        }
    }

    private void axg() {
        this.dup = SFDarkfallConfig.ajp((SFVector3)this.axr());
        int n = this.awu() ? 0 : 1;
        flp flp2 = (flp)this.MessageDelegator.aap(1801, this.GUID, net.bpfe);
        flp2.cnz(n);
        flp2.axh(this.axt());
        flp2.axr(this.dup);
        this.MessageDelegator.abd((SFMessageBase)flp2);
        if (!this.awu()) {
            this.dsq.bdf();
        }
        if (this.awu()) {
            this.avk();
            this.avj();
        }
    }

    public int axh() {
        return this.drm;
    }

    public void agh(int n) {
        this.drm = n;
    }

    public void agi(int n) {
        this.drm += n;
    }

    public cux axi() {
        return this.dsa;
    }

    public cea axj() {
        if (this.axi() == null) {
            return null;
        }
        if (this.axi().hgs() == null) {
            return null;
        }
        if (this.axi().hgs().bet() == null) {
            return null;
        }
        if (this.axi().hgs().bet().hag() == null) {
            return null;
        }
        if (this.axi().hgs().bet().hag().fgb() == null) {
            return null;
        }
        return this.axi().hgs().bet().hag().fgb().fmk();
    }

    public int axk() {
        if (this.axi() == null) {
            return 0;
        }
        if (this.axi().haj() == null) {
            return 0;
        }
        return this.axi().haj().axk();
    }

    public boolean axl() {
        if (this.axi() == null) {
            return false;
        }
        if (this.axi().haj() == null) {
            return false;
        }
        int n = this.axi().haj().fpl();
        return n >= 10;
    }

    public dio axm() {
        return this.dsk;
    }

    public djf axn() {
        if (this.axi() == null) {
            return null;
        }
        return this.axi().hbg();
    }

    public Map axo() {
        if (this.axi() == null) {
            return null;
        }
        if (this.axi().hbg() == null) {
            return null;
        }
        return this.axi().hbg().itf();
    }

    public Map anq() {
        if (this.axi() == null) {
            return null;
        }
        if (this.axi().gvz() == null) {
            return null;
        }
        return this.axi().gvz().anq();
    }

    public afq axp() {
        if (this.axi() == null) {
            return null;
        }
        return this.axi().gvz();
    }

    public void aaa(cux cux2) {
        assert (cux2 != null) : "PlayerObject is null";
        assert (this.dsa == null) : "CharacterObject is not null!. Old GUID = " + String.valueOf(this.dsa.getGUID()) + ", New GUID= " + String.valueOf(cux2.getGUID());
        this.dsa = cux2;
        if (this.dtl != null) {
            this.dtl.btk();
        }
        if (this.dtc != null) {
            this.dtc.bzs();
        }
        if (this.dsr != null) {
            this.dsr.are();
        }
    }

    public void axq() {
        ++this.dus;
        if (this.dsa == null) assert (false) : "CharacterObject is null for PSO " + String.valueOf(this.GUID) + ". Wtf";
        this.dsa.gvx().aam(1136, this.drq.ordinal());
        this.dsr.aab(SFDarkfallConstants.PvpFlag.getFlag((int)this.ayu()));
        cdx cdx2 = (cdx)this.dsa.hag().fgb();
        if (this.dse == null) {
            cdx2.bce(1);
        } else {
            cdx2.bce(this.dse.bjbh);
        }
        this.duo = new nkj(this.MessageDelegator.fcs().TotalTime, (double)this.duq);
        if (!this.dqq.arq()) {
            this.avp();
            return;
        }
        this.dqq.art();
        jib.aaa((aiq)this, (boolean)true);
        if (SFDarkfallConfig.sah()) {
            for (dhf dhf2 : this.dsa.had().itf().values()) {
                dhf2.aku(ddt.tyl);
            }
            this.MessageDelegator.aaa((SFObject)this.dsa);
            this.awz();
            this.azg();
            this.dsv.aai(this.dse);
            return;
        }
        if (this.dse == null) {
            this.avp();
            return;
        }
        ((cpx)this.dsa.hcb()).aaj(this.dse.gsy);
        ((cpx)this.dsa.hcb()).aai(this.dse.gsx);
        this.dsv.aac(this.dse);
        this.MessageDelegator.aaa((SFObject)this.dsa);
        this.dsa.gvx().aam(1296, this.dsr.aqf());
        this.chub.vjp();
        if (this.cgkj != null) {
            this.cgkj.vjp();
        }
        this.dsv.aai(this.dse);
        this.awz();
        this.dsv.aad(this.dse);
        this.azg();
        this.dse = null;
        this.bac();
        if (this.dsf != null && this.dsf.bjde != null) {
            for (mci mci2 : this.dsf.bjde) {
                this.dsa.hbg().aad(mci2.SkillType, mci2.bjdd);
            }
        }
        this.dsf = null;
    }

    public SFVector3 axr() {
        return this.aaq((boolean[])null);
    }

    public SFVector3 wgs() {
        boolean[] blArray = new boolean[1];
        SFVector3 sFVector3 = this.aaq(blArray);
        if (blArray[0]) {
            return rdm.aml((SFVector3)sFVector3);
        }
        return sFVector3;
    }

    private SFVector3 aaq(boolean[] blArray) {
        if (nju.cjmg) {
            SFVector3 sFVector3 = this.vkq();
            if (sFVector3 != null) {
                aiq.aab(blArray, false);
                return sFVector3;
            }
            aiq.aab(blArray, true);
            return new SFVector3(nju.cjmu, nju.cjmv, nju.cjmw);
        }
        switch (air.dwf[this.dvp.ordinal()]) {
            case 1: {
                if (this.dtn == null || !this.dtn.bji()) break;
                aiq.aab(blArray, false);
                return this.dtn.bjl();
            }
            case 2: {
                if (this.dtk.bvp() != null) {
                    aiq.aab(blArray, true);
                    return this.dtk.bvp();
                }
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"getRespawnPosition() Nearest Position was selected but is NULL!");
            }
        }
        SFVector3 sFVector3 = this.dtk.bwc() ? this.dtk.bvz() : null;
        SFVector3 sFVector32 = this.dtk.bvy();
        if (sFVector3 != null && sFVector32 != null && rep.alh((SFVector3)sFVector3) && !rep.alh((SFVector3)sFVector32)) {
            aiq.aab(blArray, true);
            return sFVector32;
        }
        aiq.aab(blArray, !this.dtk.bwc() && this.dtk.bvy() != null);
        return this.dtk.bwd();
    }

    private SFVector3 vkq() {
        if (!nju.cjvd || this.dtk == null) {
            return null;
        }
        if (!this.dtk.bwc()) {
            return null;
        }
        SFVector3 sFVector3 = this.dtk.bvz();
        if (sFVector3 == null || sFVector3.x == 0.0f && sFVector3.y == 0.0f && sFVector3.z == 0.0f) {
            return null;
        }
        String string = SFGamelogicInfo.ajs((SFVector3)sFVector3);
        if (string == null) {
            return null;
        }
        String string2 = SFGamelogicInfo.ajs((SFVector3)new SFVector3(nju.cjmu, nju.cjmv, nju.cjmw));
        if (string.equalsIgnoreCase(string2)) {
            return sFVector3;
        }
        return SFDarkfallConstants.ayl((String)string) && SFDarkfallConstants.ayl((String)string2) ? sFVector3 : null;
    }

    private static void aab(boolean[] blArray, boolean bl) {
        if (blArray != null) {
            blArray[0] = bl;
        }
    }

    public boolean alr(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        if (sFVector3.x == 0.0f && sFVector3.y == 0.0f && sFVector3.z == 0.0f) {
            return false;
        }
        if (this.dtk == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("applyInstanceReturnPosition() no spawn persistence info for " + String.valueOf(this.GUID) + " - cannot place the returning character."));
            return false;
        }
        this.dtk.abg(sFVector3);
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("applyInstanceReturnPosition() " + String.valueOf(this.GUID) + " returns from an instance - camp moved to " + String.valueOf(sFVector3) + " so the login lands there."));
        return true;
    }

    private void aaa(boolean bl, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n, int n2) {
        gto gto2 = (gto)this.MessageDelegator.aap(3588, this.getGUID(), net.bpgk);
        gto2.ajvt = bl;
        gto2.agej = this.GUID;
        gto2.ajvu = this.avy();
        gto2.ajvv = this.avw();
        gto2.ajvw = this.dtl.auz();
        gto2.ajvx = this.dtl.awc();
        gto2.ajvy = this.dsr.aqf();
        gto2.hjl = this.drp;
        gto2.nsy = sFGUID;
        gto2.aayw = sFGUID2;
        gto2.TargetPosition = sFVector3;
        gto2.agmm = n;
        gto2.TargetResourceType = n2;
        this.MessageDelegator.abd((SFMessageBase)gto2);
    }

    private void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n2, int n3) {
        gtt gtt2 = (gtt)this.MessageDelegator.aap(3590, this.getGUID(), net.bpgk);
        gtt2.ajwf = this.GUID;
        gtt2.afof = this.dtl.auz();
        gtt2.ajwi = this.dtl.awc();
        gtt2.ajwa = this.drp;
        gtt2.ajwg = this.avy();
        gtt2.ajwh = this.avw();
        gtt2.ajvz = n;
        gtt2.afny = sFGUID;
        gtt2.anr = sFGUID2;
        gtt2.ajvo = sFVector3;
        gtt2.anq = n3;
        this.MessageDelegator.abd((SFMessageBase)gtt2);
    }

    public void aaa(ceo[] ceoArray, List list, SFVector3 sFVector3, HashMap hashMap) {
        int n;
        int n2;
        ArrayList arrayList = ner.rzj();
        if (ceoArray != null) {
            n2 = ceoArray.length;
            for (n = 0; n < n2; ++n) {
                this.aaa(ceoArray[n], hashMap, arrayList);
            }
        }
        if (list != null) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                cdi cdi2 = (cdi)list.get(n);
                if (cdi2 == null) continue;
                arrayList.add(this.aaa(cdi2, hashMap));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        gtl gtl2 = (gtl)this.MessageDelegator.aap(3606, this.getGUID(), net.bpgk);
        gtl2.afny = this.GUID;
        gtl2.anr = this.dtl.auz();
        gtl2.ajvn = this.dtl.awc();
        gtl2.anq = this.drp;
        gtl2.ajvo = sFVector3;
        gtl2.ajvp = arrayList.toArray(new gsy[arrayList.size()]);
        this.MessageDelegator.abd((SFMessageBase)gtl2);
    }

    private void aaa(ceo ceo2, HashMap hashMap, List list) {
        ceo[] ceoArray;
        if (ceo2 == null || ceo2.orf == null) {
            return;
        }
        if (ceo2.orf instanceof cdi) {
            list.add(this.aaa((cdi)ceo2.orf, hashMap));
        }
        if (ceo2 instanceof ccp && (ceoArray = ((ccp)ceo2).ogr) != null) {
            int n = ceoArray.length;
            for (int i = 0; i < n; ++i) {
                this.aaa(ceoArray[i], hashMap, list);
            }
        }
    }

    private gsy aaa(cdi cdi2, HashMap hashMap) {
        String string;
        gsy gsy2 = new gsy();
        gsy2.ResourceType = cdi2.getResourceType();
        gsy2.gjm = cdi2.byd();
        if (cdi2.acw(1232)) {
            gsy2.ajtw = (int)cdi2.adf(1232);
        }
        if (cdi2.acw(1234)) {
            gsy2.ajtx = (int)cdi2.adf(1234);
        }
        if (cdi2.acw(1088)) {
            gsy2.ajty = cdi2.adj(1088);
        }
        if (cdi2.acw(12608)) {
            gsy2.hij = cdi2.fnm();
        }
        if (cdi2.acw(1360) && (string = cdi2.adm(1360)) != null) {
            gsy2.ont = string;
        }
        String string2 = string = hashMap != null ? (Integer)hashMap.get(cdi2.getGUID()) : null;
        if (string != null) {
            gsy2.ajtz = true;
            gsy2.ajua = (Integer)((Object)string);
        } else {
            gsy2.ajtz = false;
            gsy2.ajua = -1;
        }
        String string3 = cdi2.fnv();
        if (string3 != null && string3.length() > 0) {
            gsy2.ajub = string3;
        }
        gsy2.ajuc = this.aaa(cdi2);
        return gsy2;
    }

    private gsx[] aaa(cdi cdi2) {
        List list = cdi2.fof();
        if (list == null || list.isEmpty()) {
            return new gsx[0];
        }
        ArrayList arrayList = ner.rzj();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            aft aft2;
            afm afm2 = (afm)list.get(i);
            if (!(afm2 instanceof aft) || (aft2 = (aft)afm2).aoc() <= 0) continue;
            gsx gsx2 = new gsx();
            gsx2.ajtv = aft2.getType();
            gsx2.EnchantmentType = aft2.aoc();
            gsx2.cxh = aft2.aog();
            arrayList.add(gsx2);
        }
        return arrayList.toArray(new gsx[arrayList.size()]);
    }

    private void aaa(SFGUID sFGUID, int n, int n2, SFVector3 sFVector3) {
        gts gts2 = (gts)this.MessageDelegator.aap(3591, this.getGUID(), net.bpgk);
        gts2.afoe = sFGUID;
        gts2.ajvz = n;
        gts2.ajwa = n2;
        gts2.ajwb = sFVector3;
        gts2.anr = this.dtl.auz();
        gts2.ajvn = this.dtl.awc();
        gts2.afny = this.GUID;
        gts2.ajwd = this.avy();
        gts2.ajwe = this.avw();
        gts2.ajwc = this.dsa != null && this.dsa.gdz() != null && this.dsa.gdz().getGUID() != null ? this.dsa.gdz().getGUID() : this.GUID;
        gts2.anq = this.drp;
        this.MessageDelegator.abd((SFMessageBase)gts2);
    }

    public int axs() {
        return this.drp;
    }

    public void agj(int n) {
        if (SFGamelogicServerStatus.atr().ats() && this.drp != n) {
            this.dqj.agj(n);
        }
        this.drp = n;
    }

    public int axt() {
        return this.dcl;
    }

    public void agk(int n) {
        this.dcl = n;
    }

    public SFGUID ask() {
        return this.dgi;
    }

    public int axu() {
        return this.drn;
    }

    public void agl(int n) {
        this.drn = n;
        this.dtc.bzt();
    }

    public SFVector3 axv() {
        switch (this.drn) {
            case 1: {
                return new SFVector3(-2546.8623, 221.30667, -6982.0);
            }
            case 2: {
                return new SFVector3(4776.5083, 233.04018, -2635.5405);
            }
            case 3: {
                return new SFVector3(4776.5083, 233.04018, -2635.5405);
            }
            case 4: {
                return new SFVector3(5950.9365, 222.97456, 3636.0273);
            }
            case 5: {
                return new SFVector3(4776.5083, 233.04018, -2635.5405);
            }
            case 6: {
                return new SFVector3(5950.9365, 222.97456, 3636.0273);
            }
        }
        return null;
    }

    public int axw() {
        return this.dro;
    }

    public void agm(int n) {
        this.dro = n;
    }

    public void axx() {
        this.axy();
    }

    private void axy() {
        if (this.dtk != null) {
            this.dtk.bjr();
        }
        if (this.dtn != null) {
            this.dtn.bjr();
        }
        if (this.dsg.dhy != null) {
            this.dsg.dhx = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
            this.aaf(this.dsg.dhy, false);
        }
        this.dsn.bis();
        this.dti.bud();
        this.dsq.bdf();
        this.dtl.bce();
        this.dtc.bce();
        this.dtd.bce();
        if (this.cjmx != null) {
            this.cjmx.bjr();
        }
        if (this.jjr != null) {
            this.jjr.bjr();
        }
        if (this.cdeb != null) {
            this.cdeb.umv();
        }
        this.chub.wam();
        if (this.dtz != null) {
            this.dtz.wlp();
        }
        jib.aaa((aiq)this, (boolean)false);
        this.chaz = null;
        this.dqq.ars();
        this.awz();
        this.dsa = null;
        this.ada(false);
        boolean bl = false;
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.tzr);
        if (sFObject instanceof amp) {
            bl = ((amp)sFObject).euv(this.getGUID().getObjectSpaceGUID());
        }
        if (this.cjqs && nju.cjmj || bl) {
            this.reo();
        }
        geh geh2 = (geh)this.MessageDelegator.aap(26883, this.getGUID(), net.bozf);
        geh2.NodeID = 0;
        geh2.fac = null;
        geh2.dbz = this.getGUID();
        this.MessageDelegator.abc((SFMessageBase)geh2);
    }

    public ajc axz() {
        return this.dsv;
    }

    public mbe aya() {
        if (this.dsv == null) {
            return null;
        }
        mbe mbe2 = this.dsv.aaf(false, false);
        mbe2.bjbh = ((cdx)this.dsa.hag().fgb()).fpo();
        if (this.dsa != null) {
            mbe2.gsx = ((cpx)this.dsa.hcb()).gsq();
            mbe2.gsy = ((cpx)this.dsa.hcb()).gsr();
        }
        mbe2.bbgd = this.bbgd;
        return mbe2;
    }

    public void aaa(mbe mbe2) {
        this.dsk.aan(mbe2);
        this.dtb.aaa(mbe2.bjbl);
    }

    public mbe ayb() {
        return this.dsv.bdh();
    }

    public mbe acz(boolean bl) {
        if (this.dsv == null) {
            return null;
        }
        mbe mbe2 = this.dsv.aaf(bl, true);
        mbe2.bjbh = ((cdx)this.dsa.hag().fgb()).fpo();
        if (this.dsa != null) {
            mbe2.gsx = ((cpx)this.dsa.hcb()).gsq();
            mbe2.gsy = ((cpx)this.dsa.hcb()).gsr();
        }
        mbe2.bjbj = this.dsl.hgc();
        mbe2.bbgd = this.bbgd;
        return mbe2;
    }

    public mcj ayc() {
        if (this.dsa == null) {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("getSkillExtensionsForStorage() : CharacterObject for character " + String.valueOf(this.GUID) + " is null. Could not get SkillExtensions."));
            return null;
        }
        Map map = this.dsa.hbg().itr();
        mcj mcj2 = new mcj();
        if (map == null || map.isEmpty()) {
            mcj2.bjde = new mci[0];
        } else {
            mci[] mciArray = new mci[map.size()];
            int n = 0;
            for (SFSkillExtension sFSkillExtension : map.values()) {
                mci mci2 = new mci();
                mci2.SkillType = sFSkillExtension.xqv;
                mci2.bjdd = sFSkillExtension.jaa();
                mciArray[n] = mci2;
                ++n;
            }
            mcj2.bjde = mciArray;
        }
        return mcj2;
    }

    public void ayd() {
        if (this.dtk != null) {
            this.dtk.ayd();
        }
        if (!this.dvc.isEmpty()) {
            Map map = ner.rzk();
            map.putAll(this.dvc);
            for (Map.Entry entry : map.entrySet()) {
                nfw nfw2 = (nfw)entry.getKey();
                SFQuestDefinition.QuestTypes questTypes = (SFQuestDefinition.QuestTypes)nfw2.bszv;
                int n = (Integer)nfw2.bszw;
                int n2 = (Integer)nfw2.bszx;
                SFVector3 sFVector3 = (SFVector3)nfw2.bszy;
                List list = (List)entry.getValue();
                switch (air.dwe[questTypes.ordinal()]) {
                    case 3: {
                        this.aaa(list, n, sFVector3, questTypes, n2);
                        break;
                    }
                    case 4: {
                        this.aaa(list, n, sFVector3, questTypes, n2);
                        break;
                    }
                    case 2: {
                        this.aaa(list, n, sFVector3, questTypes, n2);
                        break;
                    }
                    case 1: {
                        this.aaa(list, n, sFVector3, questTypes, n2);
                        break;
                    }
                }
            }
            this.dvc.clear();
        }
        if (!this.dvr && this.dtr != null) {
            this.dtr.byb();
            this.dvr = true;
        }
    }

    public void aaa(boolean bl, SFGUID sFGUID, int n, int n2) {
        this.dtd.wkd();
        this.dsn.biu();
        if (bl) {
            if (this.dvt != null) {
                this.avp();
            } else {
                this.dtk.bvq();
                this.dtk.bvo();
            }
        } else if (this.cdeb != null) {
            this.cdeb.umv();
        }
        this.dtk.aeq(false);
        SFVector3 sFVector3 = null;
        if (this.awu()) {
            if (this.dsa != null && this.dsa.gdz() != null) {
                sFVector3 = this.dsa.gdz().gav();
            }
            if (sFVector3 != null) {
                this.dtx.aaa(sFVector3, n, n2);
            }
        } else {
            sFVector3 = SFDarkfallConstants.alk;
        }
        boolean bl2 = SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucn);
        boolean bl3 = SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs);
        boolean bl4 = false;
        if (bl3) {
            SFGUID sFGUID2 = net.bmt((SFGUID)sFGUID);
            bl4 = this.GUID.equals((Object)sFGUID2);
        }
        if (bl2 || bl4) {
            this.aaa(sFGUID, n2, n, sFVector3);
        }
        if (this.ayi()) {
            this.adb(true);
        } else if (this.dsg.dhy != null) {
            this.ada(true);
            this.dsg.dhx = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
            this.aaf(this.dsg.dhy, false);
        }
        this.dti.bud();
    }

    public void aye() {
        if (this.ayi()) {
            this.adb(true);
        } else if (this.dsg.dhy != null) {
            this.ada(true);
            this.dsg.dhx = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
            this.aaf(this.dsg.dhy, false);
        }
    }

    private void aaa(fyl fyl2) {
        if (fyl2.eic == null) {
            return;
        }
        this.aaa(fyl2.eic);
        if (fyl2.eic.dmd != 4) {
            assert (this.del != null);
        } else if (this.dul) {
            this.aaa((mbe)null, (mcj)null);
            this.dul = false;
        }
    }

    private void aaa(fyj fyj2) {
        if (fyj2.eic == null) {
            return;
        }
        this.aaa(fyj2.eic);
        this.aaa(1, this.del, fyj2.eic);
    }

    private void aaa(fyo fyo2) {
        if (fyo2.eic == null) {
            return;
        }
        this.aac(fyo2.eic);
        this.aaa(2, this.del, fyo2.eic);
    }

    private void aaa(ahv ahv2) {
        assert (ahv2 != null);
        if (this.agn(ahv2.dmd) != null) {
            return;
        }
        this.dsb.add(ahv2);
    }

    private ahv agn(int n) {
        assert (n > 0);
        int n2 = this.dsb.size();
        for (int i = 0; i < n2; ++i) {
            ahv ahv2 = (ahv)this.dsb.get(i);
            if (ahv2.dmd != n) continue;
            return ahv2;
        }
        return null;
    }

    private void aac(ahv ahv2) {
        assert (ahv2 != null);
        ahv ahv3 = this.agn(ahv2.dmd);
        if (ahv3 == null) {
            return;
        }
        this.dsb.remove(ahv2);
    }

    private void aaa(int n, SFGUID sFGUID, ahv ahv2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (ahv2 != null);
        gzd gzd2 = (gzd)this.MessageDelegator.aap(11049, this.GUID, net.bozn);
        gzd2.afnn = n;
        gzd2.eeq = sFGUID;
        gzd2.eic = ahv2;
        this.MessageDelegator.abd((SFMessageBase)gzd2);
        SFGUID sFGUID2 = net.acu((SFGUID)net.bozn, (int)65534);
        gzd2 = (gzd)this.MessageDelegator.aap(11049, this.GUID, sFGUID2);
        gzd2.afnn = n;
        gzd2.eeq = sFGUID;
        gzd2.eic = ahv2;
        this.MessageDelegator.abd((SFMessageBase)gzd2);
    }

    private void aaa(SFGUID sFGUID, ahv[] ahvArray) {
        assert (sFGUID != null);
        assert (ahvArray != null);
        gzd gzd2 = (gzd)this.MessageDelegator.aap(11049, this.GUID, net.bozn);
        gzd2.afnn = 3;
        gzd2.eeq = sFGUID;
        gzd2.akdq = ahvArray;
        this.MessageDelegator.abd((SFMessageBase)gzd2);
    }

    private void aaa(fmh fmh2) {
        switch (air.dwg[this.dsg.dhx.ordinal()]) {
            case 1: {
                if (!fmh2.xkh) {
                    return;
                }
                if (fmh2.agf) {
                    this.dsg.dhx = SFExternalObjectInfo.States.STATE_ATTACHED;
                    if (!SFGamelogicInfo.sby().adz(this.dsg.dia, SFResourceConstants.uco)) break;
                    this.adu(this.dsg.dhy);
                    if (this.cdeb == null) break;
                    this.cdeb.umt();
                    break;
                }
                this.adv(this.dsg.dhy);
                this.dsg.reset();
                if (!this.ayi()) break;
                this.ada(false);
                break;
            }
            case 2: {
                if (fmh2.xkh) {
                    return;
                }
                if (fmh2.agf) {
                    this.adv(this.dsg.dhy);
                    this.dsg.reset();
                    this.avp();
                    break;
                }
                this.dsg.dhx = SFExternalObjectInfo.States.STATE_ATTACHED;
                if (!this.ayi()) break;
                this.ada(false);
                break;
            }
            case 3: {
                if (fmh2.xkh) {
                    return;
                }
                if (fmh2.agf) {
                    this.adv(this.dsg.dhy);
                    this.dsg.reset();
                    break;
                }
                this.dsg.dhx = SFExternalObjectInfo.States.STATE_ATTACHED;
                if (!this.ayi()) break;
                this.ada(false);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void adu(SFGUID sFGUID) {
        if (this.dvk) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        int[] nArray = new int[]{352, 354, 400, 402};
        this.dvj = this.MessageDelegator.kbu();
        dun dun2 = new dun();
        dun2.setGUID(this.dvj);
        dun2.bdd(this.GUID);
        dun2.abi(nArray);
        hfo hfo2 = (hfo)this.MessageDelegator.aap(8193, this.GUID, sFGUID);
        hfo2.akmv = dun2;
        this.MessageDelegator.abd((SFMessageBase)hfo2);
    }

    private void adv(SFGUID sFGUID) {
        if (this.dvk) {
            hfs hfs2 = (hfs)this.MessageDelegator.aap(8194, this.GUID, sFGUID);
            hfs2.jih = this.dvj;
            this.MessageDelegator.abd((SFMessageBase)hfs2);
            this.dvk = false;
            this.MessageDelegator.bel(this.dvj);
            this.dvj = null;
            this.ayg();
            if (this.cdeb != null) {
                this.cdeb.umu();
            }
        }
    }

    private void aaa(hfq hfq2) {
        if (this.avm() || this.aww()) {
            return;
        }
        if (hfq2.aej() == null) {
            return;
        }
        if (hfq2.gqd == null) {
            return;
        }
        if (this.dvj != null && !this.dvj.equals((Object)hfq2.aej())) {
            return;
        }
        this.aac(2, hfq2.gqd);
    }

    private void aaa(hfr hfr2) {
        afm[] afmArray;
        if (hfr2.caq == null) {
            return;
        }
        if (!this.dvj.equals((Object)hfr2.aej())) {
            return;
        }
        this.dvk = true;
        for (afm afm2 : afmArray = hfr2.caq) {
            this.aac(1, afm2);
        }
        this.ayf();
    }

    private void ayf() {
        afo afo2 = this.axi().gvx();
        String string = SFResourceConstants.brt((int)this.dsg.dia);
        if (string == null) {
            string = "";
        }
        if (!afo2.acw(12320)) {
            agi agi2 = new agi();
            agi2.setType(12320);
            agi2.ach(string);
            afo2.aab((afm)agi2);
        } else {
            afm afm2 = afo2.acx(12320);
            if (!(afm2 instanceof agi)) {
                return;
            }
            agi agi3 = (agi)afm2;
            agi3.ach(string);
        }
    }

    private void aac(int n, afm afm2) {
        assert (n > 0);
        if (n <= 0) {
            return;
        }
        if (afm2 == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"handleAttribute() attribute==null");
            assert (false);
            return;
        }
        this.aai(afm2);
    }

    private void ayg() {
        if (this.aww() || this.avm()) {
            return;
        }
        cux cux2 = this.axi();
        if (cux2 == null) {
            return;
        }
        afo afo2 = cux2.gvx();
        if (afo2 == null) {
            return;
        }
        afo afo3 = this.axi().gvx();
        afm afm2 = afo3.acx(12320);
        if (!(afm2 instanceof agi)) {
            return;
        }
        agi agi2 = (agi)afm2;
        agi2.ach("");
        afm2 = afo3.acx(12288);
        if (!(afm2 instanceof aga)) {
            return;
        }
        aga aga2 = (aga)afm2;
        aga2.aak(0.0f);
        afm2 = afo3.acx(12290);
        if (!(afm2 instanceof aga)) {
            return;
        }
        aga2 = (aga)afm2;
        aga2.aak(1000.0f);
        afm2 = afo3.acx(12304);
        if (!(afm2 instanceof aga)) {
            return;
        }
        aga2 = (aga)afm2;
        aga2.aak(0.0f);
        afm2 = afo3.acx(12306);
        if (!(afm2 instanceof aga)) {
            return;
        }
        aga2 = (aga)afm2;
        aga2.aak(1000.0f);
    }

    private void aai(afm afm2) {
        int n;
        if (afm2 == null) {
            return;
        }
        afo afo2 = this.axi().gvx();
        if (afo2 == null) {
            return;
        }
        switch (afm2.getType()) {
            case 352: {
                n = 12288;
                break;
            }
            case 354: {
                n = 12290;
                break;
            }
            case 400: {
                n = 12304;
                break;
            }
            case 402: {
                n = 12306;
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"setMountAttributes() unhandled Attribute");
                return;
            }
        }
        if (!afo2.acw(n)) {
            aga aga2 = new aga();
            aga2.setType(n);
            aga2.aak(((Float)afm2.anl()).floatValue());
            afo2.aab((afm)aga2);
        } else {
            afm afm3 = afo2.acx(n);
            if (!(afm3 instanceof aga)) {
                return;
            }
            aga aga3 = (aga)afm3;
            aga3.aak(((Float)afm2.anl()).floatValue());
        }
    }

    private void ayh() {
        switch (air.dwg[this.dsg.dhx.ordinal()]) {
            case 4: {
                this.adv(this.dsg.dhy);
                this.dsg.reset();
                break;
            }
            case 5: {
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                this.adv(this.dsg.dhy);
                this.dsg.reset();
                this.avp();
                break;
            }
            case 3: {
                this.adv(this.dsg.dhy);
                this.dsg.reset();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(fmn fmn2) {
        if (fmn2.dhz <= 0) {
            return;
        }
        if (fmn2.dhy == null) {
            return;
        }
        switch (air.dwg[this.dsg.dhx.ordinal()]) {
            case 4: {
                assert (this.dsg.dhy != null);
                assert (this.dsg.dhz > 0);
                if (this.dsg.dhy.equals((Object)fmn2.dhy)) {
                    assert (this.dsg.dhz == fmn2.dhz);
                    this.dsg.dhx = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
                    this.aaf(fmn2.dhy, false);
                    break;
                }
                this.ada(false);
                break;
            }
            case 5: {
                assert (this.dsg.dhy == null);
                if (!this.dsa.hfk().goy().fnf()) {
                    return;
                }
                if (this.dsa.gdz() == null) {
                    return;
                }
                switch (fmn2.dhz) {
                    case 2: 
                    case 4: {
                        if (!this.bas()) break;
                        break;
                    }
                    case 1: 
                    case 5: {
                        if (!this.bas()) break;
                        break;
                    }
                    case 6: {
                        if (SFGamelogicInfo.sby().adz(fmn2.dia, SFResourceConstants.utq) && !SFGamelogicInfo.sby().adz(fmn2.dia, SFResourceConstants.utr) && !this.bas()) break;
                    }
                }
                this.dsg.dhx = SFExternalObjectInfo.States.STATE_PENDING_ATTACHING;
                this.dsg.dhy = fmn2.dhy;
                this.dsg.dhz = fmn2.dhz;
                this.dsg.dia = fmn2.dia;
                this.aaf(fmn2.dhy, true);
                break;
            }
            case 1: {
                assert (this.dsg.dhy != null);
                assert (this.dsg.dhz > 0);
                break;
            }
            case 3: {
                assert (this.dsg.dhy != null);
                assert (this.dsg.dhz > 0);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaf(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        if (bl) assert (this.dsa.gdz() != null);
        if (this.dsa == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject == null");
            return;
        }
        if (bl) {
            if (this.dsa.gdz() == null) {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject.getMeshObject() == null");
                return;
            }
            if (this.dsa.hbg() == null) {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject.getSkillManagerServer() == null");
                return;
            }
            if (this.dsa.gdz().gau() == null) {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject.getEngineGUID == null");
                return;
            }
            if (this.dsa.gdz().getGUID() == null) {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject.getGUID == null");
                return;
            }
        }
        fmg fmg2 = (fmg)this.MessageDelegator.aap(16897, this.GUID, sFGUID);
        fmg2.acom = true;
        fmg2.xkh = bl;
        fmg2.jva = this.dsa.getGUID();
        if (bl) {
            fmg2.dhp = this.dsa.gdz().gau();
            fmg2.jvy = this.dsa.hbg().ity();
            fmg2.dho = this.dsa.gdz().getGUID();
        }
        this.MessageDelegator.abd((SFMessageBase)fmg2);
    }

    public boolean ayi() {
        return this.dsc;
    }

    public void ada(boolean bl) {
        this.dsc = bl;
    }

    public void adb(boolean bl) {
        this.dsd = bl;
    }

    private void aaa(gyv gyv2) {
        gyw gyw2 = (gyw)this.MessageDelegator.aap(11088, this.getGUID(), gyv2.aej());
        aqz aqz2 = this.ayl();
        if (aqz2 != null) {
            gyw2.Position = aqz2.bwd();
        }
        this.MessageDelegator.abc((SFMessageBase)gyw2);
    }

    private void aaa(gvk gvk2) {
        gvl gvl2 = (gvl)this.MessageDelegator.aap(11063, this.GUID, gvk2.aej());
        gvl2.ajyl = null;
        this.MessageDelegator.abd((SFMessageBase)gvl2);
    }

    private void aaa(gyu gyu2) {
        if (gyu2.ajyl == null) {
            return;
        }
    }

    private void aaa(gzp gzp2) {
        if (this.ayi()) {
            this.ada(false);
            if (this.dsd) {
                this.adb(false);
                if (this.dsg.dhy != null) {
                    this.dsg.dhx = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
                    this.aaf(this.dsg.dhy, false);
                }
            }
        } else if (gzp2.akei) {
            // empty if block
        }
    }

    public SFClanAccessLevelType ayj() {
        return this.dtl.ayj();
    }

    public EnumSet ayk() {
        return this.dtl.ayk();
    }

    private void aaa(feu feu2) {
        switch (feu2.kor()) {
            case 20993: {
                this.aaa((fes)feu2);
                break;
            }
            case 20996: {
                this.aaa((fex)feu2);
                break;
            }
            default: {
                super.receiveMessage((SFMessageBase)feu2);
            }
        }
    }

    private void aaa(fex fex2) {
        fex2.bfa(net.boyy);
        this.MessageDelegator.abd((SFMessageBase)fex2);
    }

    private void aaa(fes fes2) {
        SFStateObjectConstants.CompositeStateObjectTypes compositeStateObjectTypes = fes2.kxd();
        if (compositeStateObjectTypes == null) {
            return;
        }
        boolean bl = true;
        switch (air.dwh[compositeStateObjectTypes.ordinal()]) {
            case 1: {
                if (this.dsa == null || this.dsa.gdz() == null) {
                    bl = false;
                    break;
                }
                fes2.dho = this.dsa.gdz().getGUID();
                break;
            }
            case 2: {
                if (this.dsa == null) {
                    bl = false;
                    break;
                }
                if (this.dsa.gdz() == null) {
                    bl = false;
                    break;
                }
                assert (this.dsa != null);
                assert (this.dsa.gdz() != null);
                fes2.dho = this.dsa.gdz().getGUID();
                fes2.eiy = this.dsa.getGUID();
                fes2.drz = this.drz;
                break;
            }
            case 3: {
                if (this.dsa == null) {
                    bl = false;
                    break;
                }
                if (this.dsa.gdz() == null) {
                    bl = false;
                    break;
                }
                assert (this.dsa != null);
                assert (this.dsa.gdz() != null);
                fes2.dho = this.dsa.gdz().getGUID();
                fes2.eiy = this.dsa.getGUID();
                fes2.drz = this.drz;
                break;
            }
            default: {
                bl = false;
            }
        }
        if (!bl) {
            fet fet2 = (fet)this.MessageDelegator.aap(20994, this.getGUID(), fes2.aej());
            this.MessageDelegator.aab((SFMessageBase)fes2, (SFMessageBase)fet2);
            fet2.qsr = null;
            this.MessageDelegator.abd((SFMessageBase)fet2);
            return;
        }
        fes2.bfa(net.boyy);
        this.MessageDelegator.abd((SFMessageBase)fes2);
    }

    private void aaa(gta gta2) {
        if (gta2.zdi == null) {
            return;
        }
        if (this.dtl.bth() == null) {
            return;
        }
        gta2.aal(this.GUID);
        gta2.bfa(net.bpgk);
        gta2.esz = this.dtl.bth();
        gta2.ObjectType = 0;
        gta2.ahx = this.awb();
        this.MessageDelegator.abd((SFMessageBase)gta2);
    }

    public aqz ayl() {
        return this.dtk;
    }

    public int aym() {
        return this.drx;
    }

    public void ago(int n) {
        if (SFGamelogicServerStatus.atr().ats()) {
            this.dqj.ago(n);
        }
        this.drx = n;
    }

    public int ayn() {
        return this.dry;
    }

    public void agp(int n) {
        if (SFGamelogicServerStatus.atr().ats()) {
            this.dqj.agp(n);
        }
        this.dry = n;
    }

    public aqw ayo() {
        return this.dti;
    }

    public ara ayp() {
        return this.dtj;
    }

    public eap ayq() {
        return this.dsx;
    }

    public ais ayr() {
        return this.dss;
    }

    public bgw[] ays() {
        return this.dsi;
    }

    public void aaa(bgw[] bgwArray) {
        if (bgwArray == null) {
            this.dsi = null;
            return;
        }
        this.dsi = new bgw[bgwArray.length];
        for (int i = 0; i < bgwArray.length; ++i) {
            this.dsi[i] = bgwArray[i].dqr();
            this.dsi[i].ID = i + 1;
        }
    }

    public SFGUID asi() {
        return this.del;
    }

    public SFGUID ayt() {
        return this.drz;
    }

    public void adw(SFGUID sFGUID) {
        this.drz = sFGUID;
    }

    public int aqf() {
        return this.dsr.aqf();
    }

    public int ayu() {
        if (this.axp() != null) {
            return this.axp().adj(11104);
        }
        return 0;
    }

    public void aac(SFDarkfallConstants.PvpFlag pvpFlag) {
        if (this.axp() != null) {
            this.axp().aam(11104, pvpFlag.ordinal());
        }
    }

    public float aqg() {
        return this.dsr.aqg();
    }

    public boolean ayv() {
        if (this.dts == null) {
            return false;
        }
        return this.dts.bbt();
    }

    public final SFAlignmentHandler ayw() {
        return this.dsr;
    }

    public final alx ayx() {
        return this.dtz;
    }

    public final pzj gxy() {
        return this.cchd;
    }

    public void aqt() {
        if (this.MessageDelegator != null) {
            this.drt = this.MessageDelegator.kbz().getTimeInMillis();
            this.dsr.aqt();
        }
    }

    public void agq(int n) {
        this.dqj.agq(n);
        this.dru = n;
    }

    public int ayy() {
        return this.dru;
    }

    public void aae(long l) {
        this.dqj.aae(l);
        this.drv = l;
    }

    public long ayz() {
        return this.drv;
    }

    public double aza() {
        return this.dvz;
    }

    public double azb() {
        return this.dwa;
    }

    public void aaf(long l) {
        this.dqj.aaf(l);
        this.drw = l;
    }

    public long azc() {
        return this.drw;
    }

    public int azd() {
        return this.drs;
    }

    public void agr(int n) {
        this.drs = n;
        this.dqj.agr(n);
    }

    public void ags(int n) {
        if ((this.drs & n) > 0) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"addReceivedMessage() Message already received.");
            return;
        }
        this.drs |= n;
        this.dqj.agr(this.drs);
    }

    public void aze() {
        this.azh();
    }

    public void azf() {
        if (this.dsa == null) {
            assert (false) : "CharacterObject is null";
            return;
        }
        SFGUID sFGUID = this.dsa.getGUID();
        gzc gzc2 = (gzc)this.MessageDelegator.aap(11068, this.GUID, net.bozn);
        gzc2.eeq = this.del;
        gzc2.eiy = sFGUID;
        this.MessageDelegator.abd((SFMessageBase)gzc2);
        SFGUID sFGUID2 = net.acu((SFGUID)net.bozn, (int)65534);
        gzc2 = (gzc)this.MessageDelegator.aap(11068, this.GUID, sFGUID2);
        gzc2.eeq = this.del;
        gzc2.eiy = sFGUID;
        this.MessageDelegator.abd((SFMessageBase)gzc2);
        geh geh2 = (geh)this.MessageDelegator.aap(26883, this.getGUID(), net.bozf);
        geh2.NodeID = this.axt();
        geh2.fac = sFGUID;
        geh2.dbz = this.GUID;
        this.MessageDelegator.abc((SFMessageBase)geh2);
    }

    public void azg() {
        ++this.cheh;
        this.chej = this.MessageDelegator.fcs().TotalTime;
        if (this.dsd && this.dsg.dhy == null) {
            this.adb(false);
        }
        this.azh();
        this.aaq(this.MessageDelegator.fcs());
        if (this.vin() != null) {
            this.vin().vvf();
        }
        this.cgkn.wut();
        if (!this.dsq.bdd()) {
            return;
        }
        gfw gfw2 = (gfw)this.MessageDelegator.aap(17948, this.GUID, this.dsq.bdc().GUID);
        gfw2.ahco = this.dsa.gdz().getGUID();
        this.MessageDelegator.abd((SFMessageBase)gfw2);
    }

    private void azh() {
        if (this.dug.isEmpty()) {
            return;
        }
        int n = this.dug.size();
        for (int i = 0; i < n; ++i) {
            this.dsa.receiveMessage((SFMessageBase)this.dug.get(i));
        }
        this.dug.clear();
    }

    private void aaa(gbe gbe2) {
        if (this.awu() && this.dsa.hah().goy().fnf()) {
            this.dsa.receiveMessage((SFMessageBase)gbe2);
        } else {
            this.dug.add(gbe2);
        }
    }

    private void aaa(qak qak2) {
        if (qak2.esz != null) {
            return;
        }
        SFGUID sFGUID = this.auz();
        if (sFGUID == null) {
            return;
        }
        if (this.dsx != null && this.dsx.xrg()) {
            return;
        }
        SFGUID sFGUID2 = net.acu((SFGUID)net.cday, (int)sFGUID.getNodeID());
        qak qak3 = (qak)this.MessageDelegator.aap(34561, this.getGUID(), sFGUID2);
        qak3.anq = qak2.anq;
        qak3.esz = sFGUID;
        this.MessageDelegator.abc((SFMessageBase)qak3);
    }

    private void aaa(qai qai2) {
        if (qai2.esz != null) {
            return;
        }
        this.uld();
    }

    public void uld() {
        SFGUID sFGUID = this.auz();
        if (sFGUID == null || sFGUID == SFGUID.RESERVED_GUID) {
            return;
        }
        SFGUID sFGUID2 = net.acu((SFGUID)net.cday, (int)sFGUID.getNodeID());
        qai qai2 = (qai)this.MessageDelegator.aap(34562, this.getGUID(), sFGUID2);
        qai2.esz = sFGUID;
        qai2.dbz = this.getGUID();
        this.MessageDelegator.abc((SFMessageBase)qai2);
    }

    private void aaa(qah qah2) {
        SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
        qah2.bfa(sFGUID);
        qah2.aal(this.GUID);
        this.MessageDelegator.abd((SFMessageBase)qah2);
    }

    private void aaa(qaf qaf2) {
        if (qaf2.esz != null) {
            return;
        }
        this.lya();
        this.uld();
    }

    public void lya() {
        SFGUID sFGUID = this.auz();
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = net.acu((SFGUID)net.cday, (int)sFGUID.getNodeID());
        qaf qaf2 = (qaf)this.MessageDelegator.aap(34564, this.getGUID(), sFGUID2);
        qaf2.esz = sFGUID;
        qaf2.dbz = this.getGUID();
        this.MessageDelegator.abc((SFMessageBase)qaf2);
    }

    private void aaa(qae qae2) {
        SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
        qae2.bfa(sFGUID);
        qae2.aal(this.GUID);
        this.MessageDelegator.abd((SFMessageBase)qae2);
    }

    private void aaa(qag qag2) {
        if (qag2.lms == null) {
            return;
        }
        this.dso.boc(qag2.lms);
    }

    private void aaa(qad qad2) {
        if (qad2.lms == null) {
            return;
        }
        SFGUID sFGUID = this.auz();
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = net.acu((SFGUID)net.cday, (int)sFGUID.getNodeID());
        qad qad3 = (qad)this.MessageDelegator.aap(34567, this.getGUID(), sFGUID2);
        qad3.dbz = this.getGUID();
        qad3.lms = qad2.lms;
        qad3.Enabled = qad2.Enabled;
        this.MessageDelegator.abc((SFMessageBase)qad3);
    }

    private void aaa(rsk rsk2) {
        SFGUID sFGUID = this.auz();
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = net.acu((SFGUID)net.cday, (int)sFGUID.getNodeID());
        rsk rsk3 = (rsk)this.MessageDelegator.aap(34570, this.getGUID(), sFGUID2);
        rsk3.dbz = this.getGUID();
        rsk3.esz = sFGUID;
        rsk3.lms = rsk2.lms;
        this.MessageDelegator.abc((SFMessageBase)rsk3);
    }

    private void aaa(eoa eoa2) {
        if (this.dsa != null && this.awu() && this.dsa.hah().goy().fnf()) {
            this.dsa.receiveMessage((SFMessageBase)eoa2);
        }
    }

    private void aaa(fzm fzm2) {
        fzn fzn2 = new fzn();
        fzn2.bfa(fzm2.aej());
        fzn2.aal(this.GUID);
        Document document = dfu.aai((aiq)this);
        fzw[] fzwArray = dfu.aap((Document)document);
        fzn2.aipv = fzwArray != null ? fzwArray : new fzw[]{};
        fzn2.aipy = amf.aaa((Document)document, (boolean)this.bas());
        fzn2.aipw = null;
        fzn2.aipi = null;
        fzn2.aipp = dfu.aac((long[])dfu.aae((Document)document, (String)"priority_container_guids"));
        fzn2.aipq = dfu.aac((long[])dfu.aae((Document)document, (String)"blacklist_container_guids"));
        this.MessageDelegator.abd((SFMessageBase)fzn2);
    }

    private void aaa(gai gai2) {
        gaj gaj2 = new gaj();
        gaj2.bfa(gai2.aej());
        gaj2.aal(this.GUID);
        cet[] cetArray = gai2.oro;
        int n = cetArray != null ? cetArray.length : 0;
        gaj2.aiqo = new int[n];
        gaj2.aiqp = new int[n];
        gaj2.aiqq = new int[n];
        gaj2.aiqr = new int[n];
        HashSet<Integer> hashSet = new HashSet<Integer>();
        Map map = SFEnchantmentConstants.chi();
        if (map != null) {
            for (Object object : map.values()) {
                int n2;
                if (object == null || (n2 = object.chg()) <= 0) continue;
                hashSet.add(n2);
            }
        }
        for (int i = 0; i < n; ++i) {
            Object object;
            object = ama.aaa((aiq)this, (cet)cetArray[i], hashSet);
            gaj2.aiqo[i] = (int)object[0];
            gaj2.aiqp[i] = (int)object[1];
            gaj2.aiqq[i] = (int)object[2];
            gaj2.aiqr[i] = ((azl)object).length > 3 ? (int)object[3] : 0;
        }
        this.MessageDelegator.abd((SFMessageBase)gaj2);
    }

    private void aaa(eof eof2) {
        switch (eof2.gqd.getType()) {
            case 4098: {
                if (!(eof2.gqd instanceof afx)) {
                    return;
                }
                this.axp().aam(4098, ((afx)eof2.gqd).aop());
                break;
            }
            case 4720: {
                if (!(eof2.gqd instanceof afx)) {
                    return;
                }
                if (rlu.aaa((afq)this.axp()) == null) {
                    return;
                }
                this.axp().aam(4720, ((afx)eof2.gqd).aop() != 0 ? 1 : 0);
                break;
            }
            case 9648: {
                cdi cdi2 = this.axi().haj().fph();
                if (cdi2 == null) {
                    return;
                }
                afm afm2 = cdi2.acx(9648);
                if (afm2 == null) {
                    return;
                }
                if (!(afm2 instanceof agj)) {
                    return;
                }
                cdi2.aag(eof2.gqd);
                break;
            }
        }
    }

    public aln azi() {
        return this.dsn;
    }

    public SFGUID azj() {
        return this.dsq.bdc().GUID;
    }

    public eaz azk() {
        return this.dsz;
    }

    public rcu wfs() {
        return this.clja;
    }

    public rln vmi() {
        return this.cfwz;
    }

    public rse vmt() {
        return this.cgkh;
    }

    public dze azl() {
        return this.dsl;
    }

    private void azm() {
        if (this.dsl != null) {
            this.dsl.kfg();
        }
        this.clja.bvn(false);
    }

    public void aac(int[] nArray) {
        this.dsl.aac(nArray);
    }

    public boolean agt(int n) {
        return this.drf.contains(n);
    }

    public boolean agu(int n) {
        Integer n2 = n;
        if (this.drf.contains(n2)) {
            return false;
        }
        this.drf.add(n2);
        this.vzr();
        return true;
    }

    public boolean agv(int n) {
        boolean bl = this.drf.remove((Object)n);
        if (bl) {
            this.vzr();
        }
        return bl;
    }

    public int[] azn() {
        int[] nArray = new int[this.drf.size()];
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            nArray[i] = (Integer)this.drf.get(i);
        }
        return nArray;
    }

    public void aad(int[] nArray) {
        this.drf.clear();
        if (nArray != null) {
            int n = nArray.length;
            for (int i = 0; i < n; ++i) {
                this.drf.add(nArray[i]);
            }
        }
    }

    public void aaa(int[] nArray, int[] nArray2, boolean bl) {
        this.tzl.clear();
        if (nArray != null && nArray2 != null) {
            int n = Math.min(nArray.length, nArray2.length);
            if (nArray.length != nArray2.length) {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("setRecipeTierFloor() skill/tier arrays differ in length (" + nArray.length + " vs " + nArray2.length + ") for PSO " + String.valueOf(this.getGUID()) + " - using the shorter."));
            }
            for (int i = 0; i < n; ++i) {
                this.tzl.put(nArray[i], nArray2[i]);
            }
        }
        this.tzm = bl;
    }

    public int[] ifp() {
        int[] nArray = new int[this.tzl.size()];
        int n = 0;
        for (Integer n2 : this.tzl.keySet()) {
            nArray[n++] = n2;
        }
        return nArray;
    }

    public int[] vzo() {
        int[] nArray = new int[this.tzl.size()];
        int n = 0;
        for (Integer n2 : this.tzl.keySet()) {
            nArray[n++] = (Integer)this.tzl.get(n2);
        }
        return nArray;
    }

    public boolean vzp() {
        return this.tzm;
    }

    public int vux() {
        return this.cfwy;
    }

    public void eud(int n) {
        this.cfwy = n;
    }

    public void vzq() {
        if (this.tzm) {
            return;
        }
        if (this.dsa == null || this.dsa.had() == null) {
            return;
        }
        this.tzl.clear();
        for (dhf dhf2 : this.dsa.had().itf().values()) {
            Integer n;
            Integer n2;
            if (dhf2 == null || !dhc.eqr(dhf2.aod())) continue;
            boolean bl = dhc.eqs(dhf2.aod());
            float f = dhf2.cce() + (bl ? 100.0f : 0.0f);
            int n3 = qzq.beo((float)f);
            if (n3 <= 1 || (n2 = (Integer)this.tzl.get(n = Integer.valueOf(dhc.eqt(dhf2.aod())))) != null && n2 >= n3) continue;
            this.tzl.put(n, n3);
        }
        this.tzm = true;
    }

    public int eqk(int n) {
        Integer n22;
        Set set = ner.rzl();
        for (Integer n22 : this.drf) {
            int n3 = dhc.eqo(n22);
            if (n3 <= 0 || dhc.eqt(n3) != n) continue;
            set.add(dhc.eqp(n22));
        }
        int n4 = qzq.abl((Set)set);
        n22 = (Integer)this.tzl.get(n);
        if (n22 != null && n22 > n4) {
            n4 = n22;
        }
        return n4;
    }

    public void vzr() {
        if (!this.tzm || this.dsa == null || this.dsa.had() == null) {
            return;
        }
        this.dsk.aat(this.dsa.had().itf());
        for (dhf dhf2 : this.dsa.had().itf().values()) {
            if (dhf2 == null || !dhc.eqr(dhf2.aod())) continue;
            boolean bl = dhc.eqs(dhf2.aod());
            int n = bl ? dhc.eqt(dhf2.aod()) : dhf2.aod();
            int n2 = bl ? dhf2.aod() : dhc.bwg(n);
            boolean bl2 = dhc.eqq(n) || n2 > 0 && dhc.eqq(n2);
            float f = 100.0f;
            if (bl2) {
                int n3 = this.eqk(n);
                float f2 = f = bl ? qzq.eqm((int)n3) : qzq.eql((int)n3);
                if (f < dhf2.cce()) {
                    f = dhf2.cce();
                }
            }
            dhf2.bep(f);
        }
        this.dsk.vzz();
    }

    private void azo() {
        if (this.awu()) {
            String string = this.dsz.chi(this.drc);
            String string2 = this.dsz.chi(this.drd);
            heo heo2 = (heo)this.MessageDelegator.aap(12049, this.drz, net.boyy);
            heo2.afnn = 96;
            heo2.hap = string;
            heo2.haq = string2;
            this.MessageDelegator.abd((SFMessageBase)heo2);
            this.agd(this.drc);
            this.agg(this.drd);
        }
    }

    private void aaa(esw esw2) {
        if (esw2 != null) {
            switch (esw2.afza) {
                case 128: {
                    if (!rsg.bxv((SFGUID)esw2.aej())) {
                        nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("updateCharacterTitle() refused ADD_NEW_TITLE " + esw2.afzc + " for account " + this.aei() + " (" + this.awb() + ") from " + String.valueOf(esw2.aej())));
                        break;
                    }
                    this.dsz.chh(esw2.afzc);
                    break;
                }
                case 32: {
                    int n = this.dsz.atg(esw2.afzb);
                    if (n != 0 && !this.dsz.fkp(n) || n != 0 && this.cgkl.ckk(esw2.afzb)) break;
                    this.agd(n);
                    break;
                }
                case 64: {
                    int n = this.dsz.atg(esw2.afzb);
                    if (n != 0 && !this.dsz.fkp(n) || n != 0 && this.cgkl.ckk(esw2.afzb)) break;
                    this.agg(n);
                    break;
                }
            }
        }
    }

    private void azp() {
        heo heo2 = (heo)this.MessageDelegator.aap(12049, this.drz, net.boyy);
        heo2.afnn = 96;
        heo2.hap = this.dsz.chi(this.drc);
        heo2.haq = this.dsz.chi(this.drd);
        this.MessageDelegator.abd((SFMessageBase)heo2);
    }

    private void azq() {
        if (SFGamelogicServerStatus.atr().ats()) {
            int[] nArray = new int[this.dre.size()];
            for (int i = 0; i < this.dre.size(); ++i) {
                nArray[i] = (Integer)this.dre.get(i);
            }
            this.dqj.aab(nArray);
        }
    }

    private void azr() {
        heo heo2 = (heo)this.MessageDelegator.aap(12049, this.drz, net.boyy);
        heo2.afnn = 3;
        heo2.FirstName = this.dqz;
        heo2.LastName = this.dra;
        this.MessageDelegator.abd((SFMessageBase)heo2);
    }

    public long azs() {
        return this.dtl.btf();
    }

    public void aag(long l) {
        this.dtl.aao(l);
    }

    public void aab(mbe mbe2) {
        this.dse = mbe2;
    }

    public mbe azt() {
        return this.dse;
    }

    public SFGUID vhw() {
        return this.bbgd;
    }

    public void bqq(SFGUID sFGUID) {
        this.bbgd = sFGUID;
    }

    private void aaa(qsk qsk2) {
        if (!aiq.bqr(qsk2.aej())) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("handleHoldingDeclarationClearedMessage() : refusing a declaration-cleared message from " + String.valueOf(qsk2.aej()) + " for " + this.awb() + " -- only a server node may clear a declaration, so the declaration is left alone."));
            return;
        }
        this.aef(qsk2.lbi, "rejected by the forwarder");
    }

    private static boolean bqr(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        int n = sFGUID.getNodeID();
        return n >= 0 && n <= 1023;
    }

    private void aef(String string, String string2) {
        if (this.bbgd == null) {
            return;
        }
        SFGUID sFGUID = this.bbgd;
        this.bbgd = null;
        this.chku = "";
        this.vhy();
        boolean bl = string != null && string.length() > 0;
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("clearDeclaredHolding() : declaration to " + (bl ? string : String.valueOf(sFGUID)) + " cleared for " + this.awb() + " (" + string2 + ")"));
        if (bl) {
            this.aaa("Your declaration to " + string + " is no longer in force.", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
        } else {
            this.aaa("Your holding declaration is no longer in force.", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
        }
    }

    private boolean aac(String string, SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)(string + "() : no holding named, dropping the request from " + this.awb()));
            return false;
        }
        if (sFGUID.equals((Object)this.GUID) || sFGUID.getObjectGUID() == 50) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)(string + "() : refusing to relay to session object " + String.valueOf(sFGUID) + " for " + this.awb() + " -- holding requests may only go to holdings."));
            return false;
        }
        int n = sFGUID.getNodeID();
        if (!aiq.bqr(sFGUID)) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)(string + "() : refusing to relay to node " + n + " (" + String.valueOf(sFGUID) + ") for " + this.awb() + " -- holdings live on server nodes, not client or broadcast nodes."));
            return false;
        }
        if (bl && !this.cglg.contains(sFGUID)) {
            nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)(string + "() : " + this.awb() + " tried to declare to " + String.valueOf(sFGUID) + ", which this session has never asked for a window from -- dropped."));
            return false;
        }
        return true;
    }

    private void aaa(qsn qsn2) {
        SFGUID sFGUID = qsn2.chlz;
        if (!this.aac("relayHoldingRefreshRequest", sFGUID, false)) {
            return;
        }
        if (this.cglg.size() < 256) {
            this.cglg.add(sFGUID);
        }
        qsn2.bfa(sFGUID);
        qsn2.aal(this.GUID);
        this.MessageDelegator.abd((SFMessageBase)qsn2);
    }

    private void aaa(qsl qsl2) {
        SFGUID sFGUID = qsl2.chlz;
        if (!this.aac("relayHoldingDeclareRequest", sFGUID, true)) {
            this.vhx();
            return;
        }
        long l = chkt.nextLong();
        while (l == 0L) {
            l = chkt.nextLong();
        }
        this.cdow = sFGUID;
        this.cgkv = l;
        qsl2.chlm = l;
        qsl2.bfa(sFGUID);
        qsl2.aal(this.GUID);
        this.MessageDelegator.abd((SFMessageBase)qsl2);
    }

    private void vhx() {
        SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
        qsm qsm2 = (qsm)this.MessageDelegator.aap(18767, this.GUID, sFGUID);
        qsm2.sji = false;
        qsm2.chmf = 0;
        qsm2.chlm = 0L;
        this.MessageDelegator.abd((SFMessageBase)qsm2);
    }

    private void aaa(qso qso2) {
        qso2.chmi = this.bbgd != null && qso2.chlz != null && this.bbgd.equals((Object)qso2.chlz);
        boolean bl = qso2.chmo = this.bbgd != null;
        if (qso2.chmi) {
            if (qso2.lbi != null) {
                this.chku = qso2.lbi;
            }
            qso2.chmj = "";
        } else {
            qso2.chmj = this.bbgd == null ? "" : this.chku;
        }
        SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
        qso2.bfa(sFGUID);
        qso2.aal(this.GUID);
        this.MessageDelegator.abd((SFMessageBase)qso2);
    }

    private void aaa(qsm qsm2) {
        boolean bl;
        boolean bl2 = bl = this.cdow != null && this.cgkv != 0L && this.cdow.equals((Object)qsm2.aej()) && this.cgkv == qsm2.chlm;
        if (!bl) {
            if (qsm2.sji) {
                nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("handleHoldingDeclareResponseMessage() : acceptance from " + String.valueOf(qsm2.aej()) + " does not match the outstanding request (" + String.valueOf(this.cdow) + ") for " + this.awb() + " -- declaration NOT changed, answer dropped."));
            }
            return;
        }
        SFGUID sFGUID = this.cdow;
        this.cdow = null;
        this.cgkv = 0L;
        if (qsm2.sji) {
            this.bbgd = sFGUID;
            this.chku = "";
            this.cglg.add(sFGUID);
            this.vhy();
            nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("handleHoldingDeclareResponseMessage() : " + this.awb() + " is now declared to holding " + String.valueOf(this.bbgd)));
        }
        qsm2.chlm = 0L;
        SFGUID sFGUID2 = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
        qsm2.bfa(sFGUID2);
        qsm2.aal(this.GUID);
        this.MessageDelegator.abd((SFMessageBase)qsm2);
    }

    private void vhy() {
        if (!this.awy() || this.dsa == null) {
            return;
        }
        giu giu2 = (giu)this.MessageDelegator.aap(7185, this.getGUID(), net.tzr);
        giu2.dfe = this.getGUID().getObjectSpaceGUID();
        giu2.ajes = true;
        this.MessageDelegator.abc((SFMessageBase)giu2);
    }

    private void vhz() {
        if (this.bbgd == null) {
            return;
        }
        if (this.bbgi) {
            return;
        }
        this.bbgi = true;
        this.bbgj = this.bbgd;
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.getGUID(), net.aagg);
        this.MessageDelegator.abd((SFMessageBase)ewp2);
    }

    private void aac(ewq ewq2) {
        SFGUID sFGUID = this.bbgj;
        this.bbgi = false;
        this.bbgj = null;
        if (sFGUID == null) {
            return;
        }
        if (this.bbgd == null || !this.bbgd.equals((Object)sFGUID)) {
            return;
        }
        if (ewq2.aght == null || ewq2.aght.length == 0) {
            return;
        }
        int[] nArray = ewq2.cdqs;
        if (nArray == null || nArray.length < ewq2.aght.length) {
            return;
        }
        SFRaceAlliance sFRaceAlliance = this.bbc();
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return;
        }
        String string = null;
        boolean bl = false;
        boolean bl2 = false;
        for (int i = 0; i < ewq2.aght.length; ++i) {
            if (ewq2.aght[i] == null || !ewq2.aght[i].equals((Object)sFGUID)) continue;
            bl = true;
            string = ewq2.aghr != null && i < ewq2.aghr.length ? ewq2.aghr[i] : null;
            int n = ewq2.aghq != null && i < ewq2.aghq.length ? ewq2.aghq[i] : -1;
            boolean bl3 = SFCityType.isValidOrdinal((int)n) && SFCityType.getValueByOrdinal((int)n).isFaction();
            bl2 = bl3 && nArray[i] != SFRaceAlliance.UNKNOWN.ordinal() && nArray[i] == sFRaceAlliance.ordinal();
            break;
        }
        if (!bl) {
            return;
        }
        if (bl2) {
            if (string != null) {
                this.chku = string;
            }
            return;
        }
        this.aef(string, "invalid at login");
    }

    public List azu() {
        return this.duc;
    }

    public String azv() {
        return this.duf;
    }

    public int aei() {
        return this.aol;
    }

    public void aaa(String string, int n) {
        this.duf = string;
        this.aol = n;
        for (int n2 : SFDarkfallConstants.ajz) {
            if (n2 != n) continue;
            this.dvo = true;
        }
    }

    public void chz(String string) {
        this.cezp = string != null ? string : "";
    }

    public String azw() {
        return this.dfh;
    }

    public void adb(String string) {
        this.dfh = string;
    }

    public void aac(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        if (this.drq.ordinal() == sFPlayerAccessLevelType.ordinal()) {
            return;
        }
        this.drq = sFPlayerAccessLevelType;
        if (this.dsa != null) {
            this.dsa.gvx().aam(1136, this.drq.ordinal());
        }
    }

    public SFPlayerAccessLevelType azx() {
        return this.drq;
    }

    public cff azy() {
        if (this.axi() == null) {
            return null;
        }
        if (this.axi().haj() == null) {
            return null;
        }
        return (cff)((cdx)this.axi().haj()).fme();
    }

    public aja azz() {
        return this.dsq;
    }

    public void acs(SFGUID sFGUID) {
        this.del = sFGUID;
    }

    private void aac(int n, String string) {
        SFGUID sFGUID = new SFGUID(n, 1800, 1);
        lzs lzs2 = (lzs)this.MessageDelegator.aaq(265, this.getGUID(), sFGUID);
        lzs2.fte = string;
        this.MessageDelegator.aab((SFMiddlewareMessage)lzs2);
        nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendClientDisconnectMessage() : Client = " + String.valueOf(lzs2.ess()) + ", Reason = " + string));
    }

    public String toString() {
        return "PSOGUID = " + String.valueOf(this.GUID) + ", PlayerFirstName = " + this.dqz + ", PlayerLastName = " + this.dra + ", CharacterRace = " + this.drn + ", CharacterSex" + this.dro;
    }

    public List baa() {
        if (this.duv.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        Iterator iterator = this.duv.iterator();
        while (iterator.hasNext()) {
            nhz nhz2 = (nhz)iterator.next();
            cdi cdi2 = (cdi)nhz2.bszw;
            iterator.remove();
            if (cdi2.fnz()) {
                cdi cdi3 = this.aab(arrayList, cdi2.getResourceType());
                if (cdi3 == null) {
                    arrayList.add(cdi2);
                    continue;
                }
                if (cdi2.wvv() != cdi3.wvv()) {
                    arrayList.add(cdi2);
                    continue;
                }
                int n = cdi3.byd() + cdi2.byd();
                cdi3.akx(n);
                this.adx(cdi2.getGUID());
                continue;
            }
            arrayList.add(cdi2);
        }
        return arrayList;
    }

    public cej[] bab() {
        if (this.duw.isEmpty()) {
            return null;
        }
        cej[] cejArray = new cej[this.duw.size()];
        int n = this.duw.size();
        for (int i = 0; i < n; ++i) {
            nhz nhz2 = (nhz)this.duw.get(i);
            cejArray[i] = (cej)nhz2.bszw;
        }
        this.duw.clear();
        return cejArray;
    }

    public void aab(cdi cdi2) {
        assert (cdi2 != null);
        if (!this.duv.isEmpty()) {
            int n = this.duv.size();
            for (int i = 0; i < n; ++i) {
                nhz nhz2 = (nhz)this.duv.get(i);
                if (!((cdi)nhz2.bszw).getGUID().equals((Object)cdi2.getGUID())) continue;
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleRemovedItem() Trying to add duplicate item to the RemovedItems list in " + String.valueOf(this.GUID)));
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleRemovedItem() Existing: " + String.valueOf(nhz2.bszw)));
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleRemovedItem() New: " + String.valueOf(cdi2)));
                assert (false);
                return;
            }
        }
        double d = this.MessageDelegator.fcs().TotalTime + 300.0;
        this.duv.add(new nhz((Object)d, (Object)cdi2));
    }

    public void aab(cej cej2) {
        assert (cej2 != null);
        double d = this.MessageDelegator.fcs().TotalTime + 300.0;
        this.duw.add(new nhz((Object)d, (Object)cej2));
    }

    public void bac() {
        this.duw.clear();
        if (this.duv.isEmpty()) {
            return;
        }
        for (nhz nhz2 : this.duv) {
            cdi cdi2 = (cdi)nhz2.bszw;
            this.adx(cdi2.getGUID());
        }
        this.duv.clear();
    }

    private void aaf(double d) {
        nhz nhz2 = (nhz)this.duv.getFirst();
        if ((Double)nhz2.bszv > d) {
            return;
        }
        Iterator iterator = this.duv.iterator();
        while (iterator.hasNext()) {
            nhz2 = (nhz)iterator.next();
            if ((Double)nhz2.bszv > d) {
                return;
            }
            iterator.remove();
            cdi cdi2 = (cdi)nhz2.bszw;
            this.adx(cdi2.getGUID());
        }
    }

    private void aag(double d) {
        nhz nhz2 = (nhz)this.duw.getFirst();
        if ((Double)nhz2.bszv > d) {
            return;
        }
        Iterator iterator = this.duw.iterator();
        while (iterator.hasNext()) {
            nhz2 = (nhz)iterator.next();
            if ((Double)nhz2.bszv > d) {
                return;
            }
            iterator.remove();
        }
    }

    private cdi aab(List list, int n) {
        if (list.isEmpty()) {
            return null;
        }
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            cdi cdi2 = (cdi)list.get(i);
            if (cdi2.getResourceType() != n) continue;
            return cdi2;
        }
        return null;
    }

    private void aaa(hba hba2) {
        SFGUID sFGUID = net.aal((SFGUID)net.bpct, (int)this.axt(), (int)this.GUID.getObjectSpaceGUID());
        hba2.bfa(sFGUID);
        hba2.aal(this.getGUID());
        this.MessageDelegator.abd((SFMessageBase)hba2);
    }

    private boolean abn(feg feg2) {
        switch (feg2.rjq) {
            case 78: 
            case 79: 
            case 90: 
            case 95: 
            case 102: 
            case 109: 
            case 113: 
            case 121: 
            case 123: 
            case 124: 
            case 129: 
            case 131: 
            case 136: 
            case 143: 
            case 144: 
            case 145: 
            case 146: 
            case 147: {
                int n;
                SFGUID sFGUID = feg2.aej();
                int n2 = n = sFGUID == null ? -1 : sFGUID.getNodeID();
                if (n < 0 || n > 1023) {
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleCommandGameMasterMessage() server-only op " + feg2.rjq + " from non-server " + String.valueOf(sFGUID) + " for " + this.awb() + " - refused."));
                    return false;
                }
                return true;
            }
        }
        return true;
    }

    private void abo(feg feg2) {
        nhv.aav((int)3, (String)"SFPersistentSessionObject", (String)("applyGameMasterToolFromGM() op " + feg2.rjq + " (" + feg2.agzz + ", " + feg2.ahaa + ") on " + this.awb() + " from " + String.valueOf(feg2.aej())));
        switch (feg2.rjq) {
            case 78: 
            case 79: 
            case 90: 
            case 124: 
            case 144: {
                if (this.chub == null) {
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("applyGameMasterToolFromGM() no mastery manager for " + this.awb()));
                    return;
                }
                if (feg2.rjq == 78) {
                    SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
                    if (sFPveMasteryConfig != null && !sFPveMasteryConfig.isMasteryAvailable(feg2.agzz)) {
                        nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("applyGameMasterToolFromGM() mastery " + feg2.agzz + " is not in this build - not set on " + this.awb()));
                        return;
                    }
                    this.chub.alo(feg2.agzz, (int)feg2.ahaa);
                    break;
                }
                if (feg2.rjq == 79) {
                    this.chub.elx(feg2.agzz);
                    break;
                }
                if (feg2.rjq == 90) {
                    this.chub.vjo();
                    break;
                }
                if (feg2.rjq == 144) {
                    this.chub.fbo(feg2.agzz);
                    break;
                }
                this.chub.fbr(feg2.agzz);
                break;
            }
            default: {
                rny rny2 = this.uvx();
                if (rny2 == null) {
                    nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("applyGameMasterToolFromGM() no slayer manager for " + this.awb()));
                    return;
                }
                if (feg2.rjq == 121) {
                    rny2.fgp(feg2.agzz);
                    break;
                }
                if (feg2.rjq == 136) {
                    rny2.fgn(feg2.agzz);
                    break;
                }
                if (feg2.rjq == 143) {
                    rny2.fgo(feg2.agzz);
                    break;
                }
                if (feg2.rjq == 123) {
                    rny2.ffo(feg2.agzz);
                    break;
                }
                if (feg2.rjq == 131) {
                    rny2.xio();
                    break;
                }
                rny2.xhw();
            }
        }
    }

    private void aai(feg feg2) {
        if (!this.abn(feg2)) {
            return;
        }
        switch (feg2.rjq) {
            case 147: {
                try {
                    String[] stringArray;
                    String[] stringArray2 = stringArray = feg2.agzy == null ? new String[]{} : feg2.agzy.split(":");
                    if (stringArray.length != 2) break;
                    this.cgki.abp(Integer.parseInt(stringArray[0]), feg2.agzz, Integer.parseInt(stringArray[1]));
                }
                catch (NumberFormatException numberFormatException) {}
                break;
            }
            case 113: {
                this.acn(feg2.agzy, feg2.agzz);
                break;
            }
            case 132: 
            case 133: {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleCommandGameMasterMessage() retired mastery trial op " + feg2.rjq + " from " + String.valueOf(feg2.aej()) + " for " + this.awb() + " - ignored."));
                break;
            }
            case 69: {
                if (!this.azx().isGM()) {
                    return;
                }
                SFGUID sFGUID = net.acu((SFGUID)net.bpax, (int)102);
                feg feg3 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), sFGUID);
                feg3.rjq = 69;
                this.MessageDelegator.abd((SFMessageBase)feg3);
                break;
            }
            case 8: {
                if (this.dtk == null) break;
                this.dtk.aeq(false);
                break;
            }
            case 95: {
                if (this.chub == null) break;
                this.chub.aac(feg2.aej(), feg2.agzz, feg2.agzy);
                break;
            }
            case 145: {
                this.esg(feg2.agzz);
                break;
            }
            case 146: {
                this.esh(feg2.agzz);
                break;
            }
            case 109: {
                if (feg2.agzy == null || feg2.agzy.length() <= 0) break;
                this.aac(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new nlg[]{new nmd("NOTIFICATION_PVE_MASTERY_PURIFIED_OTHER", new nlg[]{new nly(feg2.agzy), new nly(feg2.dqb == null ? "" : feg2.dqb)})});
                break;
            }
            case 102: {
                if (this.chub == null) break;
                this.chub.vkf();
                break;
            }
            case 78: 
            case 79: 
            case 90: 
            case 121: 
            case 123: 
            case 124: 
            case 129: 
            case 131: 
            case 136: 
            case 143: 
            case 144: {
                this.abo(feg2);
                break;
            }
            case 4: 
            case 13: 
            case 20: 
            case 22: 
            case 23: {
                if (this.dsa == null) break;
                this.dsa.receiveMessage((SFMessageBase)feg2);
                break;
            }
            case 103: 
            case 104: {
                if (!this.azx().isAdmin()) {
                    return;
                }
                if (this.dsa == null) break;
                this.dsa.receiveMessage((SFMessageBase)feg2);
                break;
            }
            case 18: {
                SFGUID sFGUID = net.acu((SFGUID)net.bpdb, (int)feg2.aej().getNodeID());
                if (!feg2.ahab) {
                    if (this.dtv == null) {
                        this.aaa(sFGUID, "Newbie protection is already enabled for '" + this.awb() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
                        return;
                    }
                    this.dtv.bks();
                    this.aaa(sFGUID, "Newbie protection disabled for '" + this.awb() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                    break;
                }
                if (!feg2.ahab) break;
                if (this.dtv == null) {
                    this.aah(86400.0);
                    this.aaa(sFGUID, "Newbie protection enabled for '" + this.awb() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                    break;
                }
                if (this.dtv.bkw()) {
                    this.aaa(sFGUID, "Newbie protection already enabled for '" + this.awb() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
                    return;
                }
                this.dtv.bkr();
                this.aaa(sFGUID, "Newbie protection enabled for '" + this.awb() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                break;
            }
            case 17: {
                SFGUID sFGUID = net.acu((SFGUID)net.bpdb, (int)feg2.aej().getNodeID());
                if (this.dtv == null) {
                    this.aah((double)feg2.agzz);
                    this.aaa(sFGUID, "Newbie protection set to " + feg2.agzz + " seconds for '" + this.awb() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                    break;
                }
                this.dtv.aah((double)feg2.agzz);
                this.aaa(sFGUID, "Newbie protection set to " + feg2.agzz + " seconds for '" + this.awb() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                break;
            }
            case 27: {
                String[] stringArray;
                String string = feg2.agzy;
                if (string == null || (stringArray = string.split(" ")) == null || stringArray.length != 2) break;
                String string2 = stringArray[0];
                String string3 = stringArray[1];
                if (string2 == null || string3 == null) {
                    assert (false);
                    return;
                }
                String string4 = this.dqz;
                String string5 = this.dra;
                gej gej2 = (gej)this.MessageDelegator.aap(26890, this.getGUID(), net.bozf);
                gej2.dbz = this.getGUID();
                gej2.aiwx = this.dqz + " " + this.dra;
                this.MessageDelegator.abd((SFMessageBase)gej2);
                this.dqz = string2;
                this.dra = string3;
                if (!this.Initialized || this.dsa == null) break;
                this.aaa("Your in game name changed from " + string4 + " " + string5 + " to " + string2 + " " + string3, SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                this.azr();
                if (this.dsa.gdz() == null) break;
                this.dsa.hgs().adk(this.awb());
                break;
            }
            case 39: {
                if (this.dtk != null) {
                    feg2.agzy = this.dtk.bvv();
                }
                feg2.bfa(feg2.aej());
                feg2.aal(this.GUID);
                feg2.rjq = 40;
                this.MessageDelegator.abd((SFMessageBase)feg2);
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleCommandGameMasterMessage() Unknown type: " + feg2.rjq));
            }
        }
    }

    private void aaa(fak fak2) {
        if (this.auz() == null) {
            this.aac(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new nlg[]{new nmc("You are not in a clan")});
            return;
        }
        if (!this.ayj().canPerformPoliticsOperation()) {
            this.aac(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new nlg[]{new nmc("You are not high enough rank to change clan politics.")});
            return;
        }
        nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)("handleClanInvulnerableUpdateRequest() Message Time: " + fak2.agoq));
        fak2.bfa(this.auz());
        this.MessageDelegator.abd((SFMessageBase)fak2);
    }

    private final void aaa(gbn gbn2) {
        if (this.dtg == null) {
            this.dtg = new clh(this);
            this.dtg.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dtg);
        }
        this.dtg.receiveMessage((SFMessageBase)gbn2);
    }

    private void adx(SFGUID sFGUID) {
        assert (sFGUID != null);
        gdg gdg2 = (gdg)this.MessageDelegator.aap(1027, this.GUID, sFGUID);
        gdg2.aiuz = gdg.aiuy;
        this.MessageDelegator.abd((SFMessageBase)gdg2);
    }

    public long bad() {
        return this.duy;
    }

    public void aah(long l) {
        this.duy = l;
    }

    public final als bae() {
        return this.dtn;
    }

    public alj baf() {
        return this.dtm;
    }

    public asc bag() {
        return this.dto;
    }

    public final arx bah() {
        return this.dtp;
    }

    public final qbl gxi() {
        return this.cdeb;
    }

    public final asa bai() {
        return this.dtq;
    }

    public final qdk vwk() {
        return this.nwd;
    }

    public final kwv vyj() {
        return this.cgki;
    }

    public aru baj() {
        return this.dtr;
    }

    public double bak() {
        return this.dth;
    }

    public void aah(double d) {
        if (this.dtv == null) {
            this.dtv = new ami(this);
            this.dtv.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)this.dtv);
        }
        this.dtv.aah(d);
    }

    public void bal() {
        if (this.dtv != null) {
            this.MessageDelegator.aoi(this.dtv.getGUID());
            this.dtv = null;
        }
    }

    public double bam() {
        if (this.dtv == null) {
            return 0.0;
        }
        return this.dtv.bku();
    }

    private void aaa(gvm gvm2) {
        if (this.dux != null) {
            nhv.aav((int)5, (String)"handleSystemCharacterCleanupRequest", (String)("Already processing a cleanup request from " + String.valueOf(this.dux) + " - Can't process new request from " + String.valueOf(gvm2.aej())));
            gvn gvn2 = (gvn)this.MessageDelegator.aap(11103, this.getGUID(), gvm2.aej());
            gvn2.aixi = 3;
            this.MessageDelegator.abc((SFMessageBase)gvn2);
            assert (false);
            return;
        }
        this.dux = gvm2.aej();
        this.dtj.akb(gvm2.fjt);
        this.avr();
    }

    private void agw(int n) {
        if (this.dux == null) {
            nhv.aav((int)5, (String)"characterDeletionCompleted", (String)("PendingCleanupRequestGUID == null for " + String.valueOf((Object)this)));
            assert (false);
            return;
        }
        gvn gvn2 = (gvn)this.MessageDelegator.aap(11103, this.getGUID(), this.dux);
        gvn2.aixi = n;
        this.MessageDelegator.abc((SFMessageBase)gvn2);
        this.dux = null;
    }

    public aim ban() {
        return this.dst;
    }

    private void aaa(gbx gbx2) {
        if (this.dsa != null && this.dsa.isInitialized() && !this.dsa.isCleanedUp()) {
            this.dsa.receiveMessage((SFMessageBase)gbx2);
        } else {
            gby gby2 = (gby)this.MessageDelegator.aap(26635, this.getGUID(), gbx2.aej());
            gby2.nhn = gbx2.nhn;
            gby2.aisc = gbx2.aisc;
            gby2.aisd = false;
            this.MessageDelegator.abc((SFMessageBase)gby2);
        }
    }

    private void aaa(gby gby2) {
        if (this.dsa != null && this.dsa.isInitialized() && !this.dsa.isCleanedUp()) {
            this.dsa.receiveMessage((SFMessageBase)gby2);
        }
    }

    private void aaa(gbz gbz2) {
        if (this.dsa != null && this.dsa.isInitialized() && !this.dsa.isCleanedUp()) {
            this.dsa.receiveMessage((SFMessageBase)gbz2);
        }
    }

    public void bao() {
        ghw ghw2 = (ghw)this.MessageDelegator.aap(7181, this.getGUID(), net.tzr);
        ghw2.dfe = this.getGUID().getObjectSpaceGUID();
        this.MessageDelegator.abc((SFMessageBase)ghw2);
    }

    public final ary bap() {
        return this.dty;
    }

    public void baq() {
        if (this.dsu != null) {
            this.dsu.baq();
        }
    }

    private void aaa(gvu gvu2) {
        if (gvu2.dbz == null) {
            nhv.aav((int)5, (String)"SFPersistentSessionObject", (String)"handleSystemCharacterRemovalNotification:  PSO GUID IS NULL.");
            assert (false);
            return;
        }
        if (this.duc.remove(gvu2.dbz)) {
            // empty if block
        }
    }

    public final aix bar() {
        return this.dsu;
    }

    public final void adc(boolean bl) {
        gzi gzi2 = (gzi)this.MessageDelegator.aap(11114, this.GUID, this.GUID);
        gzi2.cdz(1);
        gzi2.azd(bl);
        this.aaa(gzi2);
        this.drr = bl;
        if (this.auz() != null && !this.auz().equals((Object)net.boys)) {
            fbc fbc2 = (fbc)this.MessageDelegator.aap(13900, this.GUID, this.auz());
            fbc2.agph = bl ? 1 : 0;
            this.MessageDelegator.abd((SFMessageBase)fbc2);
        }
    }

    public final boolean bas() {
        return this.drr;
    }

    public static boolean aaa(cgf cgf2) {
        if (!(cgf2 instanceof cux)) {
            return false;
        }
        aiq aiq2 = ((cux)cgf2).bes();
        return aiq2 != null && aiq2.bas();
    }

    public final long bat() {
        return this.dqy;
    }

    public final void aai(long l) {
        this.dqy = l;
        this.adc(l <= System.currentTimeMillis());
    }

    public double bau() {
        return this.drt;
    }

    public void add(boolean bl) {
        if (bl) {
            this.dvg = this.MessageDelegator.fcs().TotalTime;
        }
        this.dvf = bl;
        this.dve = bl;
        cuq.aao((cux)this.dsa);
        cuq.aaq((cux)this.dsa);
        cuq.aap((cux)this.dsa);
    }

    public boolean bav() {
        return this.dve;
    }

    public boolean baw() {
        return this.dvf;
    }

    public int bax() {
        return this.dvh;
    }

    public void agx(int n) {
        this.dvh = n;
    }

    public boolean bay() {
        return this.dvi;
    }

    public void ade(boolean bl) {
        this.dvi = bl;
    }

    public void aaa(aqc aqc2) {
        this.drt = aqc2.bss();
        this.dru = aqc2.bst();
        this.drg = aqc2.bsu();
        this.drv = aqc2.bsv();
        this.drw = aqc2.bsw();
        if (this.dsu != null) {
            this.dsu.aaa(aqc2.bsn(), aqc2.bso(), aqc2.bsp(), aqc2.bsq(), aqc2.bsr());
        }
    }

    private void aaa(gzi gzi2) {
        if (gzi2.jom() == 1) {
            this.drr = gzi2.lpn();
            this.dua.cdg();
        }
        gzj gzj2 = (gzj)this.MessageDelegator.aap(11115, this.GUID, gzi2.aej());
        this.MessageDelegator.aab((SFMessageBase)gzi2, (SFMessageBase)gzj2);
        gzj2.aze(this.drr);
        gzj2.aai(this.dqy);
        this.MessageDelegator.abd((SFMessageBase)gzj2);
    }

    public void agy(int n) {
        SFDarkfallConstants.RespawnTypes respawnTypes = SFDarkfallConstants.RespawnTypes.getTypeFromOrdinal((int)n);
        this.aaa(respawnTypes);
    }

    public void aaa(SFDarkfallConstants.RespawnTypes respawnTypes) {
        this.dvp = respawnTypes;
    }

    public boolean baz() {
        return this.dvq;
    }

    public void adf(boolean bl) {
        this.dvq = bl;
    }

    public axb bba() {
        return this.dua;
    }

    public boolean isLawful() {
        return this.dsr.isLawful();
    }

    public void bbb() {
        if (!this.Initialized) {
            return;
        }
        this.dtc.bzq();
        if (this.dtk != null) {
            this.dtk.bvl();
        }
    }

    public void aab(SFDarkfallConstants.PvpFlag pvpFlag) {
        this.ayl().bvl();
        if (this.axi() != null) {
            this.axi().aab(pvpFlag);
            this.dsr.aab(pvpFlag);
        }
    }

    public SFRaceAlliance bbc() {
        return this.dtc.bbc();
    }

    public void adi(SFVector3 sFVector3) {
        if (sFVector3 == null || nju.cjmg) {
            return;
        }
        if (!SFGamelogicInfo.yrm().isEnabled()) {
            return;
        }
        if (this.azx() != null && this.azx().isGM()) {
            return;
        }
        this.aaa(2, sFVector3);
    }

    public void aaa(int n, SFVector3 sFVector3) {
        this.aaa(n, sFVector3, -1);
    }

    public void aaa(int n, SFVector3 sFVector3, int n2) {
        evl evl2 = (evl)this.MessageDelegator.aap(18757, this.getGUID(), net.bpce);
        evl2.goz = n;
        evl2.agen = n2;
        evl2.ageo = sFVector3;
        evl2.agem = this.ayv();
        evl2.agej = this.getGUID();
        evl2.agel = this.isLawful();
        evl2.agek = this.bbc().ordinal();
        evl2.bbgd = this.vhw();
        this.MessageDelegator.abd((SFMessageBase)evl2);
    }

    public void bbd() {
        if (this.dtk != null && this.dtk.isInitialized()) {
            this.dtk.bbd();
        }
    }

    public void bbe() {
        if (this.dtk != null && this.dtk.isInitialized()) {
            this.dtk.bbe();
        }
    }

    public azk bbf() {
        return this.dtd.bbf();
    }

    public aiu vyk() {
        return this.dtd;
    }

    public boolean aaa(bse bse2) {
        return this.dtd.aaj(bse2) != null;
    }

    public boolean wac() {
        return this.dtd.wac();
    }

    public boolean aai(bse bse2) {
        azk azk2 = this.dtd.aaj(bse2);
        return azk2 != null && azk2.vnn();
    }

    public void brf(SFGUID sFGUID) {
        this.dtd.brf(sFGUID);
    }

    public void vne() {
        this.dtd.vne();
    }

    public boolean btu(SFGUID sFGUID) {
        return this.dtd.btu(sFGUID);
    }

    public void waf() {
        this.dtd.waf();
    }

    public SFGUID way() {
        return this.dtd.way();
    }

    public void abh(int n, boolean bl) {
        boolean bl2 = false;
        if (qbx.fhs((int)n)) {
            if (!bl) {
                bl2 = true;
            } else if (chgn.add(n)) {
                nhv.aav((int)4, (String)"SFPersistentSessionObject", (String)("updateContestFriendlyFire() tile " + n + " has a contested lawful glyph but is a blue zone here: no friendly fire there."));
            }
        }
        SFGUID sFGUID = SFContestFriendlyFire.aaa((boolean)bl2, (boolean)this.isLawful(), (boolean)this.ayv(), (int)n, (int)this.bbc().ordinal());
        switch (air.chgq[SFContestFriendlyFire.adx((SFGUID)this.dtd.way(), (SFGUID)sFGUID).ordinal()]) {
            case 1: {
                if (!this.dtd.btu(sFGUID)) break;
                this.aac(SFChatConstants.ChatNotificationType.NOTIFICATION_SINGLE_PARAM_ONSCREEN_LARGE, nfb.cxyj);
                break;
            }
            case 2: {
                this.dtd.btu(sFGUID);
                break;
            }
            case 3: {
                this.dtd.waf();
                if (!SFContestFriendlyFire.bxs((boolean)bl2)) break;
                this.aac(SFChatConstants.ChatNotificationType.NOTIFICATION_SINGLE_PARAM_ONSCREEN_LARGE, nfb.cxyk);
                break;
            }
        }
    }

    private void ade(SFGameTime sFGameTime) {
        float f;
        float f2;
        if (this.dsa == null || !this.dsa.fnf() || this.dsa.gdz() == null) {
            return;
        }
        if (sFGameTime.TotalTime < this.cizn) {
            return;
        }
        this.cizn = sFGameTime.TotalTime + 1.0;
        qux qux2 = SFGamelogicInfo.vtk();
        if (qux2 == null) {
            return;
        }
        quw quw2 = qux2.eny(this.cizl);
        if (quw2 == null || quw2.vot() == null) {
            return;
        }
        float f3 = quw2.vou();
        if (f3 <= 0.0f) {
            return;
        }
        SFVector3 sFVector3 = quw2.vot();
        SFVector3 sFVector32 = this.dsa.gdz().gaw();
        if (sFVector32 == null) {
            return;
        }
        float f4 = f3 * this.cizm;
        float f5 = sFVector32.x - sFVector3.x;
        float f6 = sFVector32.z - sFVector3.z;
        float f7 = (float)Math.sqrt(f5 * f5 + f6 * f6);
        if (f7 <= f4) {
            return;
        }
        float f8 = 1.0f - this.cizm;
        if (f8 < 0.0f) {
            f8 = 0.0f;
        }
        if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        if ((f2 = (f = qux2.vpk() + (qux2.vpl() - qux2.vpk()) * f8) * 1.0f) <= 0.0f) {
            return;
        }
        this.dsa.bdy(f2);
    }

    public void ady(SFGUID sFGUID) {
        this.dtd.aea(sFGUID);
    }

    public ait bbh() {
        return this.dts;
    }

    public List bbi() {
        return this.dtb.bbi();
    }

    public /* synthetic */ Object bbj() {
        return this.auv();
    }
}

