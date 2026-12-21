// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanBankAccessPolicy;
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationResultType;
import spenefett.gamelogic.framework.object.clan.SFClanCalendarType;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class asd
extends esw
implements lct {
    private static final int aZx = -2;
    private SFGameTime aZy = null;
    private boolean aZz = false;
    private int ac = -1;
    private int[] ad = new int[SFClanForumType.values().length];
    private int[] ae = new int[SFClanCalendarType.values().length];
    private SFGUID af = null;
    private String K = null;
    private final TreeSet aZA = kvs.cgK();
    private long ai = 0L;
    private SFGUID jR;
    private gjv aZB;
    private lwx aZC = null;
    private asf aZD = null;
    private ilz aZE = null;
    private ifa aZF = null;
    protected iit anX = null;
    protected bkq aZG = null;
    protected fs aZH = null;
    protected ty aZI = null;
    protected jfp aZJ = null;
    private fdc aZK = null;
    private huf aZL = null;
    private jln aZM = null;
    private bfv aZN = null;
    private SFClanBankAccessPolicy lGe = SFClanBankAccessPolicy.AccessToAll;
    private int aZO = 0;
    private int aZP = 0;
    private int aZQ = 0;
    private final TreeMap aZR = kvs.cgJ();
    private final Map aZS = kvs.cgz();
    private final Map aZT = kvs.cgz();
    private final Map aZU = kvs.cgz();
    private int aZV = 0;
    private final Map aZW = kvs.cgz();
    private final Map aZX = kvs.cgz();
    private final Set aZY = kvs.cgA();

    public asd() {
    }

    public asd(String string, SFGUID sFGUID, SFGameTime sFGameTime, int n2) {
        assert (string != null);
        assert (sFGUID != null);
        this.ObjectType = 57;
        this.K = string;
        this.af = sFGUID;
        this.aZO = n2;
        bxt bxt2 = new bxt();
        bxt2.a(SFClanAccessLevelType.SupremeGeneral);
        bxt2.dU(sFGUID);
        bxt2.aM(false);
        this.aZR.put(sFGUID, bxt2);
        if (this.aZG != null) {
            this.aZG.a(bxt2);
        }
        if (this.anX != null) {
            this.anX.a(bxt2);
        }
        if (this.aZI != null) {
            this.aZI.a(bxt2);
        }
        if (this.aZK != null) {
            this.aZK.a(bxt2);
        }
    }

    @Override
    public String toString() {
        return "SFClan[ClanName '" + this.K + "' GUID " + this.getGUID() + "(" + this.getGUID().getGUID() + ") FounderGUID " + this.af + " (" + this.af.getGUID() + ") PersistenceGUID " + this.jR + "]";
    }

    private void a(gl gl2) {
        assert (gl2.kT != null);
        assert (SFClanAccessLevelType.isValidOrdinal(gl2.kU));
        assert (!this.aZR.containsKey(gl2.kT));
        bxt bxt2 = new bxt();
        bxt2.a(SFClanAccessLevelType.getValueByOrdinal(gl2.kU));
        bxt2.dU(gl2.kT);
        bxt2.aM(false);
        bxt2.setAlignment(gl2.kS);
        bxt2.dp(gl2.kX);
        bxt2.dr(gl2.kY);
        bxt2.bK(gl2.kV);
        bxt2.bL(gl2.kW);
        bxt2.k(gl2.la);
        bxt2.pZ(gl2.aKJ);
        this.aZR.put(gl2.kT, bxt2);
        dqb dqb2 = (dqb)this.MessageDelegator.a(13876, this.getGUID(), gl2.cC());
        this.MessageDelegator.a(gl2, dqb2);
        dqb2.K = this.oP();
        this.MessageDelegator.w(dqb2);
    }

    private void CO() {
        String string = " Update clan_info Set Counter=" + this.CS() + " Where GameID=" + hip.bba + " And   WorldID=" + hip.bbb + " And   ClanGUID=" + this.getGUID().getGUID();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    void a(w w2) {
        w2.L = this.getGUID();
        w2.ae = this.ae;
        w2.ac = this.ac;
        w2.af = this.af;
        w2.K = this.K;
        w2.ad = this.ad;
        w2.ag = this.aZA.toArray(new SFGUID[this.aZA.size()]);
        w2.ah = this.aZB.b(this.aZN, this.ed().getObjectSpaceGUID(), true);
        w2.ai = this.ai;
    }

    private void b(asf asf2) {
        this.jR = asf2.jR;
        w w2 = (w)asf2.aH;
        this.ae = w2.ae;
        this.ac = w2.ac;
        this.af = w2.af;
        this.K = w2.K;
        this.ad = w2.ad;
        this.ai = w2.ai;
        for (Cloneable cloneable : w2.ag) {
            this.aZA.add(cloneable);
        }
        if (!this.aZA.isEmpty()) {
            for (SFGUID sFGUID : this.aZA) {
                Cloneable cloneable;
                fxo fxo2 = new fxo();
                fxo2.gYP = sFGUID.getObjectSpaceGUID();
                fxo2.gYN = 4;
                cloneable = (icx)this.MessageDelegator.a(26884, this.getGUID(), bvd.cWd);
                ((icx)cloneable).jse = true;
                ((icx)cloneable).dzq = fxo2;
                ((icx)cloneable).bu = 1;
                this.MessageDelegator.w((SFMessageBase)cloneable);
            }
        }
        if (this.aZN != null) {
            this.aZB.a(w2.ah, this.aZN);
        } else {
            this.aZC = w2.ah;
        }
        this.aZM.bSg();
        Object object = "Select  PublicID,PrivateID,ManagementID From clan_info Where GameID=" + hip.bba + " And WorldID=" + hip.bbb + " And ClanGUID =" + this.getGUID().getGUID();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx((String)object);
        bck2.setContext(999);
        this.MessageDelegator.b(bck2);
        object = "Select  BankPolicy From clan_info Where GameID=" + hip.bba + " And WorldID=" + hip.bbb + " And ClanGUID =" + this.getGUID().getGUID();
        bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx((String)object);
        bck2.setContext(2);
        this.MessageDelegator.b(bck2);
        this.aZD = asf2;
    }

    public void bz(boolean bl2) {
        if (this.aZD != null) {
            this.aZF.a(this.aZD, bl2 ? this.getGUID() : null);
            this.aZD = null;
        } else {
            dkh.c(5, "SFClan", "clanApplicationConfigurationLoaded: No CreateObjectRequest for " + this);
            assert (false);
        }
    }

    public final bfv CP() {
        return this.aZN;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.CZ();
            this.anX = new iit(this);
            this.anX.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.anX);
            this.aZG = new bkq(this);
            this.aZG.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.aZG);
            this.aZH = new fs(this);
            this.aZH.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.aZH);
            this.aZI = new ty(this);
            this.aZI.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.aZI);
            this.aZJ = new jfp(this);
            this.aZJ.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.aZJ);
            this.aZK = new fdc(this);
            this.aZK.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.aZK);
            this.aZL = new huf(this);
            this.aZL.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.aZL);
            this.aZM = new jln(this);
            this.aZM.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.aZM);
            this.Initialized = true;
            assert (this.MessageDelegator != null);
            this.aZB = new gjv(this.MessageDelegator);
            this.aZE = new ilz(this);
            this.aZE.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.aZE);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.anX != null) {
            this.MessageDelegator.bv(this.anX.getGUID());
        }
        if (this.aZG != null) {
            this.MessageDelegator.bv(this.aZG.getGUID());
            this.aZG = null;
        }
        if (this.aZH != null) {
            this.MessageDelegator.bv(this.aZH.getGUID());
            this.aZH = null;
        }
        if (this.aZI != null) {
            this.MessageDelegator.bv(this.aZI.getGUID());
            this.aZI = null;
        }
        if (this.aZJ != null) {
            this.MessageDelegator.bv(this.aZJ.getGUID());
            this.aZJ = null;
        }
    }

    public String[] CQ() {
        ArrayList arrayList = kvs.cgy();
        for (bxt bxt2 : this.aZR.values()) {
            int n2 = bxt2.uw();
            String string = igs.Cq(n2);
            if (arrayList.contains(string)) continue;
            arrayList.add(string);
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }

    public int fE(int n2) {
        int n3 = 0;
        for (bxt bxt2 : this.aZR.values()) {
            int n4 = bxt2.uw();
            if (n4 != n2) continue;
            ++n3;
        }
        return n3;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.anX != null) {
            this.anX.doTick(sFGameTime);
        }
        if (this.aZy != null && sFGameTime.TotalTime - this.aZy.TotalTime >= 1800.0) {
            this.CY();
            this.aZz = false;
            this.aZy = sFGameTime;
        }
        if (this.aZI != null) {
            this.aZI.doTick(sFGameTime);
        }
        this.CR();
        if (!this.aZY.isEmpty() && ezt.aLm().aLn()) {
            for (afb afb2 : this.aZY) {
                if (!this.bL(afb2.oy()) || this.aZX.containsKey(afb2.oy()) || this.aZW.containsKey(afb2.oy())) continue;
                bxt bxt2 = this.bQ(afb2.oy());
                if (bxt2 == null) {
                    assert (false);
                    continue;
                }
                fsj fsj2 = new fsj(this.oP());
                fsj fsj3 = null;
                fsj fsj4 = null;
                fsj3 = new fsj(bxt2.YR());
                fsj4 = new fsj(bxt2.YP().toString());
                if (this.bM(afb2.oy()) && !this.bO(afb2.oy()) && this.aZR.size() > 1) {
                    bxt bxt3 = this.bP(afb2.oy());
                    if (bxt3 != null) {
                        fsj fsj5 = new fsj(bxt3.YP().toString());
                        bxt3.a(SFClanAccessLevelType.SupremeGeneral);
                        Object object = (erj)this.MessageDelegator.a(3586, this.getGUID(), bvd.cZm);
                        ((erj)object).deD = bxt3.YO();
                        ((erj)object).fyf = afb2.oy();
                        ((erj)object).fyg = SFClanMemberOperations.MemberSetAccessLevel.ordinal();
                        ((erj)object).L = this.getGUID();
                        ((erj)object).fyh = SFClanAccessLevelType.SupremeGeneral.ordinal();
                        this.MessageDelegator.w((SFMessageBase)object);
                        fsj fsj6 = new fsj(SFClanAccessLevelType.SupremeGeneral.toString());
                        fsj3 = new fsj(bxt3.YR());
                        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED, fsj5, fsj6, fsj3, fsj4, fsj3, fsj2);
                        this.b(bxt3.YO(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED_PERSONAL, fsj5, fsj6, fsj4, fsj3, fsj2);
                        this.a(bxt3.YO(), this.getGUID(), this.oP(), SFClanAccessLevelType.SupremeGeneral);
                        this.f(bxt3.YO(), SFClanAccessLevelType.SupremeGeneral.ordinal());
                        this.aZN.h(bxt3);
                    } else {
                        for (Object object : this.aZR.values()) {
                            if (object == bxt2 || this.aZX.containsKey(((bxt)object).YO()) || this.aZW.containsKey(((bxt)object).YO())) continue;
                            this.aZW.put(((bxt)object).YO(), new gms(this.MessageDelegator.yx().TotalTime, null));
                        }
                    }
                }
                this.aZW.put(afb2.oy(), new gms(this.MessageDelegator.yx().TotalTime, afb2));
            }
            this.aZY.clear();
        }
    }

    private void CR() {
        ArrayList arrayList;
        if (!this.aZX.isEmpty()) {
            arrayList = null;
            for (gms object : this.aZX.values()) {
                if (!(this.MessageDelegator.yx().TotalTime > (Double)object.fGI)) continue;
                if (arrayList == null) {
                    arrayList = kvs.cgy();
                }
                arrayList.add(((afb)object.fGJ).oy());
            }
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                    this.bH((SFGUID)arrayList.get(i2));
                }
            }
        }
        if (!this.aZW.isEmpty()) {
            arrayList = null;
            for (Map.Entry entry : this.aZW.entrySet()) {
                if (!(this.MessageDelegator.yx().TotalTime > (Double)((gms)entry.getValue()).fGI)) continue;
                if (arrayList == null) {
                    arrayList = kvs.cgy();
                }
                arrayList.add(entry.getKey());
            }
            if (arrayList != null) {
                for (int i3 = 0; i3 < arrayList.size(); ++i3) {
                    this.bI((SFGUID)arrayList.get(i3));
                }
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.getMessageType() == 260) {
            ekn ekn2 = (ekn)sFMiddlewareMessage;
            switch (ekn2.getContext()) {
                case 999: {
                    this.h(ekn2);
                    break;
                }
                case 2: {
                    this.v(ekn2);
                    break;
                }
                default: {
                    this.anX.receiveMiddlewareMessage(sFMiddlewareMessage);
                    break;
                }
            }
        } else {
            super.receiveMiddlewareMessage(sFMiddlewareMessage);
        }
    }

    private void h(ekn ekn2) {
        if (ekn2.aDP() == null) {
            dkh.c(5, "SFClan", "handleForumIDSResult: SQLResult is null for " + this);
            assert (false);
            return;
        }
        if (ekn2.aDP().getErrorCode() == 0) {
            hiu[] hiuArray = ekn2.aDP().bxb();
            if (hiuArray == null) {
                dkh.c(5, "SFClan", "handleForumIDSResult: Rows is null for " + this);
                assert (false);
                return;
            }
            if (hiuArray.length != 1) {
                dkh.c(5, "SFClan", "handleForumIDSResult: Rows.length is " + hiuArray.length + " for " + this);
                return;
            }
            czn[] cznArray = hiuArray[0].bqM();
            assert (cznArray != null);
            if (cznArray != null && cznArray.length == 3) {
                try {
                    this.ad[0] = Integer.parseInt(cznArray[0].toString());
                    this.ad[1] = Integer.parseInt(cznArray[1].toString());
                    this.ad[2] = Integer.parseInt(cznArray[2].toString());
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFClan", "handleForumIDSResult() Parse Exception for clan :" + this.getGUID().getGUID() + " on IDs " + this.ad[0] + ":" + this.ad[1] + ":" + this.ad[2]);
                }
            }
            return;
        }
        dkh.c(5, "SFClan", "handleForumIDSResult() System couldn't load forum ids from db");
    }

    private void v(ekn ekn2) {
        if (ekn2.aDP() == null) {
            dkh.c(5, "SFClan", "handleBankPolicyResult: SQLResult is null for " + this);
            assert (false);
            return;
        }
        if (ekn2.aDP().getErrorCode() == 0) {
            hiu[] hiuArray = ekn2.aDP().bxb();
            if (hiuArray == null) {
                dkh.c(5, "SFClan", "handleBankPolicyResult: Rows is null for " + this);
                assert (false);
                return;
            }
            if (hiuArray.length != 1) {
                dkh.c(5, "SFClan", "handleBankPolicyResult: Rows.length is " + hiuArray.length + " for " + this);
                return;
            }
            czn[] cznArray = hiuArray[0].bqM();
            assert (cznArray != null);
            if (cznArray != null && cznArray.length == 1) {
                try {
                    SFClanBankAccessPolicy sFClanBankAccessPolicy;
                    this.lGe = sFClanBankAccessPolicy = SFClanBankAccessPolicy.getValueByOrdinal(Integer.parseInt(cznArray[0].toString()));
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFClan", "handleBankPolicyResult() Parse Exception for clan :" + this.getGUID().getGUID() + " on Bank Policy");
                }
            }
            return;
        }
        dkh.c(5, "SFClan", "handleBankPolicyResult() System couldn't load clan bank policy from db");
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caF() == 19968) {
            this.anX.receiveMessage(sFMessageBase);
            return;
        }
        if (sFMessageBase.caF() == 18688 && sFMessageBase.caC() != 18727 && sFMessageBase.caC() != 18696) {
            this.aZG.receiveMessage(sFMessageBase);
            return;
        }
        if (sFMessageBase.caF() == 24064) {
            this.aZK.receiveMessage(sFMessageBase);
            return;
        }
        if (sFMessageBase.caF() == 24832) {
            this.aZL.receiveMessage(sFMessageBase);
            return;
        }
        switch (sFMessageBase.caC()) {
            case 13856: {
                this.aZG.receiveMessage(sFMessageBase);
                break;
            }
            case 17417: 
            case 17428: 
            case 17430: {
                this.anX.receiveMessage(sFMessageBase);
                break;
            }
            case 13861: 
            case 13863: 
            case 13871: 
            case 13873: {
                this.aZH.receiveMessage(sFMessageBase);
                break;
            }
            case 13865: 
            case 13867: 
            case 13904: 
            case 18727: {
                this.aZJ.receiveMessage(sFMessageBase);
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
                this.aZI.receiveMessage(sFMessageBase);
                break;
            }
            case 13859: {
                this.a((efj)sFMessageBase);
                break;
            }
            case 13834: {
                this.a((lti)sFMessageBase);
                break;
            }
            case 13828: {
                this.a((ddb)sFMessageBase);
                break;
            }
            case 13825: {
                this.a((aul)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 13836: {
                this.a((afb)sFMessageBase);
                break;
            }
            case 13893: {
                this.a((bca)sFMessageBase);
                break;
            }
            case 13845: {
                this.a((hqe)sFMessageBase);
                break;
            }
            case 13888: {
                this.a((gme)sFMessageBase);
                break;
            }
            case 13848: {
                this.a((jba)sFMessageBase);
                break;
            }
            case 13850: {
                this.a((bsk)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 13854: {
                this.a((cwk)sFMessageBase);
                break;
            }
            case 2315: {
                this.a((jaz)sFMessageBase);
                break;
            }
            case 2305: {
                this.a((heu)sFMessageBase);
                break;
            }
            case 13858: {
                this.a((hyt)sFMessageBase);
                break;
            }
            case 13875: {
                this.a((gl)sFMessageBase);
                break;
            }
            case 13897: {
                this.a((lgk)sFMessageBase);
                break;
            }
            case 13900: {
                this.a((fgm)sFMessageBase);
                break;
            }
            case 13902: {
                this.a((ud)sFMessageBase);
                break;
            }
            case 13915: 
            case 13919: 
            case 13925: {
                this.aZM.receiveMessage(sFMessageBase);
                break;
            }
            case 26632: {
                this.a((guq)sFMessageBase);
                break;
            }
            case 11109: {
                this.a((hgv)sFMessageBase);
                break;
            }
            case 7179: {
                this.a((asf)sFMessageBase);
                break;
            }
            case 7193: {
                this.aZE.receiveMessage(sFMessageBase);
                break;
            }
            case 18696: {
                this.a((gaq)sFMessageBase);
                break;
            }
            case 26885: {
                this.a((fgk)sFMessageBase);
                break;
            }
            case 13937: {
                this.a((mbn)sFMessageBase);
                break;
            }
            case 13941: {
                this.a((mbh)sFMessageBase);
                break;
            }
            case 13939: {
                this.a((mbm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(asf asf2) {
        if (asf2.aH == null) {
            dkh.c(5, "SFClan", "handlePersistenceManagerApplyDataRequestMessage: Storable is null");
            assert (false);
            return;
        }
        if (asf2.aH instanceof fqc) {
            this.aZH.receiveMessage(asf2);
        } else if (asf2.aH instanceof mb) {
            this.aZI.receiveMessage(asf2);
        } else if (asf2.aH instanceof itj) {
            this.aZJ.receiveMessage(asf2);
        } else if (asf2.aH instanceof lwd) {
            this.anX.receiveMessage(asf2);
        } else if (asf2.aH instanceof w) {
            this.b(asf2);
        } else {
            dkh.c(5, "SFClan", "handlePersistenceManagerApplyDataRequestMessage: Unhandled storable " + asf2.aH);
            assert (false);
        }
    }

    private void a(hgv hgv2) {
        SFGUID sFGUID = hgv2.cC();
        SFGUID sFGUID2 = hgv2.cT;
        SFGUID sFGUID3 = hgv2.hXj;
        assert (sFGUID != null);
        assert (sFGUID3 != null);
        lyj lyj2 = (lyj)this.MessageDelegator.a(11110, this.getGUID(), sFGUID);
        this.MessageDelegator.a(hgv2, lyj2);
        bxt bxt2 = this.bQ(sFGUID2);
        boolean bl2 = this.aZW.containsKey(sFGUID3);
        boolean bl3 = this.aZX.containsKey(sFGUID3);
        if (bxt2 == null || bl2 || bl3) {
            lyj2.lBN = false;
            this.MessageDelegator.w(lyj2);
            return;
        }
        bxt2 = this.bQ(sFGUID3);
        bl2 = this.aZW.containsKey(sFGUID3);
        bl3 = this.aZX.containsKey(sFGUID3);
        if (bxt2 == null || bl2 || bl3) {
            lyj2.lBN = false;
            this.MessageDelegator.w(lyj2);
            return;
        }
        lyj2.lBN = true;
        this.MessageDelegator.w(lyj2);
    }

    private void a(fgm fgm2) {
        bxt bxt2 = this.bQ(fgm2.cC());
        if (bxt2 == null) {
            return;
        }
        bxt2.setAlignment(fgm2.kS);
        if (!this.aZz) {
            this.aZy = this.MessageDelegator.yx();
            this.aZz = true;
        }
    }

    private void a(ud ud2) {
        dak dak2 = (dak)this.MessageDelegator.a(13903, this.getGUID(), ud2.cC());
        this.MessageDelegator.a(ud2, dak2);
        bxt bxt2 = this.bQ(ud2.mD);
        if (bxt2 == null || this.aZW.containsKey(ud2.mD) || this.aZX.containsKey(ud2.mD)) {
            dak2.cW = 1;
            this.MessageDelegator.w(dak2);
            return;
        }
        if (!bxt2.YP().canToggleGate()) {
            dak2.cW = 2;
            this.MessageDelegator.w(dak2);
            return;
        }
        dak2.cW = 0;
        this.MessageDelegator.w(dak2);
    }

    private void a(lgk lgk2) {
        SFGUID sFGUID = lgk2.abb;
        gkz gkz2 = (gkz)this.MessageDelegator.a(13898, this.getGUID(), lgk2.cC());
        gkz2.hrQ = this.aS(sFGUID);
        gkz2.hrP = this.bN(sFGUID);
        this.MessageDelegator.a(lgk2, gkz2);
        this.MessageDelegator.w(gkz2);
    }

    public boolean m(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.aZJ == null) {
            return false;
        }
        if (this.aZJ.kO(sFGUID)) {
            return true;
        }
        if (sFGUID2 == null) {
            return false;
        }
        azo azo2 = (azo)this.aZI.nJ().get(sFGUID2);
        if (azo2 == null) {
            return false;
        }
        return azo2.brD == SFClanPoliticsTypes.ALLIED;
    }

    private void a(efj efj2) {
        dqs dqs2 = (dqs)this.MessageDelegator.a(13860, this.getGUID(), efj2.cC());
        this.MessageDelegator.a(efj2, dqs2);
        if (efj2.fip == null) {
            dqs2.azf = 11;
            this.MessageDelegator.w(dqs2);
            return;
        }
        if (this.bL(efj2.fip)) {
            dqs2.azf = 1;
            this.MessageDelegator.w(dqs2);
            return;
        }
        if (this.aZJ.kO(efj2.fip)) {
            dqs2.azf = 1;
            this.MessageDelegator.w(dqs2);
            return;
        }
        if (efj2.eKK == null) {
            dqs2.azf = 11;
            this.MessageDelegator.w(dqs2);
            return;
        }
        azo azo2 = (azo)this.aZI.nJ().get(efj2.eKK);
        if (azo2 == null) {
            dqs2.azf = 11;
            this.MessageDelegator.w(dqs2);
            return;
        }
        if (azo2.brD != SFClanPoliticsTypes.ALLIED) {
            dqs2.azf = 11;
            this.MessageDelegator.w(dqs2);
            return;
        }
        if (this.aZH.dZ().contains(efj2.fip)) {
            dqs2.azf = 24;
            this.MessageDelegator.w(dqs2);
            return;
        }
        if (this.aS(efj2.fip)) {
            dqs2.azf = 3;
            this.MessageDelegator.w(dqs2);
            return;
        }
        dqs2.azf = 1;
        this.MessageDelegator.w(dqs2);
    }

    private void a(cwk cwk2) {
        int n2;
        int[] nArray = new int[cwk2.eeX.length];
        int[] nArray2 = cwk2.eeX;
        if (this.ad != null && this.ad.length != 0) {
            for (n2 = 0; n2 < nArray2.length; ++n2) {
                nArray[n2] = this.ad[nArray2[n2]];
            }
        } else {
            for (n2 = 0; n2 < nArray2.length; ++n2) {
                nArray[n2] = -1;
            }
        }
        exi exi2 = (exi)this.MessageDelegator.a(13855, this.getGUID(), cwk2.cC());
        exi2.eeX = nArray;
        exi2.ac = this.ac;
        this.MessageDelegator.w(exi2);
    }

    public int CS() {
        return this.aZR.size();
    }

    private void a(lti lti2) {
        Object object;
        int n2;
        int[] nArray = lti2.jhk;
        SFGUID sFGUID = lti2.kc;
        SFGUID[] sFGUIDArray = lti2.bwF;
        int[] nArray2 = new int[nArray.length];
        bxt bxt2 = this.bQ(sFGUID);
        if (bxt2 == null) {
            this.a(SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal(), SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal(), nArray2, lti2);
            return;
        }
        if (bxt2.YP().ordinal() < SFClanAccessLevelType.getRequiredRankToHandleRecruits().ordinal()) {
            this.a(SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal(), SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal(), nArray2, lti2);
            return;
        }
        block5: for (n2 = 0; n2 < sFGUIDArray.length; ++n2) {
            SFGUID sFGUID2 = sFGUIDArray[n2];
            if (this.aZR.containsKey(sFGUID2)) {
                nArray2[n2] = SFClanOperationsResult.TARGET_PLAYER_ALREADY_MEMBER.ordinal();
                continue;
            }
            if (this.aS(sFGUID2)) {
                nArray2[n2] = SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal();
                continue;
            }
            if (this.bN(sFGUID2)) {
                nArray2[n2] = SFClanOperationsResult.TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST.ordinal();
                continue;
            }
            if (this.aZS.containsKey(sFGUID2)) {
                nArray2[n2] = SFClanOperationsResult.PLAYER_APPLICATION_ALREADY_HANDLED.ordinal();
                continue;
            }
            if (!SFClanMemberOperations.isValidOrdinal(nArray[n2])) {
                nArray2[n2] = SFClanOperationsResult.INVALID_OPERATION.ordinal();
                continue;
            }
            object = SFClanMemberOperations.Values[nArray[n2]];
            switch (hlb.dMM[((Enum)object).ordinal()]) {
                case 1: {
                    nArray2[n2] = 100;
                    continue block5;
                }
                case 2: {
                    fsj fsj2 = new fsj(this.oP());
                    this.b(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_APPLICATION_REJECTED, fsj2);
                    nArray2[n2] = SFClanOperationsResult.PLAYER_APPLICATION_REJECTED.ordinal();
                    continue block5;
                }
                case 3: {
                    if (!this.o(sFGUID2, sFGUID)) {
                        nArray2[n2] = SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal();
                        continue block5;
                    }
                    fsj fsj2 = new fsj(this.oP());
                    fsj fsj3 = new fsj(bxt2.YR());
                    fsj fsj4 = bxt2.YP().getAccessLevelNameUtterance();
                    this.b(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_PERSONAL, fsj4, fsj3, fsj2);
                    nArray2[n2] = SFClanOperationsResult.TARGET_PLAYER_BANNED.ordinal();
                    continue block5;
                }
                default: {
                    nArray2[n2] = SFClanOperationsResult.INVALID_OPERATION.ordinal();
                }
            }
        }
        n2 = 0;
        for (int i2 = 0; i2 < nArray2.length; ++i2) {
            if (nArray2[i2] != 100) continue;
            object = (epn)this.MessageDelegator.a(13827, this.getGUID(), sFGUIDArray[i2]);
            ((epn)object).hs(true);
            this.MessageDelegator.w((SFMessageBase)object);
            this.aZS.put(sFGUIDArray[i2], new hir(i2, sFGUID, new gms(lti2, nArray2)));
            n2 = 1;
        }
        if (n2 == 0) {
            this.a(SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal(), -1, nArray2, lti2);
        }
    }

    private void a(ddb ddb2) {
        hir hir2 = (hir)this.aZS.get(ddb2.cC());
        if (hir2 == null) {
            assert (false);
            return;
        }
        int n2 = (Integer)hir2.fGI;
        gms gms2 = (gms)hir2.fGK;
        lti lti2 = (lti)gms2.fGI;
        int[] nArray = (int[])gms2.fGJ;
        if (ddb2.nu() != null) {
            nArray[n2] = SFClanOperationsResult.PLAYER_ALREADY_HAS_CLAN.ordinal();
            this.aZS.remove(ddb2.cC());
            boolean bl2 = true;
            for (int n3 : nArray) {
                if (n3 != 100) continue;
                bl2 = false;
            }
            if (bl2) {
                this.a(SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal(), -1, nArray, lti2);
            }
            return;
        }
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), ddb2.cC());
        gmi2.j(-2);
        this.MessageDelegator.w(gmi2);
    }

    private void a(aem aem2) {
        if (aem2.ac() == -2) {
            SFGUID sFGUID = aem2.cC();
            hir hir2 = (hir)this.aZS.get(sFGUID);
            if (hir2 == null) {
                assert (false);
                return;
            }
            int n2 = (Integer)hir2.fGI;
            SFGUID sFGUID2 = (SFGUID)hir2.fGJ;
            gms gms2 = (gms)hir2.fGK;
            lti lti2 = (lti)gms2.fGI;
            int[] nArray = (int[])gms2.fGJ;
            bxt bxt2 = new bxt();
            bxt2.a(SFClanAccessLevelType.Recruit);
            bxt2.dU(sFGUID);
            bxt2.setAlignment(aem2.getAlignment());
            bxt2.dp(aem2.uw());
            bxt2.dr(aem2.uy());
            bxt2.bK(aem2.us());
            bxt2.bL(aem2.ut());
            bxt2.aM(aem2.uC());
            bxt2.du(aem2.uD());
            bxt2.pZ(aem2.IM());
            this.aZR.put(sFGUID, bxt2);
            auf auf2 = (auf)this.MessageDelegator.a(13833, this.getGUID(), sFGUID);
            auf2.bF(true);
            auf2.dD(bxt2.YP().ordinal());
            auf2.ai(this.getGUID());
            auf2.bM(this.oP());
            this.MessageDelegator.w(auf2);
            this.CY();
            this.CO();
            this.a(sFGUID, sFGUID2, SFClanMemberOperations.MemberJoin);
            q q2 = (q)this.MessageDelegator.a(21510, this.getGUID(), bvd.cWk);
            q2.O = SFClanAccessLevelType.Recruit.ordinal();
            q2.M = sFGUID.getObjectSpaceGUID();
            q2.K = this.oP();
            q2.L = this.getGUID();
            this.MessageDelegator.w(q2);
            this.aZG.a(bxt2);
            this.anX.a(bxt2);
            this.aZH.a(bxt2);
            this.aZI.a(bxt2);
            this.aZK.a(bxt2);
            fsj fsj2 = null;
            fsj fsj3 = null;
            bxt bxt3 = (bxt)this.aZR.get(sFGUID2);
            if (bxt3 != null) {
                fsj2 = new fsj(bxt3.YR());
                fsj3 = new fsj(bxt3.YP().getAccessLevelName());
            } else {
                fsj2 = new fsj("Unknown.");
                fsj3 = new fsj("No Member.");
            }
            fsj fsj4 = new fsj(bxt2.YR());
            fsj fsj5 = new fsj(this.oP());
            if (!lti2.ltL) {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_JOINED, fsj4, fsj5, fsj2, fsj3);
                this.b(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_JOINED_PERSONAL, fsj5);
            } else {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_INVITATION_ACCEPTED, fsj4, fsj5, fsj2, fsj3);
                this.b(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_INVITATION_ACCEPTED_PERSONAL, fsj2, fsj4, fsj5);
            }
            this.aZS.remove(sFGUID);
            nArray[n2] = SFClanOperationsResult.PLAYER_APPLICATION_ACCEPTED.ordinal();
            boolean bl2 = true;
            for (int n3 : nArray) {
                if (n3 != 100) continue;
                bl2 = false;
            }
            if (bl2) {
                this.a(SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal(), -1, nArray, lti2);
            }
            return;
        }
        afb afb2 = (afb)this.aZU.remove(aem2.ac());
        if (afb2 != null) {
            fsj fsj6 = null;
            fsj fsj7 = null;
            bxt bxt4 = this.bQ(afb2.eg());
            if (bxt4 != null) {
                fsj6 = new fsj(bxt4.YR());
                fsj7 = new fsj(bxt4.YP().toString());
            } else {
                fsj6 = new fsj("Unknown Name");
                fsj7 = new fsj("Unknown Rank");
            }
            fsj fsj8 = new fsj(aem2.us() + " " + aem2.ut());
            fsj fsj9 = null;
            fsj fsj10 = null;
            if (aem2.nu() == null || aem2.oP() == null) {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_NOCLAN, fsj7, fsj6, fsj8);
            } else {
                fsj9 = new fsj(SFClanAccessLevelType.getValueByOrdinal(aem2.uB()).toString());
                fsj10 = new fsj(aem2.oP());
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED, fsj7, fsj6, fsj9, fsj8, fsj10);
            }
            if (this.aZR.containsKey(afb2.oy()) && !this.aZX.containsKey(afb2.oy()) && !this.aZW.containsKey(afb2.oy())) {
                this.aZX.put(afb2.oy(), new gms(this.MessageDelegator.yx().TotalTime + 2700.0, afb2));
            }
            return;
        }
        afb2 = (afb)this.aZT.remove(aem2.ac());
        if (afb2 != null) {
            fsj fsj11 = null;
            fsj fsj12 = null;
            bxt bxt5 = this.bQ(afb2.eg());
            if (bxt5 != null) {
                fsj11 = new fsj(bxt5.YR());
                fsj12 = new fsj(bxt5.YP().toString());
            } else {
                fsj11 = new fsj("Unknown Name");
                fsj12 = new fsj("Unknown Rank");
            }
            fsj fsj13 = new fsj(aem2.us() + " " + aem2.ut());
            fsj fsj14 = null;
            fsj fsj15 = null;
            if (aem2.nu() == null || aem2.oP() == null || this.getGUID().equals(aem2.nu())) {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED_NOCLAN, fsj12, fsj11, fsj13);
            } else {
                fsj14 = new fsj(SFClanAccessLevelType.getValueByOrdinal(aem2.uB()).toString());
                fsj15 = new fsj(aem2.oP());
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED, fsj12, fsj11, fsj14, fsj15, fsj13);
            }
            return;
        }
    }

    private void a(int n2, int n3, int[] nArray, lti lti2) {
        lgz lgz2 = (lgz)this.MessageDelegator.a(13835, this.getGUID(), lti2.cC());
        this.MessageDelegator.a(lti2, lgz2);
        lgz2.LZ = n3;
        lgz2.dMu = n2;
        lgz2.kTi = nArray;
        lgz2.liM = lti2.bwF;
        this.MessageDelegator.w(lgz2);
    }

    private void a(aul aul2) {
        iiy iiy2 = (iiy)this.MessageDelegator.a(13826, this.getGUID(), aul2.cC());
        iiy2.np(this.aZO);
        iiy2.bS(this.af);
        iiy2.ai(this.getGUID());
        iiy2.bM(this.K);
        iiy2.CP(this.aZR.size());
        iiy2.fH(this.aZP);
        iiy2.fI(this.aZQ);
        iiy2.CQ(this.aZG.Qm());
        iiy2.u(this.CQ());
        this.MessageDelegator.a(aul2, iiy2);
        this.MessageDelegator.w(iiy2);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, String string, SFClanAccessLevelType sFClanAccessLevelType) {
        auf auf2 = (auf)this.MessageDelegator.a(13833, this.getGUID(), sFGUID);
        auf2.bF(false);
        auf2.dD(sFClanAccessLevelType.ordinal());
        auf2.ai(sFGUID2);
        auf2.bM(string);
        this.MessageDelegator.w(auf2);
    }

    private void a(afb afb2) {
        SFClanOperationsResult sFClanOperationsResult;
        int n2 = afb2.uU();
        if (!SFClanMemberOperations.isValidOrdinal(n2)) {
            dkh.c(5, "SFClan", "handleClanMemberManagementRequestMessage() ClanOPerationType : " + n2 + " is not valid.");
            assert (false);
            return;
        }
        SFClanMemberOperations sFClanMemberOperations = SFClanMemberOperations.values()[n2];
        if (sFClanMemberOperations == SFClanMemberOperations.MemberDeletedCharacter) {
            this.aZY.add(afb2);
            return;
        }
        int n3 = afb2.uT();
        if (!SFClanAccessLevelType.isValidOrdinal(n3)) {
            dkh.c(5, "SFClan", "handleClanMemberManagementRequestMessage() AccessLevel : " + n3 + " is not valid.");
            assert (false);
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.values()[n3];
        boolean bl2 = false;
        if (sFClanMemberOperations.ordinal() == SFClanMemberOperations.MemberBan.ordinal() || sFClanMemberOperations.ordinal() == SFClanMemberOperations.MemberUnban.ordinal()) {
            bl2 = true;
        }
        if (!(sFClanOperationsResult = this.a(sFClanMemberOperations, afb2.oy(), afb2.eg(), sFClanAccessLevelType, bl2)).isSuccessFull()) {
            this.a(afb2, sFClanOperationsResult);
            return;
        }
        bxt bxt2 = this.bQ(afb2.oy());
        bxt bxt3 = this.bQ(afb2.eg());
        fsj fsj2 = new fsj(bxt3.YR());
        fsj fsj3 = new fsj(bxt3.YP().toString());
        fsj fsj4 = new fsj(this.oP());
        fsj fsj5 = null;
        fsj fsj6 = null;
        if (bxt2 != null) {
            fsj5 = new fsj(bxt2.YR());
            fsj6 = new fsj(bxt2.YP().toString());
        }
        switch (sFClanMemberOperations) {
            case MemberBan: {
                if (this.aZX.containsKey(afb2.oy())) {
                    this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (this.aZW.containsKey(afb2.oy())) {
                    this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (!this.bL(afb2.oy())) {
                    this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (!this.o(afb2.oy(), afb2.eg())) {
                    this.a(afb2, SFClanOperationsResult.PLAYER_ALREADY_BANNED);
                    break;
                }
                this.b(afb2.oy(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_BANNED_PERSONAL, fsj3, fsj2, fsj4);
                this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_BANNED);
                this.bG(afb2.oy());
                gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), afb2.oy());
                gmi2.j(this.aZV);
                this.MessageDelegator.w(gmi2);
                this.aZU.put(this.aZV, afb2);
                this.aZN.h(bxt2);
                ++this.aZV;
                break;
            }
            case MemberUnban: {
                this.p(afb2.oy(), afb2.eg());
                this.b(afb2.oy(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_UNBANNED_PERSONAL, fsj3, fsj2, fsj4);
                this.a(afb2, SFClanOperationsResult.PLAYER_UNBANNED);
                gmi gmi3 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), afb2.oy());
                gmi3.j(this.aZV);
                this.MessageDelegator.w(gmi3);
                this.aZT.put(this.aZV, afb2);
                ++this.aZV;
                break;
            }
            case MemberKick: {
                if (!this.bL(afb2.oy())) {
                    this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (this.aZX.containsKey(afb2.oy())) {
                    this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (this.aZW.containsKey(afb2.oy())) {
                    this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                this.aZX.put(afb2.oy(), new gms(this.MessageDelegator.yx().TotalTime + 2700.0, afb2));
                this.a(afb2, SFClanOperationsResult.OPERATION_SUCCESSFULL);
                this.aZN.h(bxt2);
                break;
            }
            case MemberLeave: {
                if (!this.bL(afb2.oy())) {
                    this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    return;
                }
                if (this.aZX.containsKey(afb2.oy())) {
                    this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                if (this.aZW.containsKey(afb2.oy())) {
                    this.a(afb2, SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER);
                    break;
                }
                this.aZN.h(bxt2);
                if (this.bM(afb2.oy()) && !this.bO(afb2.oy()) && this.aZR.size() > 1) {
                    bxt bxt4 = this.bP(afb2.oy());
                    if (bxt4 != null) {
                        fsj fsj7 = new fsj(bxt4.YP().toString());
                        bxt4.a(SFClanAccessLevelType.SupremeGeneral);
                        erj erj2 = (erj)this.MessageDelegator.a(3586, this.getGUID(), bvd.cZm);
                        erj2.deD = bxt4.YO();
                        erj2.fyf = afb2.oy();
                        erj2.fyg = SFClanMemberOperations.MemberSetAccessLevel.ordinal();
                        erj2.L = this.getGUID();
                        erj2.fyh = SFClanAccessLevelType.SupremeGeneral.ordinal();
                        this.MessageDelegator.w(erj2);
                        fsj fsj8 = new fsj(SFClanAccessLevelType.SupremeGeneral.toString());
                        fsj5 = new fsj(bxt4.YR());
                        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED, fsj7, fsj8, fsj5, fsj3, fsj2, fsj4);
                        this.b(bxt4.YO(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED_PERSONAL, fsj7, fsj8, fsj3, fsj2, fsj4);
                        this.a(bxt4.YO(), this.getGUID(), this.oP(), SFClanAccessLevelType.SupremeGeneral);
                        this.f(bxt4.YO(), SFClanAccessLevelType.SupremeGeneral.ordinal());
                        this.aZN.h(bxt4);
                    } else {
                        for (bxt bxt5 : this.aZR.values()) {
                            if (bxt5 == bxt2 || this.aZX.containsKey(bxt5.YO()) || this.aZW.containsKey(bxt5.YO())) continue;
                            this.aZW.put(bxt5.YO(), new gms(this.MessageDelegator.yx().TotalTime, null));
                        }
                    }
                }
                this.aZW.put(afb2.oy(), new gms(this.MessageDelegator.yx().TotalTime + 2700.0, afb2));
                this.a(afb2, SFClanOperationsResult.OPERATION_SUCCESSFULL);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public void a(SFGUID sFGUID, SFClanAccessLevelType sFClanAccessLevelType) {
        bxt bxt2 = this.bQ(sFGUID);
        if (bxt2 == null) {
            return;
        }
        bxt2.a(sFClanAccessLevelType);
        this.a(bxt2.YO(), this.getGUID(), this.oP(), sFClanAccessLevelType);
        this.f(bxt2.YO(), sFClanAccessLevelType.ordinal());
        this.aZN.h(bxt2);
    }

    private void a(bca bca2) {
        SFGUID sFGUID = bca2.kc;
        int n2 = bca2.bwE;
        SFGUID[] sFGUIDArray = bca2.bwF;
        int[] nArray = bca2.bwG;
        int[] nArray2 = bca2.bwH;
        if (sFGUIDArray.length != nArray.length || nArray.length != nArray2.length) {
            int[] nArray3 = new int[]{SFClanOperationsResult.INVALID_OPERATION.ordinal()};
            this.a(bca2, nArray3, false);
            return;
        }
        bxt bxt2 = this.bQ(sFGUID);
        if (bxt2 == null || this.aZX.containsKey(sFGUID) || this.aZW.containsKey(sFGUID)) {
            int[] nArray4 = new int[]{SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()};
            this.a(bca2, nArray4, false);
            return;
        }
        if (!SFClanAccessLevelType.isValidOrdinal(n2)) {
            int[] nArray5 = new int[]{SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal()};
            this.a(bca2, nArray5, false);
            return;
        }
        if (bxt2.YP().ordinal() < SFClanAccessLevelType.getRequiredRankToChangeRanks().ordinal()) {
            int[] nArray6 = new int[]{SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal()};
            this.a(bca2, nArray6, false);
            return;
        }
        fsj fsj2 = new fsj(bxt2.YR());
        fsj fsj3 = new fsj(bxt2.YP().toString());
        fsj fsj4 = new fsj(this.oP());
        boolean bl2 = false;
        boolean bl3 = false;
        SFClanMemberOperations sFClanMemberOperations = SFClanMemberOperations.MemberSetAccessLevel;
        int[] nArray7 = new int[sFGUIDArray.length];
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            SFGUID sFGUID2 = sFGUIDArray[i2];
            int n3 = nArray[i2];
            int n4 = nArray2[i2];
            SFClanAccessLevelType sFClanAccessLevelType = null;
            SFClanAccessLevelType sFClanAccessLevelType2 = null;
            bxt bxt3 = this.bQ(sFGUID2);
            if (bxt3 == null) {
                nArray7[i2] = SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER.ordinal();
                continue;
            }
            if (!SFClanAccessLevelType.isValidOrdinal(n3)) {
                nArray7[i2] = SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal();
                continue;
            }
            sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n3);
            if (!SFClanAccessLevelType.isValidOrdinal(n4)) {
                nArray7[i2] = SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal();
                continue;
            }
            sFClanAccessLevelType2 = SFClanAccessLevelType.getValueByOrdinal(n4);
            if (bxt3.YP().ordinal() != sFClanAccessLevelType.ordinal()) {
                nArray7[i2] = SFClanOperationsResult.PLAYER_RANK_ALREADY_CHANGED.ordinal();
                continue;
            }
            bl2 = sFGUID.equals(sFGUID2);
            bl3 = bxt2.YP().canPerformMemberOperation(sFClanMemberOperations, sFClanAccessLevelType, bl2, sFClanAccessLevelType2);
            if (!bl3) {
                nArray7[i2] = SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal();
                continue;
            }
            if (bxt3.IM()) {
                nArray7[i2] = SFClanOperationsResult.TARGET_MEMBER_IS_TRIAL_ACCOUNT_AND_CANNOT_BE_PROMOTED.ordinal();
                continue;
            }
            fsj fsj5 = new fsj(bxt3.YP().toString());
            nArray7[i2] = this.a(sFGUID2, sFGUID, sFClanAccessLevelType2).ordinal();
            if (nArray7[i2] != SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()) continue;
            fsj fsj6 = new fsj(bxt3.YP().toString());
            fsj fsj7 = null;
            fsj7 = new fsj(bxt3.YR());
            if (sFClanAccessLevelType2.ordinal() > sFClanAccessLevelType.ordinal()) {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED, fsj5, fsj6, fsj7, fsj3, fsj2, fsj4);
                this.b(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_PROMOTED_PERSONAL, fsj5, fsj6, fsj3, fsj2, fsj4);
                nArray7[i2] = SFClanOperationsResult.PROMOTION_OPERATION_SUCCESSFULL.ordinal();
            } else {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_DEMOTED, fsj5, fsj6, fsj7, fsj3, fsj2, fsj4);
                this.b(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_DEMOTED_PERSONAL, fsj5, fsj6, fsj3, fsj2, fsj4);
                nArray7[i2] = SFClanOperationsResult.DEMOTION_OPERATION_SUCCESSFULL.ordinal();
            }
            this.a(sFGUID2, this.getGUID(), this.oP(), sFClanAccessLevelType2);
            this.f(sFGUID2, sFClanAccessLevelType2.ordinal());
            this.aZN.h(bxt3);
        }
        this.a(bca2, nArray7, true);
    }

    private void a(bca bca2, int[] nArray, boolean bl2) {
        fur fur2 = (fur)this.MessageDelegator.a(13894, this.getGUID(), bca2.cC());
        fur2.kc = bca2.kc;
        fur2.bwF = bca2.bwF;
        fur2.gUN = nArray;
        fur2.gkf = bl2;
        this.MessageDelegator.w(fur2);
    }

    private void bG(SFGUID sFGUID) {
        cp cp2 = (cp)this.MessageDelegator.a(21511, this.getGUID(), bvd.cWk);
        cp2.M = sFGUID.getObjectSpaceGUID();
        cp2.K = this.oP();
        this.MessageDelegator.w(cp2);
    }

    private void f(SFGUID sFGUID, int n2) {
        bdx bdx2 = (bdx)this.MessageDelegator.a(21512, this.getGUID(), bvd.cWk);
        bdx2.M = sFGUID.getObjectSpaceGUID();
        bdx2.K = this.oP();
        bdx2.L = this.getGUID();
        bdx2.clX = n2;
        this.MessageDelegator.w(bdx2);
    }

    private void a(heu heu2) {
        this.a((ecm)heu2);
    }

    private void a(jaz jaz2) {
        if (jaz2.kT != null) {
            if (this.aZW.containsKey(jaz2.kT) || this.aZX.containsKey(jaz2.kT)) {
                heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, jaz2.kT);
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_NO_ACCESS_TO_CLAN_ALLIANCE_CHAT);
                this.MessageDelegator.w(heu2);
                return;
            }
            SFClanAccessLevelType sFClanAccessLevelType = this.fF(jaz2.kT.getObjectSpaceGUID());
            if (sFClanAccessLevelType != null) {
                jaz2.dNn = sFClanAccessLevelType.ordinal();
            }
            jaz2.kT = null;
        }
        if (jaz2.dNi == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_OFFICERS.ordinal()) {
            if (!SFClanAccessLevelType.isValidOrdinal(jaz2.dNn)) {
                return;
            }
            if (jaz2.dNn < SFClanAccessLevelType.getRequiredRankForOfficer().ordinal()) {
                return;
            }
            jaz2.dNm = this.oP();
            this.b(jaz2);
        } else if (jaz2.dNi == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN.ordinal()) {
            jaz2.dNm = this.oP();
            this.a((ecm)jaz2);
        } else if (jaz2.dNi == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_ALLIANCE.ordinal()) {
            jaz2.dNm = this.oP();
            this.c(jaz2);
        } else if (jaz2.dNi == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_FROM_ALLIANCE.ordinal()) {
            this.a((ecm)jaz2);
        }
    }

    private void g(bxt bxt2) {
        fsj fsj2 = new fsj(bxt2.YP().toString());
        fsj fsj3 = new fsj(bxt2.YR());
        if (bxt2.uC()) {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLANMEMBER_ONLINE, fsj3, fsj2);
        } else {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLANMEMBER_OFFLINE, fsj3, fsj2);
        }
    }

    public void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, this.GUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.a((ecm)heu2);
        this.b(heu2);
    }

    public void c(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, this.GUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = null;
        this.a((ecm)heu2);
        this.b(heu2);
    }

    public void b(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        anq anq2 = (anq)this.MessageDelegator.a(2332, this.getGUID(), bvd.cWb);
        anq2.a(sFChatConstants$ChatNotificationType);
        anq2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(anq2);
    }

    private void b(heu heu2) {
        lua lua2 = (lua)this.MessageDelegator.a(3599, this.getGUID(), bvd.cZm);
        lua2.luD = heu2;
        lua2.L = this.getGUID();
        this.MessageDelegator.w(lua2);
    }

    public void b(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        assert (sFGUID != null);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void a(hyt hyt2) {
        bxt bxt2 = (bxt)this.aZR.get(hyt2.cC());
        if (bxt2 == null) {
            return;
        }
        bxt2.du(hyt2.ano);
        if (bxt2.uC() != hyt2.ann) {
            bxt2.aM(hyt2.ann);
            bxt2.k(hyt2.la);
            this.aZG.c(bxt2);
            this.anX.c(bxt2);
            this.aZI.c(bxt2);
            this.aZK.c(bxt2);
            this.g(bxt2);
        }
        if (hyt2.ann) {
            this.aZI.b(bxt2);
        }
    }

    private void a(hqe hqe2) {
        int objectArray;
        Object object;
        Object object3;
        Object object4;
        Object object522;
        boolean bl2;
        if (this.aZR.isEmpty()) {
            gwe gwe2 = (gwe)this.MessageDelegator.a(13846, this.getGUID(), hqe2.cC());
            gwe2.cvJ = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
            this.MessageDelegator.a(hqe2, gwe2);
            this.MessageDelegator.w(gwe2);
            return;
        }
        int n5 = SFWebGateClanRequest.RostersRosterHarvester.getRequiredAccessLevel().ordinal();
        boolean bl3 = this.bL(hqe2.Uk);
        boolean bl4 = bl3 ? this.bQ(hqe2.Uk).YP().canSeeMembers() : (bl2 = n5 == SFClanAccessLevelType.NoMember.ordinal());
        if (!bl2 && !bl3) {
            gwe gwe3 = (gwe)this.MessageDelegator.a(13846, this.getGUID(), hqe2.cC());
            gwe3.cvJ = SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal();
            this.MessageDelegator.a(hqe2, gwe3);
            this.MessageDelegator.w(gwe3);
            return;
        }
        if (bl3 && !bl2) {
            gwe gwe4 = (gwe)this.MessageDelegator.a(13846, this.getGUID(), hqe2.cC());
            gwe4.cvJ = SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal();
            this.MessageDelegator.a(hqe2, gwe4);
            this.MessageDelegator.w(gwe4);
            return;
        }
        String string = hqe2.iuI;
        Map map2 = kvs.cgz();
        if (string != null) {
            for (Object object522 : this.aZR.keySet()) {
                object4 = (bxt)this.aZR.get(object522);
                object3 = ((bxt)object4).ut() + " " + ((bxt)object4).us();
                boolean bl5 = string == null ? true : ((String)object3).toLowerCase().contains(string.toLowerCase());
                if (!bl5) continue;
                map2.put(object522, object4);
            }
        } else {
            map2.putAll(this.aZR);
        }
        SFGUID[] sFGUIDArray = new SFGUID[map2.size()];
        object522 = new int[map2.size()];
        object4 = new String[map2.size()];
        object3 = new int[map2.size()];
        int[] nArray = new int[map2.size()];
        int[] nArray2 = new int[map2.size()];
        boolean[] blArray = new boolean[map2.size()];
        long[] lArray = new long[map2.size()];
        int n6 = 0;
        for (Map.Entry object22 : map2.entrySet()) {
            bxt n7 = (bxt)object22.getValue();
            sFGUIDArray[n6] = (SFGUID)object22.getKey();
            object522[n6] = n7.YP().ordinal();
            object4[n6] = n7.YR();
            object3[n6] = n7.getAlignment();
            nArray[n6] = n7.uw();
            nArray2[n6] = n7.uy();
            blArray[n6] = n7.uC();
            lArray[n6] = n7.YV();
            ++n6;
        }
        ArrayList arrayList = kvs.cgy();
        String string2 = hqe2.hBp;
        int n2 = hqe2.hBq;
        boolean bl5 = hqe2.hBp.equals("desc");
        SFDarkfallConfig$SortSearchBy sFDarkfallConfig$SortSearchBy = SFDarkfallConfig$SortSearchBy.PLAYER_NAME;
        if (SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2)) {
            sFDarkfallConfig$SortSearchBy = SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2);
        }
        switch (sFDarkfallConfig$SortSearchBy) {
            case RANK: {
                object = new Integer[((Object)object522).length];
                for (objectArray = 0; objectArray < ((Object)object522).length; ++objectArray) {
                    object[objectArray] = (int)object522[objectArray];
                }
                this.a(arrayList, (Object[])object, sFGUIDArray, bl5);
                break;
            }
            case ALIGNMENT: {
                Object[] objectArray2 = new Integer[((Object)object3).length];
                for (int objectArray3 = 0; objectArray3 < ((Object)object3).length; ++objectArray3) {
                    objectArray2[objectArray3] = (int)object3[objectArray3];
                }
                this.a(arrayList, objectArray2, sFGUIDArray, bl5);
                break;
            }
            case GENDER: {
                Object[] objectArray4 = new Integer[nArray2.length];
                for (int objectArray5 = 0; objectArray5 < nArray2.length; ++objectArray5) {
                    objectArray4[objectArray5] = nArray2[objectArray5];
                }
                this.a(arrayList, objectArray4, sFGUIDArray, !bl5);
                break;
            }
            case RACE: {
                Object[] objectArray6 = new Integer[nArray.length];
                for (int objectArray7 = 0; objectArray7 < nArray.length; ++objectArray7) {
                    objectArray6[objectArray7] = nArray[objectArray7];
                }
                this.a(arrayList, objectArray6, sFGUIDArray, bl5);
                break;
            }
            case GAME_STATUS: {
                Object[] sFGUIDArray2 = new Boolean[blArray.length];
                for (int objectArray8 = 0; objectArray8 < blArray.length; ++objectArray8) {
                    sFGUIDArray2[objectArray8] = blArray[objectArray8];
                }
                this.a(arrayList, sFGUIDArray2, sFGUIDArray, bl5);
                break;
            }
            case TIMEDATA: {
                Object[] nArray3 = new Long[lArray.length];
                for (int stringArray = 0; stringArray < lArray.length; ++stringArray) {
                    nArray3[stringArray] = lArray[stringArray];
                }
                this.a(arrayList, nArray3, sFGUIDArray, bl5);
                break;
            }
            default: {
                this.a(arrayList, (Object[])object4, sFGUIDArray, bl5);
            }
        }
        assert (arrayList.size() == map2.size());
        object = null;
        for (objectArray = 0; objectArray < arrayList.size(); ++objectArray) {
            object = (bxt)arrayList.get(objectArray);
            sFGUIDArray[objectArray] = ((bxt)object).YO();
            object522[objectArray] = ((bxt)object).YP().ordinal();
            object4[objectArray] = ((bxt)object).YR();
            object3[objectArray] = ((bxt)object).getAlignment();
            nArray[objectArray] = ((bxt)object).uw();
            nArray2[objectArray] = ((bxt)object).uy();
            blArray[objectArray] = ((bxt)object).uC();
            lArray[objectArray] = ((bxt)object).YV();
        }
        objectArray = hqe2.SU;
        if (objectArray > map2.size() || objectArray < 0) {
            objectArray = 0;
        }
        objectArray3 = 0;
        objectArray3 = hqe2.SV + objectArray <= map2.size() ? hqe2.SV : hqe2.SV - (hqe2.SV - (map2.size() - objectArray));
        objectArray5 = 0;
        SFGUID[] sFGUIDArray2 = new SFGUID[objectArray3];
        int[] nArray3 = new int[objectArray3];
        String[] stringArray = new String[objectArray3];
        int[] nArray4 = new int[objectArray3];
        int[] nArray5 = new int[objectArray3];
        int[] nArray6 = new int[objectArray3];
        boolean[] blArray2 = new boolean[objectArray3];
        long[] lArray2 = new long[objectArray3];
        try {
            System.arraycopy(sFGUIDArray, objectArray, sFGUIDArray2, 0, sFGUIDArray2.length);
            System.arraycopy(object522, objectArray, nArray3, 0, nArray3.length);
            System.arraycopy(object4, objectArray, stringArray, 0, stringArray.length);
            System.arraycopy(object3, objectArray, nArray4, 0, nArray4.length);
            System.arraycopy(nArray, objectArray, nArray5, 0, nArray5.length);
            System.arraycopy(nArray2, objectArray, nArray6, 0, nArray6.length);
            System.arraycopy(blArray, objectArray, blArray2, 0, blArray2.length);
            System.arraycopy(lArray, objectArray, lArray2, 0, lArray2.length);
            objectArray5 = map2.size();
        }
        catch (IndexOutOfBoundsException gwe5) {
            sFGUIDArray2 = null;
            nArray3 = null;
            stringArray = null;
        }
        gwe gwe2 = (gwe)this.MessageDelegator.a(13846, this.getGUID(), hqe2.cC());
        gwe2.hKJ = stringArray;
        gwe2.hKH = sFGUIDArray2;
        gwe2.hKI = nArray3;
        gwe2.hKG = objectArray5;
        gwe2.hKK = nArray4;
        gwe2.hKM = nArray6;
        gwe2.hKL = nArray5;
        gwe2.hKN = blArray2;
        gwe2.hKO = lArray2;
        gwe2.cvJ = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
        this.MessageDelegator.a(hqe2, gwe2);
        this.MessageDelegator.w(gwe2);
    }

    private List a(List list, Object[] objectArray, SFGUID[] sFGUIDArray, boolean bl2) {
        Map map2 = kvs.cgz();
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            map2.put(sFGUIDArray[i2], objectArray[i2]);
        }
        List list2 = bdr.d(map2);
        for (int i3 = 0; i3 < list2.size(); ++i3) {
            Map.Entry entry = (Map.Entry)list2.get(i3);
            SFGUID sFGUID = (SFGUID)entry.getKey();
            bxt bxt2 = (bxt)this.aZR.get(sFGUID);
            list.add(bxt2);
        }
        if (bl2) {
            Collections.reverse(list);
        }
        return list;
    }

    private void a(gme gme2) {
        Cloneable cloneable;
        bxt bxt2;
        if (this.aZA.isEmpty()) {
            jgl jgl2 = (jgl)this.MessageDelegator.a(13889, this.getGUID(), gme2.cC());
            jgl2.cvJ = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
            this.MessageDelegator.w(jgl2);
            return;
        }
        int n2 = gme2.SU;
        if (n2 > this.aZA.size() || n2 < 0) {
            n2 = 0;
        }
        if ((bxt2 = this.bQ(gme2.Uk)) == null) {
            jgl jgl3 = (jgl)this.MessageDelegator.a(13889, this.getGUID(), gme2.cC());
            jgl3.cvJ = SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER.ordinal();
            this.MessageDelegator.w(jgl3);
            return;
        }
        if (bxt2.YP().canSeeClanControlsBannedPlayers()) {
            jgl jgl4 = (jgl)this.MessageDelegator.a(13889, this.getGUID(), gme2.cC());
            jgl4.cvJ = SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal();
            this.MessageDelegator.w(jgl4);
            return;
        }
        int n3 = 0;
        n3 = gme2.SV + n2 <= this.aZA.size() ? gme2.SV : gme2.SV - (gme2.SV - (this.aZA.size() - n2));
        SFGUID[] sFGUIDArray = new SFGUID[n3];
        int n4 = 0;
        SFGUID[] sFGUIDArray2 = new SFGUID[this.aZA.size()];
        Iterator iterator = this.aZA.iterator();
        while (iterator.hasNext()) {
            sFGUIDArray2[n4] = cloneable = (SFGUID)iterator.next();
            ++n4;
        }
        System.arraycopy(sFGUIDArray2, n2, sFGUIDArray, 0, sFGUIDArray.length);
        cloneable = (jgl)this.MessageDelegator.a(13889, this.getGUID(), gme2.cC());
        ((jgl)cloneable).auX = sFGUIDArray;
        ((jgl)cloneable).jzs = this.aZA.size();
        ((jgl)cloneable).cvJ = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
        this.MessageDelegator.w((SFMessageBase)cloneable);
    }

    private void a(afb afb2, SFClanOperationsResult sFClanOperationsResult) {
        iml iml2 = (iml)this.MessageDelegator.a(13837, this.getGUID(), afb2.cC());
        this.MessageDelegator.a(afb2, iml2);
        iml2.hW(sFClanOperationsResult.ordinal());
        this.MessageDelegator.w(iml2);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, SFClanMemberOperations sFClanMemberOperations) {
        erj erj2 = (erj)this.MessageDelegator.a(3586, this.getGUID(), bvd.cZm);
        erj2.deD = sFGUID;
        erj2.fyf = sFGUID2;
        erj2.fyg = sFClanMemberOperations.ordinal();
        erj2.L = this.getGUID();
        this.MessageDelegator.w(erj2);
    }

    private void bA(boolean bl2) {
        this.CO();
        if (!(this.aZR.isEmpty() && this.aZX.isEmpty() && this.aZW.isEmpty())) {
            return;
        }
        if (this.aZF == null) {
            dkh.c(5, "SFClan", "checkForClanShutdown() Clan Manager is NULL.");
            assert (false);
            return;
        }
        this.aZF.a(this, bl2);
    }

    public void CT() {
        this.anX.ee();
        this.aZG.ee();
        this.aZH.ee();
        this.aZI.ee();
        this.aZK.ee();
        this.aZL.ee();
        this.aZM.ee();
        awx awx2 = (awx)this.MessageDelegator.a(21513, this.getGUID(), bvd.cWk);
        awx2.K = this.oP();
        this.MessageDelegator.w(awx2);
        this.MessageDelegator.bv(this.getGUID());
    }

    public void updateInfo() {
        this.aZK.aNh();
        this.CY();
        this.CO();
        if (this.af != null) {
            fxo fxo2 = new fxo();
            fxo2.gYP = this.af.getObjectSpaceGUID();
            fxo2.gYN = 4;
            icx icx2 = (icx)this.MessageDelegator.a(26884, this.getGUID(), bvd.cWd);
            icx2.jse = true;
            icx2.dzq = fxo2;
            icx2.bu = 0;
            this.MessageDelegator.w(icx2);
        } else {
            dkh.c(5, "SFClan", "updateInfo : ClanFounderGUID is NULL!!");
            bxt bxt2 = this.bP(null);
            if (bxt2 != null) {
                this.af = bxt2.YO();
                if (bxt2.YP().ordinal() < SFClanAccessLevelType.SupremeGeneral.ordinal()) {
                    bxt2.a(SFClanAccessLevelType.SupremeGeneral);
                    this.a(bxt2.YO(), this.getGUID(), this.oP(), SFClanAccessLevelType.SupremeGeneral);
                    this.f(bxt2.YO(), SFClanAccessLevelType.SupremeGeneral.ordinal());
                    this.aZN.h(bxt2);
                }
            } else {
                for (bxt bxt3 : this.aZR.values()) {
                    if (this.aZX.containsKey(bxt3.YO()) || this.aZW.containsKey(bxt3.YO())) continue;
                    this.aZW.put(bxt3.YO(), new gms(this.MessageDelegator.yx().TotalTime, null));
                }
            }
        }
    }

    private void bH(SFGUID sFGUID) {
        gms gms2 = (gms)this.aZX.remove(sFGUID);
        if (gms2 == null) {
            dkh.c(5, "SFClan", "kickDelayedMember() Could not find member: " + sFGUID);
            assert (false);
            return;
        }
        afb afb2 = (afb)gms2.fGJ;
        bxt bxt2 = this.bQ(afb2.oy());
        bxt bxt3 = this.bQ(afb2.eg());
        if (bxt2 == null) {
            dkh.c(5, "SFClan", "kickDelayedMember() Could not find member: " + sFGUID);
            assert (false);
            return;
        }
        if (bxt3 == null) {
            assert (false);
            return;
        }
        fsj fsj2 = new fsj(bxt3.YR());
        fsj fsj3 = new fsj(bxt3.YP().toString());
        fsj fsj4 = new fsj(this.oP());
        fsj fsj5 = new fsj(bxt2.YR());
        fsj fsj6 = new fsj(bxt2.YP().toString());
        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED, fsj6, fsj5, fsj3, fsj2, fsj4);
        this.b(afb2.oy(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED_PERSONAL, fsj3, fsj2, fsj4);
        this.n(afb2.oy(), afb2.eg());
        this.a(afb2.oy(), null, null, SFClanAccessLevelType.NoMember);
        this.bG(afb2.oy());
    }

    private void bI(SFGUID sFGUID) {
        gms gms2 = (gms)this.aZW.remove(sFGUID);
        if (gms2 == null) {
            dkh.c(5, "SFClan", "delayedMemberLeave() Could not find member: " + sFGUID);
            assert (false);
            return;
        }
        bxt bxt2 = this.bQ(sFGUID);
        if (bxt2 == null) {
            dkh.c(5, "SFClan", "delayedMemberLeave() Could not find member: " + sFGUID);
            assert (false);
            return;
        }
        fsj fsj2 = new fsj(this.oP());
        fsj fsj3 = null;
        fsj fsj4 = null;
        fsj3 = new fsj(bxt2.YR());
        fsj4 = new fsj(bxt2.YP().toString());
        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_LEFT, fsj4, fsj3, fsj2);
        this.b(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_LEFT_PERSONAL, fsj2);
        this.bJ(sFGUID);
        this.a(sFGUID, null, null, SFClanAccessLevelType.NoMember);
        this.bG(sFGUID);
        if (this.af.equals(sFGUID) && !this.aZR.isEmpty()) {
            bxt bxt3 = this.bP(sFGUID);
            if (bxt3 != null) {
                this.af = bxt3.YO();
            } else {
                for (bxt bxt4 : this.aZR.values()) {
                    if (bxt4 == bxt2 || this.aZX.containsKey(bxt4.YO()) || this.aZW.containsKey(bxt4.YO())) continue;
                    this.aZW.put(bxt4.YO(), new gms(this.MessageDelegator.yx().TotalTime, null));
                }
            }
        }
    }

    private void n(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (this.aZR.containsKey(sFGUID));
        bxt bxt2 = (bxt)this.aZR.remove(sFGUID);
        if (bxt2 == null) {
            dkh.c(5, "SFClan", "kickMember() could not find the member");
            assert (false);
            return;
        }
        this.aZG.d(bxt2);
        this.anX.d(bxt2);
        this.aZI.d(bxt2);
        this.aZK.d(bxt2);
        this.a(sFGUID, sFGUID2, SFClanMemberOperations.MemberKick);
        this.bA(false);
    }

    private void bJ(SFGUID sFGUID) {
        bxt bxt2 = (bxt)this.aZR.remove(sFGUID);
        if (bxt2 == null) {
            assert (false);
            return;
        }
        this.aZG.d(bxt2);
        this.anX.d(bxt2);
        this.aZI.d(bxt2);
        this.aZK.d(bxt2);
        this.a(sFGUID, sFGUID, SFClanMemberOperations.MemberLeave);
        this.bA(false);
    }

    private boolean o(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.aZA.contains(sFGUID)) {
            return false;
        }
        this.a(sFGUID, sFGUID2, SFClanMemberOperations.MemberBan);
        this.aZA.add(sFGUID);
        return true;
    }

    private void p(SFGUID sFGUID, SFGUID sFGUID2) {
        if (!this.aZA.contains(sFGUID)) {
            return;
        }
        this.a(sFGUID, sFGUID2, SFClanMemberOperations.MemberUnban);
        this.aZA.remove(sFGUID);
    }

    public boolean bK(SFGUID sFGUID) {
        if (sFGUID == null) {
            assert (false);
            return false;
        }
        return this.aZA.remove(sFGUID);
    }

    public boolean bL(SFGUID sFGUID) {
        return this.aZR.containsKey(sFGUID);
    }

    public SFGUID g(String string, String string2) {
        String string3 = string.toLowerCase();
        String string4 = string2.toLowerCase();
        for (bxt bxt2 : this.aZR.values()) {
            if (bxt2.us() == null || bxt2.ut() == null || !bxt2.us().toLowerCase().equals(string3) || !bxt2.ut().toLowerCase().equals(string4)) continue;
            return bxt2.YO();
        }
        return null;
    }

    public List CU() {
        ArrayList arrayList = kvs.cgy();
        for (bxt bxt2 : this.aZR.values()) {
            if (bxt2.YP() != SFClanAccessLevelType.SupremeGeneral) continue;
            arrayList.add(bxt2);
        }
        return arrayList;
    }

    private boolean bM(SFGUID sFGUID) {
        bxt bxt2 = this.bQ(sFGUID);
        if (bxt2 == null) {
            return false;
        }
        return bxt2.YP() == SFClanAccessLevelType.SupremeGeneral;
    }

    public boolean aS(SFGUID sFGUID) {
        return this.aZA.contains(sFGUID);
    }

    public boolean bN(SFGUID sFGUID) {
        if (this.aZH == null) {
            return false;
        }
        if (this.aZH.dZ() == null) {
            return false;
        }
        return this.aZH.dZ().contains(sFGUID);
    }

    private SFClanOperationsResult a(SFGUID sFGUID, SFGUID sFGUID2, SFClanAccessLevelType sFClanAccessLevelType) {
        bxt bxt2 = this.bQ(sFGUID);
        if (bxt2 == null) {
            assert (false);
            return SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER;
        }
        SFClanAccessLevelType sFClanAccessLevelType2 = bxt2.YP();
        if (sFClanAccessLevelType2.equals((Object)sFClanAccessLevelType)) {
            return SFClanOperationsResult.NEW_RANK_IS_THE_SAME;
        }
        if (sFClanAccessLevelType2 == SFClanAccessLevelType.SupremeGeneral) {
            for (bxt bxt3 : this.aZR.values()) {
                if (bxt3.YO().equals(sFGUID) || !bxt3.YP().equals((Object)SFClanAccessLevelType.SupremeGeneral)) continue;
                bxt2.a(sFClanAccessLevelType);
                erj erj2 = (erj)this.MessageDelegator.a(3586, this.getGUID(), bvd.cZm);
                erj2.deD = sFGUID;
                erj2.fyf = sFGUID2;
                erj2.fyg = SFClanMemberOperations.MemberSetAccessLevel.ordinal();
                erj2.L = this.getGUID();
                erj2.fyh = sFClanAccessLevelType.ordinal();
                this.MessageDelegator.w(erj2);
                if (this.af.equals(sFGUID)) {
                    this.af = bxt3.YO();
                }
                return SFClanOperationsResult.OPERATION_SUCCESSFULL;
            }
            return SFClanOperationsResult.CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST;
        }
        bxt2.a(sFClanAccessLevelType);
        erj erj3 = (erj)this.MessageDelegator.a(3586, this.getGUID(), bvd.cZm);
        erj3.deD = sFGUID;
        erj3.fyf = sFGUID2;
        erj3.fyg = SFClanMemberOperations.MemberSetAccessLevel.ordinal();
        erj3.L = this.getGUID();
        erj3.fyh = sFClanAccessLevelType.ordinal();
        this.MessageDelegator.w(erj3);
        return SFClanOperationsResult.OPERATION_SUCCESSFULL;
    }

    private boolean bO(SFGUID sFGUID) {
        for (bxt bxt2 : this.aZR.values()) {
            if (bxt2.YO().equals(sFGUID) || !bxt2.YP().equals((Object)SFClanAccessLevelType.SupremeGeneral)) continue;
            return true;
        }
        return false;
    }

    private bxt bP(SFGUID sFGUID) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.NoMember;
        bxt bxt2 = null;
        for (bxt bxt3 : this.aZR.values()) {
            if (bxt3.YP().ordinal() <= sFClanAccessLevelType.ordinal() || bxt3.YO().equals(sFGUID) || bxt3.IM()) continue;
            sFClanAccessLevelType = bxt3.YP();
            bxt2 = bxt3;
        }
        return bxt2;
    }

    public bxt bQ(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return (bxt)this.aZR.get(sFGUID);
    }

    public SFClanConquestOperationsResult bR(SFGUID sFGUID) {
        bxt bxt2 = this.bQ(sFGUID);
        if (bxt2 == null) {
            return SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER;
        }
        if (!bxt2.YP().canPerformConquestChallenge()) {
            return SFClanConquestOperationsResult.MEMBER_RANK_NOT_SUFFICIENT;
        }
        return SFClanConquestOperationsResult.OPERATION_SUCCESSFULL;
    }

    public SFClanOperationsResult a(SFClanMemberOperations sFClanMemberOperations, SFGUID sFGUID, SFGUID sFGUID2, SFClanAccessLevelType sFClanAccessLevelType, boolean bl2) {
        boolean bl3;
        bxt bxt2 = this.bQ(sFGUID2);
        if (bxt2 == null || this.aZX.containsKey(sFGUID2) || this.aZW.containsKey(sFGUID2)) {
            return SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER;
        }
        boolean bl4 = sFGUID2.equals(sFGUID);
        SFClanAccessLevelType sFClanAccessLevelType2 = SFClanAccessLevelType.NoMember;
        bxt bxt3 = this.bQ(sFGUID);
        if (bxt3 != null) {
            sFClanAccessLevelType2 = bxt3.YP();
        }
        if (!(bl3 = bxt2.YP().canPerformMemberOperation(sFClanMemberOperations, sFClanAccessLevelType2, bl4, sFClanAccessLevelType))) {
            return SFClanOperationsResult.INVALID_ACCESS_LEVEL;
        }
        if (bl2) {
            if (sFClanMemberOperations == SFClanMemberOperations.MemberBan && this.aS(sFGUID)) {
                return SFClanOperationsResult.PLAYER_ALREADY_BANNED;
            }
            if (sFClanMemberOperations == SFClanMemberOperations.MemberUnban && !this.aS(sFGUID)) {
                return SFClanOperationsResult.PLAYER_IS_NOT_BANNED;
            }
        }
        if (sFClanMemberOperations == SFClanMemberOperations.MemberSetAccessLevel && bxt3 == null) {
            return SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER;
        }
        return SFClanOperationsResult.OPERATION_SUCCESSFULL;
    }

    public SFGUID CV() {
        return this.af;
    }

    public void bS(SFGUID sFGUID) {
        this.af = sFGUID;
    }

    public String oP() {
        return this.K;
    }

    public fsj CW() {
        return new fsj(this.K);
    }

    public void bM(String string) {
        this.K = string;
    }

    public ifa CX() {
        return this.aZF;
    }

    public void a(ifa ifa2) {
        assert (ifa2 != null);
        this.aZF = ifa2;
    }

    private void CY() {
        int n2 = this.aZR.size();
        if (n2 <= 0) {
            return;
        }
        int n3 = 0;
        for (bxt bxt2 : this.aZR.values()) {
            n3 += bxt2.getAlignment();
        }
        this.aZO = n3 / n2;
    }

    private void a(jba jba2) {
        assert (this.aZN != null);
        fvz fvz2 = (fvz)this.MessageDelegator.a(13849, this.getGUID(), jba2.cC());
        this.MessageDelegator.a(jba2, fvz2);
        float f2 = this.aZN.eR().rK().ccY().sN(jba2.br());
        if (f2 < (float)jba2.eo()) {
            fvz2.aM(1);
        } else if (!this.aZN.eR().rK().ccY().aU(jba2.br(), jba2.eo())) {
            fvz2.aM(1);
        } else {
            fvz2.aM(0);
        }
        this.MessageDelegator.w(fvz2);
    }

    public boolean w(int n2, int n3) {
        float f2 = this.aZN.eR().rK().ccY().sN(n2);
        if (f2 < (float)n3) {
            return false;
        }
        return this.aZN.eR().rK().ccY().aU(n2, n3);
    }

    public boolean x(int n2, int n3) {
        float f2 = this.aZN.eR().rK().ccY().sN(n2);
        return !(f2 < (float)n3);
    }

    public void y(int n2, int n3) {
        ft[] ftArray = new ft[]{new ft()};
        ftArray[0].ResourceType = n2;
        ftArray[0].jW = n3;
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.aYS = 0;
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.aZN.getGUID();
        itz2.TargetObjectGUID = this.aZN.getGUID();
        itz2.ctM = ftArray;
        itz2.ctN = false;
        itz2.jhq = true;
        this.MessageDelegator.w(itz2);
    }

    private void CZ() {
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.GUID, bvd.cXv);
        gzg2.ResourceType = lft.leu;
        gzg2.aJF = 1;
        gzg2.UG = this.GUID;
        this.MessageDelegator.y(gzg2);
    }

    private void a(bsk bsk2) {
        geq geq2 = (geq)this.MessageDelegator.a(13851, this.GUID, bsk2.cC());
        geq2.hgP = this.bL(bsk2.kT) && !this.aZW.containsKey(bsk2.kT) && !this.aZX.containsKey(bsk2.kT) ? this.aZN.getGUID() : null;
        this.MessageDelegator.y(geq2);
    }

    private void a(guq guq2) {
        dij[] dijArray;
        cbz cbz2 = (cbz)this.MessageDelegator.a(26633, this.getGUID(), guq2.sk);
        cbz2.j(guq2.ac());
        cbz2.cV = guq2.cV;
        cbz2.dxa = 5;
        gkw[] gkwArray = null;
        if (this.aZN != null) {
            gkwArray = this.aZN.eR().rK().ccW().apb();
        }
        if (gkwArray == null) {
            dijArray = new dij[]{};
        } else {
            dijArray = new dij[gkwArray.length];
            for (int i2 = 0; i2 < gkwArray.length; ++i2) {
                dijArray[i2] = new dij();
                dijArray[i2].jW = gkwArray[i2].jW;
                dijArray[i2].ResourceType = gkwArray[i2].ResourceType;
            }
        }
        cbz2.j(guq2.ac());
        cbz2.dwZ = dijArray;
        this.MessageDelegator.d(cbz2);
    }

    private void a(ejw ejw2) {
        if (ejw2.aDe == null) {
            return;
        }
        this.aZN = (bfv)ejw2.aDe;
        this.aZN.a(this);
        if (this.aZC != null) {
            ((gxu)this.aZN.eR().rK()).ya(1);
            this.aZB.a(this.aZC, this.aZN);
            this.aZC = null;
        }
        this.MessageDelegator.a(this.aZN);
    }

    public boolean bT(SFGUID sFGUID) {
        return this.aZG.bT(sFGUID);
    }

    public bkq Da() {
        return this.aZG;
    }

    public void a(ecm ecm2) {
        for (bxt bxt2 : this.aZR.values()) {
            if (!bxt2.uC() || this.aZW.containsKey(bxt2.YO()) || this.aZX.containsKey(bxt2.YO())) continue;
            ecm ecm3 = (ecm)ecm2.clone();
            ecm3.hD(bxt2.YO());
            this.MessageDelegator.w(ecm3);
        }
    }

    public void n(SFMessageBase sFMessageBase) {
        for (bxt bxt2 : this.aZR.values()) {
            if (!bxt2.uC() || bxt2.uD() < 0 || this.aZW.containsKey(bxt2.YO()) || this.aZX.containsKey(bxt2.YO())) continue;
            SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
            SFGUID sFGUID = bvd.f(sFMessageBase.alC(), bxt2.uD(), bxt2.YO().getObjectSpaceGUID());
            sFMessageBase2.hD(sFGUID);
            this.MessageDelegator.w(sFMessageBase2);
        }
    }

    public void b(ecm ecm2) {
        for (bxt bxt2 : this.aZR.values()) {
            if (!bxt2.uC() || bxt2.YP().ordinal() < SFClanAccessLevelType.getRequiredRankForOfficer().ordinal() || this.aZW.containsKey(bxt2.YO()) || this.aZX.containsKey(bxt2.YO())) continue;
            ecm ecm3 = (ecm)ecm2.clone();
            ecm3.hD(bxt2.YO());
            this.MessageDelegator.w(ecm3);
        }
    }

    public void c(ecm ecm2) {
        if (!(ecm2 instanceof jaz)) {
            return;
        }
        jaz jaz2 = (jaz)ecm2;
        jaz2.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_FROM_ALLIANCE.ordinal();
        this.a((ecm)jaz2);
        if (this.aZI.nJ().isEmpty() || this.aZI.nH().isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.aZI.nJ().entrySet()) {
            azo azo2;
            if (entry.getValue() == null || entry.getKey() == null || ((azo)entry.getValue()).brD != SFClanPoliticsTypes.ALLIED || (azo2 = (azo)this.aZI.nH().get(entry.getKey())) == null || azo2.brD != SFClanPoliticsTypes.ALLIED) continue;
            ecm ecm3 = (ecm)jaz2.clone();
            ecm3.hD((SFGUID)entry.getKey());
            this.MessageDelegator.w(ecm3);
        }
    }

    public void bd(SFGUID sFGUID) {
        this.anX.bd(sFGUID);
    }

    public void bU(SFGUID sFGUID) {
        this.anX.bU(sFGUID);
    }

    public SFClanAccessLevelType fF(int n2) {
        for (bxt bxt2 : this.aZR.values()) {
            if (bxt2.YO().getObjectSpaceGUID() != n2) continue;
            return bxt2.YP();
        }
        return SFClanAccessLevelType.NoMember;
    }

    public int Db() {
        return this.ac;
    }

    public void fG(int n2) {
        this.ac = n2;
    }

    public void d(int[] nArray) {
        this.ad = nArray;
    }

    public int[] qc() {
        return this.ad;
    }

    public void g(int[] nArray) {
        this.ae = nArray;
    }

    public TreeMap Dc() {
        return this.aZR;
    }

    public fs Dd() {
        return this.aZH;
    }

    public ty De() {
        return this.aZI;
    }

    public int Df() {
        return this.aZO;
    }

    public int Dg() {
        return this.aZP;
    }

    public int Dh() {
        return this.aZQ;
    }

    public jfp Di() {
        return this.aZJ;
    }

    public void p(SFGUID sFGUID) {
        this.jR = sFGUID;
    }

    public SFGUID ed() {
        return this.jR;
    }

    public iit Dj() {
        return this.anX;
    }

    public long Dk() {
        return this.ai;
    }

    public void e(long l2) {
        this.ai = l2;
    }

    public void Dl() {
        ++this.ai;
    }

    private void a(gaq gaq2) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFClan", "handleCityTakeOverRequestMessage : MessageDelegator is null!");
            assert (false);
            return;
        }
        kqb kqb2 = (kqb)this.MessageDelegator.a(18697, this.GUID, gaq2.cC());
        kqb2.j(gaq2.ac());
        kqb2.bu(false);
        kqb2.bp("");
        kqb2.r(bvd.cVR);
        if (gaq2.el() == null) {
            this.MessageDelegator.w(kqb2);
            return;
        }
        kqb2.r(gaq2.el());
        if (!this.aZG.bT(gaq2.el())) {
            this.MessageDelegator.w(kqb2);
            return;
        }
        if (this.anX.jX(gaq2.el())) {
            this.MessageDelegator.w(kqb2);
            return;
        }
        gaq2.hD(gaq2.el());
        gaq2.jT(false);
        gaq2.jW(true);
        this.MessageDelegator.w(gaq2);
    }

    private void a(fgk fgk2) {
        if (fgk2.bu == 0) {
            gtk[] gtkArray = fgk2.gbP;
            fxo fxo2 = fgk2.dzq;
            if (fxo2 == null) {
                dkh.c(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_CLAN_FOUNDER) KEY IS NULL!");
                assert (false);
                return;
            }
            if (this.af == null) {
                dkh.c(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_CLAN_FOUNDER) CLAN FOUNDER GUID IS NULL!");
                assert (false);
                return;
            }
            int n2 = fxo2.gYP;
            if (n2 != this.af.getObjectSpaceGUID()) {
                dkh.c(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_CLAN_FOUNDER) CLAN FOUNDER ID :" + this.af.getObjectSpaceGUID() + " Player ID :" + n2);
                return;
            }
            if (gtkArray == null || gtkArray.length == 0 || gtkArray[0] == null) {
                dkh.c(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_CLAN_FOUNDER) Founder of the clan does not exist anymore, find someone else!");
                bxt bxt2 = this.bP(this.af);
                if (bxt2 != null) {
                    this.af = bxt2.YO();
                    if (bxt2.YP().ordinal() < SFClanAccessLevelType.SupremeGeneral.ordinal()) {
                        bxt2.a(SFClanAccessLevelType.SupremeGeneral);
                        this.a(bxt2.YO(), this.getGUID(), this.oP(), SFClanAccessLevelType.SupremeGeneral);
                        this.f(bxt2.YO(), SFClanAccessLevelType.SupremeGeneral.ordinal());
                        this.aZN.h(bxt2);
                    }
                } else {
                    for (bxt bxt3 : this.aZR.values()) {
                        if (this.aZX.containsKey(bxt3.YO()) || this.aZW.containsKey(bxt3.YO())) continue;
                        this.aZW.put(bxt3.YO(), new gms(this.MessageDelegator.yx().TotalTime, null));
                    }
                }
                return;
            }
            return;
        }
        if (fgk2.bu == 1) {
            gtk[] gtkArray = fgk2.gbP;
            fxo fxo3 = fgk2.dzq;
            if (fxo3 == null) {
                dkh.c(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_BAN_LIST) KEY IS NULL!");
                assert (false);
                return;
            }
            int n3 = fxo3.gYP;
            SFGUID sFGUID = bvd.jH(n3);
            if (gtkArray == null || gtkArray.length == 0 || gtkArray[0] == null) {
                boolean bl2 = this.aZA.remove(sFGUID);
                if (bl2) {
                    dkh.c(5, "SFClan", "handleObjectInfoManagerLookupPlayerResponseMessage :(VALIDATE_BAN_LIST) PSOGUID " + sFGUID + " removed from clan ban list cause has been expired.");
                }
                return;
            }
        }
    }

    private void a(mbn mbn2) {
        mbj mbj2 = (mbj)this.MessageDelegator.a(13938, this.getGUID(), mbn2.cC());
        this.MessageDelegator.a(mbn2, mbj2);
        mbj2.aeC = false;
        if (this.aZG == null || !this.aZG.bT(mbn2.kb)) {
            mbj2.aeC = false;
            this.MessageDelegator.w(mbj2);
            return;
        }
        if (this.bL(mbn2.kT)) {
            mbj2.aeC = true;
            this.MessageDelegator.w(mbj2);
            return;
        }
        assert (this.lGe != null);
        TreeMap treeMap = this.aZI.nJ();
        switch (this.lGe) {
            case AccessOnlyToClan: {
                mbj2.aeC = false;
                this.MessageDelegator.w(mbj2);
                return;
            }
            case AccessToAllButEnemies: {
                TreeSet treeSet = this.aZH.dZ();
                if (treeSet == null || !treeSet.contains(mbn2.kT)) {
                    if (mbn2.eKK == null || mbn2.eKK.equals(bvd.cVR)) {
                        mbj2.aeC = true;
                    } else {
                        azo azo2 = (azo)treeMap.get(mbn2.eKK);
                        if (azo2 == null || azo2.brD != SFClanPoliticsTypes.ENEMY) {
                            mbj2.aeC = true;
                        }
                    }
                }
                this.MessageDelegator.w(mbj2);
                return;
            }
            case AccessToAllies: {
                azo azo3;
                TreeSet treeSet;
                if (!(mbn2.eKK == null || mbn2.eKK.equals(bvd.cVR) || (treeSet = this.aZH.dZ()) != null && treeSet.contains(mbn2.kT) || (azo3 = (azo)treeMap.get(mbn2.eKK)) == null || azo3.brD != SFClanPoliticsTypes.ALLIED)) {
                    mbj2.aeC = true;
                }
                this.MessageDelegator.w(mbj2);
                return;
            }
            case AccessToAll: {
                mbj2.aeC = true;
                this.MessageDelegator.w(mbj2);
                return;
            }
        }
        assert (false);
        this.MessageDelegator.w(mbj2);
    }

    private void a(mbh mbh2) {
        mbc mbc2 = (mbc)this.MessageDelegator.a(13942, this.getGUID(), mbh2.cC());
        this.MessageDelegator.a(mbh2, mbc2);
        if (!SFClanBankAccessPolicy.isSafeOrdinal(mbh2.lGD)) {
            mbc2.lGf = SFClanBankOperationResultType.ERROR_IN_PROCESSING.ordinal();
            this.MessageDelegator.w(mbc2);
            return;
        }
        SFClanBankAccessPolicy sFClanBankAccessPolicy = SFClanBankAccessPolicy.getValueByOrdinal(mbh2.lGD);
        if (!this.bL(mbh2.kc)) {
            mbc2.lGf = SFClanBankOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal();
            this.MessageDelegator.w(mbc2);
            return;
        }
        bxt bxt2 = this.bQ(mbh2.kc);
        if (!bxt2.YP().canChangeBankPolicy()) {
            mbc2.lGf = SFClanBankOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal();
            this.MessageDelegator.w(mbc2);
            return;
        }
        if (sFClanBankAccessPolicy == this.lGe) {
            mbc2.lGf = SFClanBankOperationResultType.VALUE_ALREADY_SET.ordinal();
            this.MessageDelegator.w(mbc2);
            return;
        }
        this.lGe = sFClanBankAccessPolicy;
        mbc2.lGf = SFClanBankOperationResultType.OPERATION_SUCCESSFULL.ordinal();
        this.MessageDelegator.w(mbc2);
        fsj fsj2 = new fsj(bxt2.YP().toString());
        fsj fsj3 = new fsj(bxt2.YR());
        fsj fsj4 = new fsj(this.lGe.toString());
        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_BANK_POLICY_CHANGED, fsj2, fsj3, fsj4);
    }

    private void a(mbm mbm2) {
        mbf mbf2 = (mbf)this.MessageDelegator.a(13940, this.getGUID(), mbm2.cC());
        this.MessageDelegator.a(mbm2, mbf2);
        mbf2.lGp = this.lGe.ordinal();
        this.MessageDelegator.w(mbf2);
    }

    public SFChatConstants$ChatNotificationType a(SFGUID sFGUID, SFGUID sFGUID2, boolean bl2, int n2) {
        boolean bl3 = this.bN(sFGUID);
        switch (n2) {
            case 1: {
                if (bl3) {
                    if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_MOUNT_ENTERED_ENEMY;
                    }
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_ENEMY;
                }
                if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_MOUNT_ENTERED_NEUTRAL;
                }
                if (this.getGUID().equals(sFGUID2)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_MOUNT_ENTERED;
                }
                if (this.aZI == null || this.aZI.nJ() == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_NEUTRAL;
                }
                azo azo2 = (azo)this.aZI.nJ().get(sFGUID2);
                if (azo2 == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_MOUNT_ENTERED_NEUTRAL;
                }
                switch (azo2.brD) {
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
                if (bl3) {
                    if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_FUNHULK_ENTERED_ENEMY;
                    }
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_FUNHULK_ENTERED_ENEMY;
                }
                if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_FUNHULK_ENTERED_NEUTRAL;
                }
                if (this.getGUID().equals(sFGUID2)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_FUNHULK_ENTERED;
                }
                if (this.aZI == null || this.aZI.nJ() == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_FUNHULK_ENTERED_NEUTRAL;
                }
                azo azo3 = (azo)this.aZI.nJ().get(sFGUID2);
                if (azo3 == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_FUNHULK_ENTERED_NEUTRAL;
                }
                switch (azo3.brD) {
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
                if (bl3) {
                    if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_SHIP_ENTERED_ENEMY;
                    }
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_ENEMY;
                }
                if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_SHIP_ENTERED_NEUTRAL;
                }
                if (this.getGUID().equals(sFGUID2)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_SHIP_ENTERED;
                }
                if (this.aZI == null || this.aZI.nJ() == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_NEUTRAL;
                }
                azo azo4 = (azo)this.aZI.nJ().get(sFGUID2);
                if (azo4 == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_SHIP_ENTERED_NEUTRAL;
                }
                switch (azo4.brD) {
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
                if (bl3) {
                    if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
                        return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_WARHULK_ENTERED_ENEMY;
                    }
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_ENEMY;
                }
                if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_NONCLAN_WARHULK_ENTERED_NEUTRAL;
                }
                if (this.getGUID().equals(sFGUID2)) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_WARHULK_ENTERED;
                }
                if (this.aZI == null || this.aZI.nJ() == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_NEUTRAL;
                }
                azo azo5 = (azo)this.aZI.nJ().get(sFGUID2);
                if (azo5 == null) {
                    return SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_WARHULK_ENTERED_NEUTRAL;
                }
                switch (azo5.brD) {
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
        if (bl3) {
            if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
                return bl2 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_ENEMY : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_ENEMY;
            }
            return bl2 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ENEMY : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ENEMY;
        }
        if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
            return bl2 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_NEUTRAL : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_NEUTRAL;
        }
        if (this.aZI == null || this.aZI.nJ() == null) {
            return bl2 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL;
        }
        azo azo6 = (azo)this.aZI.nJ().get(sFGUID2);
        if (azo6 == null) {
            return bl2 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL;
        }
        switch (azo6.brD) {
            case ALLIED: {
                return bl2 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ALLIED : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ALLIED;
            }
            case ENEMY: {
                return bl2 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ENEMY : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ENEMY;
            }
        }
        return bl2 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL : SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL;
    }

    public void fH(int n2) {
        this.aZP = n2;
    }

    public void fI(int n2) {
        this.aZQ = n2;
    }

    public void Z(SFGUID sFGUID, int n2) {
        this.aZG.Z(sFGUID, n2);
    }
}

