// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.model.Filters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanActivitySchedule;
import spenefett.gamelogic.framework.object.clan.SFClanBankAccessPolicy;
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationResultType;
import spenefett.gamelogic.framework.object.clan.SFClanCalendarType;
import spenefett.gamelogic.framework.object.clan.SFClanConstants;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.util.persistencenosql.SFMongoDB;

public class bnl
extends cgf
implements cgj {
    private static final int lda = -2;
    private static final int ldb = -3;
    public static final int ldc = -4;
    public static final int ldd = -5;
    public static final int lde = 6;
    public static final int ldf = 6;
    public static final int ldg = 3;
    public static final int ldh = 9;
    private SFGameTime ldi = null;
    private boolean ldj = false;
    private int ldk = 1000;
    private int ldl = -1;
    private int[] ldm = new int[SFClanForumType.values().length];
    private int[] ldn = new int[SFClanCalendarType.values().length];
    private SFGUID ldo = null;
    private String fjk = null;
    private final TreeSet ldp = ner.rzu();
    private long ldq = 0L;
    private SFGUID ldr = null;
    private String hna = null;
    private int lat = 0;
    private int lau = 0;
    private long lds = 0L;
    private final EnumSet[] azbq = new EnumSet[SFClanAccessLevelType.getValueCount()];
    private SFGUID fid;
    private ntd ldt;
    private mcc[] ldu;
    private ghb ldv;
    private bnx ldw;
    private bpj ldx;
    private bnu ldy;
    protected bow ldz;
    protected bog lea;
    protected bpk leb;
    protected bpq lec;
    protected bpo led;
    private bpf lee;
    private bph lef;
    private boa leg;
    private bnt leh;
    private bny lei;
    private cxd[] lej;
    private SFClanBankAccessPolicy lek;
    private final Map azbr;
    private final Map azbt;
    public static final int lel = 2;
    private int lem;
    private int len;
    private int leo;
    private final SFVector3[] lep;
    private final String[] cmwm;
    private final TreeMap leq;
    private final Map ler;
    private final Map les;
    private final Map let;
    private int leu;
    private int dvm;
    private double dvn;
    private final Map lev;
    private final Map lew;
    private final Set lex;
    final ConcurrentLinkedQueue azbu;
    private ezx ley;
    private Map fzn;
    private Map kvo;
    private final ArrayList lez;
    private final ArrayList lfa;
    private final ArrayList cjny;
    private final ArrayList lfb;
    private final ArrayList lfc;
    private final ArrayList lfd;
    private final ArrayList lfe;
    private final ArrayList lff;
    private final ArrayList azbv;
    private final ArrayList azbw;
    private final ArrayList azcc;
    private final ArrayList azcd;
    private final ArrayList azcl;
    private final ArrayList azcm;
    private static final int lfg = 0;
    private static final int lfh = 1;
    private static final int lfi = 2;
    private static final int lfj = 3;
    private static final int lfk = 4;
    private static final int lfl = 5;
    private static final int azcq = 6;
    private static final int azcr = 7;
    private Set lfm;
    private List lfn;
    private int lfo;
    private int lfp;
    protected int lfq;
    protected int lfr;
    protected String lfs;
    protected String lft;
    protected int lfu;
    protected int lfv;
    private List lfw;

    public bnl() {
        for (SFClanAccessLevelType sFClanAccessLevelType : SFClanAccessLevelType.Values) {
            this.azbq[sFClanAccessLevelType.ordinal()] = SFClanRole.getDefaultAccess(sFClanAccessLevelType);
        }
        this.ldu = new mcc[5];
        this.ldv = null;
        this.ldw = null;
        this.ldx = null;
        this.ldy = null;
        this.ldz = null;
        this.lea = null;
        this.leb = null;
        this.lec = null;
        this.led = null;
        this.lee = null;
        this.lef = null;
        this.leg = null;
        this.leh = null;
        this.lei = null;
        this.lej = new cxd[5];
        this.lek = SFClanBankAccessPolicy.AccessToAll;
        this.azbr = ner.rzk();
        this.azbt = ner.rzk();
        this.lem = 0;
        this.len = 0;
        this.leo = 0;
        this.lep = new SFVector3[6];
        this.cmwm = new String[6];
        this.leq = ner.rzt();
        this.ler = ner.rzk();
        this.les = ner.rzk();
        this.let = ner.rzk();
        this.leu = 0;
        this.dvm = 0;
        this.dvn = 0.0;
        this.lev = ner.rzk();
        this.lew = ner.rzk();
        this.lex = ner.rzl();
        this.azbu = new ConcurrentLinkedQueue();
        this.ley = null;
        this.fzn = ner.rzk();
        this.kvo = ner.rzk();
        this.lez = ner.rzj();
        this.lfa = ner.rzj();
        this.cjny = ner.rzj();
        this.lfb = ner.rzj();
        this.lfc = ner.rzj();
        this.lfd = ner.rzj();
        this.lfe = ner.rzj();
        this.lff = ner.rzj();
        this.azbv = ner.rzj();
        this.azbw = ner.rzj();
        this.azcc = ner.rzj();
        this.azcd = ner.rzj();
        this.azcl = ner.rzj();
        this.azcm = ner.rzj();
        this.lfm = new HashSet();
        this.lfn = new ArrayList();
        this.lfo = 0;
        this.lfp = 0;
        this.lfq = 0;
        this.lfr = 0;
        this.lfs = null;
        this.lft = null;
        this.lfu = 0;
        this.lfv = 0;
        this.lfw = new ArrayList();
    }

    public bnl(String string, SFGUID sFGUID, SFGameTime sFGameTime, int n) {
        for (SFClanAccessLevelType sFClanAccessLevelType : SFClanAccessLevelType.Values) {
            this.azbq[sFClanAccessLevelType.ordinal()] = SFClanRole.getDefaultAccess(sFClanAccessLevelType);
        }
        this.ldu = new mcc[5];
        this.ldv = null;
        this.ldw = null;
        this.ldx = null;
        this.ldy = null;
        this.ldz = null;
        this.lea = null;
        this.leb = null;
        this.lec = null;
        this.led = null;
        this.lee = null;
        this.lef = null;
        this.leg = null;
        this.leh = null;
        this.lei = null;
        this.lej = new cxd[5];
        this.lek = SFClanBankAccessPolicy.AccessToAll;
        this.azbr = ner.rzk();
        this.azbt = ner.rzk();
        this.lem = 0;
        this.len = 0;
        this.leo = 0;
        this.lep = new SFVector3[6];
        this.cmwm = new String[6];
        this.leq = ner.rzt();
        this.ler = ner.rzk();
        this.les = ner.rzk();
        this.let = ner.rzk();
        this.leu = 0;
        this.dvm = 0;
        this.dvn = 0.0;
        this.lev = ner.rzk();
        this.lew = ner.rzk();
        this.lex = ner.rzl();
        this.azbu = new ConcurrentLinkedQueue();
        this.ley = null;
        this.fzn = ner.rzk();
        this.kvo = ner.rzk();
        this.lez = ner.rzj();
        this.lfa = ner.rzj();
        this.cjny = ner.rzj();
        this.lfb = ner.rzj();
        this.lfc = ner.rzj();
        this.lfd = ner.rzj();
        this.lfe = ner.rzj();
        this.lff = ner.rzj();
        this.azbv = ner.rzj();
        this.azbw = ner.rzj();
        this.azcc = ner.rzj();
        this.azcd = ner.rzj();
        this.azcl = ner.rzj();
        this.azcm = ner.rzj();
        this.lfm = new HashSet();
        this.lfn = new ArrayList();
        this.lfo = 0;
        this.lfp = 0;
        this.lfq = 0;
        this.lfr = 0;
        this.lfs = null;
        this.lft = null;
        this.lfu = 0;
        this.lfv = 0;
        this.lfw = new ArrayList();
        assert (string != null);
        assert (sFGUID != null);
        this.ObjectType = 57;
        this.fjk = string;
        this.ldo = sFGUID;
        this.lem = n;
        bnv bnv2 = new bnv();
        bnv2.aab(SFClanAccessLevelType.SupremeGeneral);
        bnv2.aaa(this.aac(SFClanAccessLevelType.SupremeGeneral));
        bnv2.ali(sFGUID);
        bnv2.aid(false);
        this.leq.put(sFGUID, bnv2);
        if (this.lea != null) {
            this.lea.aae(bnv2);
        }
        if (this.ldz != null) {
            this.ldz.aae(bnv2);
        }
        if (this.lec != null) {
            this.lec.aae(bnv2);
        }
        if (this.lee != null) {
            this.lee.aae(bnv2);
        }
    }

    @Override
    public String toString() {
        return "SFClan[ClanName '" + this.fjk + "' GUID " + String.valueOf(this.getGUID()) + "(" + this.getGUID().getGUID() + ") FounderGUID " + String.valueOf(this.ldo) + " (" + this.ldo.getGUID() + ") PersistenceGUID " + String.valueOf(this.fid) + "]";
    }

    private void akg(SFGUID sFGUID) {
        if (this.ldr != null) {
            this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Alliance application failed, already a member of " + this.hna));
            return;
        }
        if (sFGUID == null) {
            return;
        }
        emr emr2 = (emr)this.MessageDelegator.aap(30218, this.getGUID(), sFGUID);
        emr2.ahp(this.getGUID());
        this.MessageDelegator.abd(emr2);
    }

    private void aaa(fbf fbf2) {
        assert (fbf2.dbz != null);
        assert (SFClanAccessLevelType.isValidOrdinal(fbf2.agpv));
        assert (!this.leq.containsKey(fbf2.dbz));
        bnv bnv2 = new bnv();
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(fbf2.agpv);
        if (sFClanAccessLevelType.equals((Object)SFClanAccessLevelType.SupremeGeneral) && !fbf2.dbz.equals(this.ldo)) {
            nhv.aav(5, "SFClan", "handleClanMembershipRestoreMessage() Restoring player access level is SupremeGeneral, but does not match the ClanFounderGUID. Setting player as General with Director roles.");
            sFClanAccessLevelType = SFClanAccessLevelType.General;
        }
        bnv2.aab(sFClanAccessLevelType);
        bnv2.avd(fbf2.afxj);
        if (SFClanRole.ensureMemberRole(bnv2.ayk())) {
            nhv.aav(5, "SFClan", "handleClanMembershipRestoreMessage() Member " + String.valueOf(fbf2.dbz) + " in clan " + this.awc() + " was missing the MEMBER role - repaired.");
        }
        bnv2.ali(fbf2.dbz);
        bnv2.aid(false);
        bnv2.afb(fbf2.dak);
        bnv2.agl(fbf2.drn);
        bnv2.agm(fbf2.dro);
        bnv2.acw(fbf2.dqz);
        bnv2.acx(fbf2.dra);
        bnv2.aax(fbf2.lju);
        bnv2.aie(fbf2.ljv);
        this.leq.put(fbf2.dbz, bnv2);
        fbg fbg2 = (fbg)this.MessageDelegator.aap(13876, this.getGUID(), fbf2.aej());
        this.MessageDelegator.aab(fbf2, fbg2);
        fbg2.fjk = this.awc();
        this.MessageDelegator.abd(fbg2);
    }

    private void eej() {
        String string = " Update clan_info Set Counter=" + this.een() + " Where GameID=" + SFDarkfallConfig.abkw + " And   WorldID=" + SFDarkfallConfig.abkx + " And   ClanGUID=" + this.getGUID().getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(fcu fcu2) {
        String string;
        bnv bnv2 = this.aks(fcu2.aglw);
        if (bnv2 == null) {
            nhv.aav(5, "SFClan", "handleClanSetMottoRequestMessage() requesting player not a member of this clan");
            return;
        }
        if (!bnv2.egp().canEditMotto()) {
            return;
        }
        String string2 = string = fcu2.abxn == null ? "" : fcu2.abxn;
        if (string.length() > 100) {
            string = string.substring(0, 100);
        }
        String string3 = and.aee(string);
        String string4 = " Update clan_info Set ClanMotto='" + string3 + "' Where GameID=" + SFDarkfallConfig.abkw + " And WorldID=" + SFDarkfallConfig.abkx + " And ClanGUID=" + this.getGUID().getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string4);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(fan fan2) {
        boolean bl;
        boolean bl2 = bl = SFClanKOSOperationType.isValidOrdinal(fan2.rjq) && SFClanKOSOperationType.getValueByOrdinal(fan2.rjq) == SFClanKOSOperationType.AddPlayer && fan2.agou == null && fan2.FirstName != null && fan2.FirstName.trim().length() > 0 && fan2.LastName != null && fan2.LastName.trim().length() > 0;
        if (!bl) {
            this.leb.receiveMessage(fan2);
            return;
        }
        bnv bnv2 = this.aks(fan2.aglw);
        if (bnv2 == null || !bnv2.ayk().contains((Object)SFClanRole.DIPLOMAT)) {
            this.leb.receiveMessage(fan2);
            return;
        }
        String string = and.aee(fan2.FirstName.trim());
        String string2 = and.aee(fan2.LastName.trim());
        String string3 = "SELECT CharacterID FROM login_characters WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND FirstName='" + string + "' AND LastName='" + string2 + "'";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string3);
        mam2.dmf(901);
        this.MessageDelegator.aab(mam2);
        this.lfb.add(fan2);
    }

    private void aay(man man2) {
        Object object;
        if (this.lfb.isEmpty()) {
            return;
        }
        fan fan2 = (fan)this.lfb.remove(0);
        SFGUID sFGUID = null;
        if (man2.qrc() != null && man2.qrc().lrj() == 0 && (object = man2.qrc().sql()) != null && ((nop[])object).length > 0 && object[0].sqn() != null && object[0].sqn().length > 0) {
            try {
                int n = Integer.parseInt(object[0].sqn()[0].toString());
                sFGUID = net.dwn(n);
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (sFGUID == null) {
            object = (fao)this.MessageDelegator.aap(13862, this.getGUID(), fan2.aej());
            this.MessageDelegator.aab(fan2, (SFMessageBase)object);
            object.agov = SFClanKOSOperationResultType.ERROR_IN_PROCESSING.ordinal();
            this.MessageDelegator.abd((SFMessageBase)object);
            return;
        }
        fan2.agou = sFGUID;
        this.leb.receiveMessage(fan2);
    }

    private void aaa(fal fal2) {
        SFGUID sFGUID = fal2.fkx();
        fam fam2 = (fam)this.MessageDelegator.aap(13864, this.getGUID(), fal2.aej());
        this.MessageDelegator.aab(fal2, fam2);
        if (!this.akm(sFGUID)) {
            fam2.agn = SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal();
            this.MessageDelegator.abd(fam2);
            return;
        }
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null) {
            fam2.agn = SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal();
            this.MessageDelegator.abd(fam2);
            return;
        }
        SFGUID[] sFGUIDArray = this.leb.eri().toArray(new SFGUID[0]);
        if (sFGUIDArray.length == 0) {
            fam2.agn = SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal();
            fam2.agos = new SFGUID[0];
            fam2.agmb = new String[0];
            fam2.agmc = new String[0];
            fam2.agot = 0;
            this.MessageDelegator.abd(fam2);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(sFGUIDArray[i].getObjectSpaceGUID());
        }
        String string = "SELECT CharacterID,FirstName,LastName FROM login_characters WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID IN (" + stringBuilder.toString() + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(900);
        this.MessageDelegator.aab(mam2);
        this.lez.add(fal2.aej());
        this.lfa.add(sFGUIDArray);
        this.cjny.add(Boolean.FALSE);
    }

    private void aaz(man man2) {
        Object[] objectArray;
        if (this.lez.isEmpty() || this.lfa.isEmpty()) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.lez.remove(0);
        SFGUID[] sFGUIDArray = (SFGUID[])this.lfa.remove(0);
        boolean bl = !this.cjny.isEmpty() && (Boolean)this.cjny.remove(0) != false;
        Map map2 = ner.rzk();
        Map map3 = ner.rzk();
        if (man2.qrc() != null && man2.qrc().lrj() == 0 && (objectArray = man2.qrc().sql()) != null) {
            for (int i = 0; i < objectArray.length; ++i) {
                noj[] nojArray = ((nop)objectArray[i]).sqn();
                if (nojArray == null || nojArray.length < 3) continue;
                try {
                    int n = Integer.parseInt(nojArray[0].toString());
                    map2.put(n, nojArray[1].toString());
                    map3.put(n, nojArray[2].toString());
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        objectArray = new String[sFGUIDArray.length];
        String[] stringArray = new String[sFGUIDArray.length];
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            Integer n = sFGUIDArray[i].getObjectSpaceGUID();
            String string = (String)map2.get(n);
            String string2 = (String)map3.get(n);
            objectArray[i] = string != null ? string : "";
            stringArray[i] = string2 != null ? string2 : "";
        }
        fam fam2 = (fam)this.MessageDelegator.aap(13864, this.getGUID(), sFGUID);
        fam2.agos = sFGUIDArray;
        fam2.agmb = objectArray;
        fam2.agmc = stringArray;
        fam2.agot = sFGUIDArray.length;
        fam2.agn = SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal();
        if (bl) {
            fam2.bfa(net.bpct);
            this.aam(fam2);
            return;
        }
        this.MessageDelegator.abd(fam2);
    }

    public void vtq() {
        if (this.leb == null || this.leb.eri() == null) {
            return;
        }
        SFGUID[] sFGUIDArray = this.leb.eri().toArray(new SFGUID[0]);
        if (sFGUIDArray.length == 0) {
            fam fam2 = (fam)this.MessageDelegator.aap(13864, this.getGUID(), net.bpct);
            fam2.agos = new SFGUID[0];
            fam2.agmb = new String[0];
            fam2.agmc = new String[0];
            fam2.agot = 0;
            fam2.agn = SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal();
            this.aam(fam2);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(sFGUIDArray[i].getObjectSpaceGUID());
        }
        String string = "SELECT CharacterID,FirstName,LastName FROM login_characters WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID IN (" + stringBuilder.toString() + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(900);
        this.MessageDelegator.aab(mam2);
        this.lez.add(this.getGUID());
        this.lfa.add(sFGUIDArray);
        this.cjny.add(Boolean.TRUE);
    }

    void aaa(mbq mbq2) {
        mbq2.esz = this.getGUID();
        mbq2.ldn = this.ldn;
        mbq2.ldl = this.ldl;
        mbq2.ldo = this.ldo;
        mbq2.fjk = this.fjk;
        mbq2.ldm = this.ldm;
        mbq2.bjbt = this.ldp.toArray(new SFGUID[this.ldp.size()]);
        mbq2.lat = this.lat;
        mbq2.lau = this.lau;
        mbq2.lds = this.lds;
        mbq2.ldr = this.ldr;
        mbq2.hna = this.hna;
        mbq2.bjbu = this.ldt.aaa((cxj)this.lej[0], this.efp().getObjectSpaceGUID(), true, 57);
        mbq2.bjbv = this.ldt.aaa((cxj)this.lej[1], this.efp().getObjectSpaceGUID(), true, 58);
        mbq2.bjbw = this.ldt.aaa((cxj)this.lej[2], this.efp().getObjectSpaceGUID(), true, 59);
        mbq2.bjbx = this.ldt.aaa((cxj)this.lej[3], this.efp().getObjectSpaceGUID(), true, 60);
        mbq2.bjby = this.ldt.aaa((cxj)this.lej[4], this.efp().getObjectSpaceGUID(), true, 61);
        mbq2.ldq = this.ldq;
        mbq2.maa = this.ldx.erf();
        int[] nArray = new int[this.azbq.length];
        for (int i = 0; i < this.azbq.length; ++i) {
            nArray[i] = SFClanRole.encode(this.azbq[i]);
        }
        mbq2.cewd = nArray;
        SFGUID[] sFGUIDArray = this.azbr.keySet().toArray(new SFGUID[this.azbr.size()]);
        int[] nArray2 = new int[sFGUIDArray.length];
        int[] nArray3 = new int[sFGUIDArray.length];
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            nArray2[i] = ((SFClanBankAccessPolicy)((Object)this.azbr.get(sFGUIDArray[i]))).ordinal();
            SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy = (SFGuardTowerKOSPolicy)((Object)this.azbt.get(sFGUIDArray[i]));
            nArray3[i] = sFGuardTowerKOSPolicy != null ? sFGuardTowerKOSPolicy.ordinal() : SFGuardTowerKOSPolicy.KillOnlyEnemies.ordinal();
        }
        mbq2.cglk = sFGUIDArray;
        mbq2.cgll = nArray2;
        mbq2.cglm = nArray3;
    }

    private void aab(ghb ghb2) {
        int n;
        int n2;
        this.fid = ghb2.fid;
        mbq mbq2 = (mbq)ghb2.fus;
        this.ldn = mbq2.ldn;
        this.ldl = mbq2.ldl;
        this.ldo = mbq2.ldo;
        this.fjk = mbq2.fjk;
        this.ldm = mbq2.ldm;
        this.ldq = mbq2.ldq;
        this.lat = mbq2.lat;
        this.lau = mbq2.lau;
        this.lds = mbq2.lds;
        this.ldr = mbq2.ldr;
        this.hna = mbq2.hna;
        this.ldx.awy(mbq2.maa);
        if (mbq2.cewd != null) {
            for (n2 = 0; n2 < mbq2.cewd.length && n2 < this.azbq.length; ++n2) {
                this.azbq[n2] = SFClanRole.decode(mbq2.cewd[n2], SFClanRole.class);
                if (n2 == SFClanAccessLevelType.NoMember.ordinal() || !SFClanRole.ensureMemberRole(this.azbq[n2])) continue;
                nhv.aav(5, "SFClan", "restoreFromPersistence() Rank default for " + String.valueOf((Object)SFClanAccessLevelType.getValueByOrdinal(n2)) + " in clan " + this.awc() + " was missing MEMBER - repaired.");
            }
        }
        if (mbq2.cglk != null && mbq2.cgll != null && mbq2.cglm != null) {
            n2 = Math.min(mbq2.cglk.length, Math.min(mbq2.cgll.length, mbq2.cglm.length));
            for (n = 0; n < n2; ++n) {
                SFGUID sFGUID = mbq2.cglk[n];
                if (sFGUID == null) continue;
                if (SFClanBankAccessPolicy.isSafeOrdinal(mbq2.cgll[n])) {
                    this.azbr.put(sFGUID, SFClanBankAccessPolicy.getValueByOrdinal(mbq2.cgll[n]));
                }
                if (!SFGuardTowerKOSPolicy.isSafeOrdinal(mbq2.cglm[n])) continue;
                this.azbt.put(sFGUID, SFGuardTowerKOSPolicy.getValueByOrdinal(mbq2.cglm[n]));
            }
        }
        for (Cloneable cloneable : mbq2.bjbt) {
            this.ldp.add(cloneable);
        }
        if (!this.ldp.isEmpty()) {
            for (SFGUID sFGUID : this.ldp) {
                Cloneable cloneable;
                amm amm2 = new amm();
                amm2.fai = sFGUID.getObjectSpaceGUID();
                amm2.ehv = 4;
                cloneable = (ged)this.MessageDelegator.aap(26884, this.getGUID(), net.bozf);
                ((ged)cloneable).acom = true;
                ((ged)cloneable).dpi = amm2;
                ((ged)cloneable).nhn = 1;
                this.MessageDelegator.abd((SFMessageBase)cloneable);
            }
        }
        mcc[] mccArray = new mcc[]{mbq2.bjbu, mbq2.bjbv, mbq2.bjbw, mbq2.bjbx, mbq2.bjby};
        for (n = 0; n < this.lej.length; ++n) {
            if (this.lej[n] != null) {
                this.ldt.aaa((mcc)mccArray[n], this.lej[n]);
                continue;
            }
            this.ldu[n] = mccArray[n];
        }
        this.leg.ckp();
        String string = "Select  PublicID,PrivateID,ManagementID From clan_info Where GameID=" + SFDarkfallConfig.abkw + " And WorldID=" + SFDarkfallConfig.abkx + " And ClanGUID =" + this.getGUID().getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(999);
        this.MessageDelegator.aab(mam2);
        string = "Select  BankPolicy From clan_info Where GameID=" + SFDarkfallConfig.abkw + " And WorldID=" + SFDarkfallConfig.abkx + " And ClanGUID =" + this.getGUID().getGUID();
        mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(2);
        this.MessageDelegator.aab(mam2);
        this.ldv = ghb2;
    }

    public void aib(boolean bl) {
        if (this.ldv != null) {
            this.ldy.aaa(this.ldv, bl ? this.getGUID() : null);
            this.ldv = null;
        } else {
            nhv.aav(5, "SFClan", "clanApplicationConfigurationLoaded: No CreateObjectRequest for " + String.valueOf(this));
            assert (false);
        }
    }

    public final cxd eek() {
        return this.lej[0];
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.auv(0);
            this.auv(1);
            this.auv(2);
            this.ldz = new bow(this);
            this.ldz.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.ldz);
            this.ldx = new bpj(this);
            this.ldx.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.ldx);
            this.lea = new bog(this);
            this.lea.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.lea);
            this.leb = new bpk(this);
            this.leb.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.leb);
            this.lec = new bpq(this);
            this.lec.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.lec);
            this.led = new bpo(this);
            this.led.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.led);
            this.lee = new bpf(this);
            this.lee.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.lee);
            this.lef = new bph(this);
            this.lef.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.lef);
            this.leg = new boa(this);
            this.leg.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.leg);
            this.leh = new bnt(this);
            this.leh.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.leh);
            this.lei = new bny(this);
            this.lei.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.lei);
            this.Initialized = true;
            assert (this.MessageDelegator != null);
            this.ldt = new ntd(this.MessageDelegator);
            this.ldw = new bnx(this);
            this.ldw.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.ldw);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.ldz != null) {
            this.MessageDelegator.aoi(this.ldz.getGUID());
        }
        if (this.lea != null) {
            this.MessageDelegator.aoi(this.lea.getGUID());
            this.lea = null;
        }
        if (this.ldx != null) {
            this.MessageDelegator.aoi(this.ldx.getGUID());
            this.ldx = null;
        }
        if (this.leb != null) {
            this.MessageDelegator.aoi(this.leb.getGUID());
            this.leb = null;
        }
        if (this.lec != null) {
            this.MessageDelegator.aoi(this.lec.getGUID());
            this.lec = null;
        }
        if (this.led != null) {
            this.MessageDelegator.aoi(this.led.getGUID());
            this.led = null;
        }
        if (this.leh != null) {
            this.MessageDelegator.aoi(this.leh.getGUID());
            this.leh = null;
        }
        if (this.lei != null) {
            this.MessageDelegator.aoi(this.lei.getGUID());
            this.lei = null;
        }
    }

    public String[] eel() {
        ArrayList arrayList = ner.rzj();
        for (bnv bnv2 : this.leq.values()) {
            int n = bnv2.axu();
            String string = SFDarkfallConstants.aal(n);
            if (arrayList.contains(string)) continue;
            arrayList.add(string);
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }

    public int aus(int n) {
        int n2 = 0;
        for (bnv bnv2 : this.leq.values()) {
            int n3 = bnv2.axu();
            if (n3 != n) continue;
            ++n2;
        }
        return n2;
    }

    public void aae(cej cej2) {
        if (SFResourceConstants.erm(cej2.ResourceType) || SFResourceConstants.fdl(cej2.ResourceType)) {
            ++this.dvm;
        }
        if (cej2.ResourceType == SFResourceConstants.uei) {
            ++this.dvm;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Runnable runnable;
        while ((runnable = (Runnable)this.azbu.poll()) != null) {
            runnable.run();
        }
        if (this.ldz != null) {
            this.ldz.doTick(sFGameTime);
        }
        if (this.ldi != null && sFGameTime.TotalTime - this.ldi.TotalTime >= 1800.0) {
            this.eew();
            this.ldj = false;
            this.ldi = sFGameTime;
        }
        if (this.lec != null) {
            this.lec.doTick(sFGameTime);
        }
        this.eem();
        if (!this.lex.isEmpty() && SFGamelogicServerStatus.atr().ats()) {
            for (fax fax2 : this.lex) {
                if (!this.akm(fax2.fkx()) || this.lew.containsKey(fax2.fkx()) || this.lev.containsKey(fax2.fkx())) continue;
                bnv bnv2 = this.aks(fax2.fkx());
                if (bnv2 == null) {
                    assert (false);
                    continue;
                }
                nmc nmc2 = new nmc(this.awc());
                nmc nmc3 = null;
                nmc nmc4 = null;
                nmc3 = new nmc(bnv2.egt());
                nmc4 = new nmc(bnv2.egp().toString());
                if (this.akn(fax2.fkx()) && !this.akq(fax2.fkx()) && this.leq.size() > 1) {
                    bnv bnv3 = this.akr(fax2.fkx());
                    if (bnv3 != null) {
                        nmc nmc5 = new nmc(bnv3.egp().toString());
                        bnv3.aab(SFClanAccessLevelType.SupremeGeneral);
                        Object object = (gth)this.MessageDelegator.aap(3586, this.getGUID(), net.bpgk);
                        ((gth)object).ljp = bnv3.ego();
                        ((gth)object).ajvf = fax2.fkx();
                        ((gth)object).ajvg = SFClanMemberOperations.MemberSetAccessLevel.ordinal();
                        ((gth)object).esz = this.getGUID();
                        ((gth)object).ajvh = SFClanAccessLevelType.SupremeGeneral.ordinal();
                        this.MessageDelegator.abd((SFMessageBase)object);
                        nmc nmc6 = new nmc(SFClanAccessLevelType.SupremeGeneral.toString());
                        nmc3 = new nmc(bnv3.egt());
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED, nmc5, nmc6, nmc3, nmc4, nmc3, nmc2);
                        this.aaa(bnv3.ego(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED_PERSONAL, nmc5, nmc6, nmc4, nmc3, nmc2);
                        int n = SFClanRole.encode(EnumSet.allOf(SFClanRole.class));
                        this.aaa(bnv3.ego(), this.getGUID(), this.awc(), SFClanAccessLevelType.SupremeGeneral, n);
                        this.aas(bnv3.ego(), SFClanAccessLevelType.SupremeGeneral.ordinal());
                        for (cxd cxd2 : this.lej) {
                            if (cxd2 == null) continue;
                            cxd2.aao(bnv3);
                        }
                    } else {
                        for (Object object : this.leq.values()) {
                            if (object == bnv2 || this.lew.containsKey(((bnv)object).ego()) || this.lev.containsKey(((bnv)object).ego())) continue;
                            this.lev.put(((bnv)object).ego(), new nhz(this.MessageDelegator.fcs().TotalTime, null));
                        }
                    }
                }
                this.lev.put(fax2.fkx(), new nhz(this.MessageDelegator.fcs().TotalTime, fax2));
            }
            this.lex.clear();
        }
        if (this.dvm > 0 && sFGameTime.TotalTime > this.dvn + 3.0) {
            this.dvn = sFGameTime.TotalTime;
            this.dvm = 0;
            this.ldw.ehc();
        }
    }

    private void eem() {
        ArrayList arrayList;
        if (!this.lew.isEmpty()) {
            arrayList = null;
            for (nhz object : this.lew.values()) {
                if (!(this.MessageDelegator.fcs().TotalTime > (Double)object.bszv)) continue;
                if (arrayList == null) {
                    arrayList = ner.rzj();
                }
                arrayList.add(((fax)object.bszw).fkx());
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); ++i) {
                    this.aki((SFGUID)arrayList.get(i));
                }
            }
        }
        if (!this.lev.isEmpty()) {
            arrayList = null;
            for (Map.Entry entry : this.lev.entrySet()) {
                if (!(this.MessageDelegator.fcs().TotalTime > (Double)((nhz)entry.getValue()).bszv)) continue;
                if (arrayList == null) {
                    arrayList = ner.rzj();
                }
                arrayList.add((SFGUID)entry.getKey());
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); ++i) {
                    this.akj((SFGUID)arrayList.get(i));
                }
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.log() == 260) {
            man man2 = (man)sFMiddlewareMessage;
            switch (man2.qqw()) {
                case 999: {
                    this.aba(man2);
                    break;
                }
                case 2: {
                    this.abb(man2);
                    break;
                }
                case 3: {
                    this.abc(man2);
                    break;
                }
                case 900: {
                    this.aaz(man2);
                    break;
                }
                case 901: {
                    this.aay(man2);
                    break;
                }
                case 902: {
                    this.abd(man2);
                    break;
                }
                case 903: {
                    this.abf(man2);
                    break;
                }
                case 904: {
                    this.abg(man2);
                    break;
                }
                case 905: {
                    this.acd(man2);
                    break;
                }
                case 906: {
                    this.ace(man2);
                    break;
                }
                case 907: {
                    this.acc(man2);
                    break;
                }
                case 908: {
                    this.acf(man2);
                    break;
                }
                case 909: {
                    this.acg(man2);
                    break;
                }
                default: {
                    this.ldz.receiveMiddlewareMessage(sFMiddlewareMessage);
                    break;
                }
            }
        } else {
            super.receiveMiddlewareMessage(sFMiddlewareMessage);
        }
    }

    private void aba(man man2) {
        if (man2.qrc() == null) {
            nhv.aav(5, "SFClan", "handleForumIDSResult: SQLResult is null for " + String.valueOf(this));
            assert (false);
            return;
        }
        if (man2.qrc().lrj() == 0) {
            nop[] nopArray = man2.qrc().sql();
            if (nopArray == null) {
                nhv.aav(5, "SFClan", "handleForumIDSResult: Rows is null for " + String.valueOf(this));
                assert (false);
                return;
            }
            if (nopArray.length != 1) {
                nhv.aav(5, "SFClan", "handleForumIDSResult: Rows.length is " + nopArray.length + " for " + String.valueOf(this));
                return;
            }
            noj[] nojArray = nopArray[0].sqn();
            assert (nojArray != null);
            if (nojArray != null && nojArray.length == 3) {
                try {
                    this.ldm[0] = Integer.parseInt(nojArray[0].toString());
                    this.ldm[1] = Integer.parseInt(nojArray[1].toString());
                    this.ldm[2] = Integer.parseInt(nojArray[2].toString());
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFClan", "handleForumIDSResult() Parse Exception for clan :" + this.getGUID().getGUID() + " on IDs " + this.ldm[0] + ":" + this.ldm[1] + ":" + this.ldm[2]);
                }
            }
            return;
        }
        nhv.aav(5, "SFClan", "handleForumIDSResult() System couldn't load forum ids from db");
    }

    private void abb(man man2) {
        if (man2.qrc() == null) {
            nhv.aav(5, "SFClan", "handleBankPolicyResult: SQLResult is null for " + String.valueOf(this));
            assert (false);
            return;
        }
        if (man2.qrc().lrj() == 0) {
            nop[] nopArray = man2.qrc().sql();
            if (nopArray == null) {
                nhv.aav(5, "SFClan", "handleBankPolicyResult: Rows is null for " + String.valueOf(this));
                assert (false);
                return;
            }
            if (nopArray.length != 1) {
                nhv.aav(5, "SFClan", "handleBankPolicyResult: Rows.length is " + nopArray.length + " for " + String.valueOf(this));
                return;
            }
            noj[] nojArray = nopArray[0].sqn();
            assert (nojArray != null);
            if (nojArray != null && nojArray.length == 1) {
                try {
                    SFClanBankAccessPolicy sFClanBankAccessPolicy;
                    this.lek = sFClanBankAccessPolicy = SFClanBankAccessPolicy.getValueByOrdinal(Integer.parseInt(nojArray[0].toString()));
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFClan", "handleBankPolicyResult() Parse Exception for clan :" + this.getGUID().getGUID() + " on Bank Policy");
                }
            }
            return;
        }
        nhv.aav(5, "SFClan", "handleBankPolicyResult() System couldn't load clan bank policy from db");
    }

    private void abc(man man2) {
        Object object;
        int n;
        Object object2;
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            if (!this.lfw.isEmpty()) {
                SFGUID sFGUID = (SFGUID)this.lfw.remove(0);
                fck fck2 = (fck)this.MessageDelegator.aap(13878, this.GUID, sFGUID);
                fck2.aat(new SFGUID[0]);
                fck2.aaz(new String[0]);
                fck2.aba(new String[0]);
                fck2.abb(new String[0]);
                fck2.abc(new String[0]);
                fck2.abq(new int[0]);
                this.MessageDelegator.abd(fck2);
            }
            return;
        }
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFClan", "handleRecruitResult() error: " + noo2.lrj());
            if (!this.lfw.isEmpty()) {
                SFGUID sFGUID = (SFGUID)this.lfw.remove(0);
                fck fck3 = (fck)this.MessageDelegator.aap(13878, this.GUID, sFGUID);
                fck3.aat(new SFGUID[0]);
                fck3.aaz(new String[0]);
                fck3.aba(new String[0]);
                fck3.abb(new String[0]);
                fck3.abc(new String[0]);
                fck3.abq(new int[0]);
                this.MessageDelegator.abd(fck3);
            }
            return;
        }
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        bnn bnn2 = null;
        if (nopArray.length <= 0 && !this.lfw.isEmpty()) {
            SFGUID sFGUID = (SFGUID)this.lfw.remove(0);
            object2 = (fck)this.MessageDelegator.aap(13878, this.GUID, sFGUID);
            ((fck)object2).aat(new SFGUID[0]);
            ((fck)object2).aaz(new String[0]);
            ((fck)object2).aba(new String[0]);
            ((fck)object2).abb(new String[0]);
            ((fck)object2).abc(new String[0]);
            ((fck)object2).abq(new int[0]);
            this.MessageDelegator.abd((SFMessageBase)object2);
        }
        for (n = 0; n < nopArray.length; ++n) {
            object2 = nopArray[n];
            object = ((nop)object2).sqn();
            bnn2 = new bnn(this);
            for (int i = 0; i < ((noj[])object).length; ++i) {
                try {
                    switch (i) {
                        case 0: {
                            bnn2.dbz = net.dwn(Integer.parseInt(object[i].toString()));
                            break;
                        }
                        case 1: {
                            bnn2.LastName = object[i].toString();
                            break;
                        }
                        case 2: {
                            bnn2.FirstName = object[i].toString();
                            break;
                        }
                        case 3: {
                            bnn2.jhw = SFDarkfallConstants.aal(Integer.parseInt(object[i].toString()));
                            break;
                        }
                        case 4: {
                            bnn2.jgz = SFDarkfallConstants.aau(Integer.parseInt(object[i].toString()));
                            break;
                        }
                        case 5: {
                            if (this.lfv != 0) break;
                            this.lfv = Integer.parseInt(object[i].toString());
                            break;
                        }
                        case 6: {
                            if (object[i] == null) break;
                            bnn2.azfn = Long.parseLong(object[i].toString());
                            break;
                        }
                        case 7: {
                            if (object[i] == null) break;
                            bnn2.azft = object[i].toString();
                        }
                    }
                    continue;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            nhv.aav(5, "SFClan", "handleRecruitResult() DEBUG fields.length=" + ((noj[])object).length + " PlaytimeSeconds=" + bnn2.azfn + " PreviousAliases=" + bnn2.azft);
            this.lfn.add(bnn2);
        }
        if (this.lfn.isEmpty()) {
            return;
        }
        for (n = 0; n < this.lfn.size(); ++n) {
            object2 = ((bnn)this.lfn.get((int)n)).dbz;
            object = (ery)this.MessageDelegator.aap(12812, this.getGUID(), (SFGUID)object2);
            ((SFMessageBase)object).avf(true);
            ((ery)object).nhn = this.ldk;
            this.MessageDelegator.abd((SFMessageBase)object);
            this.lfm.add(this.ldk);
            ((bnn)this.lfn.get((int)n)).lge = this.ldk++;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kov() == 19968) {
            this.ldz.receiveMessage(sFMessageBase);
            return;
        }
        if (sFMessageBase.kov() == 18688 && sFMessageBase.kor() != 18727 && sFMessageBase.kor() != 18696 && sFMessageBase.kor() != 18759 && sFMessageBase.kor() != 18761) {
            this.lea.receiveMessage(sFMessageBase);
            return;
        }
        if (sFMessageBase.kov() == 24064) {
            if (sFMessageBase.kor() == 24069) {
                this.ldx.receiveMessage(sFMessageBase);
                return;
            }
            this.lee.receiveMessage(sFMessageBase);
            return;
        }
        if (sFMessageBase.kov() == 24832) {
            this.lef.receiveMessage(sFMessageBase);
            return;
        }
        if (sFMessageBase.kor() == 24330) {
            if (this.lei != null) {
                this.lei.aaa((glc)sFMessageBase);
            }
            return;
        }
        switch (sFMessageBase.kor()) {
            case 13954: 
            case 13955: 
            case 17431: {
                this.ldx.receiveMessage(sFMessageBase);
                break;
            }
            case 34568: {
                this.acc(SFResourceConstants.ccpf, ((qaq)sFMessageBase).ccsf);
                break;
            }
            case 30216: {
                this.aaa((emt)sFMessageBase);
                break;
            }
            case 30214: {
                this.aaa((emy)sFMessageBase);
                break;
            }
            case 13856: {
                this.lea.receiveMessage(sFMessageBase);
                break;
            }
            case 17417: 
            case 17428: 
            case 17430: {
                this.ldz.receiveMessage(sFMessageBase);
                break;
            }
            case 18742: 
            case 18744: {
                this.lea.receiveMessage(sFMessageBase);
                break;
            }
            case 13965: {
                this.aaa((fcu)sFMessageBase);
                break;
            }
            case 13863: {
                this.aaa((fal)sFMessageBase);
                break;
            }
            case 13861: {
                this.aaa((fan)sFMessageBase);
                break;
            }
            case 13871: 
            case 13873: {
                this.leb.receiveMessage(sFMessageBase);
                break;
            }
            case 13865: 
            case 13867: 
            case 13904: 
            case 18727: {
                this.led.receiveMessage(sFMessageBase);
                break;
            }
            case 13838: 
            case 13840: 
            case 13843: 
            case 13869: 
            case 13886: 
            case 13899: 
            case 13922: 
            case 13927: 
            case 13928: 
            case 13929: {
                this.lec.receiveMessage(sFMessageBase);
                break;
            }
            case 13945: {
                this.aad((fak)sFMessageBase);
                break;
            }
            case 13859: {
                this.aaa((eyx)sFMessageBase);
                break;
            }
            case 13834: {
                this.aaa((fat)sFMessageBase);
                break;
            }
            case 13828: {
                this.aaa((ezv)sFMessageBase);
                break;
            }
            case 13825: {
                this.aaa((fag)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 18759: {
                this.aaa((qac)sFMessageBase);
                break;
            }
            case 18761: {
                this.aaa((pzt)sFMessageBase);
                break;
            }
            case 13836: {
                this.aaa((fax)sFMessageBase);
                break;
            }
            case 13893: {
                this.aaa((fba)sFMessageBase);
                break;
            }
            case 13947: {
                this.aaa((fav)sFMessageBase);
                break;
            }
            case 13967: {
                this.aaa((knf)sFMessageBase);
                break;
            }
            case 13969: {
                this.aaa((kvj)sFMessageBase);
                break;
            }
            case 13845: {
                this.aaa((fbd)sFMessageBase);
                break;
            }
            case 13877: {
                this.aaa((fcj)sFMessageBase);
                break;
            }
            case 13888: {
                this.aaa((eyv)sFMessageBase);
                break;
            }
            case 13970: {
                this.aaa((knd)sFMessageBase);
                break;
            }
            case 13972: {
                this.aaa((kvk)sFMessageBase);
                break;
            }
            case 13974: {
                this.aaa((knh)sFMessageBase);
                break;
            }
            case 13848: {
                this.aaa((fcp)sFMessageBase);
                break;
            }
            case 13951: {
                this.aaa((fbp)sFMessageBase);
                break;
            }
            case 13850: {
                this.aaa((fdi)sFMessageBase);
                break;
            }
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 13854: {
                this.aaa((ezd)sFMessageBase);
                break;
            }
            case 2315: {
                this.aaa((euk)sFMessageBase);
                break;
            }
            case 2305: {
                this.aaa((euj)sFMessageBase);
                break;
            }
            case 13858: {
                this.aaa((faz)sFMessageBase);
                break;
            }
            case 13875: {
                this.aaa((fbf)sFMessageBase);
                break;
            }
            case 13897: {
                this.aaa((ezy)sFMessageBase);
                break;
            }
            case 13900: {
                this.aaa((fbc)sFMessageBase);
                break;
            }
            case 13964: {
                this.aaa((fdk)sFMessageBase);
                break;
            }
            case 13902: {
                this.aaa((ezw)sFMessageBase);
                break;
            }
            case 13915: 
            case 13919: 
            case 13925: 
            case 13949: {
                this.leg.receiveMessage(sFMessageBase);
                break;
            }
            case 26632: {
                this.aaa((gbr)sFMessageBase);
                break;
            }
            case 11109: {
                this.aaa((gvy)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 7193: {
                this.ldw.receiveMessage(sFMessageBase);
                break;
            }
            case 18696: {
                this.aaa((ewc)sFMessageBase);
                break;
            }
            case 26885: {
                this.aaa((gee)sFMessageBase);
                break;
            }
            case 13937: {
                this.aaa((eyr)sFMessageBase);
                break;
            }
            case 13941: {
                this.aaa((eyp)sFMessageBase);
                break;
            }
            case 13939: {
                this.aaa((eyt)sFMessageBase);
                break;
            }
            case 7955: {
                this.aab((fww)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ghb ghb2) {
        if (ghb2.fus == null) {
            nhv.aav(5, "SFClan", "handlePersistenceManagerApplyDataRequestMessage: Storable is null");
            assert (false);
            return;
        }
        if (ghb2.fus instanceof mbw) {
            this.leb.receiveMessage(ghb2);
        } else if (ghb2.fus instanceof mby) {
            this.lec.receiveMessage(ghb2);
        } else if (ghb2.fus instanceof mbx) {
            this.led.receiveMessage(ghb2);
        } else if (ghb2.fus instanceof mbs) {
            this.ldz.receiveMessage(ghb2);
        } else if (ghb2.fus instanceof mbu) {
            this.ldz.receiveMessage(ghb2);
        } else if (ghb2.fus instanceof mbq) {
            this.aab(ghb2);
        } else {
            nhv.aav(5, "SFClan", "handlePersistenceManagerApplyDataRequestMessage: Unhandled storable " + String.valueOf(ghb2.fus));
            assert (false);
        }
    }

    private void aaa(gvy gvy2) {
        SFGUID sFGUID = gvy2.aej();
        SFGUID sFGUID2 = gvy2.stv;
        SFGUID sFGUID3 = gvy2.ajzd;
        assert (sFGUID != null);
        assert (sFGUID3 != null);
        gvz gvz2 = (gvz)this.MessageDelegator.aap(11110, this.getGUID(), sFGUID);
        this.MessageDelegator.aab(gvy2, gvz2);
        bnv bnv2 = this.aks(sFGUID2);
        boolean bl = this.lev.containsKey(sFGUID3);
        boolean bl2 = this.lew.containsKey(sFGUID3);
        if (bnv2 == null || bl || bl2) {
            gvz2.ajzf = false;
            this.MessageDelegator.abd(gvz2);
            return;
        }
        bnv2 = this.aks(sFGUID3);
        bl = this.lev.containsKey(sFGUID3);
        bl2 = this.lew.containsKey(sFGUID3);
        if (bnv2 == null || bl || bl2) {
            gvz2.ajzf = false;
            this.MessageDelegator.abd(gvz2);
            return;
        }
        gvz2.ajzf = true;
        this.MessageDelegator.abd(gvz2);
    }

    private void aaa(fbc fbc2) {
        bnv bnv2 = this.aks(fbc2.aej());
        if (bnv2 == null) {
            return;
        }
        if (fbc2.dak != -1) {
            bnv2.afb(fbc2.dak);
            this.eew();
            if (!this.ldj) {
                this.ldi = this.MessageDelegator.fcs();
                this.ldj = true;
            }
        }
        if (fbc2.agph != -1) {
            bnv2.aie(fbc2.agph == 1);
        }
    }

    private void aaa(ezw ezw2) {
        ezx ezx2 = (ezx)this.MessageDelegator.aap(13903, this.getGUID(), ezw2.aej());
        this.MessageDelegator.aab(ezw2, ezx2);
        bnv bnv2 = this.aks(ezw2.mvx);
        if (bnv2 == null || this.lev.containsKey(ezw2.mvx) || this.lew.containsKey(ezw2.mvx)) {
            this.ley = ezx2;
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, ezw2.mvx);
            ery2.blt(-3);
            this.MessageDelegator.abd(ery2);
            return;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.SECURITY_OFFICER)) {
            ezx2.agn = 2;
            this.MessageDelegator.abd(ezx2);
            return;
        }
        ezx2.agn = 0;
        this.MessageDelegator.abd(ezx2);
    }

    private void aaa(ezy ezy2) {
        SFGUID sFGUID = ezy2.abpj;
        ezz ezz2 = (ezz)this.MessageDelegator.aap(13898, this.getGUID(), ezy2.aej());
        ezz2.agnm = this.ako(sFGUID);
        ezz2.agnl = this.akp(sFGUID);
        this.MessageDelegator.aab(ezy2, ezz2);
        this.MessageDelegator.abd(ezz2);
    }

    public boolean aaq(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.led == null) {
            return false;
        }
        if (this.led.anw(sFGUID)) {
            return true;
        }
        if (sFGUID2 == null) {
            return false;
        }
        bpm bpm2 = (bpm)this.lec.esa().get(sFGUID2);
        if (bpm2 == null) {
            return false;
        }
        return bpm2.maw == SFClanPoliticsTypes.ALLIED;
    }

    private void aad(fak fak2) {
        if (fak2.agoq == this.lat && fak2.agor == this.lau) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("New times are the same as the current setting."));
            return;
        }
        this.aae(fak2);
    }

    private void aaa(eyx eyx2) {
        eyy eyy2 = (eyy)this.MessageDelegator.aap(13860, this.getGUID(), eyx2.aej());
        this.MessageDelegator.aab(eyx2, eyy2);
        if (eyx2.afry == null) {
            eyy2.afsc = 11;
            this.MessageDelegator.abd(eyy2);
            return;
        }
        if (this.akm(eyx2.afry)) {
            eyy2.afsc = 1;
            this.MessageDelegator.abd(eyy2);
            return;
        }
        if (this.led.anw(eyx2.afry)) {
            eyy2.afsc = 1;
            this.MessageDelegator.abd(eyy2);
            return;
        }
        if (eyx2.abny == null) {
            eyy2.afsc = 11;
            this.MessageDelegator.abd(eyy2);
            return;
        }
        bpm bpm2 = (bpm)this.lec.esa().get(eyx2.abny);
        if (bpm2 == null) {
            eyy2.afsc = 11;
            this.MessageDelegator.abd(eyy2);
            return;
        }
        if (bpm2.maw != SFClanPoliticsTypes.ALLIED) {
            eyy2.afsc = 11;
            this.MessageDelegator.abd(eyy2);
            return;
        }
        if (this.leb.eri().contains(eyx2.afry)) {
            eyy2.afsc = 24;
            this.MessageDelegator.abd(eyy2);
            return;
        }
        if (this.ako(eyx2.afry)) {
            eyy2.afsc = 3;
            this.MessageDelegator.abd(eyy2);
            return;
        }
        eyy2.afsc = 1;
        this.MessageDelegator.abd(eyy2);
    }

    private void aaa(ezd ezd2) {
        int[] nArray = new int[ezd2.jni.length];
        int[] nArray2 = ezd2.jni;
        if (this.ldm != null && this.ldm.length != 0) {
            for (var4_4 = 0; var4_4 < nArray2.length; ++var4_4) {
                nArray[var4_4] = this.ldm[nArray2[var4_4]];
            }
        } else {
            for (var4_4 = 0; var4_4 < nArray2.length; ++var4_4) {
                nArray[var4_4] = -1;
            }
        }
        eze eze2 = (eze)this.MessageDelegator.aap(13855, this.getGUID(), ezd2.aej());
        eze2.jni = nArray;
        eze2.ldl = this.ldl;
        this.MessageDelegator.abd(eze2);
    }

    public int een() {
        return this.leq.size();
    }

    private void aaa(fat fat2) {
        Object object;
        int n;
        int[] nArray = fat2.aboo;
        SFGUID sFGUID = fat2.aglw;
        SFGUID[] sFGUIDArray = fat2.abyi;
        int[] nArray2 = new int[nArray.length];
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null) {
            this.aaa(SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal(), SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal(), nArray2, fat2);
            return;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.PERSONNEL_MANAGER)) {
            this.aaa(SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal(), SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal(), nArray2, fat2);
            return;
        }
        block5: for (n = 0; n < sFGUIDArray.length; ++n) {
            SFGUID sFGUID2 = sFGUIDArray[n];
            if (this.leq.containsKey(sFGUID2)) {
                nArray2[n] = SFClanOperationsResult.TARGET_PLAYER_ALREADY_MEMBER.ordinal();
                continue;
            }
            if (this.ako(sFGUID2)) {
                nArray2[n] = SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal();
                continue;
            }
            if (this.akp(sFGUID2)) {
                nArray2[n] = SFClanOperationsResult.TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST.ordinal();
                continue;
            }
            if (this.ler.containsKey(sFGUID2)) {
                nArray2[n] = SFClanOperationsResult.PLAYER_APPLICATION_ALREADY_HANDLED.ordinal();
                continue;
            }
            if (!SFClanMemberOperations.isValidOrdinal(nArray[n])) {
                nArray2[n] = SFClanOperationsResult.INVALID_OPERATION.ordinal();
                continue;
            }
            object = SFClanMemberOperations.Values[nArray[n]];
            switch (knb.azfd[((Enum)object).ordinal()]) {
                case 1: {
                    nArray2[n] = 100;
                    continue block5;
                }
                case 2: {
                    nmc nmc2 = new nmc(this.awc());
                    this.aaa(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_APPLICATION_REJECTED, nmc2);
                    nArray2[n] = SFClanOperationsResult.PLAYER_APPLICATION_REJECTED.ordinal();
                    continue block5;
                }
                case 3: {
                    if (!this.aas(sFGUID2, sFGUID)) {
                        nArray2[n] = SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal();
                        continue block5;
                    }
                    nmc nmc2 = new nmc(this.awc());
                    nmc nmc3 = new nmc(bnv2.egt());
                    nmc nmc4 = bnv2.egp().getAccessLevelNameUtterance();
                    this.aaa(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_PERSONAL, nmc4, nmc3, nmc2);
                    nArray2[n] = SFClanOperationsResult.TARGET_PLAYER_BANNED.ordinal();
                    continue block5;
                }
                default: {
                    nArray2[n] = SFClanOperationsResult.INVALID_OPERATION.ordinal();
                }
            }
        }
        n = 0;
        for (int i = 0; i < nArray2.length; ++i) {
            if (nArray2[i] != 100) continue;
            object = (ezu)this.MessageDelegator.aap(13827, this.getGUID(), sFGUIDArray[i]);
            ((ezu)object).awg(true);
            this.MessageDelegator.abd((SFMessageBase)object);
            this.ler.put(sFGUIDArray[i], new nlc(i, sFGUID, new nhz(fat2, nArray2)));
            n = 1;
        }
        if (n == 0) {
            this.aaa(SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal(), -1, nArray2, fat2);
        }
    }

    private void aaa(emt emt2) {
        this.hna = emt2.ckl();
        this.ldr = emt2.eeu();
        emu emu2 = (emu)this.MessageDelegator.aap(30217, this.getGUID(), emt2.aej());
        emu2.akv(this.ldr);
        this.MessageDelegator.abd(emu2);
    }

    private void aaa(emy emy2) {
        emz emz2 = (emz)this.MessageDelegator.aap(30215, this.getGUID(), emy2.aej());
        emz2.akv(this.ldr);
        emz2.ajo(this.hna);
        this.MessageDelegator.abd(emz2);
    }

    private void aaa(ezv ezv2) {
        nlc nlc2 = (nlc)this.ler.get(ezv2.aej());
        if (nlc2 == null) {
            assert (false);
            return;
        }
        int n = (Integer)nlc2.bszv;
        nhz nhz2 = (nhz)nlc2.bszx;
        fat fat2 = (fat)nhz2.bszv;
        int[] nArray = (int[])nhz2.bszw;
        if (ezv2.auz() != null) {
            if (SFClanConstants.cmwt.equals(ezv2.auz())) {
                nArray[n] = SFClanOperationsResult.TARGET_PLAYER_ON_TUTORIAL_ISLAND.ordinal();
                if (!fat2.agow) {
                    this.aaa((SFGUID)nlc2.bszw, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_APPLICATION_TARGET_ON_TUTORIAL_ISLAND, new nly(ezv2.awc()));
                }
            } else {
                nArray[n] = SFClanOperationsResult.PLAYER_ALREADY_HAS_CLAN.ordinal();
            }
            this.ler.remove(ezv2.aej());
            boolean bl = true;
            for (int n2 : nArray) {
                if (n2 != 100) continue;
                bl = false;
            }
            if (bl) {
                this.aaa(SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal(), -1, nArray, fat2);
            }
            return;
        }
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), ezv2.aej());
        ery2.blt(-2);
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        if (erz2.hqo() == -3) {
            if (this.ley == null) {
                return;
            }
            SFGUID sFGUID = erz2.auz();
            if (sFGUID == null || !this.ala(sFGUID)) {
                this.ley.agn = 1;
                this.MessageDelegator.abd(this.ley);
                this.ley = null;
                return;
            }
            EnumSet enumSet = SFClanRole.decode(erz2.krt(), SFClanRole.class);
            if (!enumSet.contains((Object)SFClanRole.SECURITY_OFFICER)) {
                this.ley.agn = 2;
                this.MessageDelegator.abd(this.ley);
                this.ley = null;
                return;
            }
            this.ley.agn = 0;
            this.MessageDelegator.abd(this.ley);
            this.ley = null;
            return;
        }
        if (erz2.hqo() == -2) {
            SFGUID sFGUID = erz2.aej();
            nlc nlc2 = (nlc)this.ler.get(sFGUID);
            if (nlc2 == null) {
                assert (false);
                return;
            }
            int n = (Integer)nlc2.bszv;
            SFGUID sFGUID2 = (SFGUID)nlc2.bszw;
            nhz nhz2 = (nhz)nlc2.bszx;
            fat fat2 = (fat)nhz2.bszv;
            int[] nArray = (int[])nhz2.bszw;
            boolean bl = SFDarkfallAlignmentRules.eka(erz2.ayu());
            if (this.isLawful() != bl || !this.leg.enr(erz2.axu())) {
                nhv.acv("SFClan", "handleCharacterNamedPropertiesResponseMessage: Applicant is no longer eligible.");
                this.ler.remove(sFGUID);
                return;
            }
            bnv bnv2 = new bnv();
            bnv2.aab(SFClanAccessLevelType.Recruit);
            bnv2.aaa(this.aac(SFClanAccessLevelType.Recruit));
            bnv2.ali(sFGUID);
            bnv2.afb(erz2.aqf());
            bnv2.agl(erz2.axu());
            bnv2.agm(erz2.axw());
            bnv2.acw(erz2.avw());
            bnv2.acx(erz2.avy());
            bnv2.aid(erz2.bla());
            bnv2.agk(erz2.axt());
            bnv2.aie(erz2.bas());
            this.leq.put(sFGUID, bnv2);
            fbx fbx2 = (fbx)this.MessageDelegator.aap(13833, this.getGUID(), sFGUID);
            fbx2.awi(true);
            fbx2.cld(bnv2.egp().ordinal());
            fbx2.avd(bnv2.egr());
            fbx2.ahp(this.getGUID());
            fbx2.acy(this.awc());
            this.MessageDelegator.abd(fbx2);
            this.eew();
            this.eej();
            this.aaa(sFGUID, sFGUID2, SFClanMemberOperations.MemberJoin);
            epk epk2 = (epk)this.MessageDelegator.aap(21510, this.getGUID(), net.bozk);
            epk2.fne = SFClanAccessLevelType.Recruit.ordinal();
            epk2.dfe = sFGUID.getObjectSpaceGUID();
            epk2.fjk = this.awc();
            epk2.esz = this.getGUID();
            this.MessageDelegator.abd(epk2);
            this.lea.aae(bnv2);
            this.ldz.aae(bnv2);
            this.leb.aae(bnv2);
            this.lec.aae(bnv2);
            this.lee.aae(bnv2);
            nmc nmc2 = null;
            nmc nmc3 = null;
            bnv bnv3 = (bnv)this.leq.get(sFGUID2);
            if (bnv3 != null) {
                nmc2 = new nmc(bnv3.egt());
                nmc3 = new nmc(bnv3.egp().getAccessLevelName());
            } else {
                nmc2 = new nmc("Unknown.");
                nmc3 = new nmc("No Member.");
            }
            nmc nmc4 = new nmc(bnv2.egt());
            nmc nmc5 = new nmc(this.awc());
            if (!fat2.agow) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_JOINED, nmc4, nmc5, nmc2, nmc3);
                this.aaa(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_JOINED_PERSONAL, nmc5);
            } else {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_INVITATION_ACCEPTED, nmc4, nmc5, nmc2, nmc3);
                this.aaa(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_INVITATION_ACCEPTED_PERSONAL, nmc2, nmc4, nmc5);
            }
            this.ler.remove(sFGUID);
            nArray[n] = SFClanOperationsResult.PLAYER_APPLICATION_ACCEPTED.ordinal();
            boolean bl2 = true;
            for (int n2 : nArray) {
                if (n2 != 100) continue;
                bl2 = false;
            }
            if (bl2) {
                this.aaa(SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal(), -1, nArray, fat2);
            }
            return;
        }
        if (this.lfm.contains(erz2.hqo())) {
            if (this.lfm.remove(erz2.hqo())) {
                if (this.lfw.isEmpty()) {
                    nhv.aav(5, "SFClan", "handleCharacterNamedPropertiesResponseMessage() no GUID for requesting Recruits!!");
                    return;
                }
                for (SFGUID[] sFGUIDArray : this.lfn) {
                    if (sFGUIDArray.lge != erz2.hqo()) continue;
                    sFGUIDArray.dak = erz2.aqf();
                }
                if (this.lfm.isEmpty()) {
                    SFGUID[] sFGUIDArray;
                    int n = this.lfn.size();
                    sFGUIDArray = new SFGUID[n];
                    String[] stringArray = new String[n];
                    String[] stringArray2 = new String[n];
                    String[] stringArray3 = new String[n];
                    String[] stringArray4 = new String[n];
                    int[] nArray = new int[n];
                    int[] nArray2 = new int[n];
                    long[] lArray = new long[n];
                    Object[] objectArray = new String[n];
                    for (int i = 0; i < this.lfn.size(); ++i) {
                        sFGUIDArray[i] = ((bnn)this.lfn.get((int)i)).dbz;
                        stringArray[i] = ((bnn)this.lfn.get((int)i)).LastName;
                        stringArray2[i] = ((bnn)this.lfn.get((int)i)).FirstName;
                        stringArray3[i] = ((bnn)this.lfn.get((int)i)).jhw;
                        stringArray4[i] = ((bnn)this.lfn.get((int)i)).jgz;
                        nArray[i] = ((bnn)this.lfn.get((int)i)).dak;
                        nArray2[i] = ((bnn)this.lfn.get((int)i)).lgd;
                        lArray[i] = ((bnn)this.lfn.get((int)i)).azfn;
                        objectArray[i] = ((bnn)this.lfn.get((int)i)).azft != null ? ((bnn)this.lfn.get((int)i)).azft : "";
                    }
                    SFGUID sFGUID = (SFGUID)this.lfw.remove(0);
                    if (sFGUID == null) {
                        nhv.aav(5, "SFClan", "handleCharacterNamedPropertiesResponseMessage() requesting GUID for requesting Recruits is NULL!!");
                        return;
                    }
                    fck fck2 = (fck)this.MessageDelegator.aap(13878, this.GUID, sFGUID);
                    fck2.aat(sFGUIDArray);
                    fck2.aaz(stringArray);
                    fck2.aba(stringArray2);
                    fck2.abb(stringArray3);
                    fck2.abc(stringArray4);
                    fck2.abq(nArray);
                    fck2.abr(nArray2);
                    fck2.aaf(lArray);
                    fck2.aci((String[])objectArray);
                    nhv.aav(5, "SFClan", "handleCharacterNamedPropertiesResponseMessage() DEBUG sending playtimeSeconds=" + Arrays.toString(lArray) + " previousAliases=" + Arrays.toString(objectArray));
                    this.MessageDelegator.abd(fck2);
                    this.lfn.clear();
                }
            }
            return;
        }
        fax fax2 = (fax)this.let.remove(erz2.hqo());
        if (fax2 != null) {
            nmc nmc6 = null;
            nmc nmc7 = null;
            bnv bnv4 = this.aks(fax2.ktz());
            if (bnv4 != null) {
                nmc6 = new nmc(bnv4.egt());
                nmc7 = new nmc(bnv4.egp().toString());
            } else {
                nmc6 = new nmc("Unknown Name");
                nmc7 = new nmc("Unknown Rank");
            }
            nmc nmc8 = new nmc(erz2.avw() + " " + erz2.avy());
            nmc nmc9 = null;
            nmc nmc10 = null;
            if (erz2.auz() == null || erz2.awc() == null) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_NOCLAN, nmc7, nmc6, nmc8);
            } else {
                nmc9 = new nmc(SFClanAccessLevelType.getValueByOrdinal(erz2.ava()).toString());
                nmc10 = new nmc(erz2.awc());
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED, nmc7, nmc6, nmc9, nmc8, nmc10);
            }
            if (this.leq.containsKey(fax2.fkx()) && !this.lew.containsKey(fax2.fkx()) && !this.lev.containsKey(fax2.fkx())) {
                this.lew.put(fax2.fkx(), new nhz(this.MessageDelegator.fcs().TotalTime + 900.0, fax2));
            }
            return;
        }
        fax2 = (fax)this.les.remove(erz2.hqo());
        if (fax2 != null) {
            nmc nmc11 = null;
            nmc nmc12 = null;
            bnv bnv5 = this.aks(fax2.ktz());
            if (bnv5 != null) {
                nmc11 = new nmc(bnv5.egt());
                nmc12 = new nmc(bnv5.egp().toString());
            } else {
                nmc11 = new nmc("Unknown Name");
                nmc12 = new nmc("Unknown Rank");
            }
            nmc nmc13 = new nmc(erz2.avw() + " " + erz2.avy());
            nmc nmc14 = null;
            nmc nmc15 = null;
            if (erz2.auz() == null || erz2.awc() == null || this.getGUID().equals(erz2.auz())) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED_NOCLAN, nmc12, nmc11, nmc13);
            } else {
                nmc14 = new nmc(SFClanAccessLevelType.getValueByOrdinal(erz2.ava()).toString());
                nmc15 = new nmc(erz2.awc());
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED, nmc12, nmc11, nmc14, nmc15, nmc13);
            }
            return;
        }
    }

    private void aaa(int n, int n2, int[] nArray, fat fat2) {
        int n3;
        if (!SFClanOperationsResult.isValidOrdinal(n)) {
            return;
        }
        if (n == SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal()) {
            if (n2 == SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()) {
                return;
            }
            if (n2 == SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal()) {
                return;
            }
            return;
        }
        SFGUID[] sFGUIDArray = fat2.abyi;
        if (sFGUIDArray == null || nArray == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        block6: for (n3 = 0; n3 < nArray.length; ++n3) {
            int n4 = nArray[n3];
            SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.getValueByOrdinal(n4);
            int n5 = sFGUIDArray[n3].getObjectSpaceGUID();
            switch (sFClanOperationsResult) {
                case PLAYER_APPLICATION_ACCEPTED: {
                    arrayList.add(n5);
                    continue block6;
                }
                case TARGET_PLAYER_BANNED: {
                    arrayList2.add(n5);
                }
                case PLAYER_APPLICATION_REJECTED: {
                    arrayList3.add(n5);
                    continue block6;
                }
                case TARGET_PLAYER_ALREADY_MEMBER: 
                case PLAYER_APPLICATION_ALREADY_HANDLED: 
                case PLAYER_ALREADY_HAS_CLAN: 
                case TARGET_PLAYER_ON_TUTORIAL_ISLAND: 
                case PLAYER_ALREADY_BANNED: 
                case INVALID_OPERATION: 
                case TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST: {
                    continue block6;
                }
            }
        }
        if (arrayList3.size() > 0) {
            this.abq(arrayList3);
        }
        if (arrayList.size() > 0) {
            this.abr(arrayList);
        }
        for (n3 = 0; n3 < arrayList2.size(); ++n3) {
            this.aut((Integer)arrayList2.get(n3));
        }
        fau fau2 = (fau)this.MessageDelegator.aap(13835, this.getGUID(), fat2.aej());
        this.MessageDelegator.aab(fat2, fau2);
        fau2.agoy = fat2.abyi;
        fau2.agoz = n2;
        fau2.gqi = n;
        fau2.aboy = nArray;
        this.MessageDelegator.abd(fau2);
    }

    private void aut(int n) {
        String string = "Insert into clan_banned_list(GameID,WorldID,ClanGUID,CharacterID) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.GUID.getGUID() + "," + n + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.aab(mam2);
    }

    private void abq(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); ++i) {
            stringBuffer.append(list.get(i));
            if (i >= list.size() - 1) continue;
            stringBuffer.append(",");
        }
        String string = "Delete from clan_application_list Where ClanGUID=" + this.GUID.getGUID() + " and   CharacterID In (" + String.valueOf(stringBuffer) + ")  and   WorldID=" + SFDarkfallConfig.abkx + " and   GameID=" + SFDarkfallConfig.abkw;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.aab(mam2);
    }

    private void abr(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); ++i) {
            stringBuffer.append(list.get(i));
            if (i >= list.size() - 1) continue;
            stringBuffer.append(",");
        }
        String string = "Delete from clan_application_list Where CharacterID In (" + String.valueOf(stringBuffer) + ")  and   WorldID=" + SFDarkfallConfig.abkx + " and   GameID=" + SFDarkfallConfig.abkw;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.aab(mam2);
    }

    private void eeo() {
    }

    private void aaa(fag fag2) {
        fah fah2 = (fah)this.MessageDelegator.aap(13826, this.getGUID(), fag2.aej());
        fah2.ckp(this.lem);
        fah2.aku(this.ldo);
        fah2.ahp(this.getGUID());
        fah2.acy(this.fjk);
        fah2.ckz(this.leq.size());
        fah2.ava(this.len);
        fah2.avb(this.leo);
        fah2.cla(this.lea.eic());
        fah2.aax(this.eel());
        fah2.clb(this.efj());
        fah2.clc(this.efk());
        fah2.awy(this.ldx.erf());
        fah2.ckj(this.bbc().ordinal());
        fah2.avu(this.isLawful());
        fah2.abe(this.leg.ehk());
        fah2.abf(this.unp().toArray(new SFGUID[0]));
        this.MessageDelegator.aab(fag2, fah2);
        this.MessageDelegator.abd(fah2);
    }

    public boolean isLawful() {
        return this.leg.isLawful();
    }

    public SFRaceAlliance bbc() {
        return this.leg.bbc();
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, String string, SFClanAccessLevelType sFClanAccessLevelType, int n) {
        fbx fbx2 = (fbx)this.MessageDelegator.aap(13833, this.getGUID(), sFGUID);
        fbx2.awi(false);
        fbx2.cld(sFClanAccessLevelType.ordinal());
        fbx2.ahp(sFGUID2);
        fbx2.acy(string);
        fbx2.avd(n);
        this.MessageDelegator.abd(fbx2);
    }

    /*
     * WARNING - void declaration
     */
    private void aaa(fax fax2) {
        SFClanOperationsResult sFClanOperationsResult;
        int n = fax2.kuz();
        if (!SFClanMemberOperations.isValidOrdinal(n)) {
            nhv.aav(5, "SFClan", "handleClanMemberManagementRequestMessage() ClanOPerationType : " + n + " is not valid.");
            assert (false);
            return;
        }
        SFClanMemberOperations sFClanMemberOperations = SFClanMemberOperations.values()[n];
        if (sFClanMemberOperations == SFClanMemberOperations.MemberDeletedCharacter) {
            this.lex.add(fax2);
            return;
        }
        int n2 = fax2.kuy();
        if (!SFClanAccessLevelType.isValidOrdinal(n2)) {
            nhv.aav(5, "SFClan", "handleClanMemberManagementRequestMessage() AccessLevel : " + n2 + " is not valid.");
            assert (false);
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.values()[n2];
        boolean bl = false;
        if (sFClanMemberOperations.ordinal() == SFClanMemberOperations.MemberBan.ordinal() || sFClanMemberOperations.ordinal() == SFClanMemberOperations.MemberUnban.ordinal()) {
            bl = true;
        }
        if (!(sFClanOperationsResult = this.aaa(sFClanMemberOperations, fax2.fkx(), fax2.ktz(), sFClanAccessLevelType, bl)).isSuccessFull()) {
            this.aaa(fax2, sFClanOperationsResult);
            return;
        }
        bnv bnv2 = this.aks(fax2.fkx());
        bnv bnv3 = this.aks(fax2.ktz());
        nmc nmc2 = new nmc(bnv3.egt());
        nmc nmc3 = new nmc(bnv3.egp().toString());
        nmc nmc4 = new nmc(this.awc());
        nmc nmc5 = null;
        nmc nmc6 = null;
        if (bnv2 != null) {
            nmc5 = new nmc(bnv2.egt());
            nmc6 = new nmc(bnv2.egp().toString());
        }
        switch (sFClanMemberOperations) {
            case MemberBan: {
                if (this.lew.containsKey(fax2.fkx())) {
                    this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (this.lev.containsKey(fax2.fkx())) {
                    this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (!this.akm(fax2.fkx())) {
                    this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (!this.aas(fax2.fkx(), fax2.ktz())) {
                    this.aaa(fax2, SFClanOperationsResult.PLAYER_ALREADY_BANNED);
                    break;
                }
                this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_BANNED);
                this.ade(fax2.fkx(), fax2.ktz());
                break;
            }
            case MemberUnban: {
                this.aat(fax2.fkx(), fax2.ktz());
                this.aaa(fax2.fkx(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED_PERSONAL, nmc3, nmc2, nmc4);
                this.aaa(fax2, SFClanOperationsResult.PLAYER_UNBANNED);
                ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), fax2.fkx());
                ery2.blt(this.leu);
                this.MessageDelegator.abd(ery2);
                this.les.put(this.leu, fax2);
                ++this.leu;
                break;
            }
            case MemberKick: {
                void object2;
                if (!this.akm(fax2.fkx())) {
                    this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (this.lew.containsKey(fax2.fkx())) {
                    this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (this.lev.containsKey(fax2.fkx())) {
                    this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                bnv bnv4 = this.aks(fax2.fkx());
                bnv4.aaa(EnumSet.noneOf(SFClanRole.class));
                this.lew.put(fax2.fkx(), new nhz(this.MessageDelegator.fcs().TotalTime + 900.0, fax2));
                this.aaa(fax2, SFClanOperationsResult.OPERATION_SUCCESSFULL);
                cxd[] cxdArray = this.lej;
                int n3 = cxdArray.length;
                boolean bl2 = false;
                while (object2 < n3) {
                    cxd cxd2 = cxdArray[object2];
                    if (cxd2 != null) {
                        cxd2.aao(bnv2);
                    }
                    ++object2;
                }
                break;
            }
            case MemberLeave: {
                Object object;
                if (!this.akm(fax2.fkx())) {
                    this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    return;
                }
                if (this.lew.containsKey(fax2.fkx())) {
                    this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (this.lev.containsKey(fax2.fkx())) {
                    this.aaa(fax2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                for (cxd cxd3 : this.lej) {
                    if (cxd3 == null) continue;
                    cxd3.aao(bnv2);
                }
                if (this.akn(fax2.fkx()) && !this.akq(fax2.fkx()) && this.leq.size() > 1) {
                    object = this.akr(fax2.fkx());
                    if (object != null) {
                        nmc nmc7 = new nmc(((bnv)object).egp().toString());
                        ((bnv)object).aab(SFClanAccessLevelType.SupremeGeneral);
                        gth gth2 = (gth)this.MessageDelegator.aap(3586, this.getGUID(), net.bpgk);
                        gth2.ljp = ((bnv)object).ego();
                        gth2.ajvf = fax2.fkx();
                        gth2.ajvg = SFClanMemberOperations.MemberSetAccessLevel.ordinal();
                        gth2.esz = this.getGUID();
                        gth2.ajvh = SFClanAccessLevelType.SupremeGeneral.ordinal();
                        this.MessageDelegator.abd(gth2);
                        nmc nmc8 = new nmc(SFClanAccessLevelType.SupremeGeneral.toString());
                        nmc5 = new nmc(((bnv)object).egt());
                        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED, nmc7, nmc8, nmc5, nmc3, nmc2, nmc4);
                        this.aaa(((bnv)object).ego(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED_PERSONAL, nmc7, nmc8, nmc3, nmc2, nmc4);
                        int n4 = SFClanRole.encode(EnumSet.allOf(SFClanRole.class));
                        this.aaa(((bnv)object).ego(), this.getGUID(), this.awc(), SFClanAccessLevelType.SupremeGeneral, n4);
                        this.aas(((bnv)object).ego(), SFClanAccessLevelType.SupremeGeneral.ordinal());
                        for (cxd cxd4 : this.lej) {
                            if (cxd4 == null) continue;
                            cxd4.aao((bnv)object);
                        }
                    } else {
                        for (bnv bnv5 : this.leq.values()) {
                            if (bnv5 == bnv2 || this.lew.containsKey(bnv5.ego()) || this.lev.containsKey(bnv5.ego())) continue;
                            this.lev.put(bnv5.ego(), new nhz(this.MessageDelegator.fcs().TotalTime, null));
                        }
                    }
                }
                object = this.aks(fax2.fkx());
                ((bnv)object).aaa(EnumSet.noneOf(SFClanRole.class));
                this.lev.put(fax2.fkx(), new nhz(this.MessageDelegator.fcs().TotalTime + 900.0, fax2));
                this.aaa(fax2, SFClanOperationsResult.OPERATION_SUCCESSFULL);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public void aaa(SFGUID sFGUID, SFClanAccessLevelType sFClanAccessLevelType) {
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null) {
            return;
        }
        bnv2.aab(sFClanAccessLevelType);
        this.aaa(bnv2.ego(), this.getGUID(), this.awc(), sFClanAccessLevelType, SFClanRole.encode(this.auw(bnv2.ego().getObjectSpaceGUID())));
        this.aas(bnv2.ego(), sFClanAccessLevelType.ordinal());
        for (cxd cxd2 : this.lej) {
            if (cxd2 == null) continue;
            cxd2.aao(bnv2);
        }
    }

    private void aaa(fba fba2) {
        SFGUID sFGUID = fba2.aglw;
        int n = fba2.afoz;
        SFGUID[] sFGUIDArray = fba2.abyi;
        int[] nArray = fba2.abop;
        int[] nArray2 = fba2.aboq;
        if (sFGUIDArray.length != nArray.length || nArray.length != nArray2.length) {
            int[] nArray3 = new int[]{SFClanOperationsResult.INVALID_OPERATION.ordinal()};
            this.aaa(fba2, nArray3, false);
            return;
        }
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null || this.lew.containsKey(sFGUID) || this.lev.containsKey(sFGUID)) {
            int[] nArray4 = new int[]{SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()};
            this.aaa(fba2, nArray4, false);
            return;
        }
        if (!SFClanAccessLevelType.isValidOrdinal(n)) {
            int[] nArray5 = new int[]{SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal()};
            this.aaa(fba2, nArray5, false);
            return;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.DIRECTOR)) {
            int[] nArray6 = new int[]{SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal()};
            this.aaa(fba2, nArray6, false);
            return;
        }
        nmc nmc2 = new nmc(bnv2.egt());
        nmc nmc3 = new nmc(bnv2.egp().toString());
        nmc nmc4 = new nmc(this.awc());
        boolean bl = false;
        boolean bl2 = false;
        SFClanMemberOperations sFClanMemberOperations = SFClanMemberOperations.MemberSetAccessLevel;
        int[] nArray7 = new int[sFGUIDArray.length];
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            SFGUID sFGUID2 = sFGUIDArray[i];
            int n2 = nArray[i];
            int n3 = nArray2[i];
            SFClanAccessLevelType sFClanAccessLevelType = null;
            SFClanAccessLevelType sFClanAccessLevelType2 = null;
            bnv bnv3 = this.aks(sFGUID2);
            if (bnv3 == null) {
                nArray7[i] = SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER.ordinal();
                continue;
            }
            if (!SFClanAccessLevelType.isValidOrdinal(n2)) {
                nArray7[i] = SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal();
                continue;
            }
            sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n2);
            if (!SFClanAccessLevelType.isValidOrdinal(n3)) {
                nArray7[i] = SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal();
                continue;
            }
            sFClanAccessLevelType2 = SFClanAccessLevelType.getValueByOrdinal(n3);
            if (bnv3.egp().ordinal() != sFClanAccessLevelType.ordinal()) {
                nArray7[i] = SFClanOperationsResult.PLAYER_RANK_ALREADY_CHANGED.ordinal();
                continue;
            }
            bl = sFGUID.equals(sFGUID2);
            bl2 = bnv2.egp().canPerformMemberOperation(bnv2.ayk(), sFClanMemberOperations, sFClanAccessLevelType, bl, sFClanAccessLevelType2);
            if (!bl2) {
                nArray7[i] = SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal();
                continue;
            }
            if (bnv3.bas() && sFClanAccessLevelType2.ordinal() >= SFClanAccessLevelType.getHighestRankForTrialAccount()) {
                nArray7[i] = SFClanOperationsResult.TARGET_MEMBER_IS_TRIAL_ACCOUNT_AND_CANNOT_BE_PROMOTED.ordinal();
                continue;
            }
            nmc nmc5 = new nmc(bnv3.egp().toString());
            nArray7[i] = this.aaa(sFGUID2, sFGUID, sFClanAccessLevelType2).ordinal();
            if (nArray7[i] != SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()) continue;
            nmc nmc6 = new nmc(bnv3.egp().toString());
            nmc nmc7 = null;
            nmc7 = new nmc(bnv3.egt());
            if (sFClanAccessLevelType2.ordinal() > sFClanAccessLevelType.ordinal()) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED, nmc5, nmc6, nmc7, nmc3, nmc2, nmc4);
                this.aaa(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED_PERSONAL, nmc5, nmc6, nmc3, nmc2, nmc4);
                nArray7[i] = SFClanOperationsResult.PROMOTION_OPERATION_SUCCESSFULL.ordinal();
            } else {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_DEMOTED, nmc5, nmc6, nmc7, nmc3, nmc2, nmc4);
                this.aaa(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_DEMOTED_PERSONAL, nmc5, nmc6, nmc3, nmc2, nmc4);
                nArray7[i] = SFClanOperationsResult.DEMOTION_OPERATION_SUCCESSFULL.ordinal();
            }
            this.aaa(sFGUID2, this.getGUID(), this.awc(), sFClanAccessLevelType2, SFClanRole.encode(this.auw(sFGUID2.getObjectSpaceGUID())));
            this.aas(sFGUID2, sFClanAccessLevelType2.ordinal());
            for (cxd cxd2 : this.lej) {
                if (cxd2 == null) continue;
                cxd2.aao(bnv3);
            }
        }
        this.aaa(fba2, nArray7, true);
    }

    private void aaa(fav fav2) {
        SFGUID sFGUID = fav2.kuv();
        EnumSet enumSet = this.auw(sFGUID.getObjectSpaceGUID());
        if (!enumSet.contains((Object)SFClanRole.DIRECTOR)) {
            return;
        }
        boolean bl = !enumSet.contains((Object)SFClanRole.DIRECTOR);
        int[] nArray = new int[fav2.kuw().length];
        for (int i = 0; i < fav2.kuw().length; ++i) {
            SFGUID sFGUID2 = fav2.kuw()[i];
            if (this.auy(sFGUID2.getObjectSpaceGUID()).equals((Object)SFClanAccessLevelType.SupremeGeneral)) continue;
            bnv bnv2 = this.aks(sFGUID2);
            EnumSet enumSet2 = this.auw(sFGUID2.getObjectSpaceGUID());
            EnumSet enumSet3 = SFClanRole.decode(fav2.kux()[i], SFClanRole.class);
            nArray[i] = this.aaa(sFGUID2, sFGUID, enumSet3).ordinal();
            if (nArray[i] != SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()) continue;
            this.aaa(sFGUID2, this.getGUID(), this.awc(), bnv2.egp(), SFClanRole.encode(this.auw(sFGUID2.getObjectSpaceGUID())));
            for (cxd cxd2 : this.lej) {
                if (cxd2 == null) continue;
                cxd2.aao(bnv2);
            }
        }
    }

    private void aaa(knf knf2) {
        this.bkz(knf2.aej());
    }

    private void bkz(SFGUID sFGUID) {
        int[] nArray = new int[SFClanAccessLevelType.getValueCount()];
        for (SFClanAccessLevelType sFClanAccessLevelType : SFClanAccessLevelType.Values) {
            nArray[sFClanAccessLevelType.ordinal()] = SFClanRole.encode(this.aac(sFClanAccessLevelType));
        }
        kng kng2 = (kng)this.MessageDelegator.aap(13968, this.getGUID(), sFGUID);
        kng2.adl(nArray);
        this.MessageDelegator.abd(kng2);
    }

    private void aaa(kvj kvj2) {
        SFGUID sFGUID = kvj2.kuv();
        int[] nArray = kvj2.uxe();
        int[] nArray2 = kvj2.uxf();
        if (nArray == null || nArray2 == null || nArray.length != nArray2.length) {
            return;
        }
        boolean bl = false;
        for (int i = 0; i < nArray.length; ++i) {
            EnumSet enumSet;
            SFClanAccessLevelType sFClanAccessLevelType;
            if (!SFClanAccessLevelType.isValidOrdinal(nArray[i]) || this.aaa(sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(nArray[i]), enumSet = SFClanRole.decode(nArray2[i], SFClanRole.class), sFGUID) != SFClanOperationsResult.OPERATION_SUCCESSFULL) continue;
            bl = true;
        }
        if (bl) {
            this.efd();
        }
        this.bkz(kvj2.aej());
    }

    private void aaa(fba fba2, int[] nArray, boolean bl) {
        SFGUID sFGUID = net.aal(fba2.aej(), fba2.aej().getNodeID(), this.GUID.getObjectSpaceGUID());
        fbb fbb2 = (fbb)this.MessageDelegator.aap(13894, this.getGUID(), sFGUID);
        fbb2.aglw = fba2.aglw;
        fbb2.abyi = fba2.abyi;
        fbb2.agpf = nArray;
        fbb2.agpg = bl;
        this.MessageDelegator.abd(fbb2);
    }

    private void akh(SFGUID sFGUID) {
        epv epv2 = (epv)this.MessageDelegator.aap(21511, this.getGUID(), net.bozk);
        epv2.dfe = sFGUID.getObjectSpaceGUID();
        epv2.fjk = this.awc();
        this.MessageDelegator.abd(epv2);
    }

    private void aas(SFGUID sFGUID, int n) {
        epl epl2 = (epl)this.MessageDelegator.aap(21512, this.getGUID(), net.bozk);
        epl2.dfe = sFGUID.getObjectSpaceGUID();
        epl2.fjk = this.awc();
        epl2.esz = this.getGUID();
        epl2.afsx = n;
        this.MessageDelegator.abd(epl2);
    }

    private void aaa(euj euj2) {
        this.aaf(euj2);
        this.aad(euj2);
    }

    private void aad(euj euj2) {
        if (euj2 == null || euj2.ehp() == null) {
            return;
        }
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = euj2.ehp().getAllyVariantOrNull();
        if (sFChatConstants$ChatNotificationType == null) {
            return;
        }
        if (this.lec == null) {
            return;
        }
        if (this.lec.esa().isEmpty() || this.lec.ery().isEmpty()) {
            return;
        }
        nlg[] nlgArray = euj2.agbe;
        int n = nlgArray == null ? 0 : nlgArray.length;
        nlg[] nlgArray2 = new nlg[n + 1];
        nlgArray2[0] = new nmc(this.awc());
        for (int i = 0; i < n; ++i) {
            nlgArray2[i + 1] = nlgArray[i];
        }
        for (Map.Entry entry : this.lec.esa().entrySet()) {
            bpm bpm2;
            if (entry.getValue() == null || entry.getKey() == null || ((bpm)entry.getValue()).maw != SFClanPoliticsTypes.ALLIED || (bpm2 = (bpm)this.lec.ery().get(entry.getKey())) == null || bpm2.maw != SFClanPoliticsTypes.ALLIED) continue;
            euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), (SFGUID)entry.getKey());
            euj3.aaf(sFChatConstants$ChatNotificationType);
            euj3.agbe = nlgArray2;
            this.MessageDelegator.abd(euj3);
        }
    }

    private void aaa(euk euk2) {
        if (euk2.dbz != null) {
            if (this.lev.containsKey(euk2.dbz) || this.lew.containsKey(euk2.dbz)) {
                euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, euk2.dbz);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_NO_ACCESS_TO_CLAN_ALLIANCE_CHAT);
                this.MessageDelegator.abd(euj2);
                return;
            }
            SFClanAccessLevelType sFClanAccessLevelType = this.auy(euk2.dbz.getObjectSpaceGUID());
            if (sFClanAccessLevelType != null) {
                euk2.agbu = rgw.amu(euk2.agbu, sFClanAccessLevelType.ordinal());
            }
            euk2.dbz = null;
        }
        if (euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_OFFICERS.ordinal() || euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_OFFICERS_EVIL.ordinal()) {
            if (!SFClanAccessLevelType.isValidOrdinal(rgw.ewd(euk2.agbu))) {
                return;
            }
            if (rgw.ewd(euk2.agbu) < SFClanAccessLevelType.getRequiredRankForOfficer().ordinal()) {
                return;
            }
            euk2.agbt = this.awc();
            this.aag(euk2);
        } else if (euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN.ordinal() || euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_EVIL.ordinal()) {
            euk2.agbt = this.awc();
            this.aaf(euk2);
        } else if (euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_ALLIANCE.ordinal() || euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_ALLIANCE_EVIL.ordinal()) {
            euk2.agbt = this.awc();
            this.aah(euk2);
        } else if (euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_FROM_ALLIANCE.ordinal() || euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_FROM_ALLIANCE_EVIL.ordinal()) {
            this.aaf(euk2);
        }
    }

    private void aac(bnv bnv2) {
        nmc nmc2 = new nmc(bnv2.egp().toString());
        nmc nmc3 = new nmc(bnv2.egt());
        if (bnv2.bla()) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLANMEMBER_ONLINE, nmc3, nmc2);
        } else {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLANMEMBER_OFFLINE, nmc3, nmc2);
        }
    }

    public void aai(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.GUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.aag(euj2);
        this.aae(euj2);
    }

    public void aad(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.GUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.aaf(euj2);
        this.aae(euj2);
    }

    public void aae(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.GUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = null;
        this.aaf(euj2);
        this.aae(euj2);
    }

    public void aae(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(sFChatConstants$ChatNotificationType);
        etw2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(etw2);
    }

    private void aae(euj euj2) {
        gsz gsz2 = (gsz)this.MessageDelegator.aap(3599, this.getGUID(), net.bpgk);
        gsz2.ajud = euj2;
        gsz2.esz = this.getGUID();
        this.MessageDelegator.abd(gsz2);
    }

    public void aaa(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFGUID != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(faz faz2) {
        bnv bnv2 = (bnv)this.leq.get(faz2.aej());
        if (bnv2 == null) {
            return;
        }
        bnv2.agk(faz2.dcl);
        if (bnv2.bla() != faz2.afxl) {
            bnv2.aid(faz2.afxl);
            bnv2.aax(faz2.lju);
            if (faz2.afxl) {
                this.vtq();
            }
            this.lea.aaa(bnv2);
            this.ldz.aaa(bnv2);
            this.lec.aaa(bnv2);
            this.lee.aaa(bnv2);
            this.leh.aaa(bnv2);
            if (this.lei != null) {
                this.lei.aaa(bnv2);
            }
            this.aac(bnv2);
            this.efu();
        }
        if (faz2.afxl) {
            this.lec.aal(bnv2);
            this.aad(bnv2);
        }
    }

    private void aaa(fdk fdk2) {
        bnv bnv2 = (bnv)this.leq.get(fdk2.aej());
        if (bnv2 == null) {
            return;
        }
        int n = fdk2.agtk;
        if (n < 1 || n > 5) {
            n = 0;
        }
        fdk fdk3 = (fdk)this.MessageDelegator.aap(13964, this.getGUID(), net.bpbo);
        if (fdk2.agtj && fdk2.gta != null && n >= 1) {
            this.lep[n] = new SFVector3(fdk2.gta);
            String string = bnv2.egt();
            this.cmwm[n] = string == null ? "" : string;
            fdk3.agtj = true;
            fdk3.agtk = n;
            fdk3.gta = new SFVector3(this.lep[n]);
            fdk3.ceaa = this.cmwm[n];
        } else {
            if (n >= 1) {
                this.lep[n] = null;
                this.cmwm[n] = null;
            } else {
                for (int i = 1; i <= 5; ++i) {
                    this.lep[i] = null;
                    this.cmwm[i] = null;
                }
            }
            fdk3.agtj = false;
            fdk3.gta = null;
            fdk3.agtk = n;
        }
        this.aam(fdk3);
    }

    private void aad(bnv bnv2) {
        if (bnv2 == null || !bnv2.bla() || bnv2.axt() < 0) {
            return;
        }
        for (int i = 1; i <= 5; ++i) {
            if (this.lep[i] == null) continue;
            fdk fdk2 = (fdk)this.MessageDelegator.aap(13964, this.getGUID(), net.bpbo);
            fdk2.agtj = true;
            fdk2.agtk = i;
            fdk2.gta = new SFVector3(this.lep[i]);
            fdk2.ceaa = this.cmwm[i] == null ? "" : this.cmwm[i];
            this.aaa(fdk2, bnv2);
        }
    }

    private void aaa(SFMessageBase sFMessageBase, bnv bnv2) {
        if (bnv2 == null || !bnv2.bla() || bnv2.axt() < 0) {
            return;
        }
        SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
        SFGUID sFGUID = net.aal(sFMessageBase.ess(), bnv2.axt(), bnv2.ego().getObjectSpaceGUID());
        sFMessageBase2.bfa(sFGUID);
        this.MessageDelegator.abd(sFMessageBase2);
    }

    private void aaa(fcj fcj2) {
        String string;
        Object object;
        if (fcj2.auz() == null || !fcj2.auz().equals(this.GUID)) {
            return;
        }
        if (!SFClanRole.decode(fcj2.kvq(), SFClanRole.class).contains((Object)SFClanRole.PERSONNEL_AUDITING)) {
            return;
        }
        String string2 = fcj2.kvr();
        Object object2 = "";
        if (string2 != null && !string2.trim().isEmpty()) {
            object = and.aee(string2);
            object2 = " AND (LastName LIKE '%" + (String)object + "%' || FirstName Like '%" + (String)object + "%')";
        }
        object = "";
        if (this.lfs != null && this.lft != null && (string = SFDarkfallConfig.bqn(this.lft)) != null) {
            object = " Order By " + string + " " + SFDarkfallConfig.cfn(this.lfs);
        }
        string = " Inner Join login_characters On login_characters.CharacterID=clan_application_list.CharacterID And login_characters.GameID=clan_application_list.GameID And login_characters.WorldID=clan_application_list.WorldID";
        String string3 = string + " Left Join account_playtime On account_playtime.account_id=login_characters.AccountID";
        String string4 = "(SELECT GROUP_CONCAT(DISTINCT PreviousName SEPARATOR ', ') FROM player_aliases WHERE player_aliases.CharacterID=clan_application_list.CharacterID AND player_aliases.Active=1)";
        String string5 = " LIMIT " + this.lfq + ",20";
        String string6 = "SELECT clan_application_list.CharacterID,LastName,FirstName,Race,Gender,(SELECT COUNT(*) FROM clan_application_list" + string + " WHERE clan_application_list.GameID=" + SFDarkfallConfig.abkw + " AND   clan_application_list.WorldID=" + SFDarkfallConfig.abkx + " AND   ClanGUID=" + fcj2.auz().getGUID() + (String)object2 + ") AS `ROWS`,account_playtime.total_seconds," + string4 + " AS PreviousAliases FROM clan_application_list" + string3 + " WHERE clan_application_list.GameID=" + SFDarkfallConfig.abkw + " AND   clan_application_list.WorldID=" + SFDarkfallConfig.abkx + " AND   ClanGUID=" + fcj2.auz().getGUID() + (String)object2 + (String)object + string5;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string6);
        mam2.dmf(3);
        this.MessageDelegator.aab(mam2);
        this.lfw.add(fcj2.aej());
    }

    private void aaa(fbd fbd2) {
        int objectArray;
        Object object;
        SFGUID[] sFGUIDArray;
        Object object3;
        Object object4;
        Object object522;
        Object object622;
        boolean bl;
        if (this.leq.isEmpty()) {
            fbe fbe2 = (fbe)this.MessageDelegator.aap(13846, this.getGUID(), fbd2.aej());
            fbe2.aglz = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
            this.MessageDelegator.aab(fbd2, fbe2);
            this.MessageDelegator.abd(fbe2);
            return;
        }
        int n4 = SFWebGateClanRequest.RostersRosterHarvester.getRequiredAccessLevel().ordinal();
        boolean bl2 = this.akm(fbd2.dqd);
        boolean bl3 = bl2 ? this.aks(fbd2.dqd).ayk().contains((Object)SFClanRole.MEMBER) : (bl = n4 == SFClanAccessLevelType.NoMember.ordinal());
        if (!bl && !bl2) {
            fbe fbe3 = (fbe)this.MessageDelegator.aap(13846, this.getGUID(), fbd2.aej());
            fbe3.aglz = SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal();
            this.MessageDelegator.aab(fbd2, fbe3);
            this.MessageDelegator.abd(fbe3);
            return;
        }
        if (bl2 && !bl) {
            fbe fbe4 = (fbe)this.MessageDelegator.aap(13846, this.getGUID(), fbd2.aej());
            fbe4.aglz = SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal();
            this.MessageDelegator.aab(fbd2, fbe4);
            this.MessageDelegator.abd(fbe4);
            return;
        }
        String string = fbd2.agpi;
        Map map2 = ner.rzk();
        if (string != null) {
            for (Object object622 : this.leq.keySet()) {
                object522 = (bnv)this.leq.get(object622);
                object4 = ((bnv)object522).avy() + " " + ((bnv)object522).avw();
                boolean bl4 = string == null ? true : ((String)object4).toLowerCase().contains(string.toLowerCase());
                if (!bl4) continue;
                if (fbd2.agpj > SFClanRole.NONE.ordinal()) {
                    object3 = (Object)SFClanRole.getClanRoleFromOrdinal(fbd2.agpj);
                    if (!((bnv)object522).ayk().contains(object3)) continue;
                    map2.put(object622, object522);
                    continue;
                }
                map2.put(object622, object522);
            }
        } else if (fbd2.agpj > SFClanRole.NONE.ordinal()) {
            sFGUIDArray = SFClanRole.getClanRoleFromOrdinal(fbd2.agpj);
            for (Object object522 : this.leq.keySet()) {
                object4 = (bnv)this.leq.get(object522);
                if (!((bnv)object4).ayk().contains(sFGUIDArray)) continue;
                map2.put(object522, object4);
            }
        } else {
            map2.putAll(this.leq);
        }
        sFGUIDArray = new SFGUID[map2.size()];
        object622 = new int[map2.size()];
        object522 = new int[map2.size()];
        object4 = new String[map2.size()];
        int[] nArray = new int[map2.size()];
        object3 = new int[map2.size()];
        int[] nArray2 = new int[map2.size()];
        int[] nArray3 = new int[map2.size()];
        boolean[] blArray = new boolean[map2.size()];
        long[] lArray = new long[map2.size()];
        int n5 = 0;
        for (Map.Entry object22 : map2.entrySet()) {
            bnv n6 = (bnv)object22.getValue();
            sFGUIDArray[n5] = (SFGUID)object22.getKey();
            object622[n5] = n6.egp().ordinal();
            object522[n5] = n6.egr();
            object4[n5] = n6.egt();
            nArray[n5] = n6.aqf();
            object3[n5] = n6.ayu();
            nArray2[n5] = n6.axu();
            nArray3[n5] = n6.axw();
            blArray[n5] = n6.bla();
            lArray[n5] = n6.egx();
            ++n5;
        }
        ArrayList arrayList = ner.rzj();
        String string2 = fbd2.ablp;
        int n = fbd2.aggz;
        boolean bl4 = fbd2.ablp.equals("desc");
        SFDarkfallConfig$SortSearchBy sFDarkfallConfig$SortSearchBy = SFDarkfallConfig$SortSearchBy.PLAYER_NAME;
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n)) {
            sFDarkfallConfig$SortSearchBy = SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n);
        }
        switch (sFDarkfallConfig$SortSearchBy) {
            case RANK: {
                object = new Integer[((Object)object622).length];
                for (objectArray = 0; objectArray < ((Object)object622).length; ++objectArray) {
                    object[objectArray] = (int)object622[objectArray];
                }
                this.aaa(arrayList, (Object[])object, sFGUIDArray, bl4);
                break;
            }
            case ALIGNMENT: {
                Object[] objectArray2 = new Integer[nArray.length];
                for (int objectArray3 = 0; objectArray3 < nArray.length; ++objectArray3) {
                    objectArray2[objectArray3] = nArray[objectArray3];
                }
                this.aaa(arrayList, objectArray2, sFGUIDArray, bl4);
                break;
            }
            case GENDER: {
                Object[] objectArray4 = new Integer[nArray3.length];
                for (int objectArray5 = 0; objectArray5 < nArray3.length; ++objectArray5) {
                    objectArray4[objectArray5] = nArray3[objectArray5];
                }
                this.aaa(arrayList, objectArray4, sFGUIDArray, !bl4);
                break;
            }
            case RACE: {
                Object[] objectArray6 = new Integer[nArray2.length];
                for (int objectArray7 = 0; objectArray7 < nArray2.length; ++objectArray7) {
                    objectArray6[objectArray7] = nArray2[objectArray7];
                }
                this.aaa(arrayList, objectArray6, sFGUIDArray, bl4);
                break;
            }
            case GAME_STATUS: {
                Object[] sFGUIDArray2 = new Boolean[blArray.length];
                for (int objectArray8 = 0; objectArray8 < blArray.length; ++objectArray8) {
                    sFGUIDArray2[objectArray8] = blArray[objectArray8];
                }
                this.aaa(arrayList, sFGUIDArray2, sFGUIDArray, bl4);
                break;
            }
            case TIMEDATA: {
                Object[] nArray4 = new Long[lArray.length];
                for (int nArray5 = 0; nArray5 < lArray.length; ++nArray5) {
                    nArray4[nArray5] = lArray[nArray5];
                }
                this.aaa(arrayList, nArray4, sFGUIDArray, bl4);
                break;
            }
            default: {
                this.aaa(arrayList, (Object[])object4, sFGUIDArray, bl4);
            }
        }
        assert (arrayList.size() == map2.size());
        object = null;
        for (objectArray = 0; objectArray < arrayList.size(); ++objectArray) {
            object = (bnv)arrayList.get(objectArray);
            sFGUIDArray[objectArray] = ((bnv)object).ego();
            object622[objectArray] = ((bnv)object).egp().ordinal();
            object522[objectArray] = ((bnv)object).egr();
            object4[objectArray] = ((bnv)object).egt();
            nArray[objectArray] = ((bnv)object).aqf();
            nArray2[objectArray] = ((bnv)object).axu();
            nArray3[objectArray] = ((bnv)object).axw();
            blArray[objectArray] = ((bnv)object).bla();
            lArray[objectArray] = ((bnv)object).egx();
        }
        objectArray = fbd2.afxe;
        if (objectArray > map2.size() || objectArray < 0) {
            objectArray = 0;
        }
        objectArray3 = 0;
        objectArray3 = fbd2.afxf + objectArray <= map2.size() ? fbd2.afxf : fbd2.afxf - (fbd2.afxf - (map2.size() - objectArray));
        objectArray5 = 0;
        SFGUID[] sFGUIDArray2 = new SFGUID[objectArray3];
        int[] nArray4 = new int[objectArray3];
        int[] nArray5 = new int[objectArray3];
        String[] stringArray = new String[objectArray3];
        int[] nArray6 = new int[objectArray3];
        int[] nArray7 = new int[objectArray3];
        int[] nArray8 = new int[objectArray3];
        int[] nArray9 = new int[objectArray3];
        boolean[] blArray2 = new boolean[objectArray3];
        long[] lArray2 = new long[objectArray3];
        try {
            System.arraycopy(sFGUIDArray, objectArray, sFGUIDArray2, 0, sFGUIDArray2.length);
            System.arraycopy(object622, objectArray, nArray4, 0, nArray4.length);
            System.arraycopy(object522, objectArray, nArray5, 0, nArray5.length);
            System.arraycopy(object4, objectArray, stringArray, 0, stringArray.length);
            System.arraycopy(nArray, objectArray, nArray6, 0, nArray6.length);
            System.arraycopy(object3, objectArray, nArray7, 0, nArray7.length);
            System.arraycopy(nArray2, objectArray, nArray8, 0, nArray8.length);
            System.arraycopy(nArray3, objectArray, nArray9, 0, nArray9.length);
            System.arraycopy(blArray, objectArray, blArray2, 0, blArray2.length);
            System.arraycopy(lArray, objectArray, lArray2, 0, lArray2.length);
            objectArray5 = map2.size();
        }
        catch (IndexOutOfBoundsException stringArray2) {
            sFGUIDArray2 = null;
            nArray4 = null;
            nArray5 = null;
            stringArray = null;
        }
        String[] stringArray2 = stringArray;
        SFGUID[] sFGUIDArray3 = sFGUIDArray2;
        int[] nArray10 = nArray4;
        int[] nArray11 = nArray5;
        int n2 = objectArray5;
        ArrayList<String> arrayList2 = new ArrayList<String>();
        if (sFGUIDArray3 != null) {
            for (SFGUID sFGUID : sFGUIDArray3) {
                if (sFGUID == null) continue;
                arrayList2.add(sFGUID.toString());
            }
        }
        if (arrayList2.isEmpty()) {
            this.aaa(fbd2, stringArray2, sFGUIDArray3, nArray10, nArray11, n2, nArray6, nArray7, nArray9, nArray8, blArray2, lArray2);
            return;
        }
        SFMongoDB.CONNECTION.getCollectionAsync("pso_titles").aab(Filters.in((String)"_id", arrayList2), new bnm(this, sFGUIDArray3, lArray2, fbd2, stringArray2, nArray10, nArray11, n2, nArray6, nArray7, nArray9, nArray8, blArray2));
    }

    private void aaa(fbd fbd2, String[] stringArray, SFGUID[] sFGUIDArray, int[] nArray, int[] nArray2, int n, int[] nArray3, int[] nArray4, int[] nArray5, int[] nArray6, boolean[] blArray, long[] lArray, boolean[] blArray2) {
        fbe fbe2 = (fbe)this.MessageDelegator.aap(13846, this.getGUID(), fbd2.aej());
        fbe2.agpo = stringArray;
        fbe2.agpl = sFGUIDArray;
        fbe2.agpm = nArray;
        fbe2.agpn = nArray2;
        fbe2.agpk = n;
        fbe2.agpp = nArray3;
        fbe2.agpq = nArray4;
        fbe2.agps = nArray5;
        fbe2.agpr = nArray6;
        fbe2.agpt = blArray;
        fbe2.agpu = lArray;
        fbe2.ceem = blArray2;
        fbe2.aglz = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
        this.MessageDelegator.aab(fbd2, fbe2);
        this.MessageDelegator.abd(fbe2);
    }

    void aaa(fbd fbd2, String[] stringArray, SFGUID[] sFGUIDArray, int[] nArray, int[] nArray2, int n, int[] nArray3, int[] nArray4, int[] nArray5, int[] nArray6, boolean[] blArray, long[] lArray) {
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.aaa(fbd2, stringArray, sFGUIDArray, nArray, nArray2, n, nArray3, nArray4, nArray5, nArray6, blArray, lArray, new boolean[0]);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            if (sFGUIDArray[i] == null) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(sFGUIDArray[i].getObjectSpaceGUID());
        }
        if (stringBuilder.length() == 0) {
            this.aaa(fbd2, stringArray, sFGUIDArray, nArray, nArray2, n, nArray3, nArray4, nArray5, nArray6, blArray, lArray, new boolean[sFGUIDArray.length]);
            return;
        }
        String string = "SELECT DISTINCT CharacterID FROM clan_member_notes WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanGUID=" + this.getGUID().getGUID() + " AND CharacterID IN (" + stringBuilder.toString() + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(907);
        this.MessageDelegator.aab(mam2);
        this.azcm.add(new knc(fbd2, stringArray, sFGUIDArray, nArray, nArray2, n, nArray3, nArray4, nArray5, nArray6, blArray, lArray));
    }

    private void acc(man man2) {
        int n;
        Object[] objectArray;
        if (this.azcm.isEmpty()) {
            return;
        }
        knc knc2 = (knc)this.azcm.remove(0);
        HashSet<Integer> hashSet = new HashSet<Integer>();
        if (man2.qrc() != null && man2.qrc().lrj() == 0 && (objectArray = (Object[])man2.qrc().sql()) != null) {
            for (n = 0; n < objectArray.length; ++n) {
                noj[] nojArray = objectArray[n].sqn();
                if (nojArray == null || nojArray.length < 1) continue;
                try {
                    hashSet.add(Integer.parseInt(nojArray[0].toString()));
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        objectArray = new boolean[knc2.azfj.length];
        for (n = 0; n < knc2.azfj.length; ++n) {
            if (knc2.azfj[n] == null) continue;
            objectArray[n] = hashSet.contains(knc2.azfj[n].getObjectSpaceGUID());
        }
        this.aaa(knc2.azfi, knc2.riw, knc2.azfj, knc2.riv, knc2.agpn, knc2.agpk, knc2.azfl, knc2.agpq, knc2.riy, knc2.rix, knc2.riz, knc2.agpu, (boolean[])objectArray);
    }

    private List aaa(List list, Object[] objectArray, SFGUID[] sFGUIDArray, boolean bl) {
        Map map2 = ner.rzk();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            map2.put(sFGUIDArray[i], objectArray[i]);
        }
        List list2 = ngz.abh(map2);
        for (int i = 0; i < list2.size(); ++i) {
            Map.Entry entry = (Map.Entry)list2.get(i);
            SFGUID sFGUID = (SFGUID)entry.getKey();
            bnv bnv2 = (bnv)this.leq.get(sFGUID);
            list.add(bnv2);
        }
        if (bl) {
            Collections.reverse(list);
        }
        return list;
    }

    private void aaa(eyv eyv2) {
        bnv bnv2 = this.aks(eyv2.dqd);
        if (bnv2 == null) {
            this.aaa(eyv2, SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER);
            return;
        }
        if (eyv2.rjq == 1 || eyv2.rjq == 2) {
            if (!bnv2.egp().canRemoveBannedPlayer()) {
                this.aaa(eyv2, SFClanOperationsResult.INVALID_ACCESS_LEVEL);
                return;
            }
            if (eyv2.FirstName == null || eyv2.FirstName.trim().length() == 0 || eyv2.LastName == null || eyv2.LastName.trim().length() == 0) {
                this.aaa(eyv2, SFClanOperationsResult.OPERATION_UNSUCCESSFULL);
                return;
            }
            this.aaa(eyv2, eyv2.rjq == 1 ? 903 : 904);
            return;
        }
        if (!bnv2.egp().canSeeClanControlsBannedPlayers()) {
            this.aaa(eyv2, SFClanOperationsResult.INVALID_ACCESS_LEVEL);
            return;
        }
        this.aab(eyv2);
    }

    private void aaa(eyv eyv2, SFClanOperationsResult sFClanOperationsResult) {
        eyw eyw2 = (eyw)this.MessageDelegator.aap(13889, this.getGUID(), eyv2.aej());
        eyw2.aglz = sFClanOperationsResult.ordinal();
        eyw2.agma = this.ldp.size();
        this.MessageDelegator.abd(eyw2);
    }

    private void aab(eyv eyv2) {
        SFGUID[] sFGUIDArray = this.ldp.toArray(new SFGUID[this.ldp.size()]);
        if (sFGUIDArray.length == 0) {
            eyw eyw2 = (eyw)this.MessageDelegator.aap(13889, this.getGUID(), eyv2.aej());
            eyw2.aglz = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
            eyw2.afxh = new SFGUID[0];
            eyw2.agmb = new String[0];
            eyw2.agmc = new String[0];
            eyw2.agma = 0;
            this.MessageDelegator.abd(eyw2);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(sFGUIDArray[i].getObjectSpaceGUID());
        }
        String string = "SELECT CharacterID,FirstName,LastName FROM login_characters WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND CharacterID IN (" + stringBuilder.toString() + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(902);
        this.MessageDelegator.aab(mam2);
        this.lfc.add(eyv2.aej());
        this.lfd.add(sFGUIDArray);
    }

    private void abd(man man2) {
        Object[] objectArray;
        if (this.lfc.isEmpty() || this.lfd.isEmpty()) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.lfc.remove(0);
        SFGUID[] sFGUIDArray = (SFGUID[])this.lfd.remove(0);
        Map map2 = ner.rzk();
        Map map3 = ner.rzk();
        if (man2.qrc() != null && man2.qrc().lrj() == 0 && (objectArray = man2.qrc().sql()) != null) {
            for (int i = 0; i < objectArray.length; ++i) {
                noj[] nojArray = ((nop)objectArray[i]).sqn();
                if (nojArray == null || nojArray.length < 3) continue;
                try {
                    int n = Integer.parseInt(nojArray[0].toString());
                    map2.put(n, nojArray[1].toString());
                    map3.put(n, nojArray[2].toString());
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        objectArray = new String[sFGUIDArray.length];
        String[] stringArray = new String[sFGUIDArray.length];
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            Integer n = sFGUIDArray[i].getObjectSpaceGUID();
            String string = (String)map2.get(n);
            String string2 = (String)map3.get(n);
            objectArray[i] = string != null ? string : "";
            stringArray[i] = string2 != null ? string2 : "";
        }
        eyw eyw2 = (eyw)this.MessageDelegator.aap(13889, this.getGUID(), sFGUID);
        eyw2.afxh = sFGUIDArray;
        eyw2.agmb = objectArray;
        eyw2.agmc = stringArray;
        eyw2.agma = sFGUIDArray.length;
        eyw2.aglz = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
        this.MessageDelegator.abd(eyw2);
    }

    private void aaa(eyv eyv2, int n) {
        String string = and.aee(eyv2.FirstName.trim());
        String string2 = and.aee(eyv2.LastName.trim());
        String string3 = "SELECT CharacterID FROM login_characters WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND FirstName='" + string + "' AND LastName='" + string2 + "'";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string3);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
        if (n == 903) {
            this.lfe.add(eyv2);
        } else {
            this.lff.add(eyv2);
        }
    }

    private int abe(man man2) {
        nop[] nopArray;
        if (man2.qrc() != null && man2.qrc().lrj() == 0 && (nopArray = man2.qrc().sql()) != null && nopArray.length > 0 && nopArray[0].sqn() != null && nopArray[0].sqn().length > 0) {
            try {
                return Integer.parseInt(nopArray[0].sqn()[0].toString());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return -1;
    }

    private void abf(man man2) {
        if (this.lfe.isEmpty()) {
            return;
        }
        eyv eyv2 = (eyv)this.lfe.remove(0);
        int n = this.abe(man2);
        if (n < 0) {
            this.aaa(eyv2, SFClanOperationsResult.OPERATION_UNSUCCESSFULL);
            return;
        }
        SFGUID sFGUID = net.dwn(n);
        if (!this.aas(sFGUID, eyv2.dqd)) {
            this.aaa(eyv2, SFClanOperationsResult.PLAYER_ALREADY_BANNED);
            return;
        }
        this.aut(n);
        this.aaa(eyv2, SFClanOperationsResult.OPERATION_SUCCESSFULL);
        if (this.akm(sFGUID) && !this.lew.containsKey(sFGUID) && !this.lev.containsKey(sFGUID)) {
            this.ade(sFGUID, eyv2.dqd);
        }
    }

    private void abg(man man2) {
        if (this.lff.isEmpty()) {
            return;
        }
        eyv eyv2 = (eyv)this.lff.remove(0);
        int n = this.abe(man2);
        if (n < 0) {
            this.aaa(eyv2, SFClanOperationsResult.OPERATION_UNSUCCESSFULL);
            return;
        }
        SFGUID sFGUID = net.dwn(n);
        if (!this.ako(sFGUID)) {
            this.aaa(eyv2, SFClanOperationsResult.PLAYER_IS_NOT_BANNED);
            return;
        }
        this.aat(sFGUID, eyv2.dqd);
        this.auu(n);
        this.aaa(eyv2, SFClanOperationsResult.PLAYER_UNBANNED);
    }

    private void aaa(knd knd2) {
        nhv.aav(0, "SFClan", "handleClanMemberNoteRequestMessage() OperationType=" + knd2.rjq + " RequesterGUID=" + String.valueOf(knd2.ccpc) + " PlayerGUID=" + String.valueOf(knd2.dqd) + " FromGUID=" + String.valueOf(knd2.aej()));
        bnv bnv2 = this.aks(knd2.ccpc);
        if (bnv2 == null) {
            nhv.aav(0, "SFClan", "handleClanMemberNoteRequestMessage() Requester not a clan member, RequesterGUID=" + String.valueOf(knd2.ccpc));
            this.aaa(knd2.aej(), knd2.dqd, SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER, null);
            return;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.PERSONNEL_NOTES)) {
            nhv.aav(0, "SFClan", "handleClanMemberNoteRequestMessage() Requester lacks PERSONNEL_NOTES, live roles=" + String.valueOf(bnv2.ayk()));
            this.aaa(knd2.aej(), knd2.dqd, SFClanOperationsResult.INVALID_ACCESS_LEVEL, null);
            return;
        }
        if (this.aks(knd2.dqd) == null) {
            nhv.aav(0, "SFClan", "handleClanMemberNoteRequestMessage() Target not a clan member, PlayerGUID=" + String.valueOf(knd2.dqd));
            this.aaa(knd2.aej(), knd2.dqd, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER, null);
            return;
        }
        if (knd2.rjq == 1) {
            String string;
            String string2 = string = knd2.bvqm == null ? "" : knd2.bvqm;
            if (string.length() > 1000) {
                string = string.substring(0, 1000);
            }
            String string3 = and.aee(string);
            String string4 = "INSERT INTO clan_member_notes (GameID,WorldID,ClanGUID,CharacterID,Note) VALUES (" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.getGUID().getGUID() + "," + knd2.dqd.getObjectSpaceGUID() + ",'" + string3 + "') ON DUPLICATE KEY UPDATE Note='" + string3 + "'";
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string4);
            mam2.dmf(906);
            this.MessageDelegator.aab(mam2);
            this.azcc.add(knd2);
            return;
        }
        String string = "SELECT Note FROM clan_member_notes WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanGUID=" + this.getGUID().getGUID() + " AND CharacterID=" + knd2.dqd.getObjectSpaceGUID();
        mam mam3 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam3.blg("Darkfall_Read");
        mam3.blh(string);
        mam3.dmf(905);
        this.MessageDelegator.aab(mam3);
        this.azbv.add(knd2.aej());
        this.azbw.add(knd2.dqd);
        nhv.aav(0, "SFClan", "handleClanMemberNoteRequestMessage() Fetch query issued, queue size=" + this.azbv.size());
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFClanOperationsResult sFClanOperationsResult, String string) {
        nhv.aav(0, "SFClan", "sendMemberNoteResult() toGUID=" + String.valueOf(sFGUID) + " targetGUID=" + String.valueOf(sFGUID2) + " Result=" + String.valueOf((Object)sFClanOperationsResult) + " NoteLength=" + (string == null ? -1 : string.length()));
        kne kne2 = (kne)this.MessageDelegator.aap(13971, this.getGUID(), sFGUID);
        kne2.aglz = sFClanOperationsResult.ordinal();
        kne2.dqd = sFGUID2;
        kne2.bvqm = string;
        this.MessageDelegator.abd(kne2);
    }

    private void acd(man man2) {
        noj[] nojArray;
        nop[] nopArray;
        if (this.azbv.isEmpty() || this.azbw.isEmpty()) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.azbv.remove(0);
        SFGUID sFGUID2 = (SFGUID)this.azbw.remove(0);
        String string = null;
        if (man2.qrc() != null && man2.qrc().lrj() == 0 && (nopArray = man2.qrc().sql()) != null && nopArray.length > 0 && (nojArray = nopArray[0].sqn()) != null && nojArray.length > 0) {
            string = nojArray[0].toString();
        }
        this.aaa(sFGUID, sFGUID2, SFClanOperationsResult.OPERATION_SUCCESSFULL, string);
    }

    private void ace(man man2) {
        String string;
        if (this.azcc.isEmpty()) {
            return;
        }
        knd knd2 = (knd)this.azcc.remove(0);
        String string2 = string = knd2.bvqm == null ? "" : knd2.bvqm;
        if (string.length() > 1000) {
            string = string.substring(0, 1000);
        }
        this.aaa(knd2.aej(), knd2.dqd, SFClanOperationsResult.OPERATION_SUCCESSFULL, string);
    }

    private void aaa(kvk kvk2) {
        bnv bnv2 = this.aks(kvk2.ccpc);
        if (bnv2 == null) {
            this.aaa(kvk2.aej(), SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER, null);
            return;
        }
        if (kvk2.rjq == 1) {
            int[] nArray;
            if (bnv2.egp() != SFClanAccessLevelType.SupremeGeneral) {
                this.aaa(kvk2.aej(), SFClanOperationsResult.INVALID_ACCESS_LEVEL, null);
                return;
            }
            int[] nArray2 = nArray = kvk2.cewj == null ? new int[]{} : kvk2.cewj;
            if (nArray.length > 5) {
                this.aaa(kvk2.aej(), SFClanOperationsResult.OPERATION_UNSUCCESSFULL, null);
                return;
            }
            LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
            for (int n : nArray) {
                if (SFClanTag.isValidOrdinal(n) && linkedHashSet.add(n)) continue;
                this.aaa(kvk2.aej(), SFClanOperationsResult.OPERATION_UNSUCCESSFULL, null);
                return;
            }
            Object object = new StringBuilder();
            for (Integer n : linkedHashSet) {
                if (((StringBuilder)object).length() > 0) {
                    ((StringBuilder)object).append(",");
                }
                ((StringBuilder)object).append("(").append(SFDarkfallConfig.abkw).append(",").append(SFDarkfallConfig.abkx).append(",").append(this.getGUID().getGUID()).append(",").append(n).append(")");
            }
            String string = "DELETE FROM clan_tag WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanGUID=" + this.getGUID().getGUID();
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string);
            this.MessageDelegator.aab(mam2);
            if (((StringBuilder)object).length() > 0) {
                String string2 = "INSERT INTO clan_tag (GameID,WorldID,ClanGUID,TagID) VALUES " + ((StringBuilder)object).toString();
                mam mam3 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                mam3.blg("Darkfall");
                mam3.blh(string2);
                mam3.dmf(909);
                this.MessageDelegator.aab(mam3);
                this.azcl.add(kvk2);
            } else {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_TAGS_UPDATED, new nmc(bnv2.egt()));
                this.aaa(kvk2.aej(), SFClanOperationsResult.OPERATION_SUCCESSFULL, new int[0]);
            }
            return;
        }
        String string = "SELECT TagID FROM clan_tag WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanGUID=" + this.getGUID().getGUID();
        mam mam4 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam4.blg("Darkfall_Read");
        mam4.blh(string);
        mam4.dmf(908);
        this.MessageDelegator.aab(mam4);
        this.azcd.add(kvk2.aej());
    }

    private void aaa(SFGUID sFGUID, SFClanOperationsResult sFClanOperationsResult, int[] nArray) {
        qen qen2 = (qen)this.MessageDelegator.aap(13973, this.getGUID(), sFGUID);
        qen2.aglz = sFClanOperationsResult.ordinal();
        qen2.cewj = nArray;
        this.MessageDelegator.abd(qen2);
    }

    private void acf(man man2) {
        int n;
        Object[] objectArray;
        if (this.azcd.isEmpty()) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.azcd.remove(0);
        ArrayList arrayList = ner.rzj();
        if (man2.qrc() != null && man2.qrc().lrj() == 0 && (objectArray = (Object[])man2.qrc().sql()) != null) {
            for (n = 0; n < objectArray.length; ++n) {
                noj[] nojArray = objectArray[n].sqn();
                if (nojArray == null || nojArray.length < 1) continue;
                try {
                    arrayList.add(Integer.parseInt(nojArray[0].toString()));
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        objectArray = new int[arrayList.size()];
        for (n = 0; n < objectArray.length; ++n) {
            objectArray[n] = (Integer)arrayList.get(n);
        }
        this.aaa(sFGUID, SFClanOperationsResult.OPERATION_SUCCESSFULL, (int[])objectArray);
    }

    private void acg(man man2) {
        if (this.azcl.isEmpty()) {
            return;
        }
        kvk kvk2 = (kvk)this.azcl.remove(0);
        int[] nArray = kvk2.cewj == null ? new int[]{} : kvk2.cewj;
        bnv bnv2 = this.aks(kvk2.ccpc);
        String string = bnv2 != null ? bnv2.egt() : "";
        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_TAGS_UPDATED, new nmc(string));
        this.aaa(kvk2.aej(), SFClanOperationsResult.OPERATION_SUCCESSFULL, nArray);
    }

    private void auu(int n) {
        String string = "Delete from clan_banned_list Where GameID=" + SFDarkfallConfig.abkw + " And WorldID=" + SFDarkfallConfig.abkx + " And ClanGUID=" + this.GUID.getGUID() + " And CharacterID=" + n;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(fax fax2, SFClanOperationsResult sFClanOperationsResult) {
        fay fay2 = (fay)this.MessageDelegator.aap(13837, this.getGUID(), fax2.aej());
        this.MessageDelegator.aab(fax2, fay2);
        fay2.clf(sFClanOperationsResult.ordinal());
        this.MessageDelegator.abd(fay2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFClanMemberOperations sFClanMemberOperations) {
        gth gth2 = (gth)this.MessageDelegator.aap(3586, this.getGUID(), net.bpgk);
        gth2.ljp = sFGUID;
        gth2.ajvf = sFGUID2;
        gth2.ajvg = sFClanMemberOperations.ordinal();
        gth2.esz = this.getGUID();
        this.MessageDelegator.abd(gth2);
    }

    private void aic(boolean bl) {
        this.eej();
        if (!(this.leq.isEmpty() && this.lew.isEmpty() && this.lev.isEmpty())) {
            return;
        }
        if (this.ldy == null) {
            nhv.aav(5, "SFClan", "checkForClanShutdown() Clan Manager is NULL.");
            assert (false);
            return;
        }
        this.ldy.aaa(this, bl);
    }

    public void wge() {
        if (this.ldx == null) {
            return;
        }
        this.ldx.wgf();
    }

    public void eep() {
        this.ldz.ehj();
        this.lea.ehj();
        this.leb.ehj();
        this.lec.ehj();
        this.lee.ehj();
        this.lef.ehj();
        this.leg.ehj();
        epr epr2 = (epr)this.MessageDelegator.aap(21513, this.getGUID(), net.bozk);
        epr2.fjk = this.awc();
        this.MessageDelegator.abd(epr2);
        this.MessageDelegator.aoi(this.getGUID());
    }

    public void eeq() {
        block3: {
            block4: {
                block2: {
                    this.lee.eqt();
                    this.eew();
                    this.eej();
                    if (this.ldo == null) break block2;
                    amm amm2 = new amm();
                    amm2.fai = this.ldo.getObjectSpaceGUID();
                    amm2.ehv = 4;
                    ged ged2 = (ged)this.MessageDelegator.aap(26884, this.getGUID(), net.bozf);
                    ged2.acom = true;
                    ged2.dpi = amm2;
                    ged2.nhn = 0;
                    this.MessageDelegator.abd(ged2);
                    break block3;
                }
                nhv.aav(5, "SFClan", "updateInfo : ClanFounderGUID is NULL!!");
                bnv bnv2 = this.akr(null);
                if (bnv2 == null) break block4;
                this.ldo = bnv2.ego();
                if (bnv2.egp().ordinal() >= SFClanAccessLevelType.SupremeGeneral.ordinal()) break block3;
                bnv2.aab(SFClanAccessLevelType.SupremeGeneral);
                this.aaa(bnv2.ego(), this.getGUID(), this.awc(), SFClanAccessLevelType.SupremeGeneral, SFClanRole.getDefaultAccessInteger(SFClanAccessLevelType.SupremeGeneral));
                this.aas(bnv2.ego(), SFClanAccessLevelType.SupremeGeneral.ordinal());
                for (cxd cxd2 : this.lej) {
                    if (cxd2 == null) continue;
                    cxd2.aao(bnv2);
                }
                break block3;
            }
            for (bnv bnv3 : this.leq.values()) {
                if (this.lew.containsKey(bnv3.ego()) || this.lev.containsKey(bnv3.ego())) continue;
                this.lev.put(bnv3.ego(), new nhz(this.MessageDelegator.fcs().TotalTime, null));
            }
        }
    }

    private void aki(SFGUID sFGUID) {
        nhz nhz2 = (nhz)this.lew.remove(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFClan", "kickDelayedMember() Could not find member: " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        fax fax2 = (fax)nhz2.bszw;
        bnv bnv2 = this.aks(fax2.fkx());
        bnv bnv3 = this.aks(fax2.ktz());
        if (bnv2 == null) {
            nhv.aav(5, "SFClan", "kickDelayedMember() Could not find member: " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        if (bnv3 == null) {
            assert (false);
            return;
        }
        nmc nmc2 = new nmc(bnv3.egt());
        nmc nmc3 = new nmc(bnv3.egp().toString());
        nmc nmc4 = new nmc(this.awc());
        nmc nmc5 = new nmc(bnv2.egt());
        nmc nmc6 = new nmc(bnv2.egp().toString());
        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED, nmc6, nmc5, nmc3, nmc2, nmc4);
        this.aaa(fax2.fkx(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED_PERSONAL, nmc3, nmc2, nmc4);
        this.aar(fax2.fkx(), fax2.ktz());
        this.aaa(fax2.fkx(), null, null, SFClanAccessLevelType.NoMember, 0);
        this.akh(fax2.fkx());
    }

    private void akj(SFGUID sFGUID) {
        nhz nhz2 = (nhz)this.lev.remove(sFGUID);
        if (nhz2 == null) {
            nhv.aav(5, "SFClan", "delayedMemberLeave() Could not find member: " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null) {
            nhv.aav(5, "SFClan", "delayedMemberLeave() Could not find member: " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        nmc nmc2 = new nmc(this.awc());
        nmc nmc3 = null;
        nmc nmc4 = null;
        nmc3 = new nmc(bnv2.egt());
        nmc4 = new nmc(bnv2.egp().toString());
        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_LEFT, nmc4, nmc3, nmc2);
        this.aaa(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_LEFT_PERSONAL, nmc2);
        this.akk(sFGUID);
        this.aaa(sFGUID, null, null, SFClanAccessLevelType.NoMember, 0);
        this.akh(sFGUID);
        if (this.ldo.equals(sFGUID) && !this.leq.isEmpty()) {
            bnv bnv3 = this.akr(sFGUID);
            if (bnv3 != null) {
                this.ldo = bnv3.ego();
            } else {
                for (bnv bnv4 : this.leq.values()) {
                    if (bnv4 == bnv2 || this.lew.containsKey(bnv4.ego()) || this.lev.containsKey(bnv4.ego())) continue;
                    this.lev.put(bnv4.ego(), new nhz(this.MessageDelegator.fcs().TotalTime, null));
                }
            }
        }
    }

    private void aar(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (this.leq.containsKey(sFGUID));
        bnv bnv2 = (bnv)this.leq.remove(sFGUID);
        if (bnv2 == null) {
            nhv.aav(5, "SFClan", "kickMember() could not find the member");
            assert (false);
            return;
        }
        this.lea.aab(bnv2);
        this.leh.aab(bnv2);
        if (this.lei != null) {
            this.lei.aab(bnv2);
        }
        this.ldz.aab(bnv2);
        this.lec.aab(bnv2);
        this.lee.aab(bnv2);
        this.aaa(sFGUID, sFGUID2, SFClanMemberOperations.MemberKick);
        this.eew();
        this.aic(false);
    }

    private void akk(SFGUID sFGUID) {
        bnv bnv2 = (bnv)this.leq.remove(sFGUID);
        if (bnv2 == null) {
            assert (false);
            return;
        }
        this.lea.aab(bnv2);
        this.leh.aab(bnv2);
        if (this.lei != null) {
            this.lei.aab(bnv2);
        }
        this.ldz.aab(bnv2);
        this.lec.aab(bnv2);
        this.lee.aab(bnv2);
        this.aaa(sFGUID, sFGUID, SFClanMemberOperations.MemberLeave);
        this.eew();
        this.aic(false);
    }

    private boolean aas(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.ldp.contains(sFGUID)) {
            return false;
        }
        this.aaa(sFGUID, sFGUID2, SFClanMemberOperations.MemberBan);
        this.ldp.add(sFGUID);
        return true;
    }

    private void aat(SFGUID sFGUID, SFGUID sFGUID2) {
        if (!this.ldp.contains(sFGUID)) {
            return;
        }
        this.aaa(sFGUID, sFGUID2, SFClanMemberOperations.MemberUnban);
        this.ldp.remove(sFGUID);
        nhz nhz2 = (nhz)this.lew.get(sFGUID);
        if (nhz2 != null && nhz2.bszw != null && ((fax)nhz2.bszw).kuz() == SFClanMemberOperations.MemberBan.ordinal()) {
            this.lew.remove(sFGUID);
        }
    }

    private void ade(SFGUID sFGUID, SFGUID sFGUID2) {
        bnv bnv2 = this.aks(sFGUID2);
        nmc nmc2 = new nmc(bnv2 != null ? bnv2.egt() : "Unknown Name");
        nmc nmc3 = new nmc(bnv2 != null ? bnv2.egp().toString() : "Unknown Rank");
        nmc nmc4 = new nmc(this.awc());
        this.aaa(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_PERSONAL, nmc3, nmc2, nmc4);
        this.akh(sFGUID);
        fax fax2 = (fax)this.MessageDelegator.aap(13836, sFGUID, this.getGUID());
        fax2.aru(sFGUID);
        fax2.bgq(sFGUID2);
        fax2.cle(SFClanMemberOperations.MemberBan.ordinal());
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        ery2.blt(this.leu);
        this.MessageDelegator.abd(ery2);
        this.let.put(this.leu, fax2);
        bnv bnv3 = this.aks(sFGUID);
        for (cxd cxd2 : this.lej) {
            if (cxd2 == null) continue;
            cxd2.aao(bnv3);
        }
        ++this.leu;
    }

    public boolean akl(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return false;
        }
        return this.ldp.remove(sFGUID);
    }

    public boolean akm(SFGUID sFGUID) {
        return this.leq.containsKey(sFGUID);
    }

    public SFGUID aav(String string, String string2) {
        String string3 = string.toLowerCase();
        String string4 = string2.toLowerCase();
        for (bnv bnv2 : this.leq.values()) {
            if (bnv2.avw() == null || bnv2.avy() == null || !bnv2.avw().toLowerCase().equals(string3) || !bnv2.avy().toLowerCase().equals(string4)) continue;
            return bnv2.ego();
        }
        return null;
    }

    public List eer() {
        ArrayList arrayList = ner.rzj();
        for (bnv bnv2 : this.leq.values()) {
            if (bnv2.egp() != SFClanAccessLevelType.SupremeGeneral) continue;
            arrayList.add(bnv2);
        }
        return arrayList;
    }

    private boolean akn(SFGUID sFGUID) {
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null) {
            return false;
        }
        return bnv2.egp() == SFClanAccessLevelType.SupremeGeneral;
    }

    public boolean ako(SFGUID sFGUID) {
        return this.ldp.contains(sFGUID);
    }

    public boolean akp(SFGUID sFGUID) {
        if (this.leb == null) {
            return false;
        }
        if (this.leb.eri() == null) {
            return false;
        }
        return this.leb.eri().contains(sFGUID);
    }

    private SFClanOperationsResult aaa(SFGUID sFGUID, SFGUID sFGUID2, EnumSet enumSet) {
        boolean bl;
        EnumSet enumSet2;
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null) {
            return SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER;
        }
        EnumSet<SFClanRole> enumSet3 = EnumSet.copyOf(enumSet == null ? EnumSet.noneOf(SFClanRole.class) : enumSet);
        if (SFClanRole.ensureMemberRole(enumSet3)) {
            nhv.aav(5, "SFClan", "setMemberRoles() Request from " + String.valueOf(sFGUID2) + " would remove MEMBER from " + String.valueOf(sFGUID) + " in clan " + this.awc() + " - MEMBER kept.");
        }
        if ((enumSet2 = bnv2.ayk()).equals(enumSet3)) {
            return SFClanOperationsResult.NEW_RANK_IS_THE_SAME;
        }
        if (bnv2.egp().equals((Object)SFClanAccessLevelType.SupremeGeneral)) {
            return SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK;
        }
        bnv bnv3 = this.aks(sFGUID2);
        if (bnv3 == null) {
            return SFClanOperationsResult.OPERATION_UNSUCCESSFULL;
        }
        if (!bnv3.ayk().contains((Object)SFClanRole.DIRECTOR)) {
            return SFClanOperationsResult.OPERATION_UNSUCCESSFULL;
        }
        if (bnv3.egp().ordinal() <= bnv2.egp().ordinal()) {
            return SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK;
        }
        EnumSet<SFClanRole> enumSet4 = EnumSet.copyOf(enumSet2);
        enumSet4.addAll(enumSet3);
        EnumSet enumSet5 = EnumSet.copyOf(enumSet2);
        enumSet5.retainAll(enumSet3);
        enumSet4.removeAll(enumSet5);
        EnumSet enumSet6 = bnv3.ayk();
        for (SFClanRole sFClanRole : enumSet4) {
            if (enumSet6.contains((Object)sFClanRole)) continue;
            return SFClanOperationsResult.CANNOT_CHANGE_ROLE_YOU_DO_NOT_HOLD;
        }
        boolean bl2 = bl = enumSet3.contains((Object)SFClanRole.DIRECTOR) && !enumSet2.contains((Object)SFClanRole.DIRECTOR);
        if (bl && !sFGUID2.equals(this.ldo)) {
            return SFClanOperationsResult.DIRECTOR_ROLE_REQUIRES_SUPREME_GENERAL;
        }
        bnv2.aaa(enumSet3);
        return SFClanOperationsResult.OPERATION_SUCCESSFULL;
    }

    private SFClanOperationsResult aaa(SFGUID sFGUID, SFGUID sFGUID2, SFClanAccessLevelType sFClanAccessLevelType) {
        Object object;
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null) {
            assert (false);
            return SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER;
        }
        SFClanAccessLevelType sFClanAccessLevelType2 = bnv2.egp();
        if (sFClanAccessLevelType2.equals((Object)sFClanAccessLevelType)) {
            return SFClanOperationsResult.NEW_RANK_IS_THE_SAME;
        }
        if (sFClanAccessLevelType2 == SFClanAccessLevelType.SupremeGeneral) {
            return SFClanOperationsResult.CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST;
        }
        if (sFClanAccessLevelType == SFClanAccessLevelType.SupremeGeneral) {
            if (!sFGUID2.equals(this.ldo)) {
                nhv.aav(5, "SFClan", "setMemberAccessLevel() setting new SG and ClanFounderGUID is not the one requesting this change!!!");
                return SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER;
            }
            object = this.aks(this.ldo);
            if (object == null) {
                nhv.aav(5, "SFClan", "setMemberAccessLevel() setting new SG and ClanFounderGUID is not a member of this clan!!!");
                return SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER;
            }
            if (!((bnv)object).bla()) {
                nhv.aav(5, "SFClan", "setMemberAccessLevel() setting new SG and ClanFounderGUID is not online ???!!!");
                return SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER;
            }
            ((bnv)object).aab(SFClanAccessLevelType.General);
            ((bnv)object).aaa(this.aac(SFClanAccessLevelType.General));
            this.ldo = sFGUID;
        }
        bnv2.aab(sFClanAccessLevelType);
        bnv2.aaa(this.aac(sFClanAccessLevelType));
        object = (gth)this.MessageDelegator.aap(3586, this.getGUID(), net.bpgk);
        ((gth)object).ljp = sFGUID;
        ((gth)object).ajvf = sFGUID2;
        ((gth)object).ajvg = SFClanMemberOperations.MemberSetAccessLevel.ordinal();
        ((gth)object).esz = this.getGUID();
        ((gth)object).ajvh = sFClanAccessLevelType.ordinal();
        this.MessageDelegator.abd((SFMessageBase)object);
        return SFClanOperationsResult.OPERATION_SUCCESSFULL;
    }

    private boolean akq(SFGUID sFGUID) {
        for (bnv bnv2 : this.leq.values()) {
            if (bnv2.ego().equals(sFGUID) || !bnv2.egp().equals((Object)SFClanAccessLevelType.SupremeGeneral)) continue;
            return true;
        }
        return false;
    }

    private bnv akr(SFGUID sFGUID) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.NoMember;
        bnv bnv2 = null;
        for (bnv bnv3 : this.leq.values()) {
            if (bnv3.egp().ordinal() <= sFClanAccessLevelType.ordinal() || bnv3.ego().equals(sFGUID) || bnv3.bas()) continue;
            sFClanAccessLevelType = bnv3.egp();
            bnv2 = bnv3;
        }
        return bnv2;
    }

    public bnv aks(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return (bnv)this.leq.get(sFGUID);
    }

    public SFClanConquestOperationsResult akt(SFGUID sFGUID) {
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null) {
            return SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
            return SFClanConquestOperationsResult.MEMBER_RANK_NOT_SUFFICIENT;
        }
        return SFClanConquestOperationsResult.OPERATION_SUCCESSFULL;
    }

    public SFClanOperationsResult aaa(SFClanMemberOperations sFClanMemberOperations, SFGUID sFGUID, SFGUID sFGUID2, SFClanAccessLevelType sFClanAccessLevelType, boolean bl) {
        boolean bl2;
        bnv bnv2 = this.aks(sFGUID2);
        if (bnv2 == null || this.lew.containsKey(sFGUID2) || this.lev.containsKey(sFGUID2)) {
            return SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER;
        }
        boolean bl3 = sFGUID2.equals(sFGUID);
        SFClanAccessLevelType sFClanAccessLevelType2 = SFClanAccessLevelType.NoMember;
        bnv bnv3 = this.aks(sFGUID);
        if (bnv3 != null) {
            sFClanAccessLevelType2 = bnv3.egp();
        }
        if (!(bl2 = bnv2.egp().canPerformMemberOperation(bnv2.ayk(), sFClanMemberOperations, sFClanAccessLevelType2, bl3, sFClanAccessLevelType))) {
            return SFClanOperationsResult.INVALID_ACCESS_LEVEL;
        }
        if (bl) {
            if (sFClanMemberOperations == SFClanMemberOperations.MemberBan && this.ako(sFGUID)) {
                return SFClanOperationsResult.PLAYER_ALREADY_BANNED;
            }
            if (sFClanMemberOperations == SFClanMemberOperations.MemberUnban && !this.ako(sFGUID)) {
                return SFClanOperationsResult.PLAYER_IS_NOT_BANNED;
            }
        }
        if (sFClanMemberOperations == SFClanMemberOperations.MemberSetAccessLevel && bnv3 == null) {
            return SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER;
        }
        return SFClanOperationsResult.OPERATION_SUCCESSFULL;
    }

    public SFGUID ees() {
        return this.ldo;
    }

    public void aku(SFGUID sFGUID) {
        this.ldo = sFGUID;
    }

    public String awc() {
        return this.fjk;
    }

    public nmc eet() {
        return new nmc(this.fjk);
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public SFGUID eeu() {
        return this.ldr;
    }

    public void akv(SFGUID sFGUID) {
        this.ldr = sFGUID;
    }

    public String ckl() {
        return this.hna;
    }

    public void ajo(String string) {
        this.hna = string;
    }

    public bnu eev() {
        return this.ldy;
    }

    public void aaa(bnu bnu2) {
        assert (bnu2 != null);
        this.ldy = bnu2;
    }

    private void eew() {
        int n = this.leq.size();
        if (n <= 0) {
            return;
        }
        int n2 = 0;
        for (bnv bnv2 : this.leq.values()) {
            n2 += bnv2.aqf();
        }
        this.lem = n2 / n;
    }

    private void aaa(fbp fbp2) {
        if (fbp2.era() == null) {
            nhv.aav(5, "SFClan", "handleClanNotifyGlyphAttackedMessage() glyph GUID is null");
            return;
        }
        if (fbp2.kvb() == null || fbp2.kvb() == "") {
            nhv.aav(5, "SFClan", "handleClanNotifyGlyphAttackedMessage() glyph name is null or empty");
            return;
        }
        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_GLYPH_UNDER_ATTACK, new nmc(fbp2.kvb()), new nly(Integer.toString(bpb.uyz())));
    }

    private void aaa(fcp fcp2) {
        assert (this.lej[0] != null);
        fcq fcq2 = (fcq)this.MessageDelegator.aap(13849, this.getGUID(), fcp2.aej());
        this.MessageDelegator.aab(fcp2, fcq2);
        float f = this.lej[0].hag().fgb().fmk().bck(fcp2.getResourceType());
        if (f < (float)fcp2.byd()) {
            fcq2.cib(1);
        } else if (!this.lej[0].hag().fgb().fmk().acv(fcp2.getResourceType(), fcp2.byd())) {
            fcq2.cib(1);
        } else {
            fcq2.cib(0);
        }
        this.MessageDelegator.abd(fcq2);
    }

    public boolean aca(int n, int n2) {
        cxd cxd2 = this.lej[2];
        if (cxd2 != null && cxd2.hag() != null && cxd2.hag().fgb() != null && cxd2.hag().fgb().fmk() != null) {
            float f = cxd2.hag().fgb().fmk().aaa(n, false, true);
            if (f < (float)n2) {
                return false;
            }
            return cxd2.hag().fgb().fmk().acv(n, n2);
        }
        return false;
    }

    public boolean acb(int n, int n2) {
        cxd cxd2 = this.lej[2];
        if (cxd2 != null && cxd2.hag() != null && cxd2.hag().fgb() != null && cxd2.hag().fgb().fmk() != null) {
            float f = cxd2.hag().fgb().fmk().aaa(n, false, true);
            return !(f < (float)n2);
        }
        return false;
    }

    public int eeq(int n) {
        cxd cxd2 = this.lej[2];
        if (cxd2 != null && cxd2.hag() != null && cxd2.hag().fgb() != null && cxd2.hag().fgb().fmk() != null) {
            return cxd2.hag().fgb().fmk().aaa(n, false, true);
        }
        return 0;
    }

    public boolean bof(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return this.auw(sFGUID.getObjectSpaceGUID()).contains((Object)SFClanRole.VAULT_THREE_TAKE);
    }

    private int wsd() {
        pzo pzo2 = pzo.uln();
        if (pzo2 == null) {
            return 0;
        }
        return (int)Math.min(pzo2.bom(this.getGUID()), Integer.MAX_VALUE);
    }

    private void aaa(qac qac2) {
        if (qac2.ccqy) {
            return;
        }
        qac qac3 = (qac)this.MessageDelegator.aap(18759, this.getGUID(), qac2.dbz);
        qac3.dbz = qac2.dbz;
        qac3.lms = qac2.lms;
        qac3.ccqs = qac2.ccqs;
        qac3.ccqt = qac2.ccqt;
        qac3.ccqu = qac2.ccqu;
        qac3.ccqv = qac2.ccqv;
        qac3.ccqw = this.wsd();
        qac3.ccqx = this.bof(qac2.dbz);
        qac3.ccqy = true;
        this.MessageDelegator.abd(qac3);
    }

    private void aaa(pzt pzt2) {
        pzu pzu2 = (pzu)this.MessageDelegator.aap(18762, this.getGUID(), pzt2.aej());
        this.MessageDelegator.aab(pzt2, pzu2);
        pzu2.dbz = pzt2.dbz;
        pzu2.ccqh = pzt2.ccqh;
        if (!this.bof(pzt2.dbz)) {
            pzu2.ccqq = false;
            pzu2.ccqr = 1;
        } else if (pzo.uln() == null || !pzo.uln().aaj(this.getGUID(), pzt2.ccqm)) {
            pzu2.ccqq = false;
            pzu2.ccqr = 4;
        } else {
            pzu2.ccqq = true;
            pzu2.ccqr = 0;
        }
        this.MessageDelegator.abd(pzu2);
    }

    public void acc(int n, int n2) {
        ddr[] ddrArray = new ddr[]{new ddr()};
        ddrArray[0].ResourceType = n;
        ddrArray[0].gjm = n2;
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.ahvp = 0;
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.lej[2].getGUID();
        fnr2.TargetObjectGUID = this.lej[2].getGUID();
        fnr2.nra = ddrArray;
        fnr2.agxe = false;
        fnr2.ahuw = true;
        this.MessageDelegator.abd(fnr2);
    }

    private void aab(fww fww2) {
        fwx fwx2 = (fwx)this.MessageDelegator.aap(7956, this.GUID, fww2.aej());
        fwx2.ResourceTypes = fww2.ResourceTypes;
        fwx2.ahtg = fww2.ahtg;
        if (fww2 != null && fww2.ResourceTypes != null && fww2.ahtg != null && fww2.ResourceTypes.length == fww2.ahtg.length && fww2.ResourceTypes.length > 0) {
            this.aab(fww2.ResourceTypes, fww2.ahtg);
            fwx2.aikq = true;
        } else {
            fwx2.aikq = false;
        }
        this.MessageDelegator.aab(fww2, fwx2);
        this.MessageDelegator.abd(fwx2);
    }

    public void aab(int[] nArray, int[] nArray2) {
        if (nArray == null || nArray2 == null || nArray.length != nArray2.length || nArray.length == 0) {
            return;
        }
        ddr[] ddrArray = new ddr[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            ddrArray[i] = new ddr();
            ddrArray[i].ResourceType = nArray[i];
            ddrArray[i].gjm = nArray2[i];
        }
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.ahvp = 0;
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.lej[0].getGUID();
        fnr2.TargetObjectGUID = this.lej[0].getGUID();
        fnr2.nra = ddrArray;
        fnr2.agxe = false;
        fnr2.ahuw = true;
        this.MessageDelegator.abd(fnr2);
    }

    private void auv(int n) {
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        switch (n) {
            case 0: {
                gnx2.ResourceType = SFResourceConstants.uxk;
                break;
            }
            case 1: {
                gnx2.ResourceType = SFResourceConstants.uxl;
                break;
            }
            case 2: {
                gnx2.ResourceType = SFResourceConstants.uxm;
                break;
            }
            case 3: {
                gnx2.ResourceType = SFResourceConstants.uxn;
                break;
            }
            case 4: {
                gnx2.ResourceType = SFResourceConstants.uxo;
            }
        }
        gnx2.aino = 1;
        gnx2.dpj = this.GUID;
        this.MessageDelegator.abg(gnx2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void aaa(fdi fdi2) {
        fdj fdj2 = (fdj)this.MessageDelegator.aap(13851, this.GUID, fdi2.aej());
        if (this.akm(fdi2.dbz) && !this.lev.containsKey(fdi2.dbz) && !this.lew.containsKey(fdi2.dbz)) {
            if (fdi2.agth <= -1 || fdi2.agth >= this.lej.length) return;
            fdj2.agti = this.lej[fdi2.agth].getGUID();
        } else {
            fdj2.agti = null;
        }
        this.MessageDelegator.abg(fdj2);
    }

    private void aaa(gbr gbr2) {
        cdj[] cdjArray;
        gbs gbs2 = (gbs)this.MessageDelegator.aap(26633, this.getGUID(), gbr2.pzh);
        gbs2.blt(gbr2.hqo());
        gbs2.dqb = gbr2.dqb;
        gbs2.aisb = 5;
        ArrayList<cej> arrayList = new ArrayList<cej>();
        for (int i = 0; i < this.lej.length; ++i) {
            if (this.lej[i] == null) continue;
            arrayList.addAll(Arrays.asList(this.lej[i].hag().fgb().fmi().fqw()));
        }
        if (arrayList == null) {
            cdjArray = new cdj[]{};
        } else {
            cdjArray = new cdj[arrayList.size()];
            for (int i = 0; i < arrayList.size(); ++i) {
                cdjArray[i] = new cdj();
                cdjArray[i].gjm = ((cej)arrayList.get((int)i)).gjm;
                cdjArray[i].ResourceType = ((cej)arrayList.get((int)i)).ResourceType;
            }
        }
        gbs2.blt(gbr2.hqo());
        gbs2.aisa = cdjArray;
        this.MessageDelegator.abc(gbs2);
    }

    private void aaa(gny gny2) {
        if (gny2.ajmn == null) {
            return;
        }
        int[] nArray = new int[]{SFResourceConstants.uxk, SFResourceConstants.uxl, SFResourceConstants.uxm, SFResourceConstants.uxn, SFResourceConstants.uxo};
        for (int i = 0; i < this.lej.length; ++i) {
            if (gny2.ajmn.getResourceType() != nArray[i]) continue;
            this.lej[i] = (cxd)gny2.ajmn;
            this.lej[i].aab(this);
            if (this.ldu[i] != null) {
                this.ldt.aaa(this.ldu[i], this.lej[i]);
                this.ldu[i] = null;
            }
            this.MessageDelegator.aaa(this.lej[i]);
        }
    }

    public boolean akw(SFGUID sFGUID) {
        return this.lea.akw(sFGUID);
    }

    public boolean eex() {
        return this.lea.eex();
    }

    public bog eey() {
        return this.lea;
    }

    public void aaf(eun eun2) {
        for (bnv bnv2 : this.leq.values()) {
            if (!bnv2.bla() || this.lev.containsKey(bnv2.ego()) || this.lew.containsKey(bnv2.ego())) continue;
            eun eun3 = (eun)eun2.clone();
            eun3.bfa(bnv2.ego());
            this.MessageDelegator.abd(eun3);
        }
    }

    public void aam(SFMessageBase sFMessageBase) {
        for (bnv bnv2 : this.leq.values()) {
            if (!bnv2.bla() || bnv2.axt() < 0 || this.lev.containsKey(bnv2.ego()) || this.lew.containsKey(bnv2.ego())) continue;
            SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
            SFGUID sFGUID = net.aal(sFMessageBase.ess(), bnv2.axt(), bnv2.ego().getObjectSpaceGUID());
            sFMessageBase2.bfa(sFGUID);
            this.MessageDelegator.abd(sFMessageBase2);
        }
    }

    public void aag(eun eun2) {
        for (bnv bnv2 : this.leq.values()) {
            if (!bnv2.bla() || bnv2.egp().ordinal() < SFClanAccessLevelType.getRequiredRankForOfficer().ordinal() || this.lev.containsKey(bnv2.ego()) || this.lew.containsKey(bnv2.ego())) continue;
            eun eun3 = (eun)eun2.clone();
            eun3.bfa(bnv2.ego());
            this.MessageDelegator.abd(eun3);
        }
    }

    public void aah(eun eun2) {
        if (!(eun2 instanceof euk)) {
            return;
        }
        euk euk2 = (euk)eun2;
        euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_FROM_ALLIANCE.ordinal();
        this.aaf(euk2);
        if (this.lec.esa().isEmpty() || this.lec.ery().isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.lec.esa().entrySet()) {
            bpm bpm2;
            if (entry.getValue() == null || entry.getKey() == null || ((bpm)entry.getValue()).maw != SFClanPoliticsTypes.ALLIED || (bpm2 = (bpm)this.lec.ery().get(entry.getKey())) == null || bpm2.maw != SFClanPoliticsTypes.ALLIED) continue;
            eun eun3 = (eun)euk2.clone();
            eun3.bfa((SFGUID)entry.getKey());
            this.MessageDelegator.abd(eun3);
        }
    }

    public void akx(SFGUID sFGUID) {
        this.ldz.akx(sFGUID);
    }

    public void aky(SFGUID sFGUID) {
        this.ldz.aky(sFGUID);
        this.leh.akf(sFGUID);
    }

    public EnumSet auw(int n) {
        for (bnv bnv2 : this.leq.values()) {
            if (bnv2.ego().getObjectSpaceGUID() != n) continue;
            return bnv2.ayk();
        }
        return EnumSet.noneOf(SFClanRole.class);
    }

    public EnumSet aac(SFClanAccessLevelType sFClanAccessLevelType) {
        if (sFClanAccessLevelType == SFClanAccessLevelType.General || sFClanAccessLevelType == SFClanAccessLevelType.SupremeGeneral) {
            return EnumSet.allOf(SFClanRole.class);
        }
        if (!SFClanAccessLevelType.isValidOrdinal(sFClanAccessLevelType.ordinal())) {
            return EnumSet.noneOf(SFClanRole.class);
        }
        return EnumSet.copyOf(this.azbq[sFClanAccessLevelType.ordinal()]);
    }

    public SFClanOperationsResult aaa(SFClanAccessLevelType sFClanAccessLevelType, EnumSet enumSet, SFGUID sFGUID) {
        boolean bl;
        if (sFClanAccessLevelType == null || sFClanAccessLevelType == SFClanAccessLevelType.NoMember || sFClanAccessLevelType == SFClanAccessLevelType.General || sFClanAccessLevelType == SFClanAccessLevelType.SupremeGeneral) {
            return SFClanOperationsResult.INVALID_ACCESS_LEVEL;
        }
        bnv bnv2 = this.aks(sFGUID);
        if (bnv2 == null) {
            return SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER;
        }
        boolean bl2 = sFGUID.equals(this.ldo);
        if (!bl2 && bnv2.egp().ordinal() <= sFClanAccessLevelType.ordinal()) {
            return SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK;
        }
        EnumSet enumSet2 = EnumSet.copyOf(enumSet);
        if (SFClanRole.ensureMemberRole(enumSet2)) {
            nhv.aav(5, "SFClan", "setRankDefaultRoles() Request from " + String.valueOf(sFGUID) + " would remove MEMBER from rank " + String.valueOf((Object)sFClanAccessLevelType) + " in clan " + this.awc() + " - MEMBER kept.");
        }
        EnumSet enumSet3 = this.azbq[sFClanAccessLevelType.ordinal()];
        EnumSet<SFClanRole> enumSet4 = EnumSet.copyOf(enumSet3);
        enumSet4.addAll(enumSet2);
        EnumSet enumSet5 = EnumSet.copyOf(enumSet3);
        enumSet5.retainAll(enumSet2);
        enumSet4.removeAll(enumSet5);
        EnumSet enumSet6 = bnv2.ayk();
        for (Object object : enumSet4) {
            if (enumSet6.contains(object)) continue;
            return SFClanOperationsResult.CANNOT_CHANGE_ROLE_YOU_DO_NOT_HOLD;
        }
        boolean bl3 = bl = enumSet2.contains((Object)SFClanRole.DIRECTOR) && !enumSet3.contains((Object)SFClanRole.DIRECTOR);
        if (bl && !bl2) {
            return SFClanOperationsResult.DIRECTOR_ROLE_REQUIRES_SUPREME_GENERAL;
        }
        this.azbq[sFClanAccessLevelType.ordinal()] = enumSet2;
        for (bnv bnv3 : this.leq.values()) {
            if (bnv3.egp() != sFClanAccessLevelType) continue;
            bnv3.aaa(EnumSet.copyOf(enumSet2));
            this.aaa(bnv3.ego(), this.getGUID(), this.awc(), sFClanAccessLevelType, SFClanRole.encode(enumSet2));
        }
        return SFClanOperationsResult.OPERATION_SUCCESSFULL;
    }

    public SFClanAccessLevelType auy(int n) {
        for (bnv bnv2 : this.leq.values()) {
            if (bnv2.ego().getObjectSpaceGUID() != n) continue;
            return bnv2.egp();
        }
        return SFClanAccessLevelType.NoMember;
    }

    public int eez() {
        return this.ldl;
    }

    public void auz(int n) {
        this.ldl = n;
    }

    public void aar(int[] nArray) {
        this.ldm = nArray;
    }

    public int[] efa() {
        return this.ldm;
    }

    public void aas(int[] nArray) {
        this.ldn = nArray;
    }

    public TreeMap efb() {
        return this.leq;
    }

    public bpk efc() {
        return this.leb;
    }

    public void efd() {
        if (this.ldw != null) {
            this.ldw.ehc();
        }
    }

    public bpq efe() {
        return this.lec;
    }

    public int eff() {
        return this.lem;
    }

    public int efg() {
        return this.len;
    }

    public int efh() {
        return this.leo;
    }

    public boolean eca() {
        return bnl.acd(this.lat, this.lau);
    }

    public boolean efi() {
        if (this.lau == -1) {
            return false;
        }
        return SFClanActivitySchedule.aaa(new Date(), this.lau, 6);
    }

    public int efj() {
        return this.lat;
    }

    public int efk() {
        return this.lau;
    }

    public void aae(fak fak2) {
        if (this.ldz.ekq()) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You cannot change your active hours with an active challenge."));
            return;
        }
        double d = System.currentTimeMillis() - this.lds;
        if (d < 6.048E8) {
            double d2 = (6.048E8 - d) * 0.001;
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Cannot change Invulnerable time for " + SFGameTime.getFormattedTimeRemainingFromSecondsPretty(d2)));
            return;
        }
        int n = SFClanConstants.aee(this.lds);
        if (n > 0) {
            if (!this.acb(SFResourceConstants.ukv, n)) {
                this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Not enough gold in clan vault to change Activity Window time"));
                return;
            }
            this.aca(SFResourceConstants.ukv, n);
        }
        this.lat = fak2.agoq;
        this.lau = fak2.agor;
        this.lds = System.currentTimeMillis();
        String string = n > 0 ? String.format("%,d", n) + " gold was taken from the clan vault." : "This first change was free; later changes cost " + String.format("%,d", 10000) + " gold.";
        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Your clan will now begin its active time at " + this.lau + " and invulnerable time at " + this.lat + " [UTC] each day. " + string));
        Set set2 = this.eey().eie();
        for (SFGUID sFGUID : set2) {
            fak fak3 = (fak)this.MessageDelegator.aap(13945, this.GUID, sFGUID);
            fak3.agoq = fak2.agoq;
            fak3.agor = fak2.agor;
            this.MessageDelegator.abd(fak3);
        }
    }

    private void efl() {
    }

    public int efm() {
        return 6;
    }

    public int efn() {
        return 6;
    }

    public bpo efo() {
        return this.led;
    }

    public void akz(SFGUID sFGUID) {
        this.fid = sFGUID;
    }

    public SFGUID efp() {
        return this.fid;
    }

    public bow efq() {
        return this.ldz;
    }

    public long efr() {
        return this.ldq;
    }

    public void aaw(long l) {
        this.ldq = l;
    }

    public void efs() {
        ++this.ldq;
    }

    private void aaa(ewc ewc2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFClan", "handleCityTakeOverRequestMessage : MessageDelegator is null!");
            assert (false);
            return;
        }
        ewd ewd2 = (ewd)this.MessageDelegator.aap(18697, this.GUID, ewc2.aej());
        ewd2.blt(ewc2.hqo());
        ewd2.avm(false);
        ewd2.aev("");
        ewd2.als(net.boys);
        if (ewc2.bod() == null) {
            this.MessageDelegator.abd(ewd2);
            return;
        }
        ewd2.als(ewc2.bod());
        if (!this.lea.akw(ewc2.bod())) {
            this.MessageDelegator.abd(ewd2);
            return;
        }
        if (this.ldz.ang(ewc2.bod())) {
            this.MessageDelegator.abd(ewd2);
            return;
        }
        ewc2.bfa(ewc2.bod());
        ewc2.avz(false);
        ewc2.awb(true);
        this.MessageDelegator.abd(ewc2);
    }

    private void aaa(gee gee2) {
        if (gee2.nhn == 0) {
            aml[] amlArray = gee2.aiww;
            amm amm2 = gee2.dpi;
            if (amm2 == null) {
                nhv.aav(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_CLAN_FOUNDER) KEY IS NULL!");
                assert (false);
                return;
            }
            if (this.ldo == null) {
                nhv.aav(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_CLAN_FOUNDER) CLAN FOUNDER GUID IS NULL!");
                assert (false);
                return;
            }
            int n = amm2.fai;
            if (n != this.ldo.getObjectSpaceGUID()) {
                nhv.aav(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_CLAN_FOUNDER) CLAN FOUNDER ID :" + this.ldo.getObjectSpaceGUID() + " Player ID :" + n);
                return;
            }
            if (amlArray == null || amlArray.length == 0 || amlArray[0] == null) {
                nhv.aav(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_CLAN_FOUNDER) Founder of the clan does not exist anymore, find someone else!");
                bnv bnv2 = this.akr(this.ldo);
                if (bnv2 != null) {
                    this.ldo = bnv2.ego();
                    if (bnv2.egp().ordinal() < SFClanAccessLevelType.SupremeGeneral.ordinal()) {
                        bnv2.aab(SFClanAccessLevelType.SupremeGeneral);
                        this.aaa(bnv2.ego(), this.getGUID(), this.awc(), SFClanAccessLevelType.SupremeGeneral, SFClanRole.getDefaultAccessInteger(SFClanAccessLevelType.SupremeGeneral));
                        this.aas(bnv2.ego(), SFClanAccessLevelType.SupremeGeneral.ordinal());
                        for (cxd cxd2 : this.lej) {
                            if (cxd2 == null) continue;
                            cxd2.aao(bnv2);
                        }
                    }
                } else {
                    for (bnv bnv3 : this.leq.values()) {
                        if (this.lew.containsKey(bnv3.ego()) || this.lev.containsKey(bnv3.ego())) continue;
                        this.lev.put(bnv3.ego(), new nhz(this.MessageDelegator.fcs().TotalTime, null));
                    }
                }
                return;
            }
            return;
        }
        if (gee2.nhn == 1) {
            aml[] amlArray = gee2.aiww;
            amm amm3 = gee2.dpi;
            if (amm3 == null) {
                nhv.aav(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_BAN_LIST) KEY IS NULL!");
                assert (false);
                return;
            }
            int n = amm3.fai;
            SFGUID sFGUID = net.dwn(n);
            if (amlArray == null || amlArray.length == 0 || amlArray[0] == null) {
                boolean bl = this.ldp.remove(sFGUID);
                if (bl) {
                    nhv.aav(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_BAN_LIST) PSOGUID " + String.valueOf(sFGUID) + " removed from clan ban list cause has been expired.");
                }
                return;
            }
        }
    }

    private void aaa(eyr eyr2) {
        eys eys2 = (eys)this.MessageDelegator.aap(13938, this.getGUID(), eyr2.aej());
        this.MessageDelegator.aab(eyr2, eys2);
        eys2.agly = false;
        if (this.lea == null || !this.lea.akw(eyr2.lms)) {
            eys2.agly = false;
            this.MessageDelegator.abd(eys2);
            return;
        }
        if (this.akm(eyr2.dbz)) {
            eys2.agly = this.aks(eyr2.dbz).ayk().contains((Object)SFClanRole.MEMBER);
            this.MessageDelegator.abd(eys2);
            return;
        }
        SFClanBankAccessPolicy sFClanBankAccessPolicy = this.bpt(eyr2.lms);
        TreeMap treeMap = this.lec.esa();
        switch (sFClanBankAccessPolicy) {
            case AccessOnlyToClan: {
                eys2.agly = false;
                this.MessageDelegator.abd(eys2);
                return;
            }
            case AccessToAllButEnemies: {
                TreeSet treeSet = this.leb.eri();
                if (treeSet == null || !treeSet.contains(eyr2.dbz)) {
                    if (eyr2.abny == null || eyr2.abny.equals(net.boys)) {
                        eys2.agly = true;
                    } else {
                        bpm bpm2 = (bpm)treeMap.get(eyr2.abny);
                        if (bpm2 == null || bpm2.maw != SFClanPoliticsTypes.ENEMY) {
                            eys2.agly = true;
                        }
                    }
                }
                this.MessageDelegator.abd(eys2);
                return;
            }
            case AccessToAllies: {
                bpm bpm3;
                TreeSet treeSet;
                if (!(eyr2.abny == null || eyr2.abny.equals(net.boys) || (treeSet = this.leb.eri()) != null && treeSet.contains(eyr2.dbz) || (bpm3 = (bpm)treeMap.get(eyr2.abny)) == null || bpm3.maw != SFClanPoliticsTypes.ALLIED)) {
                    eys2.agly = true;
                }
                this.MessageDelegator.abd(eys2);
                return;
            }
            case AccessToAll: {
                eys2.agly = true;
                this.MessageDelegator.abd(eys2);
                return;
            }
        }
        assert (false);
        this.MessageDelegator.abd(eys2);
    }

    private void aaa(eyp eyp2) {
        eyq eyq2 = (eyq)this.MessageDelegator.aap(13942, this.getGUID(), eyp2.aej());
        this.MessageDelegator.aab(eyp2, eyq2);
        if (!SFClanBankAccessPolicy.isSafeOrdinal(eyp2.aglv)) {
            eyq2.aglx = SFClanBankOperationResultType.ERROR_IN_PROCESSING.ordinal();
            this.MessageDelegator.abd(eyq2);
            return;
        }
        SFClanBankAccessPolicy sFClanBankAccessPolicy = SFClanBankAccessPolicy.getValueByOrdinal(eyp2.aglv);
        if (!this.akm(eyp2.aglw)) {
            eyq2.aglx = SFClanBankOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal();
            this.MessageDelegator.abd(eyq2);
            return;
        }
        bnv bnv2 = this.aks(eyp2.aglw);
        if (!bnv2.ayk().contains((Object)SFClanRole.DIPLOMAT)) {
            eyq2.aglx = SFClanBankOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal();
            this.MessageDelegator.abd(eyq2);
            return;
        }
        if (sFClanBankAccessPolicy == this.lek) {
            eyq2.aglx = SFClanBankOperationResultType.VALUE_ALREADY_SET.ordinal();
            this.MessageDelegator.abd(eyq2);
            return;
        }
        this.lek = sFClanBankAccessPolicy;
        this.wse();
        eyq2.aglx = SFClanBankOperationResultType.OPERATION_SUCCESSFULL.ordinal();
        this.MessageDelegator.abd(eyq2);
        nmc nmc2 = new nmc(bnv2.egp().toString());
        nmc nmc3 = new nmc(bnv2.egt());
        nmc nmc4 = new nmc(this.lek.toString());
        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_BANK_POLICY_CHANGED, nmc2, nmc3, nmc4);
    }

    private void wse() {
        String string = " Update clan_info Set BankPolicy=" + this.lek.ordinal() + " Where GameID=" + SFDarkfallConfig.abkw + " And WorldID=" + SFDarkfallConfig.abkx + " And ClanGUID=" + this.getGUID().getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(eyt eyt2) {
        eyu eyu2 = (eyu)this.MessageDelegator.aap(13940, this.getGUID(), eyt2.aej());
        this.MessageDelegator.aab(eyt2, eyu2);
        eyu2.abou = this.lek.ordinal();
        this.MessageDelegator.abd(eyu2);
    }

    public SFClanBankAccessPolicy bpt(SFGUID sFGUID) {
        SFClanBankAccessPolicy sFClanBankAccessPolicy = (SFClanBankAccessPolicy)((Object)this.azbr.get(sFGUID));
        return sFClanBankAccessPolicy != null ? sFClanBankAccessPolicy : SFClanBankAccessPolicy.AccessToAll;
    }

    public SFGuardTowerKOSPolicy bpu(SFGUID sFGUID) {
        SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy = (SFGuardTowerKOSPolicy)((Object)this.azbt.get(sFGUID));
        return sFGuardTowerKOSPolicy != null ? sFGuardTowerKOSPolicy : SFGuardTowerKOSPolicy.KillOnlyEnemies;
    }

    public boolean bpv(SFGUID sFGUID) {
        return this.azbr.containsKey(sFGUID);
    }

    public boolean bpw(SFGUID sFGUID) {
        return this.azbt.containsKey(sFGUID);
    }

    public void bpx(SFGUID sFGUID) {
        if (!this.azbr.containsKey(sFGUID)) {
            this.azbr.put(sFGUID, this.lek);
        }
        if (!this.azbt.containsKey(sFGUID)) {
            this.azbt.put(sFGUID, this.leb.ebw());
        }
    }

    public void aaa(SFGUID sFGUID, SFClanBankAccessPolicy sFClanBankAccessPolicy) {
        this.azbr.put(sFGUID, sFClanBankAccessPolicy);
    }

    public void aaa(SFGUID sFGUID, SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        this.azbt.put(sFGUID, sFGuardTowerKOSPolicy);
    }

    public void bpy(SFGUID sFGUID) {
        this.azbr.remove(sFGUID);
        this.azbt.remove(sFGUID);
    }

    private void aaa(knh knh2) {
        kvi kvi2 = (kvi)this.MessageDelegator.aap(13975, this.getGUID(), knh2.aej());
        this.MessageDelegator.aab(knh2, kvi2);
        kvi2.lms = knh2.lms;
        kvi2.aglv = this.bpt(knh2.lms).ordinal();
        kvi2.abor = this.bpu(knh2.lms).ordinal();
        if (knh2.lms == null || this.lea == null || !this.lea.akw(knh2.lms)) {
            kvi2.agn = SFClanOperationsResult.INVALID_OPERATION.ordinal();
            this.MessageDelegator.abd(kvi2);
            return;
        }
        bnv bnv2 = this.aks(knh2.ccpc);
        if (bnv2 == null) {
            kvi2.agn = SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal();
            this.MessageDelegator.abd(kvi2);
            return;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.DIPLOMAT)) {
            kvi2.agn = SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal();
            this.MessageDelegator.abd(kvi2);
            return;
        }
        if (!SFClanBankAccessPolicy.isSafeOrdinal(knh2.aglv) || !SFGuardTowerKOSPolicy.isSafeOrdinal(knh2.abor)) {
            kvi2.agn = SFClanOperationsResult.INVALID_OPERATION.ordinal();
            this.MessageDelegator.abd(kvi2);
            return;
        }
        SFClanBankAccessPolicy sFClanBankAccessPolicy = SFClanBankAccessPolicy.getValueByOrdinal(knh2.aglv);
        SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy = SFGuardTowerKOSPolicy.getValueByOrdinal(knh2.abor);
        this.aaa(knh2.lms, sFClanBankAccessPolicy);
        this.aaa(knh2.lms, sFGuardTowerKOSPolicy);
        this.efd();
        bof bof2 = this.lea.alz(knh2.lms);
        if (bof2 != null) {
            bof2.aaa(sFClanBankAccessPolicy);
            bof2.aac(sFGuardTowerKOSPolicy);
        }
        evu evu2 = (evu)this.MessageDelegator.aap(18712, this.getGUID(), knh2.lms);
        evu2.cke(sFGuardTowerKOSPolicy.ordinal());
        this.MessageDelegator.abd(evu2);
        kvi2.agn = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
        kvi2.aglv = sFClanBankAccessPolicy.ordinal();
        kvi2.abor = sFGuardTowerKOSPolicy.ordinal();
        this.MessageDelegator.abd(kvi2);
    }

    public SFChatConstants$ChatNotificationType aaa(SFGUID sFGUID, SFGUID sFGUID2, boolean bl, int n) {
        boolean bl2 = this.akp(sFGUID);
        switch (n) {
            case 1: {
                if (bl2) {
                    if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_MOUNT_ENTERED_ENEMY;
                    }
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_ENEMY;
                }
                if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_MOUNT_ENTERED_NEUTRAL;
                }
                if (this.getGUID().equals(sFGUID2)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_MOUNT_ENTERED;
                }
                if (this.lec == null || this.lec.esa() == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_NEUTRAL;
                }
                bpm bpm2 = (bpm)this.lec.esa().get(sFGUID2);
                if (bpm2 == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_NEUTRAL;
                }
                switch (bpm2.maw) {
                    case ALLIED: {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_ALLIED;
                    }
                    case ENEMY: {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_ENEMY;
                    }
                }
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_NEUTRAL;
            }
            case 10: {
                if (bl2) {
                    if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_FUNHULK_ENTERED_ENEMY;
                    }
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_FUNHULK_ENTERED_ENEMY;
                }
                if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_FUNHULK_ENTERED_NEUTRAL;
                }
                if (this.getGUID().equals(sFGUID2)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_FUNHULK_ENTERED;
                }
                if (this.lec == null || this.lec.esa() == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_FUNHULK_ENTERED_NEUTRAL;
                }
                bpm bpm3 = (bpm)this.lec.esa().get(sFGUID2);
                if (bpm3 == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_FUNHULK_ENTERED_NEUTRAL;
                }
                switch (bpm3.maw) {
                    case ALLIED: {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_FUNHULK_ENTERED_ALLIED;
                    }
                    case ENEMY: {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_FUNHULK_ENTERED_ENEMY;
                    }
                }
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_FUNHULK_ENTERED_NEUTRAL;
            }
            case 3: {
                if (bl2) {
                    if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_SHIP_ENTERED_ENEMY;
                    }
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_ENEMY;
                }
                if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_SHIP_ENTERED_NEUTRAL;
                }
                if (this.getGUID().equals(sFGUID2)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_SHIP_ENTERED;
                }
                if (this.lec == null || this.lec.esa() == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_NEUTRAL;
                }
                bpm bpm4 = (bpm)this.lec.esa().get(sFGUID2);
                if (bpm4 == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_NEUTRAL;
                }
                switch (bpm4.maw) {
                    case ALLIED: {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_ALLIED;
                    }
                    case ENEMY: {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_ENEMY;
                    }
                }
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_NEUTRAL;
            }
            case 2: {
                if (bl2) {
                    if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_WARHULK_ENTERED_ENEMY;
                    }
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_ENEMY;
                }
                if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_WARHULK_ENTERED_NEUTRAL;
                }
                if (this.getGUID().equals(sFGUID2)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_WARHULK_ENTERED;
                }
                if (this.lec == null || this.lec.esa() == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_NEUTRAL;
                }
                bpm bpm5 = (bpm)this.lec.esa().get(sFGUID2);
                if (bpm5 == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_NEUTRAL;
                }
                switch (bpm5.maw) {
                    case ALLIED: {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_ALLIED;
                    }
                    case ENEMY: {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_ENEMY;
                    }
                }
                return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_NEUTRAL;
            }
        }
        if (bl2) {
            if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
                return bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_ENEMY : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_ENEMY;
            }
            return bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ENEMY : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ENEMY;
        }
        if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
            return bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_NEUTRAL : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_NEUTRAL;
        }
        if (this.lec == null || this.lec.esa() == null) {
            return bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL;
        }
        bpm bpm6 = (bpm)this.lec.esa().get(sFGUID2);
        if (bpm6 == null) {
            return bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL;
        }
        switch (bpm6.maw) {
            case ALLIED: {
                return bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ALLIED : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ALLIED;
            }
            case ENEMY: {
                return bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ENEMY : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ENEMY;
            }
        }
        return bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL;
    }

    public boolean ala(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (!this.getGUID().equals(sFGUID)) {
            if (this.lec == null || this.lec.esa() == null) {
                return false;
            }
            bpm bpm2 = (bpm)this.lec.esa().get(sFGUID);
            if (bpm2 == null) {
                return false;
            }
            switch (bpm2.maw) {
                case ALLIED: {
                    break;
                }
                default: {
                    return false;
                }
            }
            bpm bpm3 = (bpm)this.lec.ery().get(sFGUID);
            if (bpm3 == null) {
                return false;
            }
            switch (bpm3.maw) {
                case ALLIED: {
                    break;
                }
                default: {
                    return false;
                }
            }
        }
        return true;
    }

    public Set unp() {
        HashSet<SFGUID> hashSet = new HashSet<SFGUID>();
        if (this.lec == null || this.lec.esa() == null) {
            return hashSet;
        }
        for (Map.Entry entry : this.lec.esa().entrySet()) {
            TreeMap treeMap;
            bpm bpm2;
            bpm bpm3 = (bpm)entry.getValue();
            if (bpm3 == null || bpm3.maw != SFClanPoliticsTypes.ALLIED || (bpm2 = (treeMap = this.lec.ery()) == null ? null : (bpm)treeMap.get(entry.getKey())) == null || bpm2.maw != SFClanPoliticsTypes.ALLIED) continue;
            hashSet.add((SFGUID)entry.getKey());
        }
        return hashSet;
    }

    public void ava(int n) {
        this.len = n;
    }

    public void avb(int n) {
        this.leo = n;
    }

    public void aat(SFGUID sFGUID, int n) {
        this.lea.aat(sFGUID, n);
    }

    public void eft() {
        for (Map.Entry entry : this.kvo.entrySet()) {
            this.ajw((Integer)entry.getKey());
        }
        this.kvo.clear();
    }

    private void ajw(int n) {
        SFGUID[] sFGUIDArray = new SFGUID[]{this.ajx(n)};
        for (bnv bnv2 : this.leq.values()) {
            gbh gbh2 = (gbh)this.MessageDelegator.aap(5379, this.GUID, bnv2.ego());
            gbh2.nlw = sFGUIDArray;
            gbh2.airo = true;
            gbh2.xqc = null;
            this.MessageDelegator.abd(gbh2);
        }
    }

    public void aaj(int n, float f) {
        this.aak(n, f);
    }

    private void aak(int n, float f) {
        SFGUID sFGUID = this.ajx(n);
        azz[] azzArray = new azz[]{new azz()};
        azz azz2 = azzArray[0];
        azz2.aiu(sFGUID);
        azz2.abc(-2.0);
        azz2.aou(2);
        if (f < 0.0f) {
            azz2.aou(3);
        }
        azz2.aiv(this.getGUID());
        azz2.aox(SFResourceConstants.vgc);
        azz2.apa(n);
        azz2.aov(2);
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(n);
        assert (nfl2 != null);
        assert (nfl2.sau() != null);
        assert (nfl2.sau().length == 1);
        azz2.aot(nfl2.sau()[0].AttributeType);
        azz2.ack(f);
        azz2.acm(f);
        azz2.aoz(nfl2.getType());
        azz2.aoy(SFSkillConstants.wdp);
        for (bnv bnv2 : this.leq.values()) {
            if (!bnv2.bla()) continue;
            gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.getGUID(), bnv2.ego());
            gbd2.airo = true;
            gbd2.airp = azzArray;
            this.MessageDelegator.abd(gbd2);
        }
        this.kvo.put(n, Float.valueOf(f));
    }

    private SFGUID ajx(int n) {
        if (this.fzn.containsKey(n)) {
            return (SFGUID)this.fzn.get(n);
        }
        SFGUID sFGUID = this.MessageDelegator.kbu();
        this.fzn.put(n, sFGUID);
        return sFGUID;
    }

    private void efu() {
        for (Map.Entry entry : this.kvo.entrySet()) {
            this.aak((Integer)entry.getKey(), ((Float)entry.getValue()).floatValue());
        }
    }

    public static boolean acd(int n, int n2) {
        if (n == n2) {
            return false;
        }
        return SFClanActivitySchedule.aaa(new Date(), n, 6);
    }

    public bnt efv() {
        return this.leh;
    }

    public bny efw() {
        return this.lei;
    }
}

