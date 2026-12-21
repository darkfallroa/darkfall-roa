// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.webgate.Filters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class beo
extends knc
implements gog {
    private cub cmC = null;
    private cat aEK = null;
    private ajt cmD = null;
    private final bkw cmE;
    private knq cmF = null;
    private fba aEM = null;
    private fcn cmG = null;
    private kms cmH = null;
    private fjr cmI = null;
    private aqr cmJ = null;
    private jis aDy = null;
    private kse cmK = null;
    private fwz cmL = null;
    private SFGUID aEO = null;
    private boolean aEP = false;
    private boolean aEQ = false;
    private double cmM = 0.0;
    private static final Random cmN = new Random();
    private static final int cmO = -600;
    private int cmP = 1;
    private Map cmQ = null;
    private ihx cmR = null;
    private Map cmS;
    private int cmT = 0;
    private gzd cmU;
    private static final int cmV = -2;
    private static final int cmW = -3;
    private static final int cmX = -4;
    private static final int lHr = -5;
    private boolean cmY = false;
    private SFVector3 cmZ = null;
    private float cna = 0.0f;
    private SFVector3 cnb = null;
    private SFGUID cnc = null;
    private int cnd = 0;
    private final Map cne = kvs.cgz();
    private int cnf = 0;
    private int cng = 0;
    private int cnh = 0;
    private Map cni = null;
    private Map cnj = null;
    private Map cnk = null;
    private Map cnl = null;
    private Map cnm = null;
    private Map cnn = null;
    private Map cno = null;
    private Map cnp = null;
    private Map cnq = null;
    private Map cnr = null;
    private Map cns = null;
    private Map cnt = null;
    private Map cnu = null;
    private Map cnv = null;
    private Map cnw = null;
    private Map cnx = null;
    private Map cny = null;
    private gnw cnz = null;
    private Set cnA = null;
    private int lHs = 0;
    private Map lHt = null;

    public beo() {
        super(true);
        this.cmC = new cub();
        this.aEK = new cat((drx)((Object)this));
        this.cmE = new bkw((knc)this);
        this.aEM = new fba();
        this.cmG = new fcn();
        this.cmI = new fjr(this);
        this.cmL = new fwz(this);
    }

    public final cub Ks() {
        return this.cmC;
    }

    public final cat yf() {
        return this.aEK;
    }

    public final ajt Kt() {
        return this.cmD;
    }

    public final void a(ajt ajt2) {
        this.cmD = ajt2;
    }

    public final lmp eQ() {
        return this.cmE;
    }

    public final gsz iC() {
        return this.cmF;
    }

    public final exn eR() {
        return this.aEM;
    }

    public final void a(exn exn2) {
        this.aEM = (fba)exn2;
    }

    public final ked ED() {
        return this.cmG;
    }

    public final void a(ked ked2) {
        this.cmG = (fcn)ked2;
    }

    public final fjr Ku() {
        return this.cmI;
    }

    public final aqr Kv() {
        return this.cmJ;
    }

    public final jis Kw() {
        return this.aDy;
    }

    public final void b(jis jis2) {
        this.aDy = jis2;
    }

    public final arw yg() {
        return this.cmK;
    }

    public final hnd Kx() {
        if (!(this.cmK instanceof hnd)) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("getSessionObjectPlayer() SessionObject is not a sessionobjectplayer for " + this.GUID));
            return null;
        }
        return (hnd)this.cmK;
    }

    public final void a(arw arw2) {
        this.cmK = (kse)arw2;
    }

    public final fwz Ky() {
        return this.cmL;
    }

    private boolean Kz() {
        if (this.cmG == null) {
            return true;
        }
        return this.cmG.Kz();
    }

    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.aEK != null) {
            this.aEK.doTick(sFGameTime);
        }
        this.cmF.doTick(sFGameTime);
        this.aEM.doTick(sFGameTime);
        if (this.cmH != null) {
            this.cmH.b(sFGameTime, this.Kz());
        }
        if (this.cmJ != null && this.atE() && this.bu() != null) {
            this.cmJ.doTick(sFGameTime);
        }
        if (this.cmM > 0.0 && this.aDy != null && this.cmM < sFGameTime.TotalTime) {
            this.cmM = 0.0;
            hsk hsk2 = (hsk)this.MessageDelegator.b(282, this.getGUID(), bvd.f((SFGUID)this.getGUID(), (int)this.aDy.uD(), (int)this.aDy.getGUID().getObjectSpaceGUID()));
            hsk2.OH = false;
            hsk2.iE = 1;
            hsk2.iyp = null;
            this.MessageDelegator.b((SFMiddlewareMessage)hsk2);
        }
    }

    public void a(SFMessageBase sFMessageBase, fxo fxo2) {
        if (this.cmS == null) {
            this.cmS = kvs.cgz();
        }
        ++this.cmT;
        this.cmS.put(this.cmT, sFMessageBase);
        icx icx2 = (icx)this.MessageDelegator.a(26884, this.getGUID(), bvd.cWd);
        icx2.bu = this.cmT;
        icx2.dzq = fxo2;
        this.MessageDelegator.d((SFMessageBase)icx2);
    }

    private final void b(fgk fgk2) {
        switch (fgk2.bu) {
            case -2: {
                this.c(fgk2);
                break;
            }
            case -3: {
                this.d(fgk2);
                break;
            }
            case -4: {
                this.e(fgk2);
                break;
            }
            default: {
                SFMessageBase sFMessageBase = (SFMessageBase)this.cmS.remove(fgk2.bu);
                this.a(sFMessageBase, fgk2.dzq, fgk2.gbP);
            }
        }
    }

    public void KA() {
        if (this.cmE == null) {
            return;
        }
        this.cmE.KA();
    }

    public void d(loa loa2) {
        super.d(loa2);
        this.cmI.a((fgx)loa2);
    }

    public void initialize() {
        DfMeleeCritical.initialize(this);
        super.initialize();
        if (cmN.nextDouble() >= 0.5) {
            this.cmM = this.MessageDelegator.yx().TotalTime + cmN.nextDouble() * 3600.0 + 1800.0;
        }
        assert (this.aEM.aKg() == null);
        assert (this.aEM.rK().aKg() == null);
        if (ResourceTree.isDescendant(this.br(), lft.kYb)) {
            this.aEK.R(this.MessageDelegator.yx().TotalTime);
            this.aEK.X(352, 416);
            this.aEK.X(384, 448);
            this.aEK.X(400, 464);
            if (this.aup().jr(1504)) {
                this.aEK.aaU();
            }
        }
        this.cmC.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.cmC);
        if (this.aDy != null) {
            this.cmC.a(this.aDy.bRi());
        }
        this.j(1035, this.GUID, this.cmC.getGUID());
        if (this.aDy == null) {
            String string = this.aup().px(1328);
            this.cmF = new knq(this, string);
        } else {
            this.cmF = new knq(this, this.aDy.kQ());
        }
        this.cmF.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.cmF);
        ((jua)this.aEM.rK()).b(this.cmG);
        this.cmG.setGUID(this.MessageDelegator.DT());
        this.cmG.a((rw)this);
        this.MessageDelegator.a((kof)this.cmG);
        this.j(1034, this.GUID, this.cmG.getGUID());
        this.aEM.a((czu)this);
        this.aEM.setObjectType(118);
        this.MessageDelegator.a((kof)this.aEM);
        this.j(1032, this.GUID, this.aEM.getGUID());
        for (kor kor2 : this.HM.bWP().values()) {
            this.MessageDelegator.a((kof)kor2);
        }
        this.cmE.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.cmE);
        if (this.aDy != null) {
            this.aEM.rK().nU(true);
            this.aEM.rK().nW(true);
        }
        this.cmJ = new aqr();
        this.cmJ.setGUID(this.MessageDelegator.DT());
        this.cmJ.b(this);
        this.MessageDelegator.a((kof)this.cmJ);
        this.cmI.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)this.cmI);
        this.cmI.aQu();
        this.cmR = new ihx(this);
        DfMeleeCritical.publishInitial(this);
        DfExperience.initializePlayer(this);
    }

    public final boolean KB() {
        return this.aDy == null && lft.Kj(this.br());
    }

    public void KC() {
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            this.aup().b(2, dsy2);
        }
    }

    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 282: {
                this.a((hsk)sFMiddlewareMessage);
                break;
            }
            case 260: {
                this.g((ekn)sFMiddlewareMessage);
                break;
            }
            case 270: {
                this.a((dky)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(hsk hsk2) {
        int n;
        if (!hsk2.OH || hsk2.iyp == null || hsk2.iE != 1) {
            return;
        }
        try {
            n = Integer.parseInt(hsk2.iyp);
        }
        catch (NumberFormatException numberFormatException) {
            n = -1;
        }
        if (n != this.aDy.bRw().ordinal()) {
            jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
            jlr2.gP = 0;
            jlr2.M = this.aDy.getGUID().getObjectSpaceGUID();
            jlr2.jKd = "AL " + n + " " + this.aDy.bRw().ordinal();
            jlr2.a(SFMiddlewareLogMessage.LogEventType.Account);
            jlr2.a(SFMiddlewareLogMessage.LogEventSubType.Account_SuspiciousEvent);
            this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
        }
    }

    private void a(SFMessageBase sFMessageBase, fxo fxo2, gtk[] gtkArray) {
        switch (sFMessageBase.caF()) {
            case 16640: {
                this.cmR.a((dfi)sFMessageBase, fxo2, gtkArray);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
            }
        }
        super.receiveResponse(sFResponseBase);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 5120: 
            case 20480: {
                this.cmE.receiveMessage(sFMessageBase);
                return;
            }
            case 16896: {
                if (this.aDy != null) {
                    this.aDy.receiveMessage(sFMessageBase);
                }
                return;
            }
            case 4864: 
            case 18432: {
                this.cmJ.receiveMessage(sFMessageBase);
                return;
            }
            case 22784: {
                this.cmC.receiveMessage(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            case 1028: {
                if (((djh)sFMessageBase).bu == this.aDy.getGUID().getObjectSpaceGUID()) {
                    this.b((djh)sFMessageBase);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            case 2305: 
            case 2315: {
                SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)this.cmK.kP().getNodeID());
                sFMessageBase.hD(sFGUID);
                this.MessageDelegator.w(sFMessageBase);
                break;
            }
            case 9222: {
                this.a((zq)sFMessageBase);
                break;
            }
            case 11010: {
                this.a((arj)sFMessageBase);
                break;
            }
            case 11052: {
                if (this.cmK == null) {
                    return;
                }
                this.cmK.receiveMessage(sFMessageBase);
                break;
            }
            case 11062: {
                this.cmK.receiveMessage(sFMessageBase);
                break;
            }
            case 11048: {
                this.a((dtz)sFMessageBase);
                break;
            }
            case 11078: {
                this.a((bc)sFMessageBase);
                break;
            }
            case 4354: {
                this.a((dzr)sFMessageBase);
                break;
            }
            case 4357: {
                this.a((idt)sFMessageBase);
                break;
            }
            case 18734: {
                this.a((kkl)sFMessageBase);
                break;
            }
            case 26632: {
                this.a((guq)sFMessageBase);
                break;
            }
            case 26633: {
                this.b((cbz)sFMessageBase);
                break;
            }
            case 26885: {
                this.b((fgk)sFMessageBase);
                break;
            }
            case 26888: {
                this.a((laz)sFMessageBase);
                break;
            }
            case 26889: {
                this.a((jab)sFMessageBase);
                break;
            }
            case 26634: 
            case 26635: 
            case 26636: {
                if (this.cmU == null) {
                    this.cmU = new gzd(this);
                    this.cmU.setGUID(this.MessageDelegator.DT());
                    this.MessageDelegator.a((kof)this.cmU);
                }
                sFMessageBase.hD(this.cmU.getGUID());
                this.MessageDelegator.y(sFMessageBase);
                break;
            }
            case 8002: {
                if (this.cmR == null) break;
                this.cmR.a((ikb)sFMessageBase);
                break;
            }
            case 13826: {
                this.a((iiy)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 13846: {
                this.b((gwe)sFMessageBase);
                break;
            }
            case 13844: {
                this.b((ktm)sFMessageBase);
                break;
            }
            case 18703: {
                this.a((hms)sFMessageBase);
                break;
            }
            case 18721: {
                this.a((dpf)sFMessageBase);
                break;
            }
            case 11034: {
                this.b((lpv)sFMessageBase);
                break;
            }
            case 18738: {
                this.a((efm)sFMessageBase);
                break;
            }
            case 18719: {
                this.a((ixc)sFMessageBase);
                break;
            }
            case 24850: {
                this.a((bkj)sFMessageBase);
                break;
            }
            case 24846: {
                this.a((lix)sFMessageBase);
                break;
            }
            case 8003: {
                this.a((gbr)sFMessageBase);
                break;
            }
            case 8004: {
                this.a((evz)sFMessageBase);
                break;
            }
            case 6163: {
                if (this.cmH == null) {
                    this.cmH = new kms(this.bu(), this.MessageDelegator, this.GUID, bvd.i((SFGUID)this.GUID, (int)this.cmK.kP().getNodeID()));
                }
                this.cmH.a((jsu)sFMessageBase);
                break;
            }
            case 2332: {
                anq anq2 = (anq)sFMessageBase;
                if (anq2.aKN == SFChatConstants.ChatMessageTarget.CHATTARGET_CLAN.ordinal()) {
                    if (this.aDy != null && this.aDy.nu() != null) {
                        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, this.aDy.nu());
                        heu2.a(anq2.Ap());
                        heu2.aKO = anq2.aKO;
                        heu2.aKO[anq2.aKO.length - 1] = new fsj(this.aDy.kQ());
                        this.MessageDelegator.w((SFMessageBase)heu2);
                        break;
                    }
                    SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)sFMessageBase.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                    heu heu3 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
                    heu3.a(SFChatConstants.ChatNotificationType.NOTIFICATION_NO_CLAN);
                    this.MessageDelegator.w((SFMessageBase)heu3);
                    break;
                }
                if (anq2.aKN == SFChatConstants.ChatMessageTarget.CHATTARGET_PARTY.ordinal()) {
                    if (this.aDy != null && this.aDy.uz() != null) {
                        heu heu4 = (heu)this.MessageDelegator.a(2305, this.GUID, this.aDy.uz());
                        heu4.a(anq2.Ap());
                        heu4.aKO = anq2.aKO;
                        heu4.aKO[anq2.aKO.length - 1] = new fsj(this.aDy.kQ());
                        this.MessageDelegator.w((SFMessageBase)heu4);
                        break;
                    }
                    SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)sFMessageBase.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                    heu heu5 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
                    heu5.a(SFChatConstants.ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY);
                    this.MessageDelegator.w((SFMessageBase)heu5);
                    break;
                }
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("receiveMessage() : CASE -> SFCHAT_GLOBAL_NOTIFICATION_MESSAGE :: Unhandled Notification Sub-Type Received! Sub-Type: " + anq2.aKN));
                assert (false);
                break;
            }
            case 11115: {
                this.a((mby)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void xI() {
        this.cmI.aQt().xI();
    }

    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.MessageDelegator.bv(this.cmE.getGUID());
        this.MessageDelegator.bv(this.cmF.getGUID());
        if (this.cmC != null) {
            this.MessageDelegator.bv(this.cmC.getGUID());
        }
        if (this.cmJ != null) {
            this.cmJ.BM();
            this.MessageDelegator.bv(this.cmJ.getGUID());
        }
        if (this.aEM != null) {
            this.MessageDelegator.bv(this.aEM.getGUID());
        }
        if (this.cmG != null) {
            this.MessageDelegator.bv(this.cmG.getGUID());
        }
        if (this.cmI != null) {
            this.MessageDelegator.bv(this.cmI.getGUID());
        }
    }

    protected final void a(int n, boolean bl, apm apm2) {
        hnd hnd2;
        if ((n & 0x80) > 0 && this.aDy != null && this.aDy.nu() != null) {
            apm2.L = this.aDy.nu();
        }
        if ((n & 0x200) > 0 && this.cmK != null && (hnd2 = this.Kx()) != null && hnd2.bsI() != null) {
            apm2.aNR = hnd2.bsI().getGUID();
        }
        super.a(n, bl, apm2);
    }

    private void a(zq zq2) {
        if (zq2.ac() == -1) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"getInventoryItemDropPosition() MessageTag is invalid.");
            return;
        }
        if (zq2.aaC == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"getInventoryItemDropPosition() TargetGUID is null.");
            return;
        }
        if (this.aDy == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("getInventoryItemDropPosition() PersistentSessionObject is null in " + this.GUID));
            return;
        }
        boolean bl = this.aDy.gU(zq2.aaC);
        cqb cqb2 = (cqb)this.MessageDelegator.a(9223, this.GUID, zq2.cC());
        cqb2.j(zq2.ac());
        cqb2.dTg = bl;
        this.MessageDelegator.d((SFMessageBase)cqb2);
    }

    private void a(arj arj2) {
        keb keb2 = arj2.aYI;
        if (keb2 == null) {
            return;
        }
        if (arj2.aYJ == null) {
            return;
        }
        this.acE.b(arj2.aYJ);
        this.acE.LC().a(keb2, true, false);
    }

    private void a(bc bc2) {
        if (bc2.bJ == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleSystemMessagePayloadMessage() Payload is null.");
            return;
        }
        if (this.aDy != null && !this.aDy.bRw().hasMessagePayloadAccess(bc2.bJ)) {
            return;
        }
        switch (bc2.bJ.caC()) {
            case 6162: {
                bc2.bJ.hD(bvd.cWq);
            }
        }
        this.MessageDelegator.w(bc2.bJ);
    }

    private void a(dtz dtz2) {
        SFVector3 sFVector3 = null;
        if (dtz2.FP) {
            sFVector3 = this.aDy.bRd().aGL();
        } else {
            sFVector3 = this.aDy.bRB().bBp();
            if (sFVector3 == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemTeleportMessage() " + this.GUID + " has no house."));
                return;
            }
        }
        bts bts2 = (bts)this.MessageDelegator.a(11052, this.GUID, this.cmK.getGUID());
        bts2.a(SFSessionObjectPlayer.LimboStates.TELEPORTING);
        bts2.Position = sFVector3;
        bts2.cQt = dtz2.cQt;
        this.cmK.receiveMessage((SFMessageBase)bts2);
    }

    public void a(efr efr2) {
        if (this.cmK == null) {
            return;
        }
        super.a(efr2);
        if (efr2.getType() == 352) {
            if (!this.atE()) {
                return;
            }
            if (this.KL()) {
                if (hpf.iuh || this.KB()) {
                    this.b(efr2);
                } else {
                    this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DYING);
                }
            } else {
                this.b(efr2);
            }
        }
    }

    public final void a(efr efr2, float f) {
        super.a(efr2, f);
        this.cmI.a(efr2, f);
    }

    public void KD() {
        if (this.cmH != null) {
            this.cmH.finish();
        }
        super.KD();
        if (this.acE.LJ()) {
            assert (!this.aEP);
            this.aEP = true;
        } else {
            this.cmK.CD();
        }
    }

    public void cn(boolean bl) {
        assert (this.aEO == null);
        if (this.cmH != null) {
            this.cmH.finish();
        }
        super.cn(bl);
        float f = 10.0f;
        if (this.aDy != null && !this.aDy.bQJ()) {
            f = 1.0f;
        }
        if (f == 0.0f) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handlePlayerObjectDying() DeathAnimationTimerLength is invalid.");
            this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DIED);
            return;
        }
        this.cb(f);
        if (this.cmJ != null) {
            this.cmJ.BM();
        }
        this.cmK.bv(bl);
    }

    public void KE() {
        assert (this.aEO == null);
        if (this.cmH != null) {
            this.cmH.finish();
        }
        super.KE();
        int n = 0;
        n = knm.kCk ? 4 : 3;
        float f = gdt.vF(n);
        if (f == 0.0f) {
            this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DIED);
            return;
        }
        this.cb(f);
        this.baZ().aIQ().biR();
        if (this.cmJ != null) {
            this.cmJ.BM();
        }
        this.cmK.C((double)f);
        ((jua)this.aEM.rK()).bUM();
    }

    public void KF() {
        super.KF();
        if (this.cmJ != null) {
            this.cmJ.BM();
        }
    }

    public void KG() {
        assert (this.aEP);
        this.cmK.CD();
        this.aEP = false;
        this.aEQ = false;
    }

    public void KH() {
        super.KH();
        bka bka2 = (bka)this.aup().js(352);
        bka2.ef(true);
        efr efr2 = this.aup().jt(10416);
        if (efr2 == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handlePlayerObjectRevived() Could not find skill level attribute.");
            assert (false);
            bka2.cL(10.0f);
        } else {
            float f = 10.0f + efr2.OX() / 100.0f * 40.0f;
            bka2.cL(f);
        }
        if (this.aEM.rK() instanceof jua) {
            ((jua)this.aEM.rK()).bUQ();
        }
        this.cmK.CE();
    }

    public final void KI() {
        if (this.acE.LI().bBF() != 2) {
            return;
        }
        if (this.aEO == null) {
            return;
        }
        this.cx(this.aEO);
        this.aEO = null;
        this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DYING);
    }

    private void b(efr efr2) {
        fsm fsm2;
        assert (efr2 != null);
        assert (efr2.getType() == 352);
        kcj kcj2 = this.cmF.bjm();
        if (kcj2 == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"checkLifeModeStatus() LastEventOccured is null.");
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"checkLifeModeStatus() Either a bug or someone changed the health through a chatcommand.");
            this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DYING);
            return;
        }
        if (kcj2.Type != 12 && kcj2.Type != 13) {
            if (kcj2 instanceof fsm) {
                if ((efr2.OX() < -10.0f || knm.kBI || knm.kBJ) && this.b(fsm2 = (fsm)kcj2)) {
                    this.cT(lut.lxD);
                    ((jua)this.aEM.rK()).bUO();
                    this.cmF.a(5, fsm2);
                    this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DYING);
                    return;
                }
            } else {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("checkLifeModeStatus(): Event " + kcj2 + " not an effectevent"));
                assert (false);
            }
        }
        if (this.KJ()) {
            if (kcj2 instanceof fsm) {
                fsm2 = (fsm)kcj2;
                this.cmF.a(5, fsm2);
                this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DYING);
            } else {
                this.cmF.c(5, kcj2.IW, kcj2.NG);
                this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DYING);
            }
        } else if (kcj2 instanceof fsm) {
            fsm2 = (fsm)kcj2;
            this.cmF.a(6, fsm2);
            this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_ENTERED_GANKMODE);
        } else {
            this.cmF.c(6, kcj2.IW, kcj2.NG);
            this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_ENTERED_GANKMODE);
        }
    }

    private boolean b(fsm fsm2) {
        return false;
    }

    private boolean c(fsm fsm2) {
        if (!lft.Kn(fsm2.NG)) {
            return false;
        }
        if (!Xl.isDescendant(fsm2.IY, arc.aRG) && !Xl.isDescendant(fsm2.IY, arc.aRI)) {
            return false;
        }
        if (this.cmK.KB()) {
            return false;
        }
        if (knm.kBQ) {
            return false;
        }
        if (knm.kBJ) {
            return true;
        }
        return lbh.ckg().bw(0.1f);
    }

    private boolean KJ() {
        if (this.aDy != null && !this.aDy.bQJ()) {
            return true;
        }
        if (this.acE.LI().bBF() == 5) {
            return true;
        }
        if (!this.acE.LI().bYd()) {
            return true;
        }
        if (this.cmK.KB()) {
            return true;
        }
        if (knm.kBP) {
            return true;
        }
        if (knm.kBQ) {
            return false;
        }
        return lbh.ckg().bw(0.0f);
    }

    private int co(boolean bl) {
        if (lft.Ki(this.br())) {
            if (bl) {
                return lut.lxI;
            }
            return lut.lxH;
        }
        if (bl) {
            return lut.lxG;
        }
        return lut.lxF;
    }

    private void cT(int n) {
        assert (n > 0);
        if (this.bu() == null) {
            return;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        gmp2.setSpecialEffectType(n);
        gmp2.setTargetObjectGUID(this.bu().getGUID());
        gmp2.setTargetPosition(this.bu().getPosition());
        this.MessageDelegator.d((SFMessageBase)gmp2);
    }

    private void a(dzr dzr2) {
        if (dzr2.dt == null) {
            this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DIED);
            this.aEO = null;
            return;
        }
        this.aEO = dzr2.dt;
    }

    private void a(idt idt2) {
        SFGUID sFGUID = idt2.dt;
        if (sFGUID == null) {
            return;
        }
        if (!sFGUID.equals((Object)this.aEO)) {
            return;
        }
        this.aEO = null;
        keb keb2 = this.acE.LI();
        switch (keb2.bBF()) {
            case 2: {
                this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DYING);
                break;
            }
            case 3: {
                this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DIED);
                break;
            }
            default: {
                return;
            }
        }
    }

    protected final void a(fhc fhc2) {
        switch (fhc2.caC()) {
            case 12806: {
                this.a((sc)fhc2);
                break;
            }
            case 12818: {
                this.a((fch)fhc2);
                break;
            }
            case 12821: {
                this.a((jjk)fhc2);
                break;
            }
            case 12828: {
                this.a((jde)fhc2);
                break;
            }
            case 12830: {
                this.a((ghj)fhc2);
                break;
            }
            default: {
                super.a(fhc2);
            }
        }
    }

    private void a(jde jde2) {
        efc efc2;
        SFSkillExtension.ExtensionType extensionType = null;
        boolean bl = true;
        boolean bl2 = false;
        if (jde2.SkillType <= 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCharacterBuySkillExtensionRequest() SkillType is invalid.");
            bl = false;
        } else if (jde2.hnG < 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCharacterBuySkillExtensionRequest() ExtensionTypeOrdinal is invalid.");
            bl = false;
        } else if (!jde2.jwu && (float)jde2.fVV <= 0.0f) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCharacterBuySkillExtensionRequest() Cost is invalid.");
            bl = false;
        } else {
            extensionType = SFSkillExtension.ExtensionType.getExtensionType((int)jde2.hnG);
            efc2 = lji.Lc((int)jde2.SkillType);
            if (extensionType == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCharacterBuySkillExtensionRequest() ExtensionTypeOrdinal is invalid.");
                bl = false;
            } else if (efc2 == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterBuySkillExtensionRequest() No skillextension found for skill '" + Xl.getName(jde2.SkillType) + "'"));
                bl = false;
            } else if (!efc2.d(extensionType)) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterBuySkillExtensionRequest() SkillExtension " + extensionType + " is not defined for skill '" + Xl.getName(jde2.SkillType) + "'"));
                bl = false;
            } else if (jde2.jwu && !this.HM.e(jde2.SkillType, extensionType)) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterBuySkillExtensionRequest() Creature doesn't have extension for skill '" + Xl.getName(jde2.SkillType) + "' with extensiontype " + extensionType));
                bl = false;
            } else if (!jde2.jwu && this.HM.e(jde2.SkillType, extensionType)) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterBuySkillExtensionRequest() Creature already has extension for skill '" + Xl.getName(jde2.SkillType) + "' with extensiontype " + extensionType));
                bl = false;
            } else if (this.aDy != null && this.aDy.IM() && !jde2.jwu) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterBuySkillExtensionRequest() Creature has a trial account so can not buy extension for skill '" + Xl.getName(jde2.SkillType) + "' with extensiontype " + extensionType));
                bl = false;
                bl2 = true;
            }
        }
        if (bl && extensionType != null) {
            if (!jde2.jwu) {
                bl = DfVendorSkillExtensions.pay(this.aEM.rK().ccY(), lft.las, jde2.fVV, this, jde2);
                if (bl) {
                    this.HM.c(new efc(jde2.SkillType, extensionType));
                    DfVendorSkillExtensions.purchased(this, jde2);
                } else {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCharacterBuySkillExtensionRequest() Finding and removing gold failed.");
                }
            } else {
                this.HM.b(jde2.SkillType, new SFSkillExtension.ExtensionType[]{extensionType});
            }
        }
        efc2 = (ezo)this.MessageDelegator.a(12829, this.GUID, jde2.cC());
        this.MessageDelegator.a((SFMessageBase)jde2, (SFMessageBase)efc2);
        efc2.fSQ = bl;
        efc2.cJz = bl2;
        if (efc2.fSQ) {
            efc2.fSR = jde2.fVV;
        }
        this.MessageDelegator.w((SFMessageBase)efc2);
        DfVendorSkillExtensions.reply(this);
    }

    private void a(ghj ghj2) {
        Object object;
        int n;
        int n2;
        if (lft.lhv == null) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"handleChangeVisualFeaturesRequest() : SFResourceConstants.BarberAppearanceData is null. Bad mojo. Skipping features-setting.");
            assert (false);
            return;
        }
        Map map2 = (Map)lft.lhv.get(this.cmK.Cy());
        if (map2 == null) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleChangeVisualFeaturesRequest() : AppearanceData is null for CreatureResourceTyper = " + this.cmK.Cy() + ". Bad mojo. Skipping features-setting."));
            assert (false);
            return;
        }
        boolean bl = true;
        int n3 = 0;
        ArrayList arrayList = null;
        Object object2 = null;
        Object object3 = null;
        if (ghj2.hnH == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleChangeVisualFeaturesRequest() LayerTypeOrdinals array is null.");
            bl = false;
        } else if (ghj2.hnI == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleChangeVisualFeaturesRequest() ExtraTypes array is null.");
            bl = false;
        } else if (ghj2.hnH.length != ghj2.hnI.length) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleChangeVisualFeaturesRequest() LayerTypeOrdinals array have different length than ExtraTypes array.");
            bl = false;
        } else {
            arrayList = kvs.cgy();
            n2 = ghj2.hnH.length;
            for (n = 0; n < n2; ++n) {
                SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.getLayerType(ghj2.hnH[n]);
                if (sFPaperdollConstants$LayerTypes == null) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleChangeVisualFeaturesRequest() Invalid layertypeordinal provided: " + ghj2.hnH[n]));
                    bl = false;
                    continue;
                }
                if (sFPaperdollConstants$LayerTypes == SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) {
                    int n4 = igs.Cv(this.br());
                    if (n4 <= 0) {
                        bl = false;
                        continue;
                    }
                    object = (SFColorRGBA[])lft.lhw.get(n4);
                    if (object == null) {
                        dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleChangeVisualFeaturesRequest() : Skin color array is null for Race = " + n4));
                        bl = false;
                        continue;
                    }
                    int n5 = ghj2.hnI[n];
                    if (n5 >= 0 && n5 < ((Object)object).length) {
                        object3 = object[n5];
                        n3 += 150;
                        continue;
                    }
                    dkh.c((int)5, (String)"SFCharacterCreatorDataConverter", (String)("getCharacterDataFromXML() Error Mr.Robinson! Skin Color outside of valid values. Using bright white. SFColorRGBA.length = " + ((Object)object).length + ", Value = " + n5));
                    bl = false;
                    continue;
                }
                if (sFPaperdollConstants$LayerTypes == SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) {
                    int n6 = igs.Cv(this.br());
                    if (n6 <= 0) {
                        bl = false;
                        continue;
                    }
                    object = (SFColorRGBA[])lft.lhx.get(n6);
                    if (object == null) {
                        dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleChangeVisualFeaturesRequest() : Hair color array is null for Race = " + n6));
                        bl = false;
                        continue;
                    }
                    int n7 = ghj2.hnI[n];
                    if (n7 >= 0 && n7 < ((Object)object).length) {
                        object2 = object[n7];
                        n3 += 150;
                        continue;
                    }
                    dkh.c((int)5, (String)"SFCharacterCreatorDataConverter", (String)("getCharacterDataFromXML() Error Mr.Robinson! Hair Color outside of valid values. Using bright white. SFColorRGBA.length = " + ((Object)object).length + ", Value = " + n7));
                    bl = false;
                    continue;
                }
                ecd ecd2 = (ecd)map2.get(sFPaperdollConstants$LayerTypes.ordinal());
                assert (ecd2 != null);
                object = ecd2.fdT[ghj2.hnI[n]];
                if (((String)object).length() == 0) {
                    kts kts2 = new kts();
                    kts2.ResourceType = -600;
                    kts2.br = sFPaperdollConstants$LayerTypes;
                    arrayList.add(kts2);
                    n3 += 150;
                    continue;
                }
                int n8 = hsj.bvJ().getType((String)object);
                if (n8 <= 0) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleChangeVisualFeaturesRequest() Invalid resourcetype provided: " + n8));
                    bl = false;
                    continue;
                }
                if (this.cmG.c(sFPaperdollConstants$LayerTypes, n8)) continue;
                kts kts3 = new kts();
                kts3.ResourceType = n8;
                kts3.br = sFPaperdollConstants$LayerTypes;
                arrayList.add(kts3);
                cex cex2 = (cex)ResourceTree.pi(n8);
                if (cex2.acZ() == 0.0f) {
                    n3 += 150;
                    continue;
                }
                n3 = (int)((float)n3 + cex2.acZ());
            }
            if (!arrayList.isEmpty()) {
                if (n3 == 0) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleChangeVisualFeaturesRequest() TotalCost is invalid.");
                    bl = false;
                } else {
                    bl = true;
                }
            }
        }
        if (bl) {
            assert (arrayList != null);
            n = this.aEM.rK().ccY().aU(lft.las, n3);
            if (n != 0) {
                int n9 = arrayList.size();
                for (n2 = 0; n2 < n9; ++n2) {
                    kts kts4 = (kts)arrayList.get(n2);
                    if (kts4.ResourceType == -600) {
                        object = this.cmG.bYh();
                        kts kts5 = (kts)object.get((Object)kts4.br);
                        if (kts5 == null) continue;
                        this.cmG.c(kts5);
                        continue;
                    }
                    this.cmG.b(kts4);
                }
                if (object3 != null) {
                    this.cmG.L(object3);
                }
                if (object2 != null) {
                    this.cmG.K(object2);
                }
            } else {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleChangeVisualFeaturesRequest() Could not find and remove enough gold.");
                bl = false;
            }
        }
        bdn bdn2 = (bdn)this.MessageDelegator.a(12831, this.GUID, ghj2.cC());
        this.MessageDelegator.a((SFMessageBase)ghj2, (SFMessageBase)bdn2);
        bdn2.clD = bl;
        if (bdn2.clD) {
            bdn2.clE = n3;
        }
        this.MessageDelegator.w((SFMessageBase)bdn2);
    }

    private void a(fch fch2) {
        boolean bl = false;
        boolean bl2 = true;
        SFTrainingRule sFTrainingRule = null;
        if (fch2.SkillType <= 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCharacterLearnSkillRequest() SkillType is invalid.");
            bl2 = false;
        } else if (fch2.fVV <= 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCharacterLearnSkillRequest() Cost is invalid.");
            bl2 = false;
        } else if (this.HM.oG(fch2.SkillType)) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterLearnSkillRequest() Player " + this.GUID + " already contains skill '" + Xl.getName(fch2.SkillType) + "'"));
            bl2 = false;
        } else {
            sFTrainingRule = lji.Lk((int)fch2.SkillType);
            if (sFTrainingRule == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterLearnSkillRequest() No trainingrule found for skill '" + Xl.getName(fch2.SkillType) + "'"));
                bl2 = false;
            } else if (!lji.f((drx)((Object)this), (int)fch2.SkillType)) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterLearnSkillRequest() One or more requirements are not met. Skill  '" + Xl.getName(fch2.SkillType) + "'"));
                bl2 = false;
            }
        }
        if (bl2) {
            if (this.aDy != null && this.aDy.IM() && !mbx.Kc((int)fch2.SkillType)) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterLearnSkillRequest() Player has a trial account. Skill  '" + Xl.getName(fch2.SkillType) + "'"));
                bl = true;
                bl2 = false;
            } else {
                bl2 = this.aEM.rK().ccY().aU(lft.las, fch2.fVV);
                if (!bl2) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCharacterLearnSkillRequest() Finding and removing gold failed.");
                }
            }
        }
        gyf gyf2 = (gyf)this.MessageDelegator.a(12819, this.GUID, fch2.cC());
        this.MessageDelegator.a((SFMessageBase)fch2, (SFMessageBase)gyf2);
        gyf2.hNv = bl2;
        gyf2.cJz = bl;
        if (gyf2.hNv) {
            gyf2.fSR = fch2.fVV;
        }
        this.MessageDelegator.w((SFMessageBase)gyf2);
    }

    private void a(sc sc2) {
        if (sc2.ND <= 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleSetObjectStateModeMessage() Mode is invalid.");
            return;
        }
        if (sc2.NF <= 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleSetObjectStateModeMessage() ModeValue is invalid.");
            return;
        }
        if (sc2.IW == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleSetObjectStateModeMessage() CauseObjectGUID is null.");
            return;
        }
        if (sc2.NG <= 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleSetObjectStateModeMessage() CauseResourceType is invalid.");
            return;
        }
        block0 : switch (sc2.ND) {
            case 3: {
                keb keb2 = this.acE.LI();
                switch (sc2.NF) {
                    case 1: {
                        if (sc2.SkillLevel <= 0.0f) {
                            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleSetObjectStateModeMessage() SkillLevel is invalid.");
                            return;
                        }
                        if (keb2.bBF() != 2) {
                            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSetObjectStateModeMessage() Player " + this.GUID + " is not in gankmode. Unable to revive him."));
                            return;
                        }
                        assert (this.aEO != null);
                        this.cx(this.aEO);
                        this.aEO = null;
                        efr efr2 = this.aup().jt(10416);
                        if (efr2 == null) {
                            efr2 = new efr();
                            efr2.setType(10416);
                            this.aup().d((dsy)efr2);
                        }
                        efr2.cL(sc2.SkillLevel);
                        this.cmF.c(9, sc2.IW, sc2.NG);
                        this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_REVIVED);
                        break block0;
                    }
                    case 3: {
                        if (keb2.bBF() != 2) {
                            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSetObjectStateModeMessage() Player " + this.GUID + " is not in gankmode. Unable to gank him."));
                            return;
                        }
                        assert (this.aEO != null);
                        this.cx(this.aEO);
                        this.aEO = null;
                        this.cmF.c(7, sc2.IW, sc2.NG);
                        this.acE.a(SFObjectStateConstants.EventTypes.EVENT_OBJECT_DYING);
                        break block0;
                    }
                }
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSetObjectStateModeMessage() Invalid LifeModeValue provided: " + sc2.NF));
                return;
            }
            default: {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSetObjectStateModeMessage() Invalid Mode provided: " + sc2.ND));
                return;
            }
        }
    }

    private void a(jjk jjk2) {
        if (jjk2.cm < 0.0f || jjk2.cm > 1.0f) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleViewUpDownRotationMessage() ViewUpDownRotation is invalid.");
            return;
        }
        bh bh2 = (bh)this.MessageDelegator.a(12046, this.GUID, bvd.cVY);
        bh2.RV = 2;
        bh2.cm = jjk2.cm;
        this.MessageDelegator.w((SFMessageBase)bh2);
    }

    protected void a(dfi dfi2) {
        switch (dfi2.caC()) {
            case 16641: {
                if (this.cmR != null) {
                    this.cmR.a(dfi2);
                    return;
                }
                this.a((lgn)dfi2);
                break;
            }
            case 16642: {
                if (this.cmR != null) {
                    this.cmR.a(dfi2);
                    return;
                }
                this.a((djm)dfi2);
                break;
            }
            case 16644: {
                if (this.cmR != null) {
                    this.cmR.a(dfi2);
                    return;
                }
                this.a((bid)dfi2);
                break;
            }
            case 16645: {
                if (this.cmR == null) break;
                this.cmR.a(dfi2);
                return;
            }
            case 16646: {
                if (this.cmR != null) {
                    this.cmR.a(dfi2);
                    return;
                }
                this.a((jwx)dfi2);
                break;
            }
            case 16647: {
                if (this.cmR != null) {
                    this.cmR.a(dfi2);
                    return;
                }
                this.a((fq)dfi2);
                break;
            }
            case 16648: {
                if (this.cmR != null) {
                    this.cmR.a(dfi2);
                    return;
                }
                this.a((fff)dfi2);
                break;
            }
            case 16649: {
                this.a((jro)dfi2);
                break;
            }
            case 16650: {
                this.a((fmn)dfi2);
                break;
            }
            case 16651: {
                this.a((lyf)dfi2);
                break;
            }
            case 16655: 
            case 16656: 
            case 16657: {
                this.b(dfi2);
                break;
            }
            case 16658: {
                if (this.cmR == null) break;
                this.cmR.a(dfi2);
                break;
            }
            default: {
                super.a(dfi2);
            }
        }
    }

    private void a(lgn lgn2) {
        if (lgn2.mL <= 0) {
            return;
        }
        if (!this.aDy.bRw().hasCommandActionAccess(lgn2)) {
            return;
        }
        switch (lgn2.mL) {
            case 1: {
                float f = this.aup().q(352);
                float f2 = -5.0f;
                fsm fsm2 = new fsm();
                fsm2.Type = 2;
                fsm2.kjk = this.MessageDelegator.yx().TotalTime;
                fsm2.IW = this.GUID;
                fsm2.TargetObjectGUID = this.GUID;
                fsm2.NG = this.br();
                fsm2.TargetResourceType = this.br();
                fsm2.AttributeType = 352;
                fsm2.IY = arc.aRB;
                fsm2.EffectType = mk.uA;
                fsm2.Magnitude = f2;
                this.cmF.a(fsm2.Type, fsm2);
                this.aup().l(352, f - (f + 5.0f));
                break;
            }
            case 2: {
                this.cmJ.BL();
                break;
            }
            case 3: {
                kum kum2 = (kum)this.MessageDelegator.a(9242, this.GUID, this.MessageDelegator.getGUID());
                kum2.bt = lmr.lnX;
                kum2.SourceObjectGUID = this.GUID;
                kum2.TargetObjectGUID = this.GUID;
                kum2.bp = this.bu().getGUID();
                kum2.Position = this.bu().getPosition();
                kum2.Radius = 2.0f;
                kum2.kKY = 15.0;
                kum2.cOv = new int[]{lft.kYb};
                kum2.kKZ = 352;
                kum2.kLb = 40.0f;
                this.MessageDelegator.w((SFMessageBase)kum2);
                break;
            }
            case 4: {
                keb keb2 = this.acE.LI();
                if (keb2.bBF() != 2) {
                    return;
                }
                ayz ayz2 = (ayz)this.MessageDelegator.a(9217, this.GUID, this.MessageDelegator.getGUID());
                ayz2.bt = lmr.lnE;
                ayz2.SourceObjectGUID = this.GUID;
                ayz2.TargetObjectGUID = this.GUID;
                ayz2.IW = this.GUID;
                ayz2.NG = this.br();
                ayz2.IY = arc.aRm;
                this.MessageDelegator.x((SFMessageBase)ayz2);
                break;
            }
            case 5: {
                keb keb3 = this.acE.LI();
                if (!keb3.Xa() && !keb3.bXY()) {
                    return;
                }
                if (this.cmE.QC() == null) {
                    return;
                }
                SFGUID sFGUID = this.cmE.QC();
                cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
                cds2.cpc = 3;
                cds2.AttributeType = 352;
                this.MessageDelegator.w((SFMessageBase)cds2);
                break;
            }
            case 6: {
                if (lgn2.EffectType <= 0) {
                    return;
                }
                if (lgn2.Duration <= 0.0f) {
                    return;
                }
                gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
                gsx2.bt = lmr.lnF;
                gsx2.SourceObjectGUID = this.GUID;
                gsx2.TargetObjectGUID = this.GUID;
                gsx2.IW = this.GUID;
                gsx2.NG = this.br();
                gsx2.IY = arc.aRB;
                gsx2.IZ = 0.0f;
                gsx2.Magnitude = lgn2.Magnitude > 0.0f ? lgn2.Magnitude : 15.0f;
                gsx2.Duration = lgn2.Duration;
                gsx2.hFe = 0.0f;
                gsx2.a(SFSkillConstants.HitLocationTypes.HIT_IN_THE_FRONT);
                gsx2.hQ = this.MessageDelegator.yx().TickCount;
                gsx2.EffectType = lgn2.EffectType;
                if (knm.kBX) {
                    gsx2.dva |= 1;
                }
                if (knm.kBY) {
                    gsx2.dva |= 4;
                }
                gsx2.dvb = knm.kBZ ? 1 : (si.isDescendant(lgn2.EffectType, mk.ud) ? 3 : 2);
                gsx2.EffectDuration = lgn2.Duration;
                gsx2.SourcePosition = this.bu().getPosition();
                this.MessageDelegator.x((SFMessageBase)gsx2);
                break;
            }
            case 7: {
                hnd hnd2 = this.Kx();
                if (hnd2 == null) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCommandActionMessage() SessionObject is not a sessionobjectplayer for " + this.GUID));
                    return;
                }
                this.Kx().aV(120.0);
                break;
            }
            case 8: {
                float f = -15.0f;
                fsm fsm3 = new fsm();
                fsm3.Type = 2;
                fsm3.kjk = this.MessageDelegator.yx().TotalTime;
                fsm3.IW = this.GUID;
                fsm3.TargetObjectGUID = this.GUID;
                fsm3.NG = this.br();
                fsm3.TargetResourceType = this.br();
                fsm3.AttributeType = 352;
                fsm3.IY = arc.aRB;
                fsm3.EffectType = mk.uA;
                fsm3.Magnitude = f;
                this.cmF.a(fsm3.Type, fsm3);
                this.aup().j(fsm3.AttributeType, fsm3.Magnitude);
                break;
            }
            case 9: {
                gsx gsx3 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
                gsx3.bt = lmr.lnF;
                gsx3.SourceObjectGUID = this.GUID;
                gsx3.TargetObjectGUID = this.GUID;
                gsx3.IW = this.GUID;
                gsx3.NG = this.br();
                gsx3.IY = arc.aRB;
                gsx3.IZ = 0.0f;
                gsx3.Magnitude = 15.0f;
                gsx3.Duration = -3.0;
                gsx3.hFe = 0.0f;
                gsx3.a(SFSkillConstants.HitLocationTypes.HIT_IN_THE_FRONT);
                gsx3.hQ = this.MessageDelegator.yx().TickCount;
                gsx3.EffectType = mk.uA;
                gsx3.dva = 0;
                gsx3.dvb = 1;
                gsx3.EffectDuration = -3.0;
                gsx3.SourcePosition = this.bu().getPosition();
                this.MessageDelegator.x((SFMessageBase)gsx3);
                break;
            }
            case 10: {
                keb keb4 = this.acE.LI();
                if (keb4.bBF() != 2) {
                    return;
                }
                jfa jfa2 = (jfa)this.MessageDelegator.a(9247, this.GUID, this.MessageDelegator.getGUID());
                jfa2.bt = lmr.lnG;
                jfa2.SourceObjectGUID = this.GUID;
                jfa2.TargetObjectGUID = this.GUID;
                jfa2.IW = this.GUID;
                jfa2.NG = this.br();
                jfa2.IY = arc.aSV;
                jfa2.SkillLevel = this.HM.Gx(arc.aSV);
                this.MessageDelegator.x((SFMessageBase)jfa2);
                break;
            }
            case 13: {
                this.HM.bsj();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(djm djm2) {
        if (djm2.FO <= 0) {
            return;
        }
        if (djm2.cV == null) {
            return;
        }
        if (!this.aDy.bRw().hasCommandAdminAccess(djm2)) {
            return;
        }
        switch (djm2.FO) {
            case 1: {
                SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(djm2.O);
                if (sFPlayerAccessLevelType == null) {
                    return;
                }
                nd nd2 = (nd)this.MessageDelegator.a(9244, this.GUID, this.MessageDelegator.getGUID());
                nd2.bt = lmr.loe;
                nd2.SourceObjectGUID = this.GUID;
                nd2.TargetObjectGUID = this.GUID;
                nd2.FO = 1;
                nd2.cV = djm2.cV;
                nd2.O = djm2.O;
                this.MessageDelegator.w((SFMessageBase)nd2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void b(dfi dfi2) {
        if (this.cmD == null) {
            this.cmD = new ajt();
            this.cmD.setGUID(this.MessageDelegator.DT());
            this.cmD.a(this);
            this.MessageDelegator.a((kof)this.cmD);
        }
        this.cmD.receiveMessage((SFMessageBase)dfi2);
    }

    private void a(bid bid2) {
        if (bid2.ctM == null) {
            return;
        }
        if (this.KB()) {
            if (bid2.ConfigType != 1) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCommandEquipmentMessage() Monsters can only add items to their backpack!");
                return;
            }
        } else {
            if (!this.aDy.bRw().isGM()) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCommandEquipmentMessage() Player " + this.aDy.getGUID() + " isn't a GM - shouldn't get Equipment Message "));
                return;
            }
            if (!this.aDy.bRw().hasCommandEquipmentAccess(bid2)) {
                return;
            }
        }
        if (this.aDy == null || this.aDy.bRw().ordinal() < SFPlayerAccessLevelType.MASTER.ordinal()) {
            for (int i = 0; i < bid2.ctM.length; ++i) {
                jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.GUID, bvd.cUw);
                jlr2.gP = this.KB() ? 0 : this.aDy.cB();
                jlr2.M = bvd.dR((SFGUID)this.GUID);
                jlr2.bD = bid2.ctM[i].getResourceName();
                jlr2.jKd = Integer.toString(bid2.ctM[i].jW);
                jlr2.a(SFMiddlewareLogMessage.LogEventType.Account);
                jlr2.a(SFMiddlewareLogMessage.LogEventSubType.Account_EquipItems);
                this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
            }
        }
        switch (bid2.ConfigType) {
            case 1: {
                this.a(this.GUID, bid2.ctM, bid2.ctN, bid2.ctO);
                break;
            }
            case 2: {
                hnd hnd2 = this.Kx();
                if (hnd2 == null) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCommandEquipmentMessage() SessionObject is not a sessionobjectplayer for " + this.GUID));
                    return;
                }
                if (hnd2.bsI() == null) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCommandEquipmentMessage() BankObject is null for sessionobject of " + this.GUID));
                    return;
                }
                this.a(hnd2.bsI().getGUID(), bid2.ctM, bid2.ctN, bid2.ctO);
                break;
            }
            case 3: {
                SFGUID sFGUID = this.aDy.nu();
                if (sFGUID == null) {
                    return;
                }
                this.a(sFGUID, bid2.ctM, bid2.ctN, bid2.ctO);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(kkl kkl2) {
        gnw gnw2 = (gnw)this.cmQ.remove(kkl2.bu);
        if (gnw2 == null) {
            return;
        }
        if (kkl2.fG == null) {
            return;
        }
        if (kkl2.fG != null && kkl2.Position != null && kkl2.fG.equalsIgnoreCase(gnw2.hwi)) {
            if (gnw2.hwl) {
                this.T(new SFVector3((double)(kkl2.Position.x + 2.0f), (double)kkl2.Position.y + 0.5, (double)(kkl2.Position.z + 2.0f)));
            } else {
                avg avg2 = (avg)this.MessageDelegator.a(9245, this.GUID, this.getGUID().getOSGUID());
                avg2.bt = lmr.loh;
                avg2.SourceObjectGUID = this.getGUID();
                avg2.TargetObjectGUID = this.getGUID();
                avg2.FO = 5;
                avg2.cV = "";
                avg2.Position = new SFVector3(kkl2.Position.x + 2.0f, kkl2.Position.y + 4.0f, kkl2.Position.z + 2.0f);
                this.MessageDelegator.d((SFMessageBase)avg2);
            }
        } else {
            SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID());
            this.c(sFGUID, "Could not locate city '" + kkl2.fG + "'");
        }
    }

    private void b(djh djh2) {
        if (djh2.Position != null) {
            djh2.Position.x += 2.0f;
            djh2.Position.y += 0.5f;
            djh2.Position.z += 2.0f;
            this.T(djh2.Position);
        }
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (this.cmY) {
            this.cmY = false;
            this.a(bpi2);
            return;
        }
        if (bpi2.cKs != null && bpi2.cKs.length > 0) {
            SFVector3 sFVector3 = bpi2.cKs[0];
            sFVector3.y += 10.0f;
            this.T(sFVector3);
        } else {
            SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)this.aDy.uD());
            this.c(sFGUID, "Could not find ground level for wanted position");
        }
    }

    public void S(SFVector3 sFVector3) {
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.GUID = this.MessageDelegator.DT();
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(1);
        dho2.nS(2);
        sFVector3.y = 750.0f;
        dho2.r(sFVector3);
        dho2.Y(new SFVector3(0.0f, -1.0f, 0.0f));
        dho2.setLength(1000.0f);
        this.MessageDelegator.a((jad)dho2);
    }

    public void T(SFVector3 sFVector3) {
        SFGUID sFGUID = bvd.f((SFGUID)this.getGUID(), (int)this.aDy.uD(), (int)this.aDy.getGUID().getObjectSpaceGUID());
        ahl ahl2 = (ahl)this.MessageDelegator.a(26636, this.getGUID(), sFGUID);
        ahl2.Position = sFVector3;
        ahl2.Rotation = this.bu() != null && this.bu().getRotation() != null ? this.bu().getRotation() : new jei(new SFVector3(0.0, 0.0, 0.0));
        this.MessageDelegator.d((SFMessageBase)ahl2);
    }

    public void cL(SFGUID sFGUID) {
        djh djh2 = (djh)this.MessageDelegator.a(1028, this.getGUID(), sFGUID);
        djh2.bu = this.aDy.getGUID().getObjectSpaceGUID();
        this.MessageDelegator.d((SFMessageBase)djh2);
    }

    public void a(SFVector3 sFVector3, jei jei2, float f) {
        if (this.KB()) {
            return;
        }
        this.cnb = sFVector3;
        this.cna = f;
        this.cmZ = jei.a((jei)jei2, (SFVector3)new SFVector3(0.0f, 0.0f, 1.0f));
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCameraInfoResponseForJump() : MessageDelegator is null");
            assert (false);
            return;
        }
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(this.cnb);
        dho2.Y(this.cmZ);
        dho2.setLength(this.cna);
        this.cmY = true;
        this.MessageDelegator.a((jad)dho2);
    }

    private void a(bpi bpi2) {
        bdf bdf2;
        int n = 0;
        SFVector3 sFVector3 = null;
        boolean bl = true;
        if (bpi2.cKs != null && bpi2.cKs.length > 0) {
            bdf2 = this.bu();
            if (bdf2 == null) {
                assert (false);
                return;
            }
            for (int i = 0; i < bpi2.cKs.length; ++i) {
                if (bpi2.cKq[i].equalsWithoutNodeID(bdf2.getGUID())) continue;
                n = i;
                bl = false;
                break;
            }
        }
        if (bl) {
            sFVector3 = SFVector3.add((SFVector3)this.cnb, (SFVector3)SFVector3.multiply((SFVector3)this.cmZ, (float)this.cna));
        } else {
            sFVector3 = bpi2.cKs[n];
            bdf2 = new SFVector3(this.cnb);
            bdf2.subtract(sFVector3);
            bdf2.normalize();
            sFVector3.add((SFVector3)bdf2);
        }
        if (sFVector3.isWithinBounds()) {
            this.T(sFVector3);
        } else {
            bdf2 = bvd.i((SFGUID)bvd.cXO, (int)this.aDy.uD());
            this.c((SFGUID)bdf2, "Target jump position is outside of the world bounds, cannot complete jump request!");
        }
    }

    public void a(boolean bl, String string, SFGUID sFGUID) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"enableNotificationsForAccountStatus() : MessageDelegator is null!");
            assert (false);
            return;
        }
        lwg lwg2 = (lwg)this.MessageDelegator.a(26887, this.GUID, bvd.cWd);
        lwg2.boU = bl ? 1 : 2;
        fxo fxo2 = new fxo();
        fxo2.gYN = string.contains(" ") ? 3 : 1;
        fxo2.gYO = string;
        lwg2.lzK = fxo2;
        lwg2.bu = this.cnd;
        this.cne.put(this.cnd++, lwg2);
        this.MessageDelegator.w((SFMessageBase)lwg2);
        if (this.cnc == null) {
            this.cnc = bvd.f((SFGUID)bvd.cXO, (int)sFGUID.getNodeID(), (int)this.GUID.getObjectSpaceGUID());
        }
        if (bl) {
            this.dH(string);
        }
    }

    private void dH(String string) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"sendChatNotificationForOnOffLineStatus() : MessageDelegator is null!");
            assert (false);
            return;
        }
        icx icx2 = (icx)this.MessageDelegator.a(26884, this.GUID, bvd.cWd);
        fxo fxo2 = new fxo();
        fxo2.gYN = string.contains(" ") ? 3 : 1;
        fxo2.gYO = string;
        icx2.dzq = fxo2;
        icx2.bu = -2;
        this.MessageDelegator.w((SFMessageBase)icx2);
    }

    private void c(fgk fgk2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleObjectInfoManagerLookupResponseMessagesForNotifiyCommand() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (fgk2.gbP != null && fgk2.gbP.length != 0) {
            for (int i = 0; i < fgk2.gbP.length; ++i) {
                heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, this.cnc);
                heu2.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                heu2.aKO = fgk2.dzq.gYO.contains(" ") ? new hbe[]{new lns("Character: '" + fgk2.gbP[i].rH + "' [ID: " + fgk2.gbP[i].kT.getObjectSpaceGUID() + "], Account: '" + fgk2.gbP[i].gS + "' [ID: " + fgk2.gbP[i].gP + "] - Is " + (fgk2.gbP[i].uC() ? "On" : "Off") + "-line")} : new hbe[]{new lns("Account: '" + fgk2.gbP[i].gS + "' [ID: " + fgk2.gbP[i].gP + "], Character: '" + fgk2.gbP[i].rH + "' [ID: " + fgk2.gbP[i].kT.getObjectSpaceGUID() + "] - Is " + (fgk2.gbP[i].uC() ? "On" : "Off") + "-line")};
                this.MessageDelegator.d((SFMessageBase)heu2);
            }
        }
    }

    private void a(laz laz2) {
        lwg lwg2 = (lwg)this.cne.remove(laz2.bu);
        if (lwg2 == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleObjectInfoManagerSensorResponseMessage() : No Request With ID, " + laz2.bu + ", Awaiting a Response!"));
            assert (false);
            return;
        }
        block0 : switch (laz2.pq) {
            case 3: {
                switch (lwg2.lzK.gYN) {
                    case 1: {
                        this.c(this.cnc, "No account could be found with the name, '" + lwg2.lzK.gYO + "', notification request is invalid!");
                        break block0;
                    }
                    case 3: {
                        this.c(this.cnc, "No character could be found with the name, '" + lwg2.lzK.gYO + "', notification request is invalid!");
                        break block0;
                    }
                }
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleObjectInfoManagerSensorEventMessage() : Sensor response for an un-handled key-type, " + lwg2.lzK.gYN + ", Received!"));
                assert (false);
                return;
            }
            case 4: {
                this.c(this.cnc, "Cannot execute enable command! Notifications have already been enabled for '" + lwg2.lzK.gYO + "'!");
                break;
            }
            case 5: {
                this.c(this.cnc, "Cannot execute disable command! Notifications have not been enabled for '" + lwg2.lzK.gYO + "'!");
            }
        }
    }

    private void a(jab jab2) {
        switch (jab2.dzq.gYN) {
            case 1: {
                for (int i = 0; i < jab2.gbP.length; ++i) {
                    this.b(this.cnc, "Account: '" + jab2.gbP[i].gS + "' [ID: " + jab2.gbP[i].gP + "], Character: '" + jab2.gbP[i].rH + "' [ID: " + jab2.gbP[i].kT.getObjectSpaceGUID() + "] - Is " + (jab2.gbP[i].uC() ? "On" : "Off") + "-line");
                }
                break;
            }
            case 3: {
                for (int i = 0; i < jab2.gbP.length; ++i) {
                    this.b(this.cnc, "Character: '" + jab2.gbP[i].rH + "' [ID: " + jab2.gbP[i].kT.getObjectSpaceGUID() + "], Account: '" + jab2.gbP[i].gS + "' [ID: " + jab2.gbP[i].gP + "] - Is " + (jab2.gbP[i].uC() ? "On" : "Off") + "-line");
                }
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleObjectInfoManagerSensorEventMessage() : Sensor event for an un-handled key-type, " + jab2.dzq.gYN + ", Received!"));
                assert (false);
                return;
            }
        }
    }

    public void b(int n, SFGUID sFGUID) {
        gkw[] gkwArray;
        jlr jlr2;
        gkw[] gkwArray2;
        gxu gxu2;
        if ((n & 1) != 0) {
            gxu2 = (gxu)this.eR().rK();
            gkwArray2 = gxu2.ccW().apb();
            if (gkwArray2 != null) {
                for (wf wf2 : gkwArray2) {
                    if (lft.Km(wf2.ResourceType)) continue;
                    jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
                    jlr2.gP = this.aDy.cB();
                    jlr2.M = this.aDy.getGUID().getObjectSpaceGUID();
                    jlr2.a(SFMiddlewareLogMessage.LogEventType.Account);
                    jlr2.a(SFMiddlewareLogMessage.LogEventSubType.Account_ClearItems);
                    jlr2.bD = "Backpack Wipe by " + sFGUID.getObjectSpaceGUID();
                    jlr2.jKd = "" + wf2.ResourceType + " " + wf2.jW;
                    this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
                }
            }
            gkwArray = (gkw[])this.MessageDelegator.a(7976, this.getGUID(), this.eR().getGUID());
            gkwArray.FO = 2;
            this.MessageDelegator.x((SFMessageBase)gkwArray);
            gkwArray = (wf)this.MessageDelegator.a(7976, this.getGUID(), this.eR().getGUID());
            gkwArray.FO = 3;
            this.MessageDelegator.x((SFMessageBase)gkwArray);
        }
        if ((n & 2) != 0) {
            gxu2 = (gxu)((hnd)((Object)this.yg())).bsI().eR().rK();
            gkwArray2 = gxu2.ccW().apb();
            if (gkwArray2 != null) {
                for (wf wf2 : gkwArray2) {
                    if (lft.Km(wf2.ResourceType)) continue;
                    jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
                    jlr2.gP = this.aDy.cB();
                    jlr2.M = this.aDy.getGUID().getObjectSpaceGUID();
                    jlr2.a(SFMiddlewareLogMessage.LogEventType.Account);
                    jlr2.a(SFMiddlewareLogMessage.LogEventSubType.Account_ClearItems);
                    jlr2.bD = "Bank Wipe by " + sFGUID.getObjectSpaceGUID();
                    jlr2.jKd = "" + wf2.ResourceType + " " + wf2.jW;
                    this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
                }
            }
            gkwArray = (wf)this.MessageDelegator.a(7976, this.getGUID(), ((hnd)((Object)this.yg())).bsI().eR().getGUID());
            gkwArray.FO = 2;
            this.MessageDelegator.x((SFMessageBase)gkwArray);
        }
        if ((n & 0xC) != 0 && this.aDy.bRB() != null && this.aDy.bRB().bBm()) {
            gxu2 = (hpl)this.MessageDelegator.a(8001, this.getGUID(), this.aDy.bRB().bBq());
            ((hpl)gxu2).iuB = n;
            ((hpl)gxu2).mo = sFGUID;
            this.MessageDelegator.d((SFMessageBase)gxu2);
        }
    }

    private void a(guq guq2) {
        dij[] dijArray;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleMonitorItemListRequestMessage: MessageDelegator is null");
            return;
        }
        guq guq3 = this.eR().rK().ccW().apb();
        if (guq3 == null) {
            dijArray = new dij[]{};
        } else {
            dijArray = new dij[((gkw[])guq3).length];
            for (int i = 0; i < ((gkw[])guq3).length; ++i) {
                dijArray[i] = new dij();
                dijArray[i].jW = guq3[i].jW;
                dijArray[i].ResourceType = guq3[i].ResourceType;
            }
        }
        cbz cbz2 = (cbz)this.MessageDelegator.a(26633, this.getGUID(), guq2.sk);
        cbz2.cV = this.aDy.kQ();
        cbz2.j(guq2.ac());
        cbz2.dwZ = dijArray;
        cbz2.dxa = 1;
        this.MessageDelegator.d((SFMessageBase)cbz2);
        guq3 = ((hnd)((Object)this.yg())).bsI().eR().rK().ccW().apb();
        if (guq3 == null) {
            dijArray = new dij[]{};
        } else {
            dijArray = new dij[((gkw[])guq3).length];
            for (int i = 0; i < ((gkw[])guq3).length; ++i) {
                dijArray[i] = new dij();
                dijArray[i].jW = guq3[i].jW;
                dijArray[i].ResourceType = guq3[i].ResourceType;
            }
        }
        cbz cbz3 = (cbz)this.MessageDelegator.a(26633, this.getGUID(), guq2.sk);
        cbz3.cV = this.aDy.kQ();
        cbz3.j(guq2.ac());
        cbz3.dwZ = dijArray;
        cbz3.dxa = 2;
        this.MessageDelegator.d((SFMessageBase)cbz3);
        if (this.aDy.nu() != null && !this.aDy.nu().equals((Object)SFGUID.RESERVED_GUID)) {
            guq3 = (guq)this.MessageDelegator.a(26632, guq2.cC(), this.aDy.nu());
            guq3.j(guq2.ac());
            guq3.sk = guq2.sk;
            guq3.cV = guq2.cV;
            this.MessageDelegator.d((SFMessageBase)guq3);
        }
        if (this.aDy.bRB() != null && this.aDy.bRB().bBm()) {
            guq3 = (guq)this.MessageDelegator.a(26632, guq2.cC(), this.aDy.bRB().bBq());
            guq3.j(guq2.ac());
            guq3.sk = guq2.sk;
            guq3.cV = guq2.cV;
            this.MessageDelegator.d((SFMessageBase)guq3);
        }
    }

    public void b(gnw gnw2) {
        if (gnw2.hwi == null) {
            return;
        }
        gnw2.hwi = gnw2.hwi.trim();
        bec bec2 = (bec)this.MessageDelegator.a(18733, this.getGUID(), bvd.cWf);
        bec2.bu = this.cmP++;
        bec2.fG = gnw2.hwi;
        if (this.cmQ == null) {
            this.cmQ = kvs.cgJ();
        }
        this.cmQ.put(bec2.bu, gnw2);
        this.MessageDelegator.d((SFMessageBase)bec2);
    }

    private void a(jwx jwx2) {
        if (jwx2.FO <= 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCommandPlayerMessage() OperationType is invalid..");
            return;
        }
        switch (jwx2.FO) {
            case 1: {
                if (jwx2.cV == null) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCommandPlayerMessage(SUMMON_PLAYER) PlayerName is null.");
                    return;
                }
                hpb hpb2 = (hpb)this.MessageDelegator.a(9248, this.GUID, this.MessageDelegator.getGUID());
                hpb2.bt = lmr.lof;
                hpb2.SourceObjectGUID = this.GUID;
                hpb2.TargetObjectGUID = this.GUID;
                hpb2.itS = jwx2.cV;
                this.MessageDelegator.w((SFMessageBase)hpb2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCommandPlayerMessage() Invalid operationtype provided: " + jwx2.FO));
                return;
            }
        }
    }

    private void a(fq fq2) {
        if (!this.aDy.bRw().hasCommandPrintConfigAccess(fq2)) {
            return;
        }
        SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)fq2.cC().getNodeID());
        this.b(sFGUID, "Gamelogic config options:");
        this.b(sFGUID, "AUTO_PARRY = " + knm.kBG);
        this.b(sFGUID, "AUTOSTACK_NEW_ITEMS = " + knm.kBH);
        this.b(sFGUID, "DO_DECAPITATE = " + knm.kBI);
        this.b(sFGUID, "DO_HEADBASH = " + knm.kBJ);
        this.b(sFGUID, "ENABLE_ADMIN_COMMANDS_IN_STANDALONE = " + knm.kBK);
        this.b(sFGUID, "ENABLE_ANY_REGENERATION = " + this.aEK.aaT());
        this.b(sFGUID, "ENABLE_GLOBAL_REGENERATION = " + knm.kBL);
        this.b(sFGUID, "ENABLE_HEALTH_REGENERATION = " + this.aEK.kL(352));
        this.b(sFGUID, "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS = " + knm.kBN);
        this.b(sFGUID, "ENTER_DEATH = " + knm.kBP);
        this.b(sFGUID, "ENTER_GANKMODE = " + knm.kBQ);
        this.b(sFGUID, "OVERRIDE_CHARGING_TIMERS = " + knm.kBR);
        this.b(sFGUID, "OVERRIDE_ENCHANTMENT_TIMER = " + knm.kBT);
        this.b(sFGUID, "OVERRIDE_RECALL_TIMERS = " + knm.kBU);
        this.b(sFGUID, "OVERRIDE_RESTART_BLOCKING_TIMERS = " + knm.kBV);
        this.b(sFGUID, "OVERRIDE_TELEPORT_TIMERS = " + knm.kBW);
        this.b(sFGUID, "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION = " + knm.kBX);
        this.b(sFGUID, "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE = " + knm.kBY);
        this.b(sFGUID, "PERFORM_EFFECT_USE_LAYER_STACKABLE = " + knm.kBZ);
        this.b(sFGUID, "SKIP_INVULNERABILITY_AFTER_SPAWNING = " + knm.kCg);
        this.b(sFGUID, "TARGET_SELF = " + knm.kCh);
        this.b(sFGUID, "USE_COMMON_WEAPON_PROPERTY_VALUES = " + knm.kCi);
        this.b(sFGUID, "USE_SHORT_CORPSE_TIMER = " + knm.kCj);
        this.b(sFGUID, "USE_SHORT_GANKMODE_TIMER = " + knm.kCk);
        this.b(sFGUID, "VISUALIZE_TARGET_HARVESTING = false");
        this.b(sFGUID, "AI config options:");
        this.b(sFGUID, "ENABLE_IDLE = " + hpf.iuf);
        this.b(sFGUID, "ENABLE_GLOBAL_DESPAWNING = " + hpf.iud);
        this.b(sFGUID, "ENABLE_GLOBAL_SPAWNING = " + hpf.iue);
        this.b(sFGUID, "ENABLE_MONSTERS_ENTER_GANKMODE = " + hpf.iuh);
    }

    private void a(fff fff2) {
        if (fff2.ConfigType <= 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCommandSetConfigMessage() ConfigType is invalid.");
            return;
        }
        if (!this.aDy.bRw().hasCommandSetConfigAccess(fff2)) {
            return;
        }
        String string = null;
        switch (fff2.ConfigType) {
            case 1: {
                string = "AUTO_PARRY";
                knm.kBG = fff2.aS;
                break;
            }
            case 2: {
                string = "AUTOSTACK_NEW_ITEMS";
                knm.kBH = fff2.aS;
                break;
            }
            case 3: {
                string = "DO_DECAPITATE";
                knm.kBI = fff2.aS;
                break;
            }
            case 4: {
                string = "DO_HEADBASH";
                knm.kBJ = fff2.aS;
                break;
            }
            case 5: {
                string = "ENABLE_ADMIN_COMMANDS_IN_STANDALONE";
                knm.kBK = fff2.aS;
                break;
            }
            case 6: {
                string = "ENABLE_ANY_REGENERATION";
                this.aEK.ee(fff2.aS);
                break;
            }
            case 7: {
                string = "ENABLE_GLOBAL_REGENERATION";
                knm.kBL = fff2.aS;
                break;
            }
            case 8: {
                string = "ENABLE_HEALTH_REGENERATION";
                this.aEK.l(352, fff2.aS);
                break;
            }
            case 9: {
                string = "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS";
                knm.kBN = fff2.aS;
                break;
            }
            case 10: {
                string = "ENTER_DEATH";
                knm.kBP = fff2.aS;
                break;
            }
            case 11: {
                string = "ENTER_GANKMODE";
                knm.kBQ = fff2.aS;
                break;
            }
            case 12: {
                string = "OVERRIDE_CHARGING_TIMERS";
                knm.kBR = fff2.aS;
                break;
            }
            case 13: {
                string = "OVERRIDE_ENCHANTMENT_TIMER";
                knm.kBT = fff2.aS;
                break;
            }
            case 14: {
                string = "OVERRIDE_RECALL_TIMERS";
                knm.kBU = fff2.aS;
                break;
            }
            case 15: {
                string = "OVERRIDE_RESTART_BLOCKING_TIMERS";
                knm.kBV = fff2.aS;
                break;
            }
            case 16: {
                string = "OVERRIDE_TELEPORT_TIMERS";
                knm.kBW = fff2.aS;
                break;
            }
            case 17: {
                string = "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION";
                knm.kBX = fff2.aS;
                break;
            }
            case 18: {
                string = "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE";
                knm.kBY = fff2.aS;
                break;
            }
            case 19: {
                string = "PERFORM_EFFECT_USE_LAYER_STACKABLE";
                knm.kBZ = fff2.aS;
                break;
            }
            case 20: {
                string = "SKIP_INVULNERABILITY_AFTER_SPAWNING";
                knm.kCg = fff2.aS;
                break;
            }
            case 21: {
                string = "TARGET_SELF";
                knm.kCh = fff2.aS;
                break;
            }
            case 22: {
                string = "USE_COMMON_WEAPON_PROPERTY_VALUES";
                knm.kCi = fff2.aS;
                break;
            }
            case 23: {
                string = "USE_SHORT_CORPSE_TIMER";
                knm.kCj = fff2.aS;
                break;
            }
            case 24: {
                string = "USE_SHORT_GANKMODE_TIMER";
                knm.kCk = fff2.aS;
                break;
            }
            case 25: {
                string = "VISUALIZE_TARGET_HARVESTING";
                break;
            }
            case 33: {
                string = "ENABLE_IDLE";
                hpf.iuf = fff2.aS;
                if (hip.bqA()) break;
                this.i(33, fff2.aS);
                break;
            }
            case 30: {
                string = "ENABLE_BATTLE_ROYAL";
                hpf.iuc = fff2.aS;
                if (hip.bqA()) break;
                this.i(30, fff2.aS);
                break;
            }
            case 31: {
                string = "ENABLE_GLOBAL_DESPAWNING";
                hpf.iud = fff2.aS;
                if (hpf.iud) {
                    hpf.iue = false;
                }
                if (hip.bqA()) break;
                this.i(31, fff2.aS);
                break;
            }
            case 32: {
                string = "ENABLE_GLOBAL_SPAWNING";
                hpf.iue = fff2.aS;
                if (hpf.iue) {
                    hpf.iud = false;
                }
                if (hip.bqA()) break;
                this.i(32, fff2.aS);
                break;
            }
            case 34: {
                string = "ENABLE_MONSTERS_CHATTER";
                hpf.iug = fff2.aS;
                if (hip.bqA()) break;
                this.i(34, fff2.aS);
                break;
            }
            case 35: {
                string = "ENABLE_MONSTERS_ENTER_GANKMODE";
                hpf.iuh = fff2.aS;
                if (hip.bqA()) break;
                this.i(35, fff2.aS);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCommandSetConfigMessage() Invalid configtype provided: " + fff2.ConfigType));
                return;
            }
        }
    }

    private void a(jro jro2) {
        if (this.KB()) {
            return;
        }
        if (jro2.jOC <= 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCommandSetNameMessage() NameType is invalid.");
            return;
        }
        if (jro2.Name == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCommandSetNameMessage() Name is null.");
            return;
        }
        if (!this.aDy.bRw().hasCommandSetNameAccess(jro2)) {
            return;
        }
        switch (jro2.jOC) {
            case 1: {
                this.aDy.bK(jro2.Name);
                break;
            }
            case 2: {
                this.aDy.bL(jro2.Name);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCommandSetNameMessage() Invalid nametype provided: " + jro2.jOC));
                return;
            }
        }
    }

    private void a(fmn fmn2) {
        if (fmn2.efk <= 0) {
            return;
        }
        if (!this.aDy.bRw().hasCommandSetPropertyAccess(fmn2)) {
            return;
        }
        String string = null;
        switch (fmn2.efk) {
            case 1: {
                string = "AI_GLOBAL_RESPAWN_DELAY";
                hpf.itY = fmn2.efl;
                if (hip.bqA()) break;
                this.d(1, fmn2.efl);
                break;
            }
            case 2: {
                string = "INVENTORY_MAX_WEIGHT";
                gsr.hEo = fmn2.efl;
                if (!hip.bqA()) break;
                this.aEM.rK().in(gsr.hEo);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCommandSetPropertyMessage() Invalid propertytype provided: " + fmn2.efk));
                return;
            }
        }
    }

    private void a(lyf lyf2) {
        if (lyf2.fiK <= 0) {
            return;
        }
        if (!this.aDy.bRw().hasCommandSpecialEffectAccess(lyf2)) {
            return;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.HM.bWI().getGUID(), bvd.cZc);
        gmp2.SpecialEffectType = lyf2.SpecialEffectType;
        gmp2.StartTime = 0.0;
        gmp2.hsU = true;
        gmp2.TargetPosition = this.bu().getPosition();
        gmp2.hsW = 0;
        switch (lyf2.fiK) {
            case 1: {
                gmp2.TargetObjectGUID = null;
                break;
            }
            case 2: {
                gmp2.TargetObjectGUID = this.bu().getGUID();
                break;
            }
            default: {
                return;
            }
        }
        this.MessageDelegator.w((SFMessageBase)gmp2);
    }

    public void c(gnw gnw2) {
        Set set;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleClanCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (gnw2.cV == null || gnw2.cV.length() == 0) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleClanCommandMessage() : No clan name provided!");
            assert (false);
            return;
        }
        if (this.cnj == null) {
            this.cnj = kvs.cgz();
        }
        if ((set = (Set)this.cnj.get(gnw2.cV.toLowerCase())) == null) {
            set = kvs.cgA();
            set.add(gnw2);
            this.cnj.put(gnw2.cV.toLowerCase(), set);
        } else {
            for (gnw gnw3 : set) {
                if (gnw3.FO != gnw2.FO) continue;
                return;
            }
            set.add(gnw2);
        }
        if (this.cni == null) {
            this.cni = kvs.cgz();
        }
        if (!this.cni.containsValue(gnw2.cV.toLowerCase())) {
            gnw gnw3;
            String string = "SELECT ClanGUID FROM clan_names WHERE ClanName = " + this.ah(gnw2.cV) + " AND GameID = " + hip.bba + " AND WorldID = " + hip.bbb;
            this.cni.put(this.cnf, gnw2.cV.toLowerCase());
            gnw3 = (bck)this.MessageDelegator.b(259, this.GUID, crh.dTO);
            gnw3.dw("Darkfall_Read");
            gnw3.setContext(this.cnf++);
            gnw3.dx(string);
            this.MessageDelegator.b((SFMiddlewareMessage)gnw3);
        }
    }

    private String ah(String string) {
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

    private void g(ekn ekn2) {
        gnw gnw2;
        my my2;
        String string;
        String string2 = string = this.cni == null ? null : (String)this.cni.remove(ekn2.getContext());
        if (string != null) {
            Set set = (Set)this.cnj.remove(string);
            if (set == null || set.isEmpty()) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSQLResultMessage() : No commands waiting for clan GUID look-up for indicated clan name! Clan Name: " + string));
                assert (false);
                return;
            }
            hsy hsy2 = ekn2.aDP();
            if (ekn2.aDP().getErrorCode() != 0) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSQLResultMessage() : SQL result message indicates an error occurred! Error Code: " + hsy2.getErrorCode()));
                assert (false);
                return;
            }
            if (ekn2.aDP().bxb().length == 0) {
                for (gnw gnw3 : set) {
                    SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)gnw3.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                    this.c(sFGUID, gnw3.hwi + " Command Invalid! No clan could be found matching the supplied name, '" + string + "'!");
                }
                return;
            }
            SFGUID sFGUID = null;
            czn czn2 = hsy2.bxb()[0].bqM()[0];
            try {
                sFGUID = SFGUID.fromLong((long)Long.parseLong(czn2.toString()));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (sFGUID == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSQLResultMessage() : Unable to parse GUID returned from the database! GUID Field: " + czn2.toString()));
                assert (false);
                return;
            }
            for (gnw gnw4 : set) {
                this.a(sFGUID, gnw4);
            }
            return;
        }
        my my3 = my2 = this.cnq == null ? null : (my)this.cnq.get(ekn2.getContext());
        if (my2 != null) {
            my2.c(ekn2);
            if (my2.isComplete()) {
                this.cnq.remove(ekn2.getContext());
                this.a(bvd.f((SFGUID)bvd.cXO, (int)my2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), my2.jQ());
            }
            return;
        }
        gnw gnw5 = gnw2 = this.cnx == null ? null : (gnw)this.cnx.remove(ekn2.getContext());
        if (gnw2 != null) {
            hsy hsy3 = ekn2.aDP();
            if (ekn2.aDP().getErrorCode() != 0) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSQLResultMessage() : SQL result message indicates an error occurred! Error Code: " + hsy3.getErrorCode()));
                assert (false);
                return;
            }
            if (ekn2.aDP().bxb().length == 0) {
                SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                this.c(sFGUID, "No clan could be found matching the supplied name, '" + gnw2.cV + "'!");
                return;
            }
            SFGUID sFGUID = null;
            czn czn3 = hsy3.bxb()[0].bqM()[0];
            try {
                sFGUID = SFGUID.fromLong((long)Long.parseLong(czn3.toString()));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (sFGUID == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSQLResultMessage() : Unable to parse GUID returned from the database! GUID Field: " + czn3.toString()));
                assert (false);
                return;
            }
            if (this.cny == null) {
                this.cny = kvs.cgz();
            }
            this.cny.put(this.cng, gnw2);
            guq guq2 = (guq)this.MessageDelegator.a(26632, this.GUID, sFGUID);
            guq2.sk = this.GUID;
            guq2.cV = gnw2.cV;
            guq2.bu = this.cng++;
            this.MessageDelegator.w((SFMessageBase)guq2);
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSQLResultMessage() : No query-awaiting-result found that matches the context of the received result message! ResultContext: " + ekn2.getContext()));
        assert (false);
    }

    private void a(SFGUID sFGUID, gnw gnw2) {
        switch (gnw2.FO) {
            case 31: {
                this.b(sFGUID, gnw2);
                break;
            }
            case 32: {
                this.c(sFGUID, gnw2);
                break;
            }
            case 33: {
                this.d(sFGUID, gnw2);
                break;
            }
            case 34: {
                this.e(sFGUID, gnw2);
                break;
            }
        }
    }

    private void b(SFGUID sFGUID, gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"processClanInfoCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.cnk == null) {
            this.cnk = kvs.cgz();
        }
        aul aul2 = (aul)this.MessageDelegator.a(13825, this.GUID, sFGUID);
        aul2.bu = this.cng;
        aul2.jse = true;
        this.cnk.put(this.cng++, new fgl(gnw2.cV, sFGUID, gnw2.cC()));
        this.MessageDelegator.w((SFMessageBase)aul2);
    }

    private void c(SFGUID sFGUID, gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"processClanMembersCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.cnl == null) {
            this.cnl = kvs.cgz();
        }
        aee aee2 = new aee(gnw2.cV, sFGUID, gnw2.cC(), gnw2.hwj, (int)gnw2.hwk);
        aul aul2 = (aul)this.MessageDelegator.a(13825, this.GUID, sFGUID);
        aul2.bu = this.cng;
        aul2.jse = true;
        this.cnl.put(this.cng++, aee2);
        this.MessageDelegator.w((SFMessageBase)aul2);
    }

    private void d(SFGUID sFGUID, gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"processClanRelationsCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.cnm == null) {
            this.cnm = kvs.cgz();
        }
        amw amw2 = new amw(gnw2.cV, sFGUID, gnw2.cC());
        aul aul2 = (aul)this.MessageDelegator.a(13825, this.GUID, sFGUID);
        aul2.bu = this.cng;
        aul2.jse = true;
        this.cnm.put(this.cng++, amw2);
        this.MessageDelegator.w((SFMessageBase)aul2);
    }

    private void e(SFGUID sFGUID, gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"processClanHoldingsCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.cnn == null) {
            this.cnn = kvs.cgz();
        }
        if (this.cno == null) {
            this.cno = kvs.cgz();
        }
        hzb hzb2 = new hzb(gnw2.cV, sFGUID, gnw2.cC());
        hzb2.Bt(this.cng);
        aul aul2 = (aul)this.MessageDelegator.a(13825, this.GUID, sFGUID);
        aul2.jse = true;
        aul2.bu = this.cng;
        gqv gqv2 = (gqv)this.MessageDelegator.a(18702, this.GUID, sFGUID);
        gqv2.jse = true;
        gqv2.hBr = true;
        gqv2.bu = this.cng;
        this.cnn.put(this.cng++, hzb2);
        this.MessageDelegator.w((SFMessageBase)aul2);
        this.MessageDelegator.w((SFMessageBase)gqv2);
    }

    private void a(iiy iiy2) {
        hvi hvi2;
        hzb hzb2;
        amw amw2;
        aee aee2;
        fgl fgl2;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleClanInfoResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        fgl fgl3 = fgl2 = this.cnk == null ? null : (fgl)this.cnk.get(iiy2.ac());
        if (fgl2 != null) {
            fgl2.c(iiy2);
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.GUID, iiy2.CV());
            gmi2.jse = true;
            gmi2.bu = iiy2.ac();
            this.MessageDelegator.w((SFMessageBase)gmi2);
            return;
        }
        aee aee3 = aee2 = this.cnl == null ? null : (aee)this.cnl.get(iiy2.ac());
        if (aee2 != null) {
            aee2.c(iiy2);
            hqe hqe2 = (hqe)this.MessageDelegator.a(13845, this.GUID, aee2.nu());
            hqe2.j(iiy2.ac());
            hqe2.jse = true;
            hqe2.SV = aee2.up();
            hqe2.SU = aee2.getStartIndex();
            hqe2.hBq = SFDarkfallConfig.SortSearchBy.RANK.ordinal();
            hqe2.hBp = "desc";
            hqe2.Uk = this.GUID;
            this.MessageDelegator.w((SFMessageBase)hqe2);
            return;
        }
        amw amw3 = amw2 = this.cnm == null ? null : (amw)this.cnm.get(iiy2.ac());
        if (amw2 != null) {
            boolean bl = amw2.zT() == null;
            amw2.c(iiy2);
            if (bl) {
                gvd gvd2 = (gvd)this.MessageDelegator.a(13843, this.GUID, amw2.nu());
                gvd2.Uk = amw2.zT();
                gvd2.SV = 500;
                gvd2.SU = 0;
                gvd2.hJT = true;
                gvd2.hJS = Filters.PoliticFilters.ALLIED.ordinal();
                gvd2.jse = true;
                gvd2.bu = iiy2.ac();
                this.MessageDelegator.w((SFMessageBase)gvd2);
            }
            if (amw2.isComplete()) {
                this.cnm.remove(iiy2.ac());
                this.a(bvd.f((SFGUID)bvd.cXO, (int)amw2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), amw2.oQ());
            }
            return;
        }
        hzb hzb3 = hzb2 = this.cnn == null ? null : (hzb)this.cnn.get(iiy2.ac());
        if (hzb2 != null) {
            hzb2.c(iiy2);
            if (hzb2.isComplete()) {
                this.cnn.remove(iiy2.ac());
                this.a(bvd.f((SFGUID)bvd.cXO, (int)hzb2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), hzb2.oQ());
            }
            return;
        }
        hvi hvi3 = hvi2 = this.cnr == null ? null : (hvi)this.cnr.get(iiy2.ac());
        if (hvi2 != null) {
            hvi2.c(iiy2);
            uq uq2 = (uq)this.MessageDelegator.a(18718, this.GUID, hvi2.el());
            uq2.jse = true;
            uq2.ST = SFClanAccessLevelType.SupremeGeneral.ordinal();
            uq2.SS = hvi2.byc();
            uq2.SR = hvi2.CV();
            uq2.SV = hvi2.up();
            uq2.SU = hvi2.getStartIndex();
            if (this.cns == null) {
                this.cns = kvs.cgz();
            }
            this.cns.put(hvi2.el(), iiy2.ac());
            this.MessageDelegator.w((SFMessageBase)uq2);
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleClanInfoResponseMessage() : No request found awaiting received response! Message Tag: " + iiy2.ac() + ", Clan Name: " + iiy2.oP()));
        assert (false);
    }

    private void a(aem aem2) {
        hvi hvi2;
        gms gms2;
        fgl fgl2;
        fgl fgl3 = fgl2 = this.cnk == null ? null : (fgl)this.cnk.get(aem2.ac());
        if (fgl2 != null) {
            fgl2.e(aem2);
            if (fgl2.isComplete()) {
                this.cnk.remove(aem2.ac());
                this.a(bvd.f((SFGUID)bvd.cXO, (int)fgl2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), fgl2.oQ());
            }
            return;
        }
        gms gms3 = gms2 = this.cno == null ? null : (gms)this.cno.remove(aem2.ac());
        if (gms2 != null) {
            aem2.j(((Integer)gms2.fGI).intValue());
            ((hzb)gms2.fGJ).e(aem2);
            if (((hzb)gms2.fGJ).isComplete()) {
                this.cnn.remove(((hzb)gms2.fGJ).bzE());
                this.a(bvd.f((SFGUID)bvd.cXO, (int)((hzb)gms2.fGJ).jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), ((hzb)gms2.fGJ).oQ());
            }
            return;
        }
        hvi hvi3 = hvi2 = this.cnr == null ? null : (hvi)this.cnr.get(aem2.ac());
        if (hvi2 != null) {
            hvi2.e(aem2);
            if (hvi2.isComplete()) {
                this.cnr.remove(aem2.ac());
                SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)hvi2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                this.a(sFGUID, hvi2.jQ());
            }
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCharacterNamedPropertiesResponseMessage() : No request found awaiting response! Message Tag: " + aem2.ac() + ", Character GUID: " + aem2.cD()));
        assert (false);
    }

    private void b(gwe gwe2) {
        aee aee2;
        aee aee3 = aee2 = this.cnl == null ? null : (aee)this.cnl.get(gwe2.ac());
        if (aee2 != null) {
            aee2.a(gwe2);
            if (aee2.isComplete()) {
                this.cnl.remove(gwe2.ac());
                this.a(bvd.f((SFGUID)bvd.cXO, (int)aee2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), aee2.oQ());
            }
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleClanMembersResponseMessage() : No request found awaiting response! Message Tag: " + gwe2.ac()));
        assert (false);
    }

    private void b(ktm ktm2) {
        amw amw2;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleClanPoliticsResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        amw amw3 = amw2 = this.cnm == null ? null : (amw)this.cnm.get(ktm2.bu);
        if (amw2 != null) {
            aul aul2;
            SFGUID[] sFGUIDArray = amw2.a(ktm2);
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                aul2 = (aul)this.MessageDelegator.a(13825, this.GUID, sFGUIDArray[i]);
                aul2.jse = true;
                aul2.bu = ktm2.bu;
                this.MessageDelegator.w((SFMessageBase)aul2);
            }
            SFClanPoliticsTypes sFClanPoliticsTypes = amw2.zU();
            if (sFClanPoliticsTypes != null) {
                aul2 = (gvd)this.MessageDelegator.a(13843, this.GUID, amw2.nu());
                aul2.Uk = amw2.zT();
                aul2.SV = 500;
                aul2.SU = 0;
                aul2.hJT = true;
                aul2.hJS = sFClanPoliticsTypes.ordinal();
                aul2.jse = true;
                aul2.bu = ktm2.bu;
                this.MessageDelegator.w((SFMessageBase)aul2);
            } else if (amw2.isComplete()) {
                this.cnm.remove(ktm2.ac());
                this.a(bvd.f((SFGUID)bvd.cXO, (int)amw2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), amw2.oQ());
            }
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleClanPoliticsResponseMessage() : No request found awaiting response! Message Tag: " + ktm2.bu));
        assert (false);
    }

    private void a(hms hms2) {
        hzb hzb2;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCityInformationResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        hzb hzb3 = hzb2 = this.cnn == null ? null : (hzb)this.cnn.get(hms2.ac());
        if (hzb2 != null) {
            hzb2.c(hms2);
            if (hms2.fGE != null) {
                for (int i = 0; i < hms2.fGE.length; ++i) {
                    kpk kpk2 = (kpk)this.MessageDelegator.a(18720, this.GUID, hms2.fGE[i]);
                    kpk2.jse = true;
                    kpk2.ia = 2;
                    kpk2.j(this.cnh);
                    this.cno.put(this.cnh++, new gms((Object)i, (Object)hzb2));
                    this.MessageDelegator.w((SFMessageBase)kpk2);
                }
            }
            if (hzb2.isComplete()) {
                this.cnn.remove(hms2.ac());
                this.a(bvd.f((SFGUID)bvd.cXO, (int)hzb2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), hzb2.oQ());
            }
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCityInformationResponseMessage() : No request found awaiting response! Message Tag: " + hms2.bu));
        assert (false);
    }

    private void a(dpf dpf2) {
        gms gms2;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCityInformationResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        gms gms3 = gms2 = this.cno == null ? null : (gms)this.cno.get(dpf2.ac());
        if (gms2 != null) {
            int n = dpf2.ac();
            dpf2.j(((Integer)gms2.fGI).intValue());
            ((hzb)gms2.fGJ).c(dpf2);
            if (dpf2.eyG != null) {
                gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.GUID, dpf2.eyG);
                gmi2.jse = true;
                gmi2.bu = n;
                this.MessageDelegator.w((SFMessageBase)gmi2);
            }
            if (((hzb)gms2.fGJ).isComplete()) {
                this.cno.remove(dpf2.ac());
                this.cnn.remove(((hzb)gms2.fGJ).bzE());
                this.a(bvd.f((SFGUID)bvd.cXO, (int)((hzb)gms2.fGJ).jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), ((hzb)gms2.fGJ).oQ());
            }
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCityMayorResponseMessage() : No request found awaiting response! Message Tag: " + dpf2.ac()));
        assert (false);
    }

    public void d(gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleClanCityOwnerCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.cnp == null) {
            this.cnp = kvs.cgz();
        }
        ax ax2 = (ax)this.MessageDelegator.a(18737, this.GUID, bvd.cWf);
        ax2.bu = this.cng;
        ax2.jse = true;
        this.cnp.put(this.cng++, gnw2);
        this.MessageDelegator.w((SFMessageBase)ax2);
    }

    private void a(efm efm2) {
        hvi hvi2;
        gnw gnw2;
        gnw gnw3 = gnw2 = this.cnp == null ? null : (gnw)this.cnp.remove(efm2.bu);
        if (gnw2 != null) {
            int n;
            Set set = kvs.cgA();
            if (gnw2.hwl) {
                for (n = 0; n < efm2.csK.length; ++n) {
                    if (!efm2.csK[n].matches(gnw2.cV)) continue;
                    set.add(n);
                }
            } else {
                for (n = 0; n < efm2.csK.length; ++n) {
                    if (!efm2.csK[n].toLowerCase().contains(gnw2.cV.toLowerCase())) continue;
                    set.add(n);
                }
            }
            if (set.isEmpty()) {
                this.c(bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), "No cities can be found that match the supplied " + (gnw2.hwl ? "search string! Search String: " : "name! City Name: ") + gnw2.cV);
            } else {
                String string = "";
                for (int i = 0; i < 50; ++i) {
                    string = string + "=";
                }
                String[] stringArray = new String[set.size() + 3];
                int n2 = 0;
                stringArray[n2++] = string;
                stringArray[n2++] = "Cities and owners that match " + (gnw2.hwl ? "search string" : "city name") + ", '" + gnw2.cV + "':";
                for (Integer n3 : set) {
                    stringArray[n2++] = "City: " + efm2.csK[n3] + ", Current Owner: " + (efm2.anE[n3].isEmpty() ? "No Owner!" : "'" + efm2.anE[n3] + "'");
                }
                stringArray[n2++] = string;
                this.a(bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID()), stringArray);
            }
            return;
        }
        hvi hvi3 = hvi2 = this.cnr == null ? null : (hvi)this.cnr.get(efm2.bu);
        if (hvi2 != null) {
            hvi2.b(efm2);
            if (hvi2.isComplete()) {
                SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)hvi2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                this.cnr.remove(efm2.bu);
                switch (hvi2.getState()) {
                    case 1: {
                        this.c(sFGUID, "No city found with the name, '" + hvi2.pe() + "'!");
                        break;
                    }
                    case 2: {
                        this.c(sFGUID, "The city, '" + hvi2.pe() + "', is a neutral city!");
                    }
                }
            } else {
                aul aul2 = (aul)this.MessageDelegator.a(13825, this.GUID, hvi2.byc());
                aul2.jse = true;
                aul2.bu = efm2.bu;
                this.MessageDelegator.w((SFMessageBase)aul2);
            }
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCityListResponseMessage() : No request found awaiting response! Message Tag: " + efm2.bu));
        assert (false);
    }

    public void e(gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleClanCityHistoryCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        my my2 = new my(gnw2.cV, gnw2.cC());
        if (this.cnq == null) {
            this.cnq = kvs.cgz();
        }
        this.cnq.put(this.cnf, my2);
        bck bck2 = (bck)this.MessageDelegator.b(259, this.GUID, crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(my2.jN());
        bck2.setContext(this.cnf);
        bck bck3 = (bck)this.MessageDelegator.b(259, this.GUID, crh.dTO);
        bck3.dw("Darkfall_Read");
        bck3.dx(my2.jO());
        bck3.setContext(this.cnf++);
        this.MessageDelegator.b((SFMiddlewareMessage)bck2);
        this.MessageDelegator.b((SFMiddlewareMessage)bck3);
    }

    public void f(gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleClanCityHistoryCommandMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.cnr == null) {
            this.cnr = kvs.cgz();
        }
        hvi hvi2 = new hvi(gnw2.cV, gnw2.cC(), gnw2.hwj, (int)gnw2.hwk);
        ax ax2 = (ax)this.MessageDelegator.a(18737, this.GUID, bvd.cWf);
        ax2.bu = this.cng;
        ax2.jse = true;
        this.cnr.put(this.cng++, hvi2);
        this.MessageDelegator.w((SFMessageBase)ax2);
    }

    private void a(ixc ixc2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleCityBindedPlayersListResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        Integer n = this.cns == null ? null : (Integer)this.cns.remove(ixc2.cC());
        hvi hvi2 = null;
        if (n != null) {
            hvi2 = (hvi)this.cnr.get(n);
        }
        if (hvi2 != null && n != null) {
            hvi2.b(ixc2);
            for (SFGUID sFGUID : ixc2.kd) {
                gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.GUID, sFGUID);
                gmi2.jse = true;
                gmi2.bu = n;
                this.MessageDelegator.w((SFMessageBase)gmi2);
            }
            if (hvi2.isComplete()) {
                this.cnr.remove(n);
                SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)hvi2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                this.a(sFGUID, hvi2.jQ());
            }
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleCityBindedPlayersListResponseMessage() : No request found awaiting response! Message fromGUID: " + ixc2.cC()));
        assert (false);
    }

    public void g(gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handlePlayerBindstoneCommandMessages() : MessageDelegator is null!");
            assert (false);
            return;
        }
        switch (gnw2.FO) {
            case 38: {
                if (this.cnt == null) {
                    this.cnt = kvs.cgz();
                }
                if (this.cnt.containsKey(gnw2.cV.toLowerCase())) {
                    return;
                }
                this.cnt.put(gnw2.cV.toLowerCase(), gnw2);
                fxo fxo2 = new fxo();
                fxo2.gYN = 3;
                fxo2.gYO = gnw2.cV;
                icx icx2 = (icx)this.MessageDelegator.a(26884, this.GUID, bvd.cWd);
                icx2.jse = true;
                icx2.dzq = fxo2;
                icx2.bu = -3;
                this.MessageDelegator.w((SFMessageBase)icx2);
                break;
            }
            case 40: {
                SFGUID sFGUID;
                SFGUID sFGUID2 = sFGUID = this.cnu == null ? null : (SFGUID)this.cnu.remove(gnw2.hwj);
                if (sFGUID == null) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handlePlayerBindstoneCommandMessages()>Case:BINDSTONE_NAME_RESPONSE : No bindstone name request found for received response! Response Tag: " + gnw2.hwj + ", Message Player Name: " + gnw2.cV));
                    assert (false);
                    return;
                }
                SFGUID sFGUID3 = bvd.f((SFGUID)bvd.cXO, (int)sFGUID.getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                this.b(sFGUID3, "Player '" + gnw2.cV + "' is currently " + (gnw2.hwi == null ? "not bound to a bindstone!" : "bound to bindstone '" + gnw2.hwi + "'"));
                break;
            }
        }
    }

    private void d(fgk fgk2) {
        gnw gnw2;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleObjectInfoManagerLookupResponseMessagesForBindstoneQueries() : MessageDelegator is null!");
            assert (false);
            return;
        }
        gnw gnw3 = gnw2 = this.cnt == null ? null : (gnw)this.cnt.remove(fgk2.dzq.gYO.toLowerCase());
        if (gnw2 == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleObjectInfoManagerLookupResponseMessagesForBindstoneQueries() : No player lookup request issued for received player data! Lookup String Key Data: " + fgk2.dzq.gYO + ", Message Tag: " + fgk2.bu));
            assert (false);
            return;
        }
        if (fgk2.gbP == null || fgk2.gbP.length == 0) {
            SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
            this.c(sFGUID, "No player found with the name, '" + gnw2.cV + "'!");
        } else {
            if (this.cnu == null) {
                this.cnu = kvs.cgz();
            }
            this.cnu.put(this.cng, gnw2.cC());
            gnw2.cV = fgk2.gbP[0].rH;
            gnw2.hD(fgk2.gbP[0].kT);
            gnw2.l(this.GUID);
            gnw2.FO = 39;
            gnw2.hwj = this.cng++;
            this.MessageDelegator.w((SFMessageBase)gnw2);
        }
    }

    public void h(gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handlePlayerInventoryGameMasterMessages() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (gnw2.FO == 41) {
            int n = hsj.bvJ().getType(gnw2.hwi);
            if (n < 0) {
                SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                this.c(sFGUID, "Resource, '" + gnw2.hwi + ", is unrecognised!");
                return;
            }
        } else if (gnw2.FO == 42) {
            if (!(gnw2.hwi == null || gnw2.hwi.equals("all") || gnw2.hwi.equals("backpack") || gnw2.hwi.equals("bank") || gnw2.hwi.equals("clanvault") || gnw2.hwi.equals("housevault") || gnw2.hwi.equals("housevendor"))) {
                SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                this.c(sFGUID, "Source inventory parameter, '" + gnw2.hwi + "', is unrecognised!");
                this.c(sFGUID, "Must be either 'all', 'bank', 'clanvault', 'housevault' or 'housevendor'!");
                return;
            }
        } else {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handlePlayerInventoryGameMasterMessage() : Unhandled game master message operation type received! OperationType: " + gnw2.FO));
            assert (false);
            return;
        }
        if (this.cnv == null) {
            this.cnv = kvs.cgz();
        }
        if (this.cnv.containsKey(gnw2.cV.toLowerCase())) {
            return;
        }
        this.cnv.put(gnw2.cV.toLowerCase(), gnw2);
        fxo fxo2 = new fxo();
        fxo2.gYN = 3;
        fxo2.gYO = gnw2.cV;
        icx icx2 = (icx)this.MessageDelegator.a(26884, this.GUID, bvd.cWd);
        icx2.dzq = fxo2;
        icx2.bu = -4;
        this.MessageDelegator.w((SFMessageBase)icx2);
    }

    private void e(fgk fgk2) {
        gnw gnw2;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleObjectInfoManagerLookupResponseMessagesForInventoryQueriesAndLists() : MessageDelegator is null!");
            assert (false);
            return;
        }
        gnw gnw3 = gnw2 = this.cnv == null ? null : (gnw)this.cnv.remove(fgk2.dzq.gYO.toLowerCase());
        if (gnw2 == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleObjectInfoManagerLookupResponseMessagesForInventoryQueriesAndLists() : No player lookup request issued for received player data! Lookup String Key Data: " + fgk2.dzq.gYO + ", Message Tag: " + fgk2.bu));
            assert (false);
            return;
        }
        if (fgk2.gbP == null || fgk2.gbP.length == 0) {
            SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
            this.c(sFGUID, "No player found with the name, '" + gnw2.cV + "'!");
            return;
        }
        if (!fgk2.gbP[0].uC()) {
            SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
            this.c(sFGUID, "Player, '" + fgk2.gbP[0].rH + "', is off-line! Command is only valid for on-line players!");
            return;
        }
        if (this.cnw == null) {
            this.cnw = kvs.cgz();
        }
        bnp bnp2 = new bnp(gnw2, fgk2);
        this.cnw.put(this.cng, bnp2);
        gbr gbr2 = (gbr)this.MessageDelegator.a(8003, this.GUID, bnp2.TL());
        gbr2.j(this.cng++);
        this.MessageDelegator.w((SFMessageBase)gbr2);
    }

    private void a(gbr gbr2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleInvetoriesCountRequestGameMasterMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        gbr2.rI(1);
        gbr2.rI(2);
        if (this.aDy.nu() != null && !this.aDy.nu().equals((Object)SFGUID.RESERVED_GUID)) {
            gbr2.rI(4);
        }
        if (this.aDy.bRB() != null && this.aDy.bRB().bBm()) {
            gbr2.hD(this.aDy.bRB().bBq());
            this.MessageDelegator.w((SFMessageBase)gbr2);
        } else {
            evz evz2 = (evz)this.MessageDelegator.a(8004, this.GUID, gbr2.cC());
            evz2.rG(gbr2.baw());
            evz2.j(gbr2.ac());
            this.MessageDelegator.w((SFMessageBase)evz2);
        }
    }

    private void a(evz evz2) {
        bnp bnp2;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleInvetoriesCountResponseGameMasterMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        bnp bnp3 = bnp2 = this.cnw == null ? null : (bnp)this.cnw.get(evz2.ac());
        if (bnp2 == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleInventoriesCountResponseGameMasterMessage() : No request found for received inventories count message! Message Tag: " + evz2.ac()));
            assert (false);
            return;
        }
        bnp2.b(evz2);
        if (bnp2.isComplete()) {
            this.cnw.remove(evz2.ac());
            SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)bnp2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
            this.a(sFGUID, bnp2.jQ());
        } else {
            guq guq2 = (guq)this.MessageDelegator.a(26632, this.GUID, bnp2.TL());
            guq2.sk = this.GUID;
            guq2.bu = evz2.ac();
            guq2.cV = bnp2.TK();
            this.MessageDelegator.w((SFMessageBase)guq2);
        }
    }

    private void b(cbz cbz2) {
        gnw gnw2;
        bnp bnp2;
        bnp bnp3 = bnp2 = this.cnw == null ? null : (bnp)this.cnw.get(cbz2.bu);
        if (bnp2 != null) {
            bnp2.c(cbz2);
            if (bnp2.isComplete()) {
                this.cnw.remove(cbz2.bu);
                SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)bnp2.jP().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
                this.a(sFGUID, bnp2.jQ());
            }
            return;
        }
        gnw gnw3 = gnw2 = this.cny == null ? null : (gnw)this.cny.remove(cbz2.bu);
        if (gnw2 != null) {
            dij[] dijArray = cbz2.dwZ;
            Map map2 = kvs.cgz();
            for (int i = 0; i < dijArray.length; ++i) {
                if (map2.containsKey(dijArray[i].ResourceType)) {
                    ((dij)map2.get((Object)Integer.valueOf((int)dijArray[i].ResourceType))).jW += dijArray[i].jW;
                    continue;
                }
                map2.put(dijArray[i].ResourceType, dijArray[i]);
            }
            dijArray = map2.values().toArray(new dij[map2.size()]);
            dux dux2 = hsj.bvJ();
            SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
            switch (gnw2.FO) {
                case 43: {
                    int n = dux2.getType(gnw2.hwi);
                    int n2 = -1;
                    for (int i = 0; i < dijArray.length; ++i) {
                        if (dijArray[i].ResourceType != n) continue;
                        n2 = i;
                        break;
                    }
                    if (n2 < 0) {
                        this.b(sFGUID, "Item, '" + gnw2.hwi + "', could not be found in the clan vault of '" + gnw2.cV + "'!");
                        break;
                    }
                    this.b(sFGUID, "Item, '" + gnw2.hwi + "', found in clan vault of '" + gnw2.cV + "', they have x" + dijArray[n2].jW + "!");
                    break;
                }
                case 44: {
                    int n;
                    boolean bl = false;
                    int n3 = dijArray.length - 1;
                    while (!bl) {
                        bl = true;
                        for (int i = 0; i < n3; ++i) {
                            if (dux2.getName(dijArray[i].ResourceType).compareTo(dux2.getName(dijArray[i + 1].ResourceType)) <= 0) continue;
                            dij dij2 = dijArray[i];
                            dijArray[i] = dijArray[i + 1];
                            dijArray[i + 1] = dij2;
                            bl = false;
                        }
                        --n3;
                    }
                    String string = "";
                    for (n = 0; n < 50; ++n) {
                        string = string + "=";
                    }
                    n = 0;
                    String[] stringArray = new String[dijArray.length == 0 ? 4 : dijArray.length + 3];
                    stringArray[n++] = string;
                    stringArray[n++] = "Clan Vault Contents List for '" + gnw2.cV + "':";
                    if (dijArray.length == 0) {
                        stringArray[n++] = "... Clan vault is empty!";
                    } else {
                        for (dij dij3 : dijArray) {
                            stringArray[n++] = "- '" + dux2.getName(dij3.ResourceType) + "' x" + dij3.jW;
                        }
                    }
                    stringArray[n++] = string;
                    this.a(sFGUID, stringArray);
                    break;
                }
            }
            return;
        }
        dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleMonitorItemListResponseMessage() : No request found for received response message! Message Tag: " + cbz2.bu + ", Player Name: '" + cbz2.cV + "'"));
        assert (false);
    }

    public void i(gnw gnw2) {
        int n;
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleClanInventoryGameMasterMessages() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (gnw2.FO == 43 && (n = hsj.bvJ().getType(gnw2.hwi)) < 0) {
            SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
            this.c(sFGUID, "Supplied resource name, '" + gnw2.hwi + "', is invalid!");
            return;
        }
        String string = "SELECT ClanGUID FROM clan_names WHERE ClanName = " + this.ah(gnw2.cV) + " AND GameID = " + hip.bba + " AND WorldID = " + hip.bbb;
        if (this.cnx == null) {
            this.cnx = kvs.cgz();
        }
        this.cnx.put(this.cnf, gnw2);
        bck bck2 = (bck)this.MessageDelegator.b(259, this.GUID, crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.setContext(this.cnf++);
        bck2.dx(string);
        this.MessageDelegator.b((SFMiddlewareMessage)bck2);
    }

    public void j(gnw gnw2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleListSeaFortressInfoGameMasterMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.cnz != null) {
            return;
        }
        this.cnz = gnw2;
        drb drb2 = (drb)this.MessageDelegator.a(24849, this.GUID, bvd.cWf);
        this.MessageDelegator.w((SFMessageBase)drb2);
    }

    private void a(bkj bkj2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)"handleFortressSystemListResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.cnz == null) {
            dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleFortressSystemListResponseMessage() : Sea-fortress list response message received, but no request command is awaiting processing! Response GUID: " + bkj2.cC()));
            assert (false);
            return;
        }
        if (bkj2.aCu == null) {
            SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)this.cnz.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
            this.c(sFGUID, "No sea-fortresses are loaded!");
            this.cnz = null;
            if (this.cnA != null) {
                this.cnA.clear();
            }
        } else {
            this.cnz.hwj = bkj2.aCu.length;
            for (SFGUID sFGUID : bkj2.aCu) {
                khs khs2 = (khs)this.MessageDelegator.a(24845, this.GUID, sFGUID);
                this.MessageDelegator.w((SFMessageBase)khs2);
            }
        }
    }

    private void a(lix lix2) {
        if (this.cnA == null) {
            this.cnA = kvs.cgA();
        }
        this.cnA.add(lix2);
        if (this.cnz.hwj == this.cnA.size()) {
            int n;
            SFGUID sFGUID = this.cnA.toArray(new lix[this.cnA.size()]);
            boolean bl = false;
            int n2 = ((lix[])sFGUID).length - 1;
            while (!bl) {
                bl = true;
                for (int i = 0; i < n2; ++i) {
                    if (sFGUID[i].dHB.compareTo(sFGUID[i + 1].dHB) <= 0) continue;
                    lix lix3 = sFGUID[i];
                    sFGUID[i] = sFGUID[i + 1];
                    sFGUID[i + 1] = lix3;
                    bl = false;
                }
                --n2;
            }
            String string = "";
            for (n = 0; n < 50; ++n) {
                string = string + "=";
            }
            n = 0;
            String[] stringArray = new String[this.cnz.hwj * 3 + 2];
            stringArray[n++] = string;
            for (lix lix4 : sFGUID) {
                stringArray[n++] = "Fortress: '" + lix4.dHB + "'...";
                stringArray[n++] = "- Current Clan Owner: " + (lix4.abW == null ? "*No Current Owner!*" : "'" + lix4.abW + "'");
                stringArray[n++] = "- Remaining Invulnerability Time: " + (lix4.lll <= 0.0 ? "Vulnerable Now!" : SFGameTime.getFormattedDateStringFromSeconds(lix4.lll));
            }
            stringArray[n++] = string;
            SFGUID sFGUID2 = bvd.f((SFGUID)bvd.cXO, (int)this.cnz.cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
            this.a(sFGUID2, stringArray);
            this.cnz = null;
            this.cnA.clear();
        }
    }

    private void a(SFGUID sFGUID, String[] stringArray) {
        if (sFGUID == null || stringArray == null) {
            return;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            this.b(sFGUID, stringArray[i]);
        }
    }

    private void b(lpv lpv2) {
        switch (lpv2.lqO) {
            case 13825: {
                fgl fgl2;
                fgl fgl3 = fgl2 = this.cnk == null ? null : (fgl)this.cnk.remove(lpv2.lqP);
                if (fgl2 == null) {
                    amw amw2 = fgl2 = this.cnm == null ? null : (amw)this.cnm.remove(lpv2.lqP);
                }
                if (fgl2 != null) break;
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemMessageSendingErrorMessages() : No clan information request issued for received failed-message context/tag! Failed Message Tag: " + lpv2.lqP));
                assert (false);
                return;
            }
            case 12811: {
                fgl fgl4;
                fgl fgl5 = fgl4 = this.cnk == null ? null : (fgl)this.cnk.remove(lpv2.lqP);
                if (fgl4 == null) {
                    gms gms2;
                    gms gms3 = gms2 = this.cno == null ? null : (gms)this.cno.remove(lpv2.lqP);
                    if (gms2 != null) {
                        fgl4 = (ww)gms2.fGJ;
                    }
                }
                if (fgl4 != null) break;
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemMessageSendingErrorMessages() : No character named properties request issued for received failed-message context/tag! Message Tag: " + lpv2.lqP));
                assert (false);
                return;
            }
            case 13845: {
                aee aee2;
                aee aee3 = aee2 = this.cnl == null ? null : (aee)this.cnl.remove(lpv2.lqP);
                if (aee2 != null) break;
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemMessageSendingErrorMessages() : No clan members request issued for received failed-message context/tag! Failed Message Tag: " + lpv2.lqP));
                assert (false);
                return;
            }
            case 13843: {
                amw amw3;
                amw amw4 = amw3 = this.cnm == null ? null : (amw)this.cnm.remove(lpv2.lqP);
                if (amw3 != null) break;
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemMessageSendingErrorMessages() : No clan politics request issued for received failed-message context/tag! Failed Message Tag: " + lpv2.lqP));
                assert (false);
                return;
            }
            case 18702: {
                hzb hzb2;
                hzb hzb3 = hzb2 = this.cnn == null ? null : (hzb)this.cnn.remove(lpv2.lqP);
                if (hzb2 != null) break;
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemMessageSendingErrorMessages() : No city information request issued for received failed-message context/tag! Failed Message Tag: " + lpv2.lqP));
                assert (false);
                return;
            }
            case 18720: {
                gms gms4;
                hzb hzb4 = null;
                gms gms5 = gms4 = this.cno == null ? null : (gms)this.cno.remove(lpv2.lqP);
                if (gms4 != null) {
                    hzb4 = (hzb)gms4.fGJ;
                }
                if (hzb4 != null && gms4 != null) break;
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemMessageSendingErrorMessages() : No city mayor request issued for received failed-message context/tag! Failed Message Tag: " + lpv2.lqP));
                assert (false);
                return;
            }
            case 18737: {
                gnw gnw2 = this.cnp == null ? null : (gnw)this.cnp.remove(lpv2.lqP);
                hvi hvi2 = null;
                if (gnw2 == null) {
                    hvi hvi3 = hvi2 = this.cnr == null ? null : (hvi)this.cnr.remove(lpv2.lqP);
                }
                if (gnw2 != null || hvi2 != null) break;
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemMessageSendingErrorMessages() : No city list request issued for received failed-message context/tag! Failed Message Tag: " + lpv2.lqP));
                assert (false);
                return;
            }
            case 18718: {
                Integer n;
                Integer n2 = n = this.cns == null ? null : (Integer)this.cns.remove(lpv2.cpd());
                if (n == null) {
                    dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemMessageSendingErrorMessages() : No bindstone list request issued for recieved toGUID! Failed toGUID: " + lpv2.cpd()));
                    assert (false);
                    return;
                }
                hvi hvi4 = (hvi)this.cnr.remove(n);
                break;
            }
            default: {
                super.receiveMessage((SFMessageBase)lpv2);
            }
        }
    }

    private void a(dky dky2) {
        if (dky2.euf instanceof aul) {
            fgl fgl2;
            aul aul2 = (aul)dky2.euf;
            fgl fgl3 = fgl2 = this.cnk == null ? null : (fgl)this.cnk.remove(aul2.bu);
            if (fgl2 == null) {
                amw amw2 = fgl2 = this.cnm == null ? null : (amw)this.cnm.remove(aul2.bu);
            }
            if (fgl2 == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleMiddlewareDeliveryErrorMessage() : No clan information request issued for received failed-message context/tag! Failed Message Tag: " + aul2.bu));
                assert (false);
                return;
            }
        } else if (dky2.euf instanceof gmi) {
            fgl fgl4;
            gmi gmi2 = (gmi)dky2.euf;
            fgl fgl5 = fgl4 = this.cnk == null ? null : (fgl)this.cnk.remove(gmi2.bu);
            if (fgl4 == null) {
                gms gms2;
                gms gms3 = gms2 = this.cno == null ? null : (gms)this.cno.remove(gmi2.bu);
                if (gms2 != null) {
                    fgl4 = (ww)gms2.fGJ;
                }
            }
            if (fgl4 == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleMiddlewareDeliveryErrorMessage() : No character named properties request issued for received failed-message context/tag! Failed Message Tag: " + gmi2.bu));
                assert (false);
                return;
            }
        } else if (dky2.euf instanceof hqe) {
            aee aee2;
            hqe hqe2 = (hqe)dky2.euf;
            aee aee3 = aee2 = this.cnl == null ? null : (aee)this.cnl.remove(hqe2.ac());
            if (aee2 == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleMiddlewareDeliveryErrorMessage() : No clan members request issued for received failed-message context/tag! Failed Message Tag: " + hqe2.ac()));
                assert (false);
                return;
            }
        } else if (dky2.euf instanceof gvd) {
            amw amw3;
            gvd gvd2 = (gvd)dky2.euf;
            amw amw4 = amw3 = this.cnm == null ? null : (amw)this.cnm.remove(gvd2.bu);
            if (amw3 == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleMiddlewareDeliveryErrorMessage() : No clan politics request issued for received failed-message context/tag! Failed Message Tag: " + gvd2.bu));
                assert (false);
                return;
            }
        } else if (dky2.euf instanceof gqv) {
            hzb hzb2;
            gqv gqv2 = (gqv)dky2.euf;
            hzb hzb3 = hzb2 = this.cnn == null ? null : (hzb)this.cnn.remove(gqv2.bu);
            if (hzb2 == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleMiddlewareDeliveryErrorMessage() : No city information request issued for received failed-message context/tag! Failed Message Tag: " + gqv2.bu));
                assert (false);
                return;
            }
        } else if (dky2.euf instanceof kpk) {
            gms gms4;
            kpk kpk2 = (kpk)dky2.euf;
            hzb hzb4 = null;
            gms gms5 = gms4 = this.cno == null ? null : (gms)this.cno.remove(kpk2.ac());
            if (gms4 != null) {
                hzb4 = (hzb)gms4.fGJ;
            }
            if (hzb4 == null || gms4 == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleMiddlewareDeliveryErrorMessage() : No city mayor request issued for received failed-message context/tag! Failed Message Tag: " + kpk2.ac()));
                assert (false);
                return;
            }
        } else if (dky2.euf instanceof ax) {
            ax ax2 = (ax)dky2.euf;
            gnw gnw2 = this.cnp == null ? null : (gnw)this.cnp.remove(ax2.bu);
            hvi hvi2 = null;
            if (gnw2 == null) {
                hvi hvi3 = hvi2 = this.cnr == null ? null : (hvi)this.cnr.remove(ax2.bu);
            }
            if (gnw2 == null && hvi2 == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleMiddlewareDeliveryErrorMessage() : No request issued for received failed-message context/tag! Failed Message Tag: " + ax2.bu));
                assert (false);
                return;
            }
        } else if (dky2.euf instanceof uq) {
            Integer n;
            uq uq2 = (uq)dky2.euf;
            Integer n2 = n = this.cns == null ? null : (Integer)this.cns.remove(uq2.alC());
            if (n == null) {
                dkh.c((int)5, (String)"SFPlayerObjectServer", (String)("handleSystemMessageSendingErrorMessages() : No bindstone list request issued for recieved toGUID! Failed toGUID: " + uq2.alC()));
                assert (false);
                return;
            }
            hvi hvi4 = (hvi)this.cnr.remove(n);
        }
        super.receiveMiddlewareMessage((SFMiddlewareMessage)dky2);
    }

    public void a(gnw gnw2, gtk gtk2) {
        if (this.lHt == null) {
            this.lHt = kvs.cgz();
        }
        this.lHt.put(this.lHs, new gms((Object)gnw2, (Object)gtk2));
        mbs mbs2 = (mbs)this.MessageDelegator.a(11114, this.GUID, gtk2.kT);
        mbs2.FZ(gnw2.FO == 48 ? 0 : 1);
        mbs2.pY(gnw2.hwl);
        mbs2.j(this.lHs++);
        this.MessageDelegator.w((SFMessageBase)mbs2);
    }

    private void a(mby mby2) {
        gms gms2;
        gms gms3 = gms2 = this.lHt == null ? null : (gms)this.lHt.remove(mby2.ac());
        if (gms2 == null) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleSystemTrialAccountStatusResponseMessage() : No request found for received message tag!!! MessageTag: " + mby2.ac()));
            assert (false);
            return;
        }
        SFGUID sFGUID = bvd.f((SFGUID)bvd.cXO, (int)((gnw)gms2.fGI).cC().getNodeID(), (int)this.GUID.getObjectSpaceGUID());
        this.b(sFGUID, "Trial account status for '" + ((gtk)gms2.fGJ).rH + "' " + (((gnw)gms2.fGI).FO == 48 ? "is " : "has been set to ") + mby2.cwg());
    }

    private void i(int n, boolean bl) {
        assert (this.Initialized);
        assert (n > 0);
        ah ah2 = (ah)this.MessageDelegator.a(13322, this.GUID, bvd.cWm);
        ah2.ConfigType = n;
        ah2.aS = bl;
        this.MessageDelegator.w((SFMessageBase)ah2);
        SFGUID sFGUID = bvd.i((SFGUID)bvd.cWm, (int)65534);
        ah2 = (ah)this.MessageDelegator.a(13322, this.GUID, sFGUID);
        ah2.ConfigType = n;
        ah2.aS = bl;
        this.MessageDelegator.w((SFMessageBase)ah2);
    }

    private void d(int n, float f) {
        assert (this.Initialized);
        assert (n > 0);
        cwq cwq2 = (cwq)this.MessageDelegator.a(13326, this.GUID, bvd.cWm);
        cwq2.efk = n;
        cwq2.efl = f;
        this.MessageDelegator.w((SFMessageBase)cwq2);
        SFGUID sFGUID = bvd.i((SFGUID)bvd.cWm, (int)65534);
        cwq2 = (cwq)this.MessageDelegator.a(13326, this.GUID, sFGUID);
        cwq2.efk = n;
        cwq2.efl = f;
        this.MessageDelegator.w((SFMessageBase)cwq2);
    }

    public void a(SFChatConstants.ChatNotificationType chatNotificationType, hbe ... hbeArray) {
        assert (chatNotificationType != null);
        SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)this.atU().uD());
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(chatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    private void b(SFGUID sFGUID, String string) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (string != null);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    private void c(SFGUID sFGUID, String string) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (string != null);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    private void a(SFGUID sFGUID, ft[] ftArray, boolean bl, boolean bl2) {
        assert (sFGUID != null);
        assert (ftArray != null);
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, sFGUID.getOSGUID());
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.GUID;
        itz2.TargetObjectGUID = sFGUID;
        itz2.ctM = ftArray;
        itz2.ctN = bl;
        itz2.ctO = bl2;
        if (knm.kBH) {
            itz2.jhq = true;
        }
        this.MessageDelegator.w((SFMessageBase)itz2);
    }

    private void b(int n, String string, boolean bl) {
        assert (n > 0);
        assert (string != null);
        avg avg2 = (avg)this.MessageDelegator.a(9245, this.GUID, this.MessageDelegator.getGUID());
        avg2.SourceObjectGUID = this.GUID;
        avg2.TargetObjectGUID = this.GUID;
        avg2.FO = n;
        avg2.cV = string;
        if (n == 2) {
            avg2.bt = lmr.loc;
            avg2.bkt = bl;
        } else if (n == 3) {
            avg2.bt = lmr.lod;
            avg2.bku = bl;
        } else {
            avg2.bt = lmr.log;
        }
        this.MessageDelegator.w((SFMessageBase)avg2);
    }

    public final void a(gkw gkw2) {
        if (this.aDy != null) {
            this.aDy.d(gkw2);
            this.aDy.fz(((gxu)this.aEM.rK()).blu());
        }
    }

    public final void a(gkw gkw2, int n) {
        if (this.aDy != null) {
            this.aDy.d(gkw2);
        }
    }

    public final void b(gkw gkw2, int n) {
        if (this.aDy != null) {
            this.aDy.d(gkw2);
        }
    }

    public final void b(gkw gkw2) {
        if (this.aDy != null) {
            this.aDy.d(gkw2);
        }
        this.aEM.aKh().eX(gkw2.GUID);
    }

    protected void a(klb klb2) {
        switch (klb2.caC()) {
            case 5377: {
                knr knr2 = (knr)klb2;
                if (knr2.hXf) {
                    super.a(klb2);
                    break;
                }
                igd[] igdArray = knr2.kCX;
                if (igdArray == null) {
                    return;
                }
                for (igd igd2 : igdArray) {
                }
                break;
            }
            case 5379: {
                hgs hgs2 = (hgs)klb2;
                if (hgs2.hXf) {
                    super.a(klb2);
                    break;
                }
                SFGUID[] sFGUIDArray = hgs2.apW;
                if (sFGUIDArray == null) {
                    return;
                }
                for (SFGUID sFGUID : sFGUIDArray) {
                }
                break;
            }
            default: {
                super.a(klb2);
            }
        }
    }

    public void a(gtk gtk2) {
        if (this.cmU == null) {
            this.cmU = new gzd(this);
            this.cmU.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.cmU);
        }
        this.cmU.h(gtk2);
    }

    public void KK() {
        if (this.cmU == null) {
            this.cmU = new gzd(this);
            this.cmU.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.cmU);
        }
        this.cmU.bmn();
    }

    public boolean KL() {
        return this.KB();
    }
}

