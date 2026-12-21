// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFCharacterConnectionManager;
import spenefett.gamelogic.framework.clientcontrol.SFExternalObjectInfo;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class jis
extends esw
implements lct {
    private final hzr jBu = new hzr();
    public static final double jBv = 40.0;
    private static final boolean bX = true;
    public static final int jBw = Integer.MAX_VALUE;
    public static final int lLF = 0x7FFFFFFE;
    private String kV = "";
    private String kW = "";
    private String anj = "";
    private String ank = "";
    private int anl = 0;
    private int kX = 3;
    private int kY = 1;
    private int ecW = 0;
    private SFPlayerAccessLevelType jBx = SFPlayerAccessLevelType.PLAYER;
    private boolean cJz = false;
    private long lFT = 0L;
    private int aZh = 1;
    private int aZi = 1;
    private SFGUID HV;
    private SFGUID boW = null;
    private beo jBy;
    private final List jBz = kvs.Il((int)3);
    private int ano;
    private SFGUID acH;
    private boolean jBA = false;
    private boolean jBB = false;
    private gf fk;
    private iyj jBC;
    private final dj jBD = new dj();
    private int aMi;
    private igf[] gjr = null;
    private final jul jBE;
    private final acw jBF;
    private final wd jBG;
    private final gmc jBH;
    private final lkh jBI;
    private final bxw jBJ;
    private final hiy jBK;
    private final eyz lKi;
    private flp jBM = null;
    private final yu jBW;
    private kme jBN;
    private double jBO;
    private final fiu jBP;
    private kpe jBQ;
    private euk hXp;
    private final icm fAQ;
    private final hxe jBR;
    private final kql jBS;
    private final hsa jBT;
    private final gun cMY;
    private dae jBU;
    private final gvz jBV = null;
    private final dok jBX;
    private final axc jBY;
    private final mcq lLm;
    private final abw jBZ;
    private final List jCa = kvs.cgy();
    private final Map jCb = kvs.cgz();
    private int jCc = 0;
    private int gP;
    private String ehR;
    private String OO = "";
    private final List fev = kvs.Il((int)2);
    private final Map jCd = kvs.cgz();
    private int jCe = 0;
    private final Map jCf = kvs.cgz();
    private int jCg = 0;
    private boolean jCh;
    private irf jCi;
    private irf jCj;
    private irf jCk;
    private int jCl = 0;
    private final int jCm = hip.idv;
    private int jCn = 0;
    private int jCo = 0;
    private SFGameTime dJD;
    private boolean jCp = false;
    private final LinkedList jCq = kvs.cgD();
    private final LinkedList jCr = kvs.cgD();
    private SFGUID jCs = null;
    private long jzw = 0L;
    private Map jCt = kvs.cgz();
    private boolean jCu = false;

    public jis() {
        this.jBP = new fiu(this);
        this.jBI = new lkh(this);
        this.jBJ = new bxw(this);
        this.jBG = new wd(this);
        this.jBH = new gmc(this);
        this.jBF = new acw(this);
        this.jBE = new jul(this);
        this.fAQ = new icm(this);
        this.jBR = new hxe(this);
        this.jBS = new kql(this);
        this.jBT = new hsa(this);
        this.cMY = new gun(this);
        this.jBK = new hiy(this);
        this.jBZ = new abw(this);
        this.jBX = new dok(this);
        this.jBY = new axc(this);
        this.jBW = new yu(this);
        this.lLm = mcq.lLt ? new mcq(this) : null;
        this.lKi = new eyz(this);
        this.jBx = hip.bqA() ? SFPlayerAccessLevelType.ADMIN : SFPlayerAccessLevelType.PLAYER;
    }

    public void initialize() {
        if (this.Initialized) {
            assert (false) : "Already initialized!";
            return;
        }
        super.initialize();
        this.acH = new SFGUID(this.GUID.getNodeID(), this.GUID.getObjectSpaceGUID(), 51);
        this.jBM = new flp(this.MessageDelegator, this);
        this.jBE.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBE);
        this.jBF.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBF);
        this.jBP.setMessageDelegator(this.MessageDelegator);
        this.jBR.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBR);
        this.jBS.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBS);
        this.jBS.ceA();
        this.jBZ.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBZ);
        this.jBT.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBT);
        this.cMY.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.cMY);
        this.jBK.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBK);
        this.jBX.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBX);
        this.jBY.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBY);
        this.jBW.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.jBW);
        this.lKi.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.lKi);
        this.bQA();
        if (hip.bqA()) {
            this.bQy();
            this.bQz();
            aer aer2 = new aer(4, 4L);
            this.d(aer2);
            return;
        }
        if (this.mV(4) == null) {
            lck lck2 = (lck)this.MessageDelegator.a(18945, this.GUID, bvd.cWo);
            lck2.gYN = 4;
            this.MessageDelegator.w((SFMessageBase)lck2);
            return;
        }
    }

    public void cleanUp() {
        super.cleanUp();
        if (this.jBF != null) {
            this.MessageDelegator.bv(this.jBF.getGUID());
        }
        if (this.jBX != null) {
            this.MessageDelegator.bv(this.jBX.getGUID());
        }
        amc amc2 = (amc)this.MessageDelegator.a(26882, this.getGUID(), bvd.cWd);
        amc2.kT = this.GUID;
        this.MessageDelegator.d((SFMessageBase)amc2);
        amc2 = (amc)this.MessageDelegator.a(26882, this.getGUID(), bvd.cWf);
        amc2.kT = this.GUID;
        this.MessageDelegator.d((SFMessageBase)amc2);
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.jCh) {
            // empty if block
        }
        this.jBI.doTick(sFGameTime);
        if (this.jCk != null && this.jCk.bs(sFGameTime.TotalTime)) {
            this.ac(sFGameTime);
        }
        if (this.jCi != null && this.jCi.bs(sFGameTime.TotalTime)) {
            if (this.jCp) {
                dkh.c((int)3, (String)"SFPersistentSessionObject", (String)("doTick() Logout timer has timed out. Awaiting parking response for " + this.GUID));
                this.jCi.bt(sFGameTime.TotalTime);
            } else {
                dkh.c((int)3, (String)"SFPersistentSessionObject", (String)("doTick() Parking response received for " + this.GUID + ". Finishing logout."));
                this.jCi = null;
                this.nb(true);
            }
            return;
        }
        if (this.jCj != null && this.jCj.bs(sFGameTime.TotalTime)) {
            this.jCj = null;
            this.bQx();
            return;
        }
        if (this.dJD == null) {
            this.dJD = sFGameTime;
        } else if (sFGameTime.TotalTime - this.dJD.TotalTime >= 1.0 && this.jBP.aPV()) {
            this.dJD = sFGameTime;
            this.jBP.aPz();
        }
        if (this.jBP.aPV() && !this.jBP.aPW()) {
            this.jBP.aPw();
        }
        if (!this.jCq.isEmpty()) {
            this.bA(sFGameTime.TotalTime);
        }
        if (!this.jCr.isEmpty()) {
            this.bB(sFGameTime.TotalTime);
        }
        if (this.jBU != null) {
            if (!dae.ekw) {
                this.jBU.amT();
            } else {
                this.jBU.doTick(sFGameTime);
            }
        }
        if (this.lLm != null) {
            this.lLm.doTick(sFGameTime);
        }
        if (this.jCu) {
            this.bQw();
        }
    }

    private void bQw() {
        dkh.c((int)5, (String)((Object)((Object)this)).getClass().getName(), (String)"showQuestTrainerWelcomeMessage() Advisor is not enabled.");
        this.jCu = false;
    }

    private void ac(SFGameTime sFGameTime) {
        if (this.jCk != null) {
            this.jCk.bt(sFGameTime.TotalTime);
        }
        if (this.jBy == null || this.jBy.bu() == null) {
            return;
        }
        SFVector3 sFVector3 = this.jBy.bu().getPosition();
        int n = 0;
        n = sFVector3.getY() < -1000.0f ? 1 : hip.cf((SFVector3)sFVector3);
        if (n == this.jCl) {
            return;
        }
        this.jCl = n;
        hak hak2 = (hak)this.MessageDelegator.a(1801, this.GUID, bvd.cYJ);
        hak2.yx(2);
        hak2.yy(this.uD());
        hak2.uC(this.jCl);
        this.MessageDelegator.w((SFMessageBase)hak2);
    }

    private void nb(boolean bl) {
        if (this.jBy == null) {
            this.MessageDelegator.bv(this.acH);
            this.bQW();
            dkh.c((int)3, (String)"SFPersistentSessionObject", (String)("doTick() CharacterObject == null. Doing cleanup from PSO " + (Object)((Object)this)));
            return;
        }
        ((hnd)((Object)this.jBy.yg())).lq(bl);
    }

    private void bQx() {
    }

    private void a(de de2) {
        if (!this.jBu.bzU()) {
            return;
        }
        if (de2.fm && de2.fk == null) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handlePersistenceManagerLoadCharacterResponseMessage() : LoadOK, but CharacterData == null.");
            assert (false);
            return;
        }
        if (!de2.fm) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handlePersistenceManagerLoadCharacterResponseMessage() LoadOK = false for PSO = " + this.GUID + ". Force-logging out character."));
            this.s(this.ano, "Could not load character");
            this.bQF();
            return;
        }
        this.a(de2.fk, de2.fl);
    }

    public void a(gf gf2, iyj iyj2) {
        if (this.jBy != null) assert (false) : "CharacterObject is not null. CharacterObjectGUID = " + this.jBy.getGUID();
        ++this.jCn;
        if (gf2 != null) {
            this.fk = gf2;
        }
        if (iyj2 != null) {
            this.jBC = iyj2;
        }
        if (this.mV(4) == null) {
            this.jCh = true;
            return;
        }
        if (this.MessageDelegator.br(this.acH) != null) {
            this.bQF();
            return;
        }
        aer[] aerArray = this.jBz.toArray(new aer[this.jBz.size()]);
        this.a(aerArray);
        aerArray = this.jBz.toArray(new aer[this.jBz.size()]);
        this.a(this.HV, aerArray);
        if (this.jBA) {
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("createSessionWithCharacterData(): Use session running on login for " + this.GUID + " - setting to false"));
            this.nd(false);
        }
        if (this.jBD != null) {
            this.jBD.reset();
        }
        hnd hnd2 = new hnd();
        this.ne(false);
        hnd2.setGUID(this.acH);
        hnd2.V(this.HV);
        hnd2.b(this);
        hnd2.aG(bvd.i((SFGUID)this.GUID.getOSGUID(), (int)this.uD()));
        hnd2.fB(this.ecW);
        hnd2.L(this.bQT());
        hnd2.h(new jei());
        hnd2.cE(this.kV);
        hnd2.setDirectoryName("xml-files/server/persistence/" + this.kV);
        hnd2.fz(this.aZh);
        hnd2.fA(this.aZi);
        hnd2.bm(!hip.bqA());
        this.MessageDelegator.a((kof)hnd2);
        assert (hnd2.isInitialized()) : "SFSessionObjectPlayer not added to OS. waeh waeh waeh";
        sp sp2 = (sp)this.MessageDelegator.a(11018, this.GUID, bvd.cWm);
        sp2.mv = this.HV;
        sp2.Ob = false;
        this.MessageDelegator.d((SFMessageBase)sp2);
        hnd2.bsJ();
    }

    private void a(aer[] aerArray) {
        assert (aerArray != null);
        lyn lyn2 = (lyn)this.MessageDelegator.a(11066, this.GUID, bvd.cWm);
        lyn2.mv = this.HV;
        lyn2.Ob = false;
        lyn2.my = this.GUID;
        lyn2.OC = aerArray;
        this.MessageDelegator.w((SFMessageBase)lyn2);
        SFGUID sFGUID = bvd.i((SFGUID)bvd.cWm, (int)65534);
        lyn2 = (lyn)this.MessageDelegator.a(11066, this.GUID, sFGUID);
        lyn2.mv = this.HV;
        lyn2.Ob = false;
        lyn2.my = this.GUID;
        lyn2.OC = aerArray;
        this.MessageDelegator.w((SFMessageBase)lyn2);
    }

    public SFGUID nu() {
        return this.hXp.nu();
    }

    public int uB() {
        return this.hXp.aIp().ordinal();
    }

    public void a(kpe kpe2) {
        assert (!this.Initialized);
        this.jBQ = kpe2;
    }

    public void a(euk euk2) {
        assert (!this.Initialized);
        this.hXp = euk2;
    }

    public void bQy() {
        assert (this.hXp != null);
        assert (this.hXp.getGUID() == null);
        this.hXp.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.hXp);
    }

    public void bQz() {
        if (this.jBQ != null && this.jBQ.getGUID() == null) {
            this.jBQ.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.jBQ);
            this.jBQ.cdR();
        }
    }

    public void bQA() {
        if (this.fAQ != null && this.fAQ.getGUID() == null) {
            this.fAQ.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.fAQ);
        }
    }

    public void cD(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        assert (this.jBQ == null);
        this.jBQ = new kpe(this);
        this.jBQ.cS(sFVector3);
        this.jBQ.aR(sFVector3);
    }

    public boolean bQB() {
        if (this.jBQ == null) {
            return false;
        }
        return this.jBQ.cdT();
    }

    private void bQC() {
        if (!this.jBP.isInitialized()) {
            this.jBP.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.jBP);
            this.jBP.aPv();
        } else {
            this.jBP.aPx();
            this.jBP.aPA();
            this.jBP.aPC();
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        hbm hbm2;
        if (sFMessageBase instanceof hbm) {
            hbm2 = (hbm)sFMessageBase;
            if (hbm2.ac() == Integer.MAX_VALUE) {
                this.jBE.receiveMessage(sFMessageBase);
                return;
            }
            if (hbm2.ac() == 0x7FFFFFFE) {
                this.jBI.receiveMessage(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caF()) {
            case 19968: {
                this.jBE.receiveMessage(sFMessageBase);
                return;
            }
            case 2304: {
                this.jBJ.d((ecm)sFMessageBase);
                return;
            }
            case 20992: {
                this.a((flj)sFMessageBase);
                return;
            }
            case 22784: {
                if (this.jBy != null) {
                    this.jBy.receiveMessage(sFMessageBase);
                }
                return;
            }
            case 5376: {
                this.a((klb)sFMessageBase);
                return;
            }
            case 17408: {
                assert (this.jBQ != null);
                this.jBQ.receiveMessage(sFMessageBase);
                return;
            }
            case 18688: {
                assert (this.jBF.isInitialized());
                this.jBF.receiveMessage(sFMessageBase);
                return;
            }
            case 25600: {
                assert (this.jBS != null);
                this.jBS.receiveMessage(sFMessageBase);
                return;
            }
            case 26112: {
                assert (this.jBT != null);
                this.jBT.receiveMessage(sFMessageBase);
                return;
            }
            case 26368: {
                assert (this.cMY != null);
                this.cMY.receiveMessage(sFMessageBase);
                return;
            }
            case 23296: {
                this.jBI.receiveMessage(sFMessageBase);
                return;
            }
            case 10752: {
                this.a((cut)sFMessageBase);
                break;
            }
            case 10240: 
            case 19712: {
                this.jBG.c(sFMessageBase);
                return;
            }
            case 23808: {
                this.fAQ.receiveMessage(sFMessageBase);
                return;
            }
            case 27136: {
                this.jBY.receiveMessage(sFMessageBase);
                return;
            }
            case 11034: {
                hbm2 = (lpv)sFMessageBase;
                int n = hbm2.cpa();
                switch (n) {
                    case 16897: {
                        dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("receiveMessage() Activate request for " + hbm2.lqR + " failed."));
                        lj lj2 = (lj)this.MessageDelegator.a(16898, hbm2.lqR, this.GUID);
                        lj2.fm = false;
                        lj2.rS = this.jBD.fu == SFExternalObjectInfo.States.STATE_PENDING_ATTACHING;
                        this.a(lj2);
                        break;
                    }
                    default: {
                        dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"receiveMessage() Unhandled message could not be delivered.");
                        dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("receiveMessage() " + hbm2.toString()));
                    }
                }
                return;
            }
            case 17920: {
                this.jBH.a((bxm)sFMessageBase);
                return;
            }
            case 8192: {
                this.J(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            case 11786: 
            case 11788: {
                this.jBG.c(sFMessageBase);
                break;
            }
            case 11078: {
                if (this.jBy == null) break;
                this.jBy.receiveMessage(sFMessageBase);
                break;
            }
            case 11787: {
                if (!this.jBH.bfI()) {
                    return;
                }
                hbm2 = (ipz)sFMessageBase;
                hbm2.hD(hbm2.UY);
                hbm2.UY = this.jBH.bfH().GUID;
                this.MessageDelegator.w((SFMessageBase)hbm2);
                break;
            }
            case 12811: {
                this.a((gmi)sFMessageBase);
                break;
            }
            case 12824: {
                this.a((ehw)sFMessageBase);
                break;
            }
            case 12826: {
                this.a((jmn)sFMessageBase);
                break;
            }
            case 7981: {
                this.b((kja)sFMessageBase);
                break;
            }
            case 7993: {
                this.b((knv)sFMessageBase);
                break;
            }
            case 7955: {
                this.a((ceu)sFMessageBase);
                break;
            }
            case 7940: 
            case 7949: 
            case 7952: 
            case 7953: 
            case 7964: {
                this.a((jnu)sFMessageBase);
                break;
            }
            case 8001: {
                this.a((hpl)sFMessageBase);
                break;
            }
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            case 7685: {
                this.a((jkq)sFMessageBase);
                break;
            }
            case 16898: {
                this.a((lj)sFMessageBase);
                break;
            }
            case 16899: {
                this.bRb();
                break;
            }
            case 16900: {
                this.a((zm)sFMessageBase);
                break;
            }
            case 13827: 
            case 13829: 
            case 13833: 
            case 13876: 
            case 13895: 
            case 13917: {
                this.hXp.receiveMessage(sFMessageBase);
                break;
            }
            case 18180: {
                this.c((hzt)sFMessageBase);
                break;
            }
            case 11050: {
                this.a((dvs)sFMessageBase);
                break;
            }
            case 11087: {
                this.a((iut)sFMessageBase);
                break;
            }
            case 11062: {
                this.b((hce)sFMessageBase);
                break;
            }
            case 11064: {
                this.a((drt)sFMessageBase);
                break;
            }
            case 18946: {
                this.a((kkk)sFMessageBase);
                break;
            }
            case 18947: {
                this.a((cul)sFMessageBase);
                break;
            }
            case 18948: {
                this.a((hfc)sFMessageBase);
                break;
            }
            case 3585: {
                this.a((aaa)sFMessageBase);
                break;
            }
            case 5635: {
                this.c((ggn)sFMessageBase);
                break;
            }
            case 13887: {
                this.b((iwd)sFMessageBase);
                break;
            }
            case 13892: {
                if (this.jBy == null) {
                    return;
                }
                if (this.jBy.Kv() == null) {
                    return;
                }
                this.jBy.Kv().receiveMessage(sFMessageBase);
                break;
            }
            case 11034: {
                this.c((lpv)sFMessageBase);
                break;
            }
            case 11070: {
                this.a((duf)sFMessageBase);
                break;
            }
            case 7182: {
                this.a((de)sFMessageBase);
                break;
            }
            case 11076: {
                this.a((gdg)sFMessageBase);
                break;
            }
            case 11082: {
                this.bQF();
                break;
            }
            case 5639: {
                this.jBH.receiveMessage(sFMessageBase);
                break;
            }
            case 13898: {
                this.b((gkz)sFMessageBase);
                break;
            }
            case 16645: {
                this.a((gnw)sFMessageBase);
                break;
            }
            case 4624: {
                this.a((hhh)sFMessageBase);
                break;
            }
            case 13908: 
            case 13910: 
            case 13912: {
                this.jBZ.receiveMessage(sFMessageBase);
                break;
            }
            case 26625: {
                this.a((ql)sFMessageBase);
                return;
            }
            case 11102: {
                this.a((dfs)sFMessageBase);
                break;
            }
            case 26632: {
                this.J(sFMessageBase);
                return;
            }
            case 13923: {
                this.jBK.receiveMessage(sFMessageBase);
                break;
            }
            case 26634: {
                this.b((hgt)sFMessageBase);
                break;
            }
            case 26635: {
                this.b((ijy)sFMessageBase);
                break;
            }
            case 26636: {
                this.a((ahl)sFMessageBase);
                break;
            }
            case 11109: {
                this.a((hgv)sFMessageBase);
                break;
            }
            case 11111: {
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"receiveMessage() Advisor is not active");
                break;
            }
            case 12832: {
                this.jBW.receiveMessage(sFMessageBase);
                break;
            }
            case 7200: {
                this.a((gyp)sFMessageBase);
                break;
            }
            case 3078: 
            case 3079: {
                if (this.cMY == null) {
                    assert (false);
                    return;
                }
                this.cMY.receiveMessage(sFMessageBase);
                return;
            }
            case 11113: {
                this.a((hmq)sFMessageBase);
                break;
            }
            case 27393: 
            case 27395: {
                this.lKi.receiveMessage(sFMessageBase);
                break;
            }
            case 11114: {
                this.a((mbs)sFMessageBase);
                break;
            }
            case 523: {
                switch (((mcr)sFMessageBase).cwL()) {
                    case 1: {
                        this.jBI.qd(((mcr)sFMessageBase).ha());
                        break;
                    }
                    case 0: {
                        this.jBI.cwP();
                    }
                }
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hgv hgv2) {
        if (hgv2.hXj == null || hgv2.cT == null) {
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("handleSystemCheckPlayerRequestMessage() PSOGUID=" + hgv2.hXj + " SourcePSOGUID=" + hgv2.cT));
            lyj lyj2 = (lyj)this.MessageDelegator.a(11110, this.getGUID(), hgv2.cC());
            this.MessageDelegator.a((SFMessageBase)hgv2, (SFMessageBase)lyj2);
            lyj2.lBN = false;
            this.MessageDelegator.w((SFMessageBase)lyj2);
            return;
        }
        if (hgv2.hXk == 1) {
            SFGUID sFGUID = this.uz();
            if (sFGUID == null || sFGUID.equals((Object)bvd.cVR)) {
                lyj lyj3 = (lyj)this.MessageDelegator.a(11110, this.getGUID(), hgv2.cC());
                this.MessageDelegator.a((SFMessageBase)hgv2, (SFMessageBase)lyj3);
                lyj3.lBN = false;
                this.MessageDelegator.w((SFMessageBase)lyj3);
                return;
            }
            hgv2.hD(sFGUID);
            hgv2.l(hgv2.cC());
            this.MessageDelegator.w((SFMessageBase)hgv2);
            return;
        }
        if (hgv2.hXk == 0) {
            if (this.nu() == null || this.nu().equals((Object)bvd.cVR)) {
                lyj lyj4 = (lyj)this.MessageDelegator.a(11110, this.getGUID(), hgv2.cC());
                this.MessageDelegator.a((SFMessageBase)hgv2, (SFMessageBase)lyj4);
                lyj4.lBN = false;
                this.MessageDelegator.w((SFMessageBase)lyj4);
                return;
            }
            hgv2.hD(this.nu());
            hgv2.l(hgv2.cC());
            this.MessageDelegator.w((SFMessageBase)hgv2);
            return;
        }
        assert (false);
        lyj lyj5 = (lyj)this.MessageDelegator.a(11110, this.getGUID(), hgv2.cC());
        this.MessageDelegator.a((SFMessageBase)hgv2, (SFMessageBase)lyj5);
        lyj5.lBN = false;
        this.MessageDelegator.w((SFMessageBase)lyj5);
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 1029: {
                this.a((avr)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void J(SFMessageBase sFMessageBase) {
        if (this.jBy == null) {
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("forwardToPlayerObject() PlayerObject is null for PSO " + this.GUID));
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("forwardToPlayerObject() Ignoring: " + sFMessageBase));
            return;
        }
        if (this.jBy.isCleanedUp()) {
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("forwardToPlayerObject() PlayerObject has been cleaned up for PSO " + this.GUID));
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("forwardToPlayerObject() Ignoring: " + sFMessageBase));
            return;
        }
        this.jBy.receiveMessage(sFMessageBase);
    }

    public void bQD() {
        if (hip.bqA()) {
            this.jBu.bzW();
        }
        assert (this.bQL()) : "Character is not logged out. State = " + this.jBu.bzR();
        this.jBu.bzY();
    }

    public boolean bQE() {
        return this.jBu.bzV();
    }

    private void bQF() {
        double d = this.MessageDelegator.yx().TotalTime;
        this.jCk = null;
        if (this.jBu.bzV()) {
            dkh.c((int)3, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("startClientLogout() : Character " + (Object)((Object)this) + " Already Logging out."));
            if (DfRoa64Logout.immediate() && this.jCi != null) {
                this.jCi = null;
                this.jCp = false;
                this.nb(true);
            }
            return;
        }
        if (this.jCi != null) {
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleStartClientLogout() : Timer Already Started for " + (Object)((Object)this) + " CharacterState = [" + this.jBu.bzR() + "]. CurrentTime = " + d));
            if (DfRoa64Logout.immediate() && this.jCi != null) {
                this.jCi = null;
                this.jCp = false;
                this.nb(true);
            }
            return;
        }
        if (!this.jBu.bzS()) {
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("startClientLogout() : Incomplete login for " + (Object)((Object)this) + " State = " + this.jBu.bzR() + ". Dropping logout timer and finishing logout right now."));
            this.nb(false);
            if (DfRoa64Logout.immediate() && this.jCi != null) {
                this.jCi = null;
                this.jCp = false;
                this.nb(true);
            }
            return;
        }
        if (this.lKi != null) {
            this.lKi.cvF();
        }
        this.jBu.bzZ();
        this.jCi = new irf(d, 40.0);
        this.jBy.Kv().BM();
        if (this.jBy.cdd().LI().bBF() == 2) {
            this.jBy.KI();
        }
        this.jBy.KA();
        wr wr2 = (wr)this.MessageDelegator.a(11024, this.GUID, this.HV);
        wr2.af(true);
        this.MessageDelegator.d((SFMessageBase)wr2);
        if (this.jBS != null) {
            this.jBS.cex();
        }
        if (this.jBy != null && this.jBy.bu() != null) {
            if (!this.jBy.cdd().LI().isAlive()) {
                if (DfRoa64Logout.immediate() && this.jCi != null) {
                    this.jCi = null;
                    this.jCp = false;
                    this.nb(true);
                }
                return;
            }
            SFGUID sFGUID = this.jBy.bu().Jr();
            if (sFGUID == null) {
                if (DfRoa64Logout.immediate() && this.jCi != null) {
                    this.jCi = null;
                    this.jCp = false;
                    this.nb(true);
                }
                return;
            }
            this.kT(sFGUID);
        }
        if (DfRoa64Logout.immediate() && this.jCi != null) {
            this.jCi = null;
            this.jCp = false;
            this.nb(true);
        }
    }

    private void a(avr avr2) {
        this.jCp = false;
        if (!avr2.blj) {
            this.jBQ.hy(false);
            return;
        }
        if (this.jBy != null && this.jBy.bu() != null) {
            this.jBy.bu().Q(avr2.blk);
            this.jBy.bu().m(avr2.bll);
        }
        this.jBQ.hy(true);
        this.jBQ.aS(avr2.blk);
    }

    private void kT(SFGUID sFGUID) {
        bym bym2 = (bym)this.MessageDelegator.ef(1040);
        bym2.ada = this.GUID;
        bym2.awP = true;
        bym2.bT = sFGUID;
        this.MessageDelegator.a((jad)bym2);
        this.jCp = true;
    }

    private void c(lpv lpv2) {
        if (SFMessageBase.Hi((int)lpv2.lqO) == 17920) {
            this.jBH.i(lpv2);
        } else if (lpv2.lqO == 16897) {
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"handleMessageSendingErrorMessage(): ExternalObjectActivateRequestMessage failed. Setting use session running to false");
            this.nd(false);
            if (this.jBD != null) {
                this.jBD.reset();
            }
        }
    }

    private void a(duf duf2) {
        SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(duf2.O);
        if (sFPlayerAccessLevelType == null) {
            return;
        }
        this.d(sFPlayerAccessLevelType);
    }

    private void c(ggn ggn2) {
        apm apm2 = (apm)this.MessageDelegator.a(5636, this.GUID, ggn2.cC());
        this.MessageDelegator.a((SFMessageBase)ggn2, (SFMessageBase)apm2);
        apm2.aNN = ggn2.aNN;
        if ((ggn2.bdS() & 1) > 0 && this.jBy != null) {
            apm2.aau = this.jBy.getGUID();
        }
        if ((ggn2.bdS() & 2) > 0 && this.jBy != null && this.jBy.bu() != null) {
            apm2.bp = this.jBy.bu().getGUID();
        }
        if ((ggn2.bdS() & 0x40) > 0 && this.jBy != null) {
            apm2.aNP = this.jBy.atU().boz();
        }
        this.MessageDelegator.w((SFMessageBase)apm2);
    }

    private void a(gdg gdg2) {
        alf alf2 = (alf)this.MessageDelegator.a(11077, this.getGUID(), gdg2.cC());
        this.MessageDelegator.a((SFMessageBase)gdg2, (SFMessageBase)alf2);
        if (this.bQJ() && this.bQR() != null && this.bQR().bu() != null) {
            alf2.Position = this.bQR().bu().getPosition();
        }
        this.MessageDelegator.w((SFMessageBase)alf2);
    }

    private void a(jkq jkq2) {
        this.bQy();
        this.bQz();
        this.jBu.bzW();
        if (jkq2.jHP) {
            if (this.hXp != null) {
                this.hXp.aIt();
            } else {
                dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handleSessionPSOAllRestoredMessage() : PlayerClanPersistenceInfo is null. Not notifying persistence that character is deleted!");
            }
            return;
        }
    }

    private void bQG() {
        this.Fk(0);
    }

    public void Fk(int n) {
        if (n == 0) {
            if (this.hXp != null) {
                this.hXp.aIt();
            }
            if (this.fAQ != null) {
                this.fAQ.aIt();
            }
            this.Fn(0);
            return;
        }
        this.Fn(n);
    }

    public boolean isReadyToRun() {
        boolean bl = !this.jBu.bAa();
        return bl;
    }

    private void c(hzt hzt2) {
        if (hzt2.dAn == null) {
            return;
        }
        SFGUID sFGUID = hzt2.dAn.NS;
        if (this.jBG.at(sFGUID)) {
            this.jBG.a(hzt2);
            return;
        }
        if (this.jBH.hW(sFGUID)) {
            this.jBH.b(hzt2);
            return;
        }
        assert (false) : "Response Unhandled";
    }

    protected void a(fsj fsj2, SFChatConstants.ChatNotificationType chatNotificationType) {
        if (this.jBy == null) {
            return;
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), this.jBy.getGUID());
        heu2.a(chatNotificationType);
        if (fsj2 != null) {
            heu2.aKO = new hbe[]{fsj2};
        }
        heu2.aKN = chatNotificationType.ordinal();
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    public void a(SFGUID sFGUID, String string, SFChatConstants.ChatNotificationType chatNotificationType) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), sFGUID);
        heu2.a(chatNotificationType);
        heu2.aKO = new hbe[]{new lns(string)};
        heu2.aKN = 0;
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    public void a(String string, SFChatConstants.ChatNotificationType chatNotificationType) {
        if (this.jBy == null) {
            return;
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), this.jBy.getGUID());
        heu2.a(chatNotificationType);
        heu2.aKO = new hbe[]{new lns(string)};
        heu2.aKN = chatNotificationType.ordinal();
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    public void f(SFChatConstants.ChatNotificationType chatNotificationType, hbe ... hbeArray) {
        anq anq2 = (anq)this.MessageDelegator.a(2332, this.getGUID(), bvd.cWb);
        anq2.a(chatNotificationType);
        anq2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w((SFMessageBase)anq2);
    }

    public void f(SFChatConstants.ChatNotificationType chatNotificationType) {
        anq anq2 = (anq)this.MessageDelegator.a(2332, this.getGUID(), bvd.cWb);
        anq2.a(chatNotificationType);
        anq2.aKO = null;
        this.MessageDelegator.w((SFMessageBase)anq2);
    }

    public void g(SFChatConstants.ChatNotificationType chatNotificationType, hbe ... hbeArray) {
        if (this.jBy == null) {
            return;
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), this.jBy.getGUID());
        heu2.a(chatNotificationType);
        heu2.aKO = hbeArray != null && hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    public void g(SFChatConstants.ChatNotificationType chatNotificationType) {
        if (this.jBy == null) {
            return;
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), this.jBy.getGUID());
        heu2.a(chatNotificationType);
        heu2.aKO = null;
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    public boolean kU(SFGUID sFGUID) {
        return this.jCa.contains(sFGUID);
    }

    public boolean c(SFGUID sFGUID, String string, boolean bl) {
        boolean bl2 = false;
        if (!this.jCa.contains(sFGUID)) {
            bl2 = this.jCa.add(sFGUID);
        }
        if (bl2) {
            String string2 = "Replace Into player_ignore_list (`GameID`,`WorldID`,`CharacterID`,`TargetCharacterID`) Values(" + hip.bba + "," + hip.bbb + "," + this.getGUID().getObjectSpaceGUID() + "," + sFGUID.getObjectSpaceGUID() + ")";
            bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
            bck2.dw("Darkfall");
            bck2.dx(string2);
            this.MessageDelegator.b((SFMiddlewareMessage)bck2);
            this.jBW.a(sFGUID, string, bl);
        }
        return bl2;
    }

    public boolean kV(SFGUID sFGUID) {
        boolean bl = false;
        if (!this.jCa.contains(sFGUID)) {
            bl = this.jCa.add(sFGUID);
        }
        return bl;
    }

    public boolean kW(SFGUID sFGUID) {
        return this.jCa.remove(sFGUID);
    }

    private void a(gmi gmi2) {
        aem aem2 = (aem)this.MessageDelegator.a(12812, this.getGUID(), gmi2.cC());
        this.MessageDelegator.a((SFMessageBase)gmi2, (SFMessageBase)aem2);
        aem2.bM(this.oP());
        aem2.ai(this.hXp.nu());
        aem2.dt(this.hXp.aIp().ordinal());
        aem2.dv(this.jBx.ordinal());
        if (this.jBH.bfI()) {
            aem2.aZ(this.jBH.bfH().GUID);
            aem2.ds(this.jBH.bfH().eqK);
        }
        if (this.bQR() != null && this.bQR().bu() != null) {
            SFVector3 sFVector3 = this.bQR().bu().Js();
            aem2.setPosition(sFVector3);
        }
        aem2.bO(this.uv());
        aem2.bK(this.us());
        aem2.bL(this.ut());
        aem2.bN(this.uu());
        aem2.setAlignment(this.jBI.getAlignment());
        aem2.dq(this.anl);
        aem2.dp(this.kX);
        aem2.dr(this.kY);
        aem2.aM(this.bQJ());
        aem2.du(this.uD());
        aem2.m(this.cD());
        aem2.pX(this.cJz);
        aem2.aL(false);
        if (this.bQR() != null && this.bQR().aup() != null) {
            aem2.aL(this.bQR().aup().pr(10928));
        }
        this.MessageDelegator.w((SFMessageBase)aem2);
    }

    private void a(ehw ehw2) {
        SFGUID sFGUID;
        if (this.jCa.isEmpty()) {
            agh agh2 = (agh)this.MessageDelegator.a(12825, this.getGUID(), ehw2.cC());
            agh2.auX = null;
            this.MessageDelegator.w((SFMessageBase)agh2);
            return;
        }
        int n = ehw2.SU;
        if (n > this.jCa.size()) {
            n = 0;
        }
        int n2 = 0;
        n2 = ehw2.SV + n <= this.jCa.size() ? ehw2.SV : ehw2.SV - (ehw2.SV - (this.jCa.size() - n));
        SFGUID[] sFGUIDArray = new SFGUID[n2];
        int n3 = 0;
        SFGUID[] sFGUIDArray2 = new SFGUID[this.jCa.size()];
        Iterator iterator = this.jCa.iterator();
        while (iterator.hasNext()) {
            sFGUIDArray2[n3] = sFGUID = (SFGUID)iterator.next();
            ++n3;
        }
        try {
            System.arraycopy(sFGUIDArray2, n, sFGUIDArray, 0, sFGUIDArray.length);
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            sFGUIDArray = null;
            this.jCa.clear();
        }
        catch (ArrayStoreException arrayStoreException) {
            sFGUIDArray = null;
            this.jCa.clear();
        }
        catch (NullPointerException nullPointerException) {
            sFGUIDArray = null;
            this.jCa.clear();
        }
        sFGUID = (agh)this.MessageDelegator.a(12825, this.getGUID(), ehw2.cC());
        sFGUID.auX = sFGUIDArray;
        sFGUID.auW = this.jCa.size();
        this.MessageDelegator.w((SFMessageBase)sFGUID);
    }

    private void a(jmn jmn2) {
        int n = jmn2.ia;
        SFGUID[] sFGUIDArray = jmn2.jKL;
        String[] stringArray = jmn2.jKK;
        if (sFGUIDArray == null || stringArray == null || stringArray.length != sFGUIDArray.length) {
            assert (false);
            return;
        }
        dja dja2 = (dja)this.MessageDelegator.a(12827, this.getGUID(), jmn2.cC());
        dja2.mV = new int[sFGUIDArray.length];
        switch (n) {
            case 0: {
                for (int i = 0; i < sFGUIDArray.length; ++i) {
                    if (this.jCa.contains(sFGUIDArray[i])) {
                        dja2.mV[i] = SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST.ordinal();
                        continue;
                    }
                    boolean bl = this.c(sFGUIDArray[i], stringArray[i], true);
                    dja2.mV[i] = bl ? SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST.ordinal() : SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST.ordinal();
                }
                this.MessageDelegator.w((SFMessageBase)dja2);
                break;
            }
            case 1: {
                for (int i = 0; i < sFGUIDArray.length; ++i) {
                    SFGUID sFGUID = sFGUIDArray[i];
                    if (this.jCa.remove(sFGUID)) {
                        dja2.mV[i] = SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST.ordinal();
                        this.jBW.az(sFGUID);
                        continue;
                    }
                    dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("handleCharacterSetIgnorePlayerStateRequestMessage() Player " + sFGUID + " Is Not In Ignored List"));
                    dja2.mV[i] = SFWebGateMessages.MessageTypes.MESSAGE_TARGET_PLAYER_NOT_IN_IGNORED_LIST.ordinal();
                }
                this.MessageDelegator.w((SFMessageBase)dja2);
            }
        }
    }

    private void a(jnu jnu2) {
        if (this.bQJ()) {
            assert (this.jBy != null) : "Can not be null.";
            this.J((SFMessageBase)jnu2);
        } else {
            int n = jnu2.caC();
            switch (n) {
                case 7953: {
                    gyo gyo2 = (gyo)jnu2;
                    fad fad2 = (fad)this.MessageDelegator.a(7954, this.getGUID(), gyo2.cC());
                    this.MessageDelegator.a((SFMessageBase)gyo2, (SFMessageBase)fad2);
                    fad2.GT = null;
                    this.MessageDelegator.w((SFMessageBase)fad2);
                    break;
                }
                case 7964: {
                    fuk fuk2 = (fuk)jnu2;
                    csc csc2 = (csc)this.MessageDelegator.a(7965, this.getGUID(), fuk2.cC());
                    this.MessageDelegator.a((SFMessageBase)fuk2, (SFMessageBase)csc2);
                    csc2.ResourceTypes = fuk2.ResourceTypes;
                    csc2.aMt = fuk2.aMt;
                    csc2.dYw = true;
                    this.MessageDelegator.w((SFMessageBase)csc2);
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

    private void b(kja kja2) {
        boolean bl = true;
        if (this.bQJ() && this.jBy != null) {
            if (!this.jBy.cdd().LI().isAlive()) {
                bl = false;
            }
        } else {
            bl = false;
        }
        if (bl && kja2.kxc) {
            bl = this.jBy.yg() != null && this.jBy.yg() instanceof hnd ? ((hnd)((Object)this.jBy.yg())).bsI() != null && ((hnd)((Object)this.jBy.yg())).bsI().eR() != null : false;
        }
        if (!bl) {
            dmz dmz2 = (dmz)this.MessageDelegator.a(7982, this.getGUID(), kja2.cC());
            this.MessageDelegator.a((SFMessageBase)kja2, (SFMessageBase)dmz2);
            dmz2.ewz = false;
            dmz2.ResourceType = kja2.ResourceType;
            dmz2.jW = 0;
            this.MessageDelegator.w((SFMessageBase)dmz2);
            return;
        }
        if (!kja2.kxc) {
            this.jBy.receiveMessage((SFMessageBase)kja2);
        } else {
            hnd hnd2 = (hnd)((Object)this.jBy.yg());
            hnd2.bsI().eR().receiveMessage((SFMessageBase)kja2);
        }
    }

    private void b(knv knv2) {
        boolean bl = true;
        if (this.bQJ() && this.jBy != null) {
            if (!this.jBy.cdd().LI().isAlive()) {
                bl = false;
            }
        } else {
            bl = false;
        }
        if (!bl) {
            return;
        }
        this.jBy.receiveMessage((SFMessageBase)knv2);
    }

    private void a(gyp gyp2) {
        lmd lmd2 = (lmd)this.jCf.remove(gyp2.bu);
        if (lmd2 == null) {
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("handlePersistenceManagerReimburseItemResponseMessage: No pending message for tag " + gyp2.bu));
            return;
        }
        lmd2.lny = gyp2.fm;
        this.MessageDelegator.d((SFMessageBase)lmd2);
    }

    private void a(int n, dbq dbq2, int n2, SFGUID sFGUID, int n3) {
        if (!hsj.bvJ().contains(n)) {
            return;
        }
        dkh.c((int)3, (String)"SFPersistentSessionObject", (String)("addItemToReimbursementList: RT " + n + " Q " + n2));
        dsy[] dsyArray = dbq2.jZ;
        lwx lwx2 = new lwx();
        lwx2.Mb = this.MessageDelegator.DT();
        lwx2.cRt = -1;
        lwx2.ka = 0;
        lwx2.jW = n2;
        lwx2.lzY = hsj.bvJ().getName(n);
        lwx2.cRu = true;
        lwx2.jZ = dsyArray;
        lmd lmd2 = (lmd)this.MessageDelegator.a(7956, this.GUID, sFGUID);
        lmd2.bu = n3;
        lmd2.lny = false;
        lmd2.ResourceTypes = new int[]{n};
        lmd2.aMt = new int[]{n2};
        gnu gnu2 = (gnu)this.MessageDelegator.a(7199, this.getGUID(), bvd.cEh);
        gnu2.bu = this.jCg;
        gnu2.M = this.getGUID().getObjectSpaceGUID();
        gnu2.hbJ = lwx2;
        this.MessageDelegator.d((SFMessageBase)gnu2);
        this.jCf.put(this.jCg, lmd2);
        ++this.jCg;
    }

    private void a(ceu ceu2) {
        if (!this.jBu.bzS() && this.jBy == null) {
            if (ceu2.ResourceTypes == null) {
                dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handleInventoryResourceCreateRequest() : Message.ResourceTypes == null");
                assert (false);
                return;
            }
            if (ceu2.ResourceTypes.length != 1) {
                dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleInventoryResourceCreateRequest() : Size of resourceTypes is invalid: Message.ResourceTypes.length = " + ceu2.ResourceTypes.length));
                assert (false);
                return;
            }
            dbq dbq2 = null;
            dbq2 = ceu2.dBA == null ? new dbq() : ceu2.dBA[0];
            int n = 0;
            if (ceu2.aMt != null) {
                n = ceu2.aMt[0];
            }
            this.a(ceu2.ResourceTypes[0], dbq2, n, ceu2.cC(), ceu2.ac());
            return;
        }
        boolean bl = true;
        if (ceu2.ResourceTypes == null) {
            bl = false;
        } else if (ceu2.aMt == null) {
            bl = false;
        }
        if (!bl && ceu2.cC() != null) {
            lmd lmd2 = (lmd)this.MessageDelegator.a(7956, this.GUID, ceu2.cC());
            this.MessageDelegator.a((SFMessageBase)ceu2, (SFMessageBase)lmd2);
            lmd2.lny = false;
            lmd2.ResourceTypes = ceu2.ResourceTypes;
            lmd2.aMt = ceu2.aMt;
            this.MessageDelegator.w((SFMessageBase)lmd2);
            return;
        }
        ++this.jCe;
        this.jCd.put(this.jCe, ceu2);
        ft[] ftArray = new ft[ceu2.ResourceTypes.length];
        int n = ceu2.ResourceTypes.length;
        for (int i = 0; i < n; ++i) {
            ftArray[i] = new ft();
            ftArray[i].ResourceType = ceu2.ResourceTypes[i];
            ftArray[i].jW = ceu2.aMt[i];
            if (ceu2.dBA == null) continue;
            ftArray[i].jZ = ceu2.dBA[i].jZ;
        }
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.bu = this.jCe;
        itz2.aYS = 8;
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.GUID;
        itz2.TargetObjectGUID = this.jBy.getGUID();
        itz2.ctM = ftArray;
        itz2.jhq = true;
        DfFigurineReturn.classify(ceu2, itz2);
        this.MessageDelegator.w((SFMessageBase)itz2);
    }

    private void a(hpl hpl2) {
        ikb ikb2;
        if (this.bQR() != null) {
            this.bQR().b(hpl2.iuB, hpl2.mo);
            ikb2 = (ikb)this.MessageDelegator.a(8002, this.getGUID(), hpl2.cC());
            ikb2.iuB = hpl2.iuB;
            ikb2.fTY = true;
            ikb2.cV = this.kQ();
        } else {
            ikb2 = (ikb)this.MessageDelegator.a(8002, this.getGUID(), hpl2.cC());
            ikb2.iuB = hpl2.iuB;
            ikb2.fTY = false;
            ikb2.cV = this.kQ();
        }
        this.MessageDelegator.d((SFMessageBase)ikb2);
    }

    private void a(hhh hhh2) {
        if (this.bQR() == null) {
            return;
        }
        this.bQR().receiveMessage((SFMessageBase)hhh2);
    }

    private void a(aw aw2) {
        ceu ceu2 = (ceu)this.jCd.remove(aw2.bu);
        if (ceu2 == null) {
            return;
        }
        lmd lmd2 = (lmd)this.MessageDelegator.a(7956, this.GUID, ceu2.cC());
        this.MessageDelegator.a((SFMessageBase)ceu2, (SFMessageBase)lmd2);
        lmd2.lny = aw2.bs;
        lmd2.ResourceTypes = ceu2.ResourceTypes;
        lmd2.aMt = ceu2.aMt;
        this.MessageDelegator.w((SFMessageBase)lmd2);
    }

    public void a(float f, int n, SFGUID sFGUID) {
        this.jBI.a(this.MessageDelegator.yx().TotalTime, f, n, sFGUID);
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, int n, int n2) {
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n2 > 0);
        this.a(true, sFGUID, sFGUID2, sFVector3, n, n2);
        this.a(false, sFGUID, sFGUID2, sFGUID3, n, n2);
        this.g(sFGUID2, sFGUID, 1);
    }

    public void b(int n, SFGUID sFGUID, SFVector3 sFVector3, int n2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n2 > 0);
        cgr cgr2 = (cgr)this.MessageDelegator.a(3592, this.getGUID(), bvd.cZm);
        cgr2.cEG = this.GUID;
        cgr2.brg = this.nu();
        cgr2.bri = n;
        cgr2.brj = this.ecW;
        cgr2.brn = sFVector3;
        cgr2.brm = n2;
        this.MessageDelegator.w((SFMessageBase)cgr2);
        List list = this.jBP.b(n2, sFVector3);
        if (list != null && !list.isEmpty()) {
            this.a(list, n2, sFVector3, SFQuestDefinition.QuestTypes.KILL_QUEST, -1);
        }
    }

    public void c(int n, SFGUID sFGUID, SFVector3 sFVector3, int n2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n2 > 0);
        if (sFGUID.equals((Object)this.getGUID())) {
            return;
        }
        bmn bmn2 = (bmn)this.MessageDelegator.a(3589, this.getGUID(), bvd.cZm);
        bmn2.cEG = this.GUID;
        bmn2.brg = this.nu();
        bmn2.bri = n;
        bmn2.brj = this.ecW;
        bmn2.brn = sFVector3;
        bmn2.brm = n2;
        this.MessageDelegator.w((SFMessageBase)bmn2);
        List list = this.jBP.b(n2, sFVector3);
        if (list != null && !list.isEmpty()) {
            this.a(list, n2, sFVector3, SFQuestDefinition.QuestTypes.KILL_QUEST, -1);
        }
        DfSlayer.credit(this, sFGUID, n2, sFVector3);
    }

    public void a(int n, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, int n2, int n3) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n3 > 0);
        if (!sFGUID.equals((Object)this.getGUID())) {
            this.a(true, sFGUID, sFGUID2, sFGUID3, n2, n3);
            this.g(sFGUID2, sFGUID, 0);
            List list = this.jBP.b(n3, sFVector3);
            if (list != null && !list.isEmpty()) {
                this.a(list, n3, sFVector3, SFQuestDefinition.QuestTypes.KILL_QUEST, -1);
            }
        }
        this.a(n, sFGUID, sFGUID2, sFVector3, n2, n3);
        DfTownProjects.playerKill(this, sFGUID);
    }

    public void c(int n, int n2, SFVector3 sFVector3) {
        List list = this.jBP.a(n, n2, sFVector3);
        if (list != null && !list.isEmpty()) {
            this.a(list, n2, sFVector3, SFQuestDefinition.QuestTypes.USE_SKILL_ON_OBJECT_QUEST, n);
        }
        if (hsj.bvK().isDescendant(n, arc.aQL)) {
            this.kX(new SFGUID(0, 0, n2));
        }
    }

    public void d(gkw gkw2) {
        List list = this.jBP.tk(gkw2.ResourceType);
        if (list != null && !list.isEmpty()) {
            this.a(list, gkw2.ResourceType, null, SFQuestDefinition.QuestTypes.GATHER_QUEST, 0);
            return;
        }
    }

    protected void L(int n, boolean bl) {
        List list = this.jBP.tk(n);
        if (list != null && !list.isEmpty()) {
            this.a(list, n, null, SFQuestDefinition.QuestTypes.GATHER_QUEST, bl ? 1 : 0);
            return;
        }
    }

    public void a(gkw gkw2, int n, SFVector3 sFVector3) {
        List list = this.jBP.aW(gkw2.ResourceType, gkw2.jW);
        if (list != null && !list.isEmpty()) {
            this.a(list, gkw2.ResourceType, null, SFQuestDefinition.QuestTypes.CREATE_OBJECT_QUEST, gkw2.jW);
        }
        apb apb2 = (apb)this.MessageDelegator.a(3595, this.GUID, bvd.cZm);
        apb2.kT = this.getGUID();
        apb2.aCl = sFVector3;
        apb2.aNo = gkw2;
        apb2.aNp = n;
        this.MessageDelegator.w((SFMessageBase)apb2);
    }

    private void a(List list, int n, SFVector3 sFVector3, SFQuestDefinition.QuestTypes questTypes, int n2) {
        if (!this.bQJ() || this.cD() == null) {
            exd exd2 = new exd((Object)questTypes, (Object)n, (Object)n2, (Object)sFVector3);
            if (!this.jCt.containsKey(exd2)) {
                this.jCt.put(exd2, list);
            }
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() PSOGUID             : " + this.getGUID()));
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterGUID       : " + this.cD()));
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterLoggedIn   : " + this.bQJ()));
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() ResourceType        : " + n));
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() Position            : " + sFVector3));
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() QuestType           : " + questTypes.name()));
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() AdditionalParameter : " + n2));
            return;
        }
        switch (iev.oH[questTypes.ordinal()]) {
            case 1: {
                for (hir hir2 : list) {
                    ec ec2 = (ec)this.MessageDelegator.a(10249, this.getGUID(), (SFGUID)hir2.fGJ);
                    ec2.cP((SFGUID)hir2.fGI);
                    ec2.K(n);
                    ec2.m(this.cD());
                    this.MessageDelegator.w((SFMessageBase)ec2);
                }
                break;
            }
            case 2: {
                for (hir hir3 : list) {
                    SFGUID sFGUID = (SFGUID)hir3.fGI;
                    SFGUID sFGUID2 = (SFGUID)hir3.fGJ;
                    mf mf2 = (mf)this.MessageDelegator.a(10253, this.getGUID(), sFGUID2);
                    mf2.cP(sFGUID);
                    mf2.aR(n2);
                    mf2.aS(n);
                    mf2.m(this.cD());
                    this.MessageDelegator.w((SFMessageBase)mf2);
                }
                break;
            }
            case 3: {
                if (this.jBy == null || this.jBy.eR() == null || this.jBy.eR().rK() == null || this.jBy.eR().rK().ccY() == null) {
                    exd exd3 = new exd((Object)questTypes, (Object)n, (Object)n2, (Object)sFVector3);
                    if (!this.jCt.containsKey(exd3)) {
                        this.jCt.put(exd3, list);
                    }
                    dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"notifyVendors() Inventory is not ready.");
                    dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() PSOGUID             : " + this.getGUID()));
                    dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterGUID       : " + this.cD()));
                    dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterLoggedIn   : " + this.bQJ()));
                    dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() ResourceType        : " + n));
                    dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() Position            : " + sFVector3));
                    dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() QuestType           : " + questTypes.name()));
                    dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() AdditionalParameter : " + n2));
                    return;
                }
                for (hir hir4 : list) {
                    SFGUID sFGUID = (SFGUID)hir4.fGI;
                    SFGUID sFGUID3 = (SFGUID)hir4.fGJ;
                    int n3 = this.jBy.eR().rK().ccY().u(((Integer)hir4.fGK).intValue(), true);
                    lfo lfo2 = (lfo)this.MessageDelegator.a(10255, this.getGUID(), sFGUID3);
                    lfo2.cP(sFGUID);
                    lfo2.Ja(n);
                    lfo2.IZ(n3);
                    lfo2.ox(n2 == 1);
                    lfo2.m(this.cD());
                    this.MessageDelegator.w((SFMessageBase)lfo2);
                }
                break;
            }
            case 4: {
                for (hir hir5 : list) {
                    SFGUID sFGUID = (SFGUID)hir5.fGI;
                    SFGUID sFGUID4 = (SFGUID)hir5.fGJ;
                    ftj ftj2 = (ftj)this.MessageDelegator.a(10257, this.getGUID(), sFGUID4);
                    ftj2.cP(sFGUID);
                    ftj2.mm(n);
                    ftj2.up(n2);
                    ftj2.m(this.cD());
                    this.MessageDelegator.w((SFMessageBase)ftj2);
                }
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() Invalid QuestType   : " + questTypes.name()));
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() PSOGUID             : " + this.getGUID()));
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterGUID       : " + this.cD()));
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() CharacterLoggedIn   : " + this.bQJ()));
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() ResourceType        : " + n));
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() Position            : " + sFVector3));
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("notifyVendors() AdditionalParameter : " + n2));
                assert (false);
                break;
            }
        }
    }

    private boolean kX(SFGUID sFGUID) {
        block2: {
            if (!this.bQJ() || this.cD() == null) {
                return false;
            }
            Collection collection = this.jBP.gV(sFGUID);
            if (collection == null) {
                return false;
            }
            Iterator iterator = collection.iterator();
            if (!iterator.hasNext()) break block2;
            gms gms2 = (gms)iterator.next();
            csy csy2 = (csy)this.MessageDelegator.a(10246, this.getGUID(), (SFGUID)gms2.fGJ);
            csy2.cP((SFGUID)gms2.fGI);
            csy2.eP(sFGUID);
            csy2.m(this.cD());
            this.MessageDelegator.w((SFMessageBase)csy2);
        }
        return true;
    }

    public boolean gU(SFGUID sFGUID) {
        return this.kX(sFGUID);
    }

    private void g(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        if (this.nu() != null && this.nu() != bvd.cVR && sFGUID != null && sFGUID != bvd.cVR && !this.nu().equals((Object)sFGUID)) {
            ako ako2 = (ako)this.MessageDelegator.a(13886, this.getGUID(), this.nu());
            ako2.mP(true);
            ako2.bu = this.jCc;
            ako2.L = sFGUID;
            this.MessageDelegator.w((SFMessageBase)ako2);
            this.jCb.put(this.jCc, new hir((Object)sFGUID, (Object)sFGUID2, (Object)n));
            ++this.jCc;
        }
    }

    private void b(iwd iwd2) {
        int n = iwd2.bu;
        hir hir2 = (hir)this.jCb.get(n);
        if (hir2 == null) {
            assert (false) : "Can Not Happen";
            return;
        }
        SFGUID sFGUID = (SFGUID)hir2.fGI;
        SFGUID sFGUID2 = (SFGUID)hir2.fGJ;
        int n2 = (Integer)hir2.fGK;
        if (iwd2.jjR != SFClanPoliticsTypes.ENEMY.ordinal()) {
            lgk lgk2 = (lgk)this.MessageDelegator.a(13897, this.getGUID(), this.nu());
            lgk2.abb = sFGUID2;
            lgk2.jse = true;
            lgk2.j(n);
            this.MessageDelegator.w((SFMessageBase)lgk2);
            return;
        }
        this.jCb.remove(n);
        this.l(n2, sFGUID2, sFGUID);
    }

    private void b(gkz gkz2) {
        int n = gkz2.ac();
        hir hir2 = (hir)this.jCb.remove(n);
        if (hir2 == null) {
            assert (false) : "Can Not Happen";
            return;
        }
        SFGUID sFGUID = (SFGUID)hir2.fGI;
        SFGUID sFGUID2 = (SFGUID)hir2.fGJ;
        int n2 = (Integer)hir2.fGK;
        if (!gkz2.hrP) {
            return;
        }
        this.l(n2, sFGUID2, sFGUID);
    }

    private void l(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        int n2 = hip.bba;
        int n3 = hip.bbb;
        String string = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        long l = this.nu().getGUID();
        int n4 = this.getGUID().getObjectSpaceGUID();
        long l2 = sFGUID2.getGUID();
        int n5 = sFGUID.getObjectSpaceGUID();
        String string2 = "";
        string2 = n == 0 ? "call updateClanMemberKillTables (" + n2 + "," + n3 + "," + string + "," + l + "," + n4 + "," + l2 + "," + n5 + ")" : "call updateClanMemberGankTables (" + n2 + "," + n3 + "," + string + "," + l + "," + n4 + "," + l2 + "," + n5 + ")";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string2);
        this.MessageDelegator.b((SFMiddlewareMessage)bck2);
    }

    public void b(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, int n, int n2) {
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n2 > 0);
        this.a(false, sFGUID, sFGUID2, sFVector3, n, n2);
    }

    private void a(boolean bl, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n, int n2) {
        int n3 = igs.Cv(n2);
        if (n3 == 0) {
            return;
        }
        dav dav2 = (dav)this.MessageDelegator.a(23297, this.GUID, bvd.cXx);
        dav2.ekX = bl ? 2 : 1;
        dav2.cEG = this.GUID;
        dav2.brg = this.hXp.nu();
        if (this.jBH.bfI()) {
            dav2.ekY = this.jBH.bfH().GUID;
        }
        dav2.ekZ = this.jBI.getAlignment();
        dav2.ela = this.kX;
        dav2.brk = sFGUID;
        dav2.brl = sFGUID2;
        dav2.elb = sFGUID3;
        dav2.elc = n;
        dav2.eld = n3;
        this.MessageDelegator.w((SFMessageBase)dav2);
    }

    public String us() {
        return this.kV;
    }

    public hbe bQH() {
        return new fsj(this.us());
    }

    public void bK(String string) {
        this.kV = string;
        if (this.Initialized && this.jBy != null) {
            this.bRr();
        }
    }

    public String ut() {
        return this.kW;
    }

    public hbe bQI() {
        return new fsj(this.ut());
    }

    public hbe aiS() {
        return new fsj(this.us() + " " + this.ut());
    }

    public void bL(String string) {
        this.kW = string;
        if (this.Initialized && this.jBy != null) {
            this.bRr();
        }
    }

    public final String kQ() {
        return (this.kV + " " + this.kW).trim();
    }

    public String oP() {
        return this.hXp.oP();
    }

    public String uv() {
        return this.ank;
    }

    public void bO(String string) {
        this.ank = string;
    }

    public String uu() {
        return this.anj;
    }

    public void bN(String string) {
        this.anj = string;
    }

    public SFGUID cD() {
        if (this.jBy == null) {
            return null;
        }
        return this.jBy.getGUID();
    }

    public boolean bQJ() {
        return this.jBu.bzS();
    }

    public boolean bQK() {
        return this.jBu.bzU();
    }

    public boolean bQL() {
        return this.jBu.bzT();
    }

    public SFCharacterConnectionManager.States bQM() {
        return this.jBu.bzR();
    }

    private void bQN() {
        assert (this.bQT() != null);
        this.bQQ();
        this.bQP();
        if (this.bQJ()) {
            int n;
            this.jBO = this.MessageDelegator.yx().TotalTime;
            this.jBQ.amQ();
            this.fAQ.amQ();
            this.jzw = this.MessageDelegator.aKo().getTimeInMillis();
            if (this.jBU != null) {
                this.jBU.amQ();
            }
            if ((n = this.jBP.aPY()) != -1) {
                this.jBP.tt(-1);
                this.jBP.v(n, true);
            }
            adi adi2 = (adi)this.MessageDelegator.a(11098, this.getGUID(), bvd.cZv);
            adi2.kT = this.getGUID();
            adi2.NodeID = this.uD();
            adi2.LZ = 1;
            this.MessageDelegator.w((SFMessageBase)adi2);
            SFGUID sFGUID = this.nu();
            ta ta2 = (ta)this.MessageDelegator.a(21514, this.getGUID(), bvd.cWk);
            ta2.M = this.getGUID().getObjectSpaceGUID();
            ta2.L = sFGUID;
            if (sFGUID != null && sFGUID != SFGUID.RESERVED_GUID) {
                ta2.OM = this.aIp().toBoardMetaAccessLevel().ordinal();
            }
            ta2.FirstName = this.us();
            ta2.LastName = this.ut();
            ta2.Race = this.uw();
            ta2.Gender = this.uy();
            ta2.OO = this.bRv();
            this.MessageDelegator.w((SFMessageBase)ta2);
        } else {
            this.jBO = 0.0;
            adi adi3 = (adi)this.MessageDelegator.a(11098, this.getGUID(), bvd.cZv);
            adi3.kT = this.getGUID();
            adi3.NodeID = this.uD();
            adi3.LZ = 2;
            this.MessageDelegator.w((SFMessageBase)adi3);
            if (this.jBU != null) {
                this.jBU.amR();
            }
        }
        this.hXp.aIs();
        this.jBW.as(this.bQJ());
        if (this.lKi != null) {
            this.lKi.hW(this.bQJ());
        }
    }

    public boolean bQO() {
        if (dae.ekw && this.jBU != null && this.jBU.ur() && this.jBU.amV() <= 79200.0) {
            return true;
        }
        return true;
    }

    private void bQP() {
        if (!hip.bqD()) {
            return;
        }
        int n = this.getGUID().getObjectSpaceGUID();
        int n2 = this.bQJ() ? hip.idx : hip.idz;
        String string = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        String string2 = "Insert INTO login_character_state (`GameID` , `WorldID` , `CharacterID` , `State` , `Time_Change_State` ) VALUES ('" + hip.bba + "', '" + hip.bbb + "','" + n + "', '" + n2 + "'," + string + ")" + " On Duplicate Key Update State=" + n2 + ",Time_Change_State=" + string;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.GUID, bvd.cUx);
        bck2.dw("Darkfall");
        bck2.setContext(this.aMi);
        bck2.dx(string2);
        this.MessageDelegator.b((SFMiddlewareMessage)bck2);
        if (this.bQJ()) {
            bck2 = (bck)this.MessageDelegator.b(259, SFGUID.RESERVED_GUID, bvd.cUx);
            bck2.dw("Darkfall");
            bck2.setContext(0);
            bck2.dx("call characterLoggedIn(" + hip.bba + "," + hip.bbb + "," + n + ")");
            this.MessageDelegator.b((SFMiddlewareMessage)bck2);
        }
    }

    private void bQQ() {
        this.jCl = hip.cf((SFVector3)this.bQT());
        int n = this.bQJ() ? 0 : 1;
        hak hak2 = (hak)this.MessageDelegator.a(1801, this.GUID, bvd.cYJ);
        hak2.yx(n);
        hak2.yy(this.uD());
        hak2.uC(this.jCl);
        this.MessageDelegator.w((SFMessageBase)hak2);
        if (!this.bQJ()) {
            this.jBH.bfJ();
        }
        if (this.bQJ()) {
            this.bQC();
        }
    }

    public int ux() {
        return this.anl;
    }

    public void dq(int n) {
        this.anl = n;
    }

    public void Fl(int n) {
        this.anl += n;
    }

    public beo bQR() {
        return this.jBy;
    }

    public fec cww() {
        if (this.bQR() == null) {
            return null;
        }
        if (this.bQR().Kx() == null) {
            return null;
        }
        if (this.bQR().Kx().bsI() == null) {
            return null;
        }
        if (this.bQR().Kx().bsI().eR() == null) {
            return null;
        }
        if (this.bQR().Kx().bsI().eR().rK() == null) {
            return null;
        }
        return this.bQR().Kx().bsI().eR().rK().ccY();
    }

    public hdb atU() {
        if (this.bQR() == null) {
            return null;
        }
        return this.bQR().atU();
    }

    public Map bWP() {
        if (this.bQR() == null) {
            return null;
        }
        if (this.bQR().atU() == null) {
            return null;
        }
        return this.bQR().atU().bWP();
    }

    public Map getAttributeMap() {
        if (this.bQR() == null) {
            return null;
        }
        if (this.bQR().baZ() == null) {
            return null;
        }
        return this.bQR().baZ().getAttributeMap();
    }

    public evm baZ() {
        if (this.bQR() == null) {
            return null;
        }
        return this.bQR().baZ();
    }

    public void c(beo beo2) {
        assert (beo2 != null) : "PlayerObject is null";
        assert (this.jBy == null) : "CharacterObject is not null!. Old GUID = " + this.jBy.getGUID() + ", New GUID= " + beo2.getGUID();
        this.jBy = beo2;
        if (this.hXp != null) {
            this.hXp.aIw();
        }
    }

    public void bQS() {
        ++this.jCo;
        if (this.jBy == null) assert (false) : "CharacterObject is null for PSO " + this.GUID + ". Wtf";
        this.jBy.aup().az(1136, this.jBx.ordinal());
        jua jua2 = (jua)this.jBy.eR().rK();
        if (this.fk == null) {
            jua2.FQ(1);
        } else {
            jua2.FQ(this.fk.kC);
        }
        this.jCk = new irf(this.MessageDelegator.yx().TotalTime, (double)this.jCm);
        if (!this.jBu.bzU()) {
            this.bQF();
            return;
        }
        this.jBu.bzX();
        if (hip.bqA()) {
            for (kor kor2 : this.jBy.aty().bWP().values()) {
                kor2.cq(knm.kCu);
            }
            this.MessageDelegator.a((kof)this.jBy);
            this.bQN();
            this.bRo();
            this.jBM.g(this.fk);
            return;
        }
        if (this.fk == null) {
            this.bQF();
            return;
        }
        ((fcn)this.jBy.ED()).L(this.fk.kE);
        ((fcn)this.jBy.ED()).K(this.fk.kD);
        this.jBM.a(this.fk);
        this.MessageDelegator.a((kof)this.jBy);
        biu biu2 = this.jBy.aup().ju(1296);
        if (biu2 != null) {
            this.jBI.Lp(biu2.NS());
        }
        this.jBM.g(this.fk);
        this.bQN();
        this.jBM.b(this.fk);
        this.bRo();
        this.fk = null;
        this.bRA();
        if (this.jBC != null && this.jBC.jlY != null) {
            for (aww aww2 : this.jBC.jlY) {
                this.jBy.atU().e(aww2.SkillType, aww2.bnl);
            }
        }
        this.jBC = null;
    }

    public SFVector3 bQT() {
        assert (this.jBQ != null);
        return this.jBQ.cdV();
    }

    private void a(boolean bl, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n, int n2) {
        emb emb2 = (emb)this.MessageDelegator.a(3588, this.getGUID(), bvd.cZm);
        emb2.frz = bl;
        emb2.frA = this.GUID;
        emb2.frB = this.ut();
        emb2.frC = this.us();
        emb2.frD = this.hXp.nu();
        emb2.frE = this.hXp.oP();
        emb2.frF = this.jBI.getAlignment();
        emb2.NG = this.ecW;
        emb2.alV = sFGUID;
        emb2.abE = sFGUID2;
        emb2.TargetPosition = sFVector3;
        emb2.frG = n;
        emb2.TargetResourceType = n2;
        this.MessageDelegator.w((SFMessageBase)emb2);
    }

    private void a(int n, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n2, int n3) {
        ayw ayw2 = (ayw)this.MessageDelegator.a(3590, this.getGUID(), bvd.cZm);
        ayw2.brd = this.GUID;
        ayw2.brg = this.hXp.nu();
        ayw2.brh = this.hXp.oP();
        ayw2.brj = this.ecW;
        ayw2.bre = this.ut();
        ayw2.brf = this.us();
        ayw2.bri = n;
        ayw2.brk = sFGUID;
        ayw2.brl = sFGUID2;
        ayw2.brn = sFVector3;
        ayw2.brm = n3;
        this.MessageDelegator.w((SFMessageBase)ayw2);
    }

    private void a(SFGUID sFGUID, int n, int n2, SFVector3 sFVector3) {
        ioc ioc2 = (ioc)this.MessageDelegator.a(3591, this.getGUID(), bvd.cZm);
        ioc2.cEG = sFGUID;
        ioc2.bri = n;
        ioc2.brj = n2;
        ioc2.jad = sFVector3;
        ioc2.brl = this.hXp.nu();
        ioc2.jah = this.hXp.oP();
        ioc2.brk = this.GUID;
        ioc2.jaf = this.ut();
        ioc2.jag = this.us();
        ioc2.jae = this.jBy != null && this.jBy.bu() != null && this.jBy.bu().getGUID() != null ? this.jBy.bu().getGUID() : this.GUID;
        ioc2.brm = this.ecW;
        this.MessageDelegator.w((SFMessageBase)ioc2);
    }

    public int bQU() {
        return this.ecW;
    }

    public void Fm(int n) {
        this.ecW = n;
    }

    public int uD() {
        return this.ano;
    }

    public void du(int n) {
        this.ano = n;
    }

    public SFGUID rz() {
        return this.acH;
    }

    public int uw() {
        return this.kX;
    }

    public void dp(int n) {
        this.kX = n;
    }

    public int uy() {
        return this.kY;
    }

    public void dr(int n) {
        this.kY = n;
    }

    public void bQV() {
        this.bQW();
    }

    private void bQW() {
        if (this.jBQ != null) {
            this.jBQ.amR();
        }
        if (this.fAQ != null) {
            this.fAQ.amR();
        }
        if (this.jBD.fv != null) {
            this.jBD.fu = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
            this.C(this.jBD.fv, false);
        }
        this.jBE.Ul();
        this.jBP.aPN();
        this.jBH.bfJ();
        this.hXp.aIs();
        this.jBu.bzW();
        this.bQN();
        this.jBy = null;
        this.nd(false);
        lfj lfj2 = (lfj)this.MessageDelegator.a(26883, this.getGUID(), bvd.cWd);
        lfj2.NodeID = 0;
        lfj2.hFC = null;
        lfj2.kT = this.getGUID();
        this.MessageDelegator.d((SFMessageBase)lfj2);
    }

    public gf bQX() {
        if (this.jBM == null) {
            return null;
        }
        gf gf2 = this.jBM.j(false, false);
        gf2.kC = ((jua)this.jBy.eR().rK()).bUH();
        if (this.jBy != null) {
            gf2.kD = ((fcn)this.jBy.ED()).bYj();
            gf2.kE = ((fcn)this.jBy.ED()).bYk();
        }
        return gf2;
    }

    public gf nc(boolean bl) {
        if (this.jBM == null) {
            return null;
        }
        gf gf2 = this.jBM.j(bl, true);
        gf2.kC = ((jua)this.jBy.eR().rK()).bUH();
        if (this.jBy != null) {
            gf2.kD = ((fcn)this.jBy.ED()).bYj();
            gf2.kE = ((fcn)this.jBy.ED()).bYk();
        }
        return gf2;
    }

    public iyj bQY() {
        if (this.jBy == null) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("getSkillExtensionsForStorage() : CharacterObject for character " + this.GUID + " is null. Could not get SkillExtensions."));
            return null;
        }
        Map map2 = this.jBy.atU().bWS();
        iyj iyj2 = new iyj();
        if (map2 == null || map2.isEmpty()) {
            iyj2.jlY = new aww[0];
        } else {
            aww[] awwArray = new aww[map2.size()];
            int n = 0;
            for (efc efc2 : map2.values()) {
                aww aww2 = new aww();
                aww2.SkillType = efc2.SkillType;
                aww2.bnl = efc2.aBE();
                awwArray[n] = aww2;
                ++n;
            }
            iyj2.jlY = awwArray;
        }
        return iyj2;
    }

    public void bQZ() {
        if (this.jBQ != null) {
            this.jBQ.bQZ();
        }
        if (!this.jCt.isEmpty()) {
            Map map2 = kvs.cgz();
            map2.putAll(this.jCt);
            for (Map.Entry entry : map2.entrySet()) {
                exd exd2 = (exd)entry.getKey();
                SFQuestDefinition.QuestTypes questTypes = (SFQuestDefinition.QuestTypes)exd2.fGI;
                int n = (Integer)exd2.fGJ;
                int n2 = (Integer)exd2.fGK;
                SFVector3 sFVector3 = (SFVector3)exd2.fGL;
                List list = (List)entry.getValue();
                switch (iev.oH[questTypes.ordinal()]) {
                    case 3: {
                        this.a(list, n, sFVector3, questTypes, n2);
                        break;
                    }
                    case 4: {
                        this.a(list, n, sFVector3, questTypes, n2);
                        break;
                    }
                    case 2: {
                        this.a(list, n, sFVector3, questTypes, n2);
                        break;
                    }
                    case 1: {
                        this.a(list, n, sFVector3, questTypes, n2);
                        break;
                    }
                }
            }
            this.jCt.clear();
        }
    }

    public void a(boolean bl, SFGUID sFGUID, int n, int n2) {
        this.jBE.Un();
        if (bl) {
            // empty if block
        }
        this.jBQ.hy(false);
        SFVector3 sFVector3 = null;
        if (this.bQJ()) {
            if (this.jBy != null && this.jBy.bu() != null) {
                sFVector3 = this.jBy.bu().getPosition();
            }
            if (sFVector3 != null) {
                this.jBX.a(sFVector3, n, n2);
            }
        } else {
            sFVector3 = igs.iRz;
        }
        boolean bl2 = hsj.bvJ().isDescendant(n, lft.kYd);
        boolean bl3 = hsj.bvJ().isDescendant(n, lft.kYg);
        boolean bl4 = false;
        if (bl3) {
            SFGUID sFGUID2 = bvd.dO((SFGUID)sFGUID);
            bl4 = this.GUID.equals((Object)sFGUID2);
        }
        if (bl2 || bl4) {
            this.a(sFGUID, n2, n, sFVector3);
        }
        if (this.bRc()) {
            this.ne(true);
        } else if (this.jBD.fv != null) {
            this.nd(true);
            this.jBD.fu = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
            this.C(this.jBD.fv, false);
        }
        this.jBP.aPN();
    }

    public void bRa() {
        if (this.bRc()) {
            this.ne(true);
        } else if (this.jBD.fv != null) {
            this.nd(true);
            this.jBD.fu = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
            this.C(this.jBD.fv, false);
        }
    }

    private void a(kkk kkk2) {
        if (kkk2.cHt == null) {
            return;
        }
        this.d(kkk2.cHt);
        if (kkk2.cHt.Type != 4) {
            assert (this.HV != null);
        } else if (this.jCh) {
            this.a((gf)null, (iyj)null);
            this.jCh = false;
        }
    }

    private void a(cul cul2) {
        if (cul2.cHt == null) {
            return;
        }
        this.d(cul2.cHt);
        this.a(1, this.HV, cul2.cHt);
    }

    private void a(hfc hfc2) {
        if (hfc2.cHt == null) {
            return;
        }
        this.f(hfc2.cHt);
        this.a(2, this.HV, hfc2.cHt);
    }

    private void d(aer aer2) {
        assert (aer2 != null);
        if (this.mV(aer2.Type) != null) {
            return;
        }
        this.jBz.add(aer2);
    }

    private aer mV(int n) {
        assert (n > 0);
        int n2 = this.jBz.size();
        for (int i = 0; i < n2; ++i) {
            aer aer2 = (aer)this.jBz.get(i);
            if (aer2.Type != n) continue;
            return aer2;
        }
        return null;
    }

    private void f(aer aer2) {
        assert (aer2 != null);
        aer aer3 = this.mV(aer2.Type);
        if (aer3 == null) {
            return;
        }
        this.jBz.remove(aer2);
    }

    private void a(int n, SFGUID sFGUID, aer aer2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (aer2 != null);
        ine ine2 = (ine)this.MessageDelegator.a(11049, this.GUID, bvd.cWm);
        ine2.RV = n;
        ine2.mv = sFGUID;
        ine2.cHt = aer2;
        this.MessageDelegator.w((SFMessageBase)ine2);
        SFGUID sFGUID2 = bvd.i((SFGUID)bvd.cWm, (int)65534);
        ine2 = (ine)this.MessageDelegator.a(11049, this.GUID, sFGUID2);
        ine2.RV = n;
        ine2.mv = sFGUID;
        ine2.cHt = aer2;
        this.MessageDelegator.w((SFMessageBase)ine2);
    }

    private void a(SFGUID sFGUID, aer[] aerArray) {
        assert (sFGUID != null);
        assert (aerArray != null);
        ine ine2 = (ine)this.MessageDelegator.a(11049, this.GUID, bvd.cWm);
        ine2.RV = 3;
        ine2.mv = sFGUID;
        ine2.iYs = aerArray;
        this.MessageDelegator.w((SFMessageBase)ine2);
    }

    private void a(lj lj2) {
        switch (iev.iNp[this.jBD.fu.ordinal()]) {
            case 1: {
                if (!lj2.rS) {
                    return;
                }
                if (lj2.fm) {
                    this.jBD.fu = SFExternalObjectInfo.States.STATE_ATTACHED;
                    break;
                }
                this.jBD.reset();
                if (!this.bRc()) break;
                this.nd(false);
                break;
            }
            case 2: {
                if (lj2.rS) {
                    return;
                }
                if (lj2.fm) {
                    this.jBD.reset();
                    break;
                }
                this.jBD.fu = SFExternalObjectInfo.States.STATE_ATTACHED;
                if (!this.bRc()) break;
                this.nd(false);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void bRb() {
        switch (iev.iNp[this.jBD.fu.ordinal()]) {
            case 3: {
                this.jBD.reset();
                break;
            }
            case 4: {
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                this.jBD.reset();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(zm zm2) {
        if (zm2.fw <= 0) {
            return;
        }
        if (zm2.fv == null) {
            return;
        }
        switch (iev.iNp[this.jBD.fu.ordinal()]) {
            case 3: {
                assert (this.jBD.fv != null);
                assert (this.jBD.fw > 0);
                if (this.jBD.fv.equals((Object)zm2.fv)) {
                    assert (this.jBD.fw == zm2.fw);
                    this.jBD.fu = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
                    this.C(zm2.fv, false);
                    break;
                }
                this.nd(false);
                break;
            }
            case 4: {
                assert (this.jBD.fv == null);
                if (!this.jBy.cdd().LI().isAlive()) {
                    return;
                }
                if (this.jBy.bu() == null) {
                    return;
                }
                switch (zm2.fw) {
                    case 2: 
                    case 4: {
                        if (!this.IM()) break;
                        this.g(SFChatConstants.ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_USE_CANNONS);
                        this.nd(false);
                        return;
                    }
                    case 1: 
                    case 5: {
                        if (!this.IM()) break;
                        this.g(SFChatConstants.ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_USE_BOATS);
                        this.nd(false);
                        return;
                    }
                    case 6: {
                        if (!hsj.bvJ().isDescendant(zm2.cBi, lft.lcY) || hsj.bvJ().isDescendant(zm2.cBi, lft.lcZ) || !this.IM()) break;
                        this.g(SFChatConstants.ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_USE_WARHULKS);
                        this.nd(false);
                        return;
                    }
                }
                this.jBD.fu = SFExternalObjectInfo.States.STATE_PENDING_ATTACHING;
                this.jBD.fv = zm2.fv;
                this.jBD.fw = zm2.fw;
                this.C(zm2.fv, true);
                break;
            }
            case 1: {
                assert (this.jBD.fv != null);
                assert (this.jBD.fw > 0);
                break;
            }
            case 2: {
                assert (this.jBD.fv != null);
                assert (this.jBD.fw > 0);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void C(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        if (bl) assert (this.jBy.bu() != null);
        if (this.jBy == null) {
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject == null");
            return;
        }
        if (bl) {
            if (this.jBy.bu() == null) {
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject.getMeshObject() == null");
                return;
            }
            if (this.jBy.atU() == null) {
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject.getSkillManagerServer() == null");
                return;
            }
            if (this.jBy.bu().Jr() == null) {
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject.getEngineGUID == null");
                return;
            }
            if (this.jBy.bu().getGUID() == null) {
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"sendExternalObjectActivateRequest() CharacterObject.getGUID == null");
                return;
            }
        }
        aiu aiu2 = (aiu)this.MessageDelegator.a(16897, this.GUID, sFGUID);
        aiu2.jse = true;
        aiu2.rS = bl;
        aiu2.Ix = this.jBy.getGUID();
        if (bl) {
            aiu2.aAX = this.jBy.bu().Jr();
            aiu2.aAY = this.jBy.atU().boz();
            aiu2.bp = this.jBy.bu().getGUID();
        }
        this.MessageDelegator.w((SFMessageBase)aiu2);
    }

    public boolean bRc() {
        return this.jBA;
    }

    public void nd(boolean bl) {
        this.jBA = bl;
    }

    public void ne(boolean bl) {
        this.jBB = bl;
    }

    private void a(iut iut2) {
        lxt lxt2 = (lxt)this.MessageDelegator.a(11088, this.getGUID(), iut2.cC());
        kpe kpe2 = this.bRd();
        if (kpe2 != null) {
            lxt2.Position = kpe2.cdV();
        }
        this.MessageDelegator.d((SFMessageBase)lxt2);
    }

    private void b(hce hce2) {
        bea bea2 = (bea)this.MessageDelegator.a(11063, this.GUID, hce2.cC());
        bea2.cmb = null;
        this.MessageDelegator.w((SFMessageBase)bea2);
    }

    private void a(drt drt2) {
        if (drt2.cmb == null) {
            return;
        }
    }

    private void a(dvs dvs2) {
        if (this.bRc()) {
            this.nd(false);
            if (this.jBB && this.jBD.fv != null) {
                this.jBD.fu = SFExternalObjectInfo.States.STATE_PENDING_DETACHING;
                this.C(this.jBD.fv, false);
            }
        } else if (dvs2.eHU) {
            // empty if block
        }
    }

    public SFClanAccessLevelType aIp() {
        return this.hXp.aIp();
    }

    private void a(flj flj2) {
        switch (flj2.caC()) {
            case 20993: {
                this.a((ayb)flj2);
                break;
            }
            case 20996: {
                this.a((jtt)flj2);
                break;
            }
            default: {
                super.receiveMessage((SFMessageBase)flj2);
            }
        }
    }

    private void a(jtt jtt2) {
        jtt2.hD(bvd.cVY);
        this.MessageDelegator.w((SFMessageBase)jtt2);
    }

    private void a(ayb ayb2) {
        SFStateObjectConstants.CompositeStateObjectTypes compositeStateObjectTypes = ayb2.Gp();
        if (compositeStateObjectTypes == null) {
            return;
        }
        boolean bl = true;
        switch (iev.dFC[compositeStateObjectTypes.ordinal()]) {
            case 1: {
                if (this.jBy == null) {
                    bl = false;
                    break;
                }
                if (this.jBy.bu() == null) {
                    bl = false;
                    break;
                }
                assert (this.jBy != null);
                assert (this.jBy.bu() != null);
                ayb2.bp = this.jBy.bu().getGUID();
                ayb2.OB = this.jBy.getGUID();
                ayb2.boW = this.boW;
                break;
            }
            case 2: {
                if (this.jBy == null) {
                    bl = false;
                    break;
                }
                if (this.jBy.bu() == null) {
                    bl = false;
                    break;
                }
                assert (this.jBy != null);
                assert (this.jBy.bu() != null);
                ayb2.bp = this.jBy.bu().getGUID();
                ayb2.OB = this.jBy.getGUID();
                ayb2.boW = this.boW;
                break;
            }
            default: {
                bl = false;
            }
        }
        if (!bl) {
            jme jme2 = (jme)this.MessageDelegator.a(20994, this.getGUID(), ayb2.cC());
            this.MessageDelegator.a((SFMessageBase)ayb2, (SFMessageBase)jme2);
            jme2.jva = null;
            this.MessageDelegator.w((SFMessageBase)jme2);
            return;
        }
        ayb2.hD(bvd.cVY);
        this.MessageDelegator.w((SFMessageBase)ayb2);
    }

    private void a(aaa aaa2) {
        if (aaa2.abF == null) {
            return;
        }
        if (this.hXp.aIr() == null) {
            return;
        }
        aaa2.l(this.GUID);
        aaa2.hD(bvd.cZm);
        aaa2.L = this.hXp.aIr();
        aaa2.ObjectType = 0;
        aaa2.dT = this.kQ();
        this.MessageDelegator.w((SFMessageBase)aaa2);
    }

    public kpe bRd() {
        return this.jBQ;
    }

    public int bRe() {
        return this.aZh;
    }

    public void fz(int n) {
        this.aZh = n;
    }

    public int bRf() {
        return this.aZi;
    }

    public void fA(int n) {
        this.aZi = n;
    }

    public fiu bRg() {
        return this.jBP;
    }

    public bxw bRh() {
        return this.jBJ;
    }

    public igf[] bRi() {
        return this.gjr;
    }

    public void b(igf[] igfArray) {
        if (igfArray == null) {
            this.gjr = null;
            return;
        }
        this.gjr = new igf[igfArray.length];
        for (int i = 0; i < igfArray.length; ++i) {
            this.gjr[i] = igfArray[i].bDK();
            this.gjr[i].ID = i + 1;
        }
    }

    public SFGUID kP() {
        return this.HV;
    }

    public SFGUID bRj() {
        return this.boW;
    }

    public void kY(SFGUID sFGUID) {
        this.boW = sFGUID;
    }

    public int getAlignment() {
        return this.jBI.getAlignment();
    }

    public boolean bRk() {
        return this.jBI.bRk();
    }

    public final lkh bRl() {
        return this.jBI;
    }

    public final mcq cmQ() {
        return this.lLm;
    }

    public void cwx() {
        if (this.MessageDelegator != null) {
            this.lFT = this.MessageDelegator.aKo().getTimeInMillis();
            this.jBI.cwx();
        }
    }

    public void bRm() {
        this.bRp();
    }

    public void bRn() {
        if (this.jBy == null) {
            assert (false) : "CharacterObject is null";
            return;
        }
        SFGUID sFGUID = this.jBy.getGUID();
        yf yf2 = (yf)this.MessageDelegator.a(11068, this.GUID, bvd.cWm);
        yf2.mv = this.HV;
        yf2.OB = sFGUID;
        this.MessageDelegator.w((SFMessageBase)yf2);
        SFGUID sFGUID2 = bvd.i((SFGUID)bvd.cWm, (int)65534);
        yf2 = (yf)this.MessageDelegator.a(11068, this.GUID, sFGUID2);
        yf2.mv = this.HV;
        yf2.OB = sFGUID;
        this.MessageDelegator.w((SFMessageBase)yf2);
        lfj lfj2 = (lfj)this.MessageDelegator.a(26883, this.getGUID(), bvd.cWd);
        lfj2.NodeID = this.uD();
        lfj2.hFC = sFGUID;
        lfj2.kT = this.GUID;
        this.MessageDelegator.d((SFMessageBase)lfj2);
    }

    public void bRo() {
        this.bRp();
        this.ac(this.MessageDelegator.yx());
        if (!this.jBH.bfI()) {
            return;
        }
        alu alu2 = (alu)this.MessageDelegator.a(17948, this.GUID, this.jBH.bfH().GUID);
        alu2.aHp = this.jBy.bu().getGUID();
        this.MessageDelegator.w((SFMessageBase)alu2);
    }

    private void bRp() {
        if (this.fev.isEmpty()) {
            return;
        }
        int n = this.fev.size();
        for (int i = 0; i < n; ++i) {
            this.jBy.receiveMessage((SFMessageBase)this.fev.get(i));
        }
        this.fev.clear();
    }

    private void a(klb klb2) {
        if (this.bQJ() && this.jBy.iH().LI().isAlive()) {
            this.jBy.receiveMessage((SFMessageBase)klb2);
        } else {
            this.fev.add(klb2);
        }
    }

    private void a(cut cut2) {
        if (this.jBy != null && this.bQJ() && this.jBy.iH().LI().isAlive()) {
            this.jBy.receiveMessage((SFMessageBase)cut2);
        }
    }

    public jul bRq() {
        return this.jBE;
    }

    public SFGUID uz() {
        return this.jBH.bfH().GUID;
    }

    private void bRr() {
        eet eet2 = (eet)this.MessageDelegator.a(12049, this.boW, bvd.cVY);
        eet2.RV = 3;
        eet2.FirstName = this.kV;
        eet2.LastName = this.kW;
        this.MessageDelegator.w((SFMessageBase)eet2);
    }

    public long bRs() {
        return this.hXp.aoL();
    }

    public void y(long l) {
        this.hXp.m(l);
    }

    public void k(gf gf2) {
        this.fk = gf2;
    }

    public gf bRt() {
        return this.fk;
    }

    public List bRu() {
        return this.jCa;
    }

    public String getUserName() {
        return this.ehR;
    }

    public int cB() {
        return this.gP;
    }

    public void D(String string, int n) {
        this.ehR = string;
        this.gP = n;
    }

    public String bRv() {
        return this.OO;
    }

    public void pw(String string) {
        this.OO = string;
    }

    public void d(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        if (this.jBx.ordinal() == sFPlayerAccessLevelType.ordinal()) {
            return;
        }
        this.jBx = sFPlayerAccessLevelType;
        if (this.jBy != null) {
            this.jBy.aup().az(1136, this.jBx.ordinal());
        }
    }

    public SFPlayerAccessLevelType bRw() {
        return this.jBx;
    }

    public gmc bRx() {
        return this.jBH;
    }

    public void V(SFGUID sFGUID) {
        this.HV = sFGUID;
    }

    private void s(int n, String string) {
        SFGUID sFGUID = new SFGUID(n, 1800, 1);
        fjo fjo2 = (fjo)this.MessageDelegator.b(265, this.getGUID(), sFGUID);
        fjo2.ml = string;
        this.MessageDelegator.b((SFMiddlewareMessage)fjo2);
        dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("sendClientDisconnectMessage() : Client = " + fjo2.alC() + ", Reason = " + string));
    }

    public String toString() {
        return "PSOGUID = " + this.GUID + ", PlayerFirstName = " + this.kV + ", PlayerLastName = " + this.kW + ", CharacterRace = " + this.kX + ", CharacterSex" + this.kY;
    }

    public List bRy() {
        if (this.jCq.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        Iterator iterator = this.jCq.iterator();
        while (iterator.hasNext()) {
            gms gms2 = (gms)iterator.next();
            buk buk2 = (buk)gms2.fGJ;
            iterator.remove();
            if (buk2.zu()) {
                buk buk3 = this.c(arrayList, buk2.br());
                if (buk3 == null) {
                    arrayList.add(buk2);
                    continue;
                }
                int n = buk3.eo() + buk2.eo();
                buk3.aa(n);
                this.dv(buk2.getGUID());
                continue;
            }
            arrayList.add(buk2);
        }
        return arrayList;
    }

    public gkw[] bRz() {
        if (this.jCr.isEmpty()) {
            return null;
        }
        gkw[] gkwArray = new gkw[this.jCr.size()];
        int n = this.jCr.size();
        for (int i = 0; i < n; ++i) {
            gms gms2 = (gms)this.jCr.get(i);
            gkwArray[i] = (gkw)gms2.fGJ;
        }
        this.jCr.clear();
        return gkwArray;
    }

    public void H(buk buk2) {
        assert (buk2 != null);
        if (!this.jCq.isEmpty()) {
            int n = this.jCq.size();
            for (int i = 0; i < n; ++i) {
                gms gms2 = (gms)this.jCq.get(i);
                if (!((buk)gms2.fGJ).getGUID().equals((Object)buk2.getGUID())) continue;
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("handleRemovedItem() Trying to add duplicate item to the RemovedItems list in " + this.GUID));
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("handleRemovedItem() Existing: " + gms2.fGJ));
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("handleRemovedItem() New: " + buk2));
                assert (false);
                return;
            }
        }
        double d = this.MessageDelegator.yx().TotalTime + 300.0;
        this.jCq.add(new gms((Object)d, (Object)buk2));
    }

    public void e(gkw gkw2) {
        assert (gkw2 != null);
        double d = this.MessageDelegator.yx().TotalTime + 300.0;
        this.jCr.add(new gms((Object)d, (Object)gkw2));
    }

    public void bRA() {
        this.jCr.clear();
        if (this.jCq.isEmpty()) {
            return;
        }
        for (gms gms2 : this.jCq) {
            buk buk2 = (buk)gms2.fGJ;
            this.dv(buk2.getGUID());
        }
        this.jCq.clear();
    }

    private void bA(double d) {
        gms gms2 = (gms)this.jCq.getFirst();
        if ((Double)gms2.fGI > d) {
            return;
        }
        Iterator iterator = this.jCq.iterator();
        while (iterator.hasNext()) {
            gms2 = (gms)iterator.next();
            if ((Double)gms2.fGI > d) {
                return;
            }
            iterator.remove();
            buk buk2 = (buk)gms2.fGJ;
            this.dv(buk2.getGUID());
        }
    }

    private void bB(double d) {
        gms gms2 = (gms)this.jCr.getFirst();
        if ((Double)gms2.fGI > d) {
            return;
        }
        Iterator iterator = this.jCr.iterator();
        while (iterator.hasNext()) {
            gms2 = (gms)iterator.next();
            if ((Double)gms2.fGI > d) {
                return;
            }
            iterator.remove();
        }
    }

    private buk c(List list, int n) {
        if (list.isEmpty()) {
            return null;
        }
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            buk buk2 = (buk)list.get(i);
            if (buk2.br() != n) continue;
            return buk2;
        }
        return null;
    }

    private void a(gnw gnw2) {
        switch (gnw2.FO) {
            case 8: {
                if (this.jBQ == null) break;
                this.jBQ.hy(false);
                break;
            }
            case 4: 
            case 13: 
            case 20: 
            case 22: 
            case 23: {
                if (this.jBy == null) break;
                this.jBy.receiveMessage((SFMessageBase)gnw2);
                break;
            }
            case 18: {
                SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID());
                if (!gnw2.hwl) {
                    if (this.jBU == null) {
                        this.a(sFGUID, "Newbie protection is already enabled for '" + this.kQ() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
                        return;
                    }
                    this.jBU.amT();
                    this.a(sFGUID, "Newbie protection disabled for '" + this.kQ() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                    break;
                }
                if (!gnw2.hwl) break;
                if (this.jBU == null) {
                    this.Z(86400.0);
                    this.a(sFGUID, "Newbie protection enabled for '" + this.kQ() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                    break;
                }
                if (this.jBU.ur()) {
                    this.a(sFGUID, "Newbie protection already enabled for '" + this.kQ() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
                    return;
                }
                this.jBU.amS();
                this.a(sFGUID, "Newbie protection enabled for '" + this.kQ() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                break;
            }
            case 17: {
                SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID());
                if (this.jBU == null) {
                    this.Z(gnw2.hwj);
                    this.a(sFGUID, "Newbie protection set to " + gnw2.hwj + " seconds for '" + this.kQ() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                    break;
                }
                this.jBU.Z((double)gnw2.hwj);
                this.a(sFGUID, "Newbie protection set to " + gnw2.hwj + " seconds for '" + this.kQ() + "'", SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                break;
            }
            case 27: {
                String[] stringArray;
                String string = gnw2.hwi;
                if (string == null || (stringArray = string.split(" ")) == null || stringArray.length != 2) break;
                String string2 = stringArray[0];
                String string3 = stringArray[1];
                if (string2 == null || string3 == null) {
                    assert (false);
                    return;
                }
                String string4 = this.kV;
                String string5 = this.kW;
                lgu lgu2 = (lgu)this.MessageDelegator.a(26890, this.getGUID(), bvd.cWd);
                lgu2.kT = this.getGUID();
                lgu2.liI = this.kV + " " + this.kW;
                this.MessageDelegator.w((SFMessageBase)lgu2);
                this.kV = string2;
                this.kW = string3;
                if (!this.Initialized || this.jBy == null) break;
                this.a("Your in game name changed from " + string4 + " " + string5 + " to " + string2 + " " + string3, SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                this.bRr();
                if (this.jBy.bu() == null) break;
                this.jBy.Kx().lY(this.kQ());
                break;
            }
            case 39: {
                if (this.jBQ != null) {
                    gnw2.hwi = this.jBQ.wC();
                }
                gnw2.hD(gnw2.cC());
                gnw2.l(this.GUID);
                gnw2.FO = 40;
                this.MessageDelegator.w((SFMessageBase)gnw2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFPersistentSessionObject", (String)("handleCommandGameMasterMessage() Unknown type: " + gnw2.FO));
            }
        }
    }

    private final void a(ql ql2) {
        if (this.jBN == null) {
            this.jBN = new kme(this);
            this.jBN.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.jBN);
        }
        this.jBN.receiveMessage((SFMessageBase)ql2);
    }

    private void dv(SFGUID sFGUID) {
        assert (sFGUID != null);
        aon aon2 = (aon)this.MessageDelegator.a(1027, this.GUID, sFGUID);
        aon2.aMl = aon.aMk;
        this.MessageDelegator.w((SFMessageBase)aon2);
    }

    public long bPS() {
        return this.jzw;
    }

    public void x(long l) {
        this.jzw = l;
    }

    public final icm bRB() {
        return this.fAQ;
    }

    public final hxe bRC() {
        return this.jBR;
    }

    public final kql bRD() {
        return this.jBS;
    }

    public double bRE() {
        return this.jBO;
    }

    public void Z(double d) {
        if (this.jBU == null) {
            this.jBU = new dae(this);
            this.jBU.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.jBU);
        }
        this.jBU.Z(d);
    }

    public void bRF() {
        if (this.jBU != null) {
            this.MessageDelegator.bv(this.jBU.getGUID());
            this.jBU = null;
        }
    }

    public double bRG() {
        if (this.jBU == null) {
            return 0.0;
        }
        return this.jBU.amV();
    }

    private void a(dfs dfs2) {
        if (this.jCs != null) {
            dkh.c((int)5, (String)"handleSystemCharacterCleanupRequest", (String)("Already processing a cleanup request from " + this.jCs + " - Can't process new request from " + dfs2.cC()));
            jr jr2 = (jr)this.MessageDelegator.a(11103, this.getGUID(), dfs2.cC());
            jr2.pq = 3;
            this.MessageDelegator.d((SFMessageBase)jr2);
            assert (false);
            return;
        }
        this.jCs = dfs2.cC();
        this.bQG();
    }

    private void Fn(int n) {
        if (this.jCs == null) {
            dkh.c((int)5, (String)"characterDeletionCompleted", (String)("PendingCleanupRequestGUID == null for " + (Object)((Object)this)));
            assert (false);
            return;
        }
        jr jr2 = (jr)this.MessageDelegator.a(11103, this.getGUID(), this.jCs);
        jr2.pq = n;
        this.MessageDelegator.d((SFMessageBase)jr2);
        this.jCs = null;
    }

    public hiy bRH() {
        return this.jBK;
    }

    private void b(hgt hgt2) {
        if (this.jBy != null && this.jBy.isInitialized() && !this.jBy.isCleanedUp()) {
            this.jBy.receiveMessage((SFMessageBase)hgt2);
        } else {
            ijy ijy2 = (ijy)this.MessageDelegator.a(26635, this.getGUID(), hgt2.cC());
            ijy2.bu = hgt2.bu;
            ijy2.hXg = hgt2.hXg;
            ijy2.iUt = false;
            this.MessageDelegator.d((SFMessageBase)ijy2);
        }
    }

    private void b(ijy ijy2) {
        if (this.jBy != null && this.jBy.isInitialized() && !this.jBy.isCleanedUp()) {
            this.jBy.receiveMessage((SFMessageBase)ijy2);
        }
    }

    private void a(ahl ahl2) {
        if (this.jBy != null && this.jBy.isInitialized() && !this.jBy.isCleanedUp()) {
            this.jBy.receiveMessage((SFMessageBase)ahl2);
        }
    }

    public void bRI() {
        hrw hrw2 = (hrw)this.MessageDelegator.a(7181, this.getGUID(), bvd.cEh);
        hrw2.M = this.getGUID().getObjectSpaceGUID();
        this.MessageDelegator.d((SFMessageBase)hrw2);
    }

    public final axc bRJ() {
        return this.jBY;
    }

    public void aKS() {
        if (this.lKi != null) {
            this.lKi.aKS();
        }
    }

    private void a(hmq hmq2) {
        if (hmq2.kT == null) {
            dkh.c((int)5, (String)"SFPersistentSessionObject", (String)"handleSystemCharacterRemovalNotification:  PSO GUID IS NULL.");
            assert (false);
            return;
        }
        if (this.jCa.remove(hmq2.kT)) {
            // empty if block
        }
    }

    public final eyz cwy() {
        return this.lKi;
    }

    public final void pX(boolean bl) {
        this.cJz = bl;
    }

    public final boolean IM() {
        return this.cJz;
    }

    public double cwz() {
        return this.lFT;
    }

    public void a(fnt fnt2) {
        this.lFT = fnt2.cwa();
        if (this.lKi != null) {
            this.lKi.a(fnt2.cvJ(), fnt2.cqf(), fnt2.cvT(), fnt2.cvY(), fnt2.cvZ());
        }
    }

    private void a(mbs mbs2) {
        if (mbs2.bVK() == 1) {
            this.cJz = mbs2.cwd();
        }
        mby mby2 = (mby)this.MessageDelegator.a(11115, this.GUID, mbs2.cC());
        this.MessageDelegator.a((SFMessageBase)mbs2, (SFMessageBase)mby2);
        mby2.qa(this.cJz);
        this.MessageDelegator.w((SFMessageBase)mby2);
    }
}

