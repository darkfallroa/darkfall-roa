// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class ahn
extends cgf
implements cgj {
    private static final boolean die = true;
    private static final boolean dif = false;
    private static final char[] dig = "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
    private Random cba = new Random();
    private boolean dih = false;
    private static final double cgud = 0.125;
    private static final int cgue = 1;
    private double cguf = 0.0;
    private static final double cgug = 10.0;
    private static final int cguh = 256;
    private final LinkedList cgui = new LinkedList();
    private final HashMap cguj = new HashMap();
    private static final int clwt = 256;
    private final LinkedList clwu = new LinkedList();
    private final HashMap cguk = new HashMap();
    private SFNodeInfo[] dii = null;
    private SFNodeInfo[] dij = null;
    private String[] dik = null;
    private int dil;
    private int dim = 0;
    private boolean din = false;
    private Map dio = ner.rzk();
    private Map dip = ner.rzk();
    private Map diq = ner.rzk();
    private Map cflz = ner.rzk();
    private Map dir = ner.rzk();
    private Map dis = ner.rzk();
    private Map dit = ner.rzk();
    private boolean diu = false;
    private boolean div = false;
    private Map diw = ner.rzk();
    private Map dix = ner.rzk();
    private Map diy = ner.rzk();
    private Map diz = ner.rzk();
    private List dja = ner.rzj();
    private Map djb = ner.rzk();
    private int djc = 1;
    private Map djd = ner.rzk();
    private int dje = 1;
    private Map djf = ner.rzk();
    private int djg = 1;
    private boolean djh;
    private amo dji;
    private ana djj;
    private int djk;
    private SFGameTime CurrentTime;
    private double djl = 0.0;
    private double djm = 30.0;
    private boolean djn;
    private static final double arsn = 15.0;
    private double arsv = 0.0;
    private qco bdjl = null;
    private boolean bdjr = false;
    private final Map ckwd = ner.rzk();
    private static final double cluh = 45.0;
    private static final double clui = 5.0;
    private double cluj = 0.0;
    private double cluk = 0.0;
    private int djo = 0;
    private SFGUID djp;
    private double djq;
    private double djr;
    private boolean djs;
    private nkj djt;
    private boolean dju;
    private static final boolean djv = false;
    private static final int djw = 0;
    private static final int djx = 1;
    final List djy = ner.rzj();
    private List djz = ner.rzj();
    private Map dka = ner.rzk();
    private Map dkb = ner.rzk();
    private Map dkc = ner.rzk();
    private Map chrx = ner.rzk();
    private int ddz = 1;
    private Map dkd = ner.rzk();
    private Map dke = ner.rzk();
    private int dkf = 0;
    private Set dkg = null;
    private Set dkh = null;
    private Map dki = ner.rzk();
    private int dkj = 0;
    private Map dkk = ner.rzk();
    private int dkl = 0;
    private static final boolean dkm = true;
    private ahm dkn = null;
    private int dko = 0;
    private boolean dkp = false;
    private SFGUID dkq = null;
    private Map dkr = null;
    private int dks = 0;
    private gro dkt = null;
    private Set dku = null;
    private Map dkv = null;
    private int dkw = 0;
    private Timestamp dkx = null;
    public static final String cfma = "EVICT_IF_PARKED|";
    private final Map dky = ner.rzk();
    private int dkz = 0;
    private final Map dla = ner.rzk();
    private int dlb = 0;
    private final Map dlc = ner.rzk();
    private int dld = 0;

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.dji = new amo();
            this.dji.setGUID(net.tzr);
            this.MessageDelegator.kbw().kbs().aaa(this.dji);
            this.aab(SFObject$States.INITIALIZED);
            this.dkn = new ahm();
            this.dkn.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.dkn);
        }
        this.djl = this.MessageDelegator.fcs().TotalTime;
        this.djt = new nkj(this.MessageDelegator.fcs().TotalTime, 20.0);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.vef();
        this.wio();
        if (this.bdjr && this.bdjl != null && this.CurrentTime != null && this.CurrentTime.TotalTime - this.arsv >= 15.0) {
            this.bdjr = false;
            this.aab(this.bdjl);
        }
        this.whs();
        if (this.djt != null && this.djt.aip(sFGameTime.TotalTime)) {
            if (this.dji.blg()) {
                this.djt = null;
                this.dkn.aaa(this);
            } else {
                this.djt.aiq(sFGameTime.TotalTime);
            }
        }
        this.CurrentTime = sFGameTime;
        if (this.CurrentObjectState == SFObject$States.INITIALIZED) {
            if (this.isReadyToRun()) {
                this.aab(SFObject$States.READY);
            }
        } else if (this.CurrentObjectState == SFObject$States.READY) {
            this.aab(SFObject$States.RUNNING);
        } else if (this.CurrentObjectState == SFObject$States.RUNNING) {
            Object object;
            if (sFGameTime.TotalTime > this.djl + this.djm) {
                this.djl = sFGameTime.TotalTime;
                nhv.aav(3, this.getClass().getSimpleName(), "doTick() : Clients = " + this.diw.size() + ", Chars = " + this.diz.size() + ", AI = " + this.dip.size() + ",PSOs loaded = " + this.diq.size() + ", Pending = " + this.dix.size() + ", ServerAssigned = " + this.diy.size());
            }
            if (!this.dih) {
                object = (mkr)this.MessageDelegator.aae(3331);
                ((mfr)object).blu(this.GUID);
                SFGUID sFGUID = new SFGUID(65531, SFGUID.RESERVED_GUID.getObjectSpaceGUID(), SFGUID.RESERVED_GUID.getObjectGUID());
                ((mkn)object).ahm(sFGUID);
                ((mkr)object).bltv = 236;
                ((mkr)object).bltx = false;
                ((mkr)object).blty = rep.wmq();
                ((mkr)object).blud = true;
                ((mkr)object).bluc = false;
                ((mkr)object).zlu = false;
                this.MessageDelegator.aaa((mfr)object);
                mmp mmp2 = (mmp)this.MessageDelegator.aae(548);
                mmp2.bmj(new SFGUID(65531, SFGUID.RESERVED_GUID.getObjectSpaceGUID(), SFGUID.RESERVED_GUID.getObjectGUID()));
                mmp2.ayg(true);
                mmp2.blu(this.GUID);
                mmp2.bll(this.MessageDelegator.kbu());
                mmp2.axg(0.05f);
                mmp2.axh(5.0f);
                this.MessageDelegator.aaa(mmp2);
                this.dih = true;
            }
            if (!this.dju) {
                object = new bri();
                ((bri)object).aab(this);
                this.MessageDelegator.aaa((SFObject)object);
                this.dju = true;
            }
        }
    }

    @Override
    public boolean isReadyToRun() {
        if (this.CurrentObjectState == SFObject$States.INITIALIZED) {
            if (!this.djh) {
                if (this.dij == null || this.dij.length == 0) {
                    return false;
                }
                this.djk = this.CurrentTime.TickCount;
                this.atf();
                this.djh = true;
                return false;
            }
            if (this.dik != null && this.dim != this.dik.length) {
                nhv.aav(4, this.getClass().getSimpleName(), "isReadyToRun() : Not Ready to Run. Still loading objects. OKOSLoadCount = " + this.dim + ", NrOfFilenames = " + this.dik.length);
                return false;
            }
        }
        return true;
    }

    private final void aab(SFObject$States sFObject$States) {
        if (sFObject$States == null) {
            assert (false);
            return;
        }
        switch (sFObject$States) {
            case UNINITIALIZED: {
                break;
            }
            case INITIALIZED: {
                break;
            }
            case READY: {
                this.asw();
                this.asx();
                break;
            }
            case RUNNING: {
                if (this.djk + 50 > this.MessageDelegator.fcs().TickCount) {
                    return;
                }
                if (!this.din && SFDarkfallConfig.bpjx >= 4) {
                    assert (this.dij != null && this.dij.length > 0) : "GL Servers are invalid!";
                    this.dji.aaa(this.dij);
                    this.dji.blj();
                    this.din = true;
                }
                if (!this.dji.blg()) {
                    return;
                }
                if (!this.diu) {
                    return;
                }
                this.asy();
                break;
            }
            case PREPARE_FOR_CLEANUP: {
                this.ScheduledForRemoval = true;
                break;
            }
            case CLEANUP: {
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "changeState() : Unknown State type = " + String.valueOf((Object)sFObject$States));
                assert (false) : "Unknown state type!";
                return;
            }
        }
        nhv.aav(0, this.getClass().getSimpleName(), "changeState() : OS " + String.valueOf(this.GUID) + ", NewState [" + String.valueOf((Object)sFObject$States) + "]. OldState [" + String.valueOf((Object)this.CurrentObjectState) + "]");
        this.CurrentObjectState = sFObject$States;
    }

    public SFNodeInfo afo(int n) {
        aht aht2 = (aht)this.diy.get(n);
        if (aht2 == null) {
            String string = "Could not find ServerAssigneClient for NodeID = " + n + ". Size of ServerAssignedClients map = " + this.diy.size();
            return null;
        }
        return aht2.dlv;
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            case 8: {
                this.aaa((mqi)sFResourceResponseBase);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    private void aaa(mqi mqi2) {
        if (mqi2.rnr() != 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleResourceLevelAssembleResponse() : ERROR Level [" + mqi2.rnq() + "]. Result = " + mqi2.rnr());
            assert (false);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 537: {
                msy msy2 = (msy)sFResponseBase;
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : ==== ENGINE FRAME-RATE SENSOR RESPONSE ===");
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : NODE ID: " + msy2.ple.getNodeID() + " Frame ID=" + msy2.bney);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : LineContainmentRequestCount:" + msy2.bnfc);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : SphereContainmentRequestCount:" + msy2.bnfd);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : SensorCount:" + msy2.bnfg);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : VelocityTimerCount:" + msy2.bnfe);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : PhysicsVelocityTimerCount:" + msy2.bnff);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : ComplexObjectCount:" + msy2.bnfh);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : TimersTime:" + msy2.bnfj);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : ContainmentRequestsTime:" + msy2.bnfi);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : SensorsTime:" + msy2.bnfk);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : TotalTime:" + msy2.bnfl);
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : ... Sending Response Values to Database...");
                this.dkx = new Timestamp(System.currentTimeMillis());
                String string = "INSERT INTO performance_engine_framerate_sensor VALUES(" + Integer.toString(SFDarkfallConfig.abkw) + ", " + Integer.toString(SFDarkfallConfig.abkx) + ", '" + this.dkx.toString() + "', " + Integer.toString(msy2.ple.getNodeID()) + ", " + Integer.toString(msy2.bney) + ", " + Integer.toString(msy2.bnfc) + ", " + Integer.toString(msy2.bnfd) + ", " + Integer.toString(msy2.bnfg) + ", " + Integer.toString(msy2.bnfe) + ", " + Integer.toString(msy2.bnff) + ", " + Integer.toString(msy2.bnfh) + ", " + Integer.toString(msy2.bnfj) + ", " + Integer.toString(msy2.bnfi) + ", " + Integer.toString(msy2.bnfk) + ", " + Integer.toString(msy2.bnfl) + ") ON DUPLICATE KEY UPDATE FrameID = FrameID";
                mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, net.bovo);
                mam2.blg("Darkfall");
                mam2.dmf(this.ddz);
                mam2.blh(string);
                this.MessageDelegator.aab(mam2);
                this.dke.put(this.ddz++, msy2);
                break;
            }
            case 538: {
                msx msx2 = (msx)sFResponseBase;
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : === ENGINE FRAME-RATE SENSOR DETAILS RESPONSE ===");
                nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : TIMERS PACKET NODE ID: " + msx2.ple.getNodeID() + " Frame ID = " + msx2.bney);
                Object object = "INSERT INTO performance_engine_framerate_sensor_timers VALUES";
                for (int i = 0; i < msx2.bnez.length; ++i) {
                    nhv.aav(5, this.getClass().getSimpleName(), "receiveResponse() : Timer GUID = " + String.valueOf(msx2.bnez[i]) + " TimerType = " + msx2.bnfb[i] + " TimerAge(sec) = " + msx2.bnfa[i]);
                    object = (String)object + "(" + Integer.toString(SFDarkfallConfig.abkw) + ", " + Integer.toString(SFDarkfallConfig.abkx) + ", " + (String)(this.dkx == null ? "NULL" : "'" + this.dkx.toString() + "'") + ", " + Integer.toString(msx2.ple.getNodeID()) + ", " + Integer.toString(msx2.bney) + ", " + Long.toString(msx2.bnez[i].getGUID()) + ", " + Integer.toString(msx2.bnfb[i]) + ", " + Float.toString(msx2.bnfa[i]) + ")";
                    if (i >= msx2.bnez.length - 1) continue;
                    object = (String)object + ", ";
                }
                object = (String)object + " ON DUPLICATE KEY UPDATE FrameID = FrameID";
                mam mam3 = (mam)this.MessageDelegator.aaq(259, this.GUID, net.bovo);
                mam3.blg("Darkfall");
                mam3.dmf(this.ddz);
                mam3.blh((String)object);
                this.MessageDelegator.aab(mam3);
                this.dke.put(this.ddz++, msx2);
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
            case 24328: {
                this.aaa((gld)sFMessageBase);
                break;
            }
            case 24327: {
                this.aaa((glf)sFMessageBase);
                break;
            }
            case 18741: {
                this.aaa((ewn)sFMessageBase);
                break;
            }
            case 8711: {
                this.aaa((fia)sFMessageBase);
                break;
            }
            case 11531: {
                this.aaa((fyc)sFMessageBase);
                break;
            }
            case 7683: {
                this.aaa((gpo)sFMessageBase);
                break;
            }
            case 7684: {
                this.aaa((gpp)sFMessageBase);
                break;
            }
            case 21506: {
                this.aaa((epn)sFMessageBase);
                break;
            }
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            case 5642: {
                this.aaa((gds)sFMessageBase);
                break;
            }
            case 11071: {
                this.aaa((gwf)sFMessageBase);
                break;
            }
            case 14343: {
                this.aaa((etf)sFMessageBase);
                break;
            }
            case 11074: {
                this.aaa((gwq)sFMessageBase);
                break;
            }
            case 11085: {
                this.aaa((gwo)sFMessageBase);
                break;
            }
            case 16645: {
                this.aai((feg)sFMessageBase);
                break;
            }
            case 11091: {
                this.aaa((gyi)sFMessageBase);
                break;
            }
            case 7682: {
                this.aaa((gpr)sFMessageBase);
                break;
            }
            case 11100: {
                this.aaa((gyb)sFMessageBase);
                break;
            }
            case 24834: {
                this.aaa((fmy)sFMessageBase);
                break;
            }
            case 24849: {
                this.aaa((fne)sFMessageBase);
                break;
            }
            case 24850: {
                this.aaa((fnf)sFMessageBase);
                break;
            }
            case 18733: {
                this.aaa((ewr)sFMessageBase);
                break;
            }
            case 18734: {
                this.aaa((ews)sFMessageBase);
                break;
            }
            case 26881: {
                this.aaa((gei)sFMessageBase);
                break;
            }
            case 26882: {
                this.aaa((gen)sFMessageBase);
                break;
            }
            case 7184: {
                this.aaa((gie)sFMessageBase);
                break;
            }
            case 18737: {
                this.aaa((ewp)sFMessageBase);
                break;
            }
            case 18738: {
                this.aaa((ewq)sFMessageBase);
                break;
            }
            case 13931: {
                this.aaa((fbj)sFMessageBase);
                break;
            }
            case 30211: {
                this.aaa((enc)sFMessageBase);
                break;
            }
            case 30212: {
                this.aaa((end)sFMessageBase);
                break;
            }
            case 13932: {
                this.aaa((fbk)sFMessageBase);
                break;
            }
            case 13943: {
                this.aaa((fbl)sFMessageBase);
                break;
            }
            case 13944: {
                this.aaa((fbm)sFMessageBase);
                break;
            }
            case 7176: {
                this.aaa((git)sFMessageBase);
                break;
            }
            case 26885: {
                this.aaa((gee)sFMessageBase);
                break;
            }
            case 13935: {
                this.aaa((fap)sFMessageBase);
                break;
            }
            case 13936: {
                this.aaa((faq)sFMessageBase);
                break;
            }
            case 20020: {
                this.aaa((fgw)sFMessageBase);
                break;
            }
            case 20021: {
                this.aaa((fgx)sFMessageBase);
                break;
            }
            case 20022: {
                this.aaa((fgi)sFMessageBase);
                break;
            }
            case 20023: {
                this.aaa((fgj)sFMessageBase);
                break;
            }
            case 34817: {
                this.aaa((qco)sFMessageBase);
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
            case 4633: {
                this.aaa((grm)sFMessageBase);
                break;
            }
            case 4634: {
                this.aaa((grn)sFMessageBase);
                break;
            }
            case 16646: {
                this.aaa((fek)sFMessageBase);
                break;
            }
            case 28424: {
                this.aaa((gul)sFMessageBase);
                break;
            }
            case 28427: {
                this.aaa((gum)sFMessageBase);
                break;
            }
        }
    }

    private void aaa(git git2) {
        if (!git2.agf) {
            nhv.aav(5, "SFGamelogicDistributor", "handleTriggerGLServerSaveAllResponseMessage(): Save all failed: " + git2.fte);
        }
    }

    private void aag(String string, String string2) {
        SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
        sFMiddlewareLogMessage.aol = 0;
        sFMiddlewareLogMessage.dfe = 0;
        sFMiddlewareLogMessage.gnq = string;
        sFMiddlewareLogMessage.biur = string2;
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.System);
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.System_Persistence);
        this.MessageDelegator.aab(sFMiddlewareLogMessage);
    }

    private void asw() {
        String string = "SELECT accounts.reservedname.AccountID, accounts.reservedname.FirstName, accounts.reservedname.LastName FROM accounts.reservedname";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Accounts");
        mam2.blh(string);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
    }

    private void aae(man man2) {
        noo noo2 = man2.qrc();
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFGamelogicDistributor", "handleReservedNamesResponse() : SQL result from loading reserved names failed! Error Code:" + noo2.lrj());
            assert (false);
        }
        for (nop nop2 : noo2.sql()) {
            noj[] nojArray = nop2.sqn();
            int n = ((nom)nojArray[0]).getValue();
            String string = ((noq)nojArray[1]).exk().toLowerCase().trim();
            String string2 = ((noq)nojArray[2]).exk().toLowerCase().trim();
            this.dis.put(n, (string + " " + string2).toLowerCase().trim());
        }
        this.diu = true;
        nhv.aav(2, "SFGamelogicDistributor", "handleReservedNamesResponse() : Loaded " + noo2.sql().length + " reserved names");
    }

    private void asx() {
        String string = "SELECT darkfall.player_aliases.CharacterID, darkfall.player_aliases.PreviousName, darkfall.player_aliases.NewName FROM darkfall.player_aliases WHERE darkfall.player_aliases.Active = 1";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void aaf(man man2) {
        noo noo2 = man2.qrc();
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFGamelogicDistributor", "handleAliasNamesResponse() : SQL result from loading reserved names failed! Error Code:" + noo2.lrj());
            assert (false);
        }
        for (nop nop2 : noo2.sql()) {
            noj[] nojArray = nop2.sqn();
            int n = ((nom)nojArray[0]).getValue();
            String string = ((noq)nojArray[1]).exk().toLowerCase().trim();
            String string2 = ((noq)nojArray[2]).exk().toLowerCase().trim();
            if (this.dit.containsKey(n)) {
                var11_11 = (List)this.dit.get(n);
                if (!var11_11.contains(string.toLowerCase().trim())) {
                    var11_11.add(string.toLowerCase().trim());
                }
                if (!var11_11.contains(string2.toLowerCase().trim())) {
                    var11_11.add(string2.toLowerCase().trim());
                }
                this.dit.put(n, var11_11);
            } else {
                var11_11 = new ArrayList<String>();
                var11_11.add(string.toLowerCase().trim());
                var11_11.add(string2.toLowerCase().trim());
                this.dit.put(n, var11_11);
            }
            nhv.aav(2, "SFGamelogicDistributor", "handleAliasNamesResponse() : Loading CharacterID " + n + " previous name: " + string);
        }
        this.div = true;
        nhv.aav(2, "SFGamelogicDistributor", "handleAliasNamesResponse() : Loaded " + noo2.sql().length + " aliased names");
    }

    private void aaa(fek fek2) {
        if (this.dir.containsKey(fek2.dqb.toLowerCase().trim())) {
            int n = ((ahr)this.dir.get((Object)fek2.dqb.toLowerCase().trim())).dlq;
            if (this.dit.containsKey(n)) {
                List list = (List)this.dit.get(n);
                String string = "Previous aliases for: " + fek2.dqb + " are ";
                if (list.size() > 0) {
                    for (String string2 : list) {
                        if (list.size() > 1) {
                            string = string + string2 + " , ";
                            continue;
                        }
                        string = string + string2;
                    }
                }
                this.aaf(fek2.dqd, string);
            } else {
                this.aaf(fek2.dqd, "No previous aliases found for: " + fek2.dqb);
            }
        }
    }

    private void aaa(gul gul2) {
        if (gul2.dfe != 0) {
            Object object;
            if (this.dit.containsKey(gul2.dfe)) {
                object = (List)this.dit.get(gul2.dfe);
                object.add(gul2.ajwv.toLowerCase().trim());
                if (!object.contains(gul2.ajww.toLowerCase().trim())) {
                    object.add(gul2.ajww.toLowerCase().trim());
                }
                this.dit.put(gul2.dfe, object);
            } else {
                object = new ArrayList<String>();
                object.add(gul2.ajwv.toLowerCase().trim());
                object.add(gul2.ajww.toLowerCase().trim());
                this.dit.put(gul2.dfe, object);
            }
            if (this.dir.containsKey(gul2.ajwv.toLowerCase().trim())) {
                object = (ahr)this.dir.get(gul2.ajwv.toLowerCase().trim());
                ((ahr)object).aai = gul2.ajww;
                this.dir.remove(gul2.ajwv.toLowerCase().trim());
                this.dir.put(gul2.ajww.toLowerCase().trim(), object);
            }
        }
    }

    private void aaa(gum gum2) {
        if (gum2.dfe != 0) {
            this.dit.remove(gum2.dfe);
        }
    }

    private void aaa(gyi gyi2) {
        SFGUID[] sFGUIDArray = gyi2.akcw;
        assert (sFGUIDArray != null);
        int[] nArray = new int[sFGUIDArray.length];
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            Integer n2 = sFGUIDArray[i].getObjectSpaceGUID();
            nArray[i] = this.diz.containsKey(n2) ? 1 : 0;
        }
        gyj gyj2 = (gyj)this.MessageDelegator.aap(11092, this.GUID, gyi2.aej());
        gyj2.akcw = sFGUIDArray;
        gyj2.akcx = nArray;
        this.MessageDelegator.abc(gyj2);
    }

    private void aaa(gwo gwo2) {
        gwp gwp2 = (gwp)this.MessageDelegator.aap(11086, this.getGUID(), gwo2.aej());
        gwp2.kym = this.diz.size();
        this.MessageDelegator.abg(gwp2);
    }

    private void aaa(gwq gwq2) {
        if (gwq2.ajzt) {
            this.dja.add(gwq2.dhk);
            gwr gwr2 = (gwr)this.MessageDelegator.aap(11075, this.GUID, gwq2.dhk);
            int n = this.diz.size();
            SFGUID[] sFGUIDArray = new SFGUID[n];
            String[] stringArray = new String[n];
            String[] stringArray2 = new String[n];
            String[] stringArray3 = new String[n];
            int n2 = 0;
            for (Integer n3 : this.diz.keySet()) {
                ahr ahr2 = (ahr)this.diq.get(n3);
                assert (ahr2 != null);
                sFGUIDArray[n2] = new SFGUID(ahr2.dlr.getNodeID(), n3, 50);
                stringArray[n2] = ahr2.aai;
                stringArray2[n2] = ahr2.aoo;
                stringArray3[n2] = "Info";
                ++n2;
            }
            gwr2.ajzu = true;
            gwr2.ajzv = sFGUIDArray;
            gwr2.ajzw = stringArray;
            gwr2.ajzx = stringArray2;
            gwr2.ajzy = stringArray3;
            gwr2.Type = 0;
            this.MessageDelegator.abd(gwr2);
            return;
        }
        boolean bl = this.dja.remove(gwq2.dhk);
        if (!bl) {
            // empty if block
        }
    }

    private void aaa(boolean bl, Integer n) {
        if (this.dja.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : this.dja) {
            gwr gwr2 = (gwr)this.MessageDelegator.aap(11075, this.GUID, sFGUID);
            ahr ahr2 = (ahr)this.diq.get(n);
            assert (ahr2 != null);
            SFGUID[] sFGUIDArray = new SFGUID[]{new SFGUID(ahr2.dlr.getNodeID(), n, 50)};
            String[] stringArray = new String[]{ahr2.aai};
            String[] stringArray2 = new String[]{ahr2.aoo};
            String[] stringArray3 = new String[]{"Info"};
            gwr2.ajzu = bl;
            gwr2.ajzv = sFGUIDArray;
            gwr2.ajzw = stringArray;
            gwr2.ajzy = stringArray3;
            gwr2.ajzx = stringArray2;
            this.MessageDelegator.abd(gwr2);
        }
    }

    private void aai(feg feg2) {
        if (feg2.rjq == 74 || feg2.rjq == 75) {
            fdw fdw2 = (fdw)this.MessageDelegator.aap(16642, this.getGUID(), net.bpff);
            fdw2.rjq = feg2.rjq == 74 ? 2 : 3;
            fdw2.dqb = "seastorm";
            fdw2.fne = feg2.agzz;
            this.MessageDelegator.abd(fdw2);
            return;
        }
        SFGUID sFGUID = net.acu(net.bpdb, feg2.aej().getNodeID());
        if (feg2.rjq == 19) {
            int n = 0;
            String string = feg2.dqb.toLowerCase().trim();
            for (Map.Entry entry : this.dir.entrySet()) {
                String string2 = (String)entry.getKey();
                if (!string2.contains(string)) continue;
                if (++n >= 11) {
                    this.aae(sFGUID, "There are more players matching '" + feg2.dqb + "', be more specific");
                    break;
                }
                this.aae(sFGUID, "Match " + n + ": " + string2 + " ID: " + ((ahr)entry.getValue()).dlq);
            }
            if (n == 0) {
                this.aae(sFGUID, "No matches found for '" + feg2.dqb + "'");
            } else {
                this.aae(sFGUID, "End of list for '" + feg2.dqb + "'");
            }
            return;
        }
        String string = feg2.dqb.toLowerCase().trim();
        ahr ahr2 = (ahr)this.dir.get(string);
        if (ahr2 == null) {
            this.aad(sFGUID, "Could not find character '" + string + "'");
            return;
        }
        if (feg2.rjq == 7) {
            this.aaj(feg2);
        } else if (feg2.rjq == 51) {
            this.aak(feg2);
        } else if (feg2.rjq == 27) {
            SFGUID sFGUID2 = net.dwn(ahr2.dlq);
            if (this.djz.contains(sFGUID2)) {
                nhv.aav(5, "SFGamelogicDistributor", "handleCommandGameMasterMessage() Changing player name failed OldPlayerName " + feg2.dqb + " There is already a pending request.");
                euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                euj2.agbe = new nlg[]{new nmc("There is already a pending request for player '" + feg2.dqb + "'")};
                this.MessageDelegator.abc(euj2);
                return;
            }
            String string3 = feg2.dqb;
            String string4 = feg2.agzy;
            if (string3 == null || string4 == null) {
                nhv.aav(5, "SFGamelogicDistributor", "handleCommandGameMasterMessage() Changing player name failed.Invalid parameters");
                euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
                euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                euj3.agbe = new nlg[]{new nmc("Invalid parameters '" + feg2.dqb + "'")};
                this.MessageDelegator.abc(euj3);
                assert (false);
                return;
            }
            if (this.djy.contains(string4.toLowerCase())) {
                nhv.aav(5, "SFGamelogicDistributor", "handleCommandGameMasterMessage() Changing player name failed.Name is reserved.");
                euj euj4 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
                euj4.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                euj4.agbe = new nlg[]{new nmc("Another player has requested already this name '" + feg2.agzy + "'")};
                this.MessageDelegator.abc(euj4);
                return;
            }
            String[] stringArray = string4.split(" ");
            if (stringArray.length != 2) {
                nhv.aav(5, "SFGamelogicDistributor", "handleCommandGameMasterMessage() Changing player name failed.Invalid NewPlayerName");
                euj euj5 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
                euj5.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                euj5.agbe = new nlg[]{new nmc("Invalid parameters")};
                this.MessageDelegator.abc(euj5);
                assert (false);
                return;
            }
            SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult = SFCharacterCreatorUtility.aaa(stringArray[0], stringArray[1], null, this.dir.keySet());
            if (sFCharacterCreatorUtility$SFNameCheckResult != SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
                nhv.aav(5, "SFGamelogicDistributor", "handleCommandGameMasterMessage() Changing player name failed OldPlayerName :" + string3 + " NewPlayerName :" + string4 + " Reason :" + sFCharacterCreatorUtility$SFNameCheckResult.name());
                euj euj6 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
                euj6.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                euj6.agbe = new nlg[]{new nmc("Changing the name for player '" + string3 + "' To '" + string4 + "' failed.Reason :" + sFCharacterCreatorUtility$SFNameCheckResult.name())};
                this.MessageDelegator.abc(euj6);
                return;
            }
            String string5 = "Call updatePlayerInfo(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + sFGUID2.getObjectSpaceGUID() + "," + sFGUID2.getGUID() + ",'" + stringArray[0] + "','" + stringArray[1] + "')";
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string5);
            mam2.dmf(this.ddz);
            this.MessageDelegator.aab(mam2);
            this.djy.add(string4.toLowerCase());
            this.dka.put(this.ddz, feg2);
            this.djz.add(sFGUID2);
            ++this.ddz;
        }
    }

    private void aaj(feg feg2) {
        if (this.dkd.containsKey(feg2.dqb)) {
            nhv.aav(5, "SFGamelogicDistributor", "handleKickBanPlayerMessage() : Kick/Ban player command failed for player, " + feg2.dqb + ". There is already a pending request for this player!");
            this.aae(feg2.aej(), "There is already a pending kick " + (feg2.ahab ? "and ban " : "") + "request for player, '" + feg2.dqb + "'!");
            return;
        }
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        this.dkd.put(feg2.dqb, feg2);
        this.acq(feg2.dqb);
    }

    private void aak(feg feg2) {
        if (this.dkd.containsKey(feg2.dqb)) {
            nhv.aav(5, "SFGamelogicDistributor", "handleUnbanPlayerMessage() : There is a ban pending for player " + feg2.dqb + ", cleaning up its ban");
        }
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        this.dkd.put(feg2.dqb, feg2);
        this.acq(feg2.dqb);
    }

    private void acq(String string) {
        ged ged2 = (ged)this.MessageDelegator.aap(26884, this.GUID, net.bozf);
        amm amm2 = new amm();
        amm2.ehv = 3;
        amm2.fah = string;
        ged2.dpi = amm2;
        this.MessageDelegator.abd(ged2);
    }

    private void aaa(gee gee2) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.dkd.get(gee2.dpi.fah);
        String string = feg2.dqb.toLowerCase();
        if (gee2.aiww == null || gee2.aiww.length == 0) {
            this.aad(feg2.aej(), "Could not find account for character '" + string + "'");
            return;
        }
        switch (feg2.rjq) {
            case 51: {
                String string2 = ebq.aoj(feg2.agzy != null ? feg2.agzy : "No reason given");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE accounts.banneduser ");
                stringBuilder.append("SET accounts.banneduser.reason = CONCAT(accounts.banneduser.reason, ' -> Unbanned [Reason: ', ").append(string2).append(", '] [PreviousExpire: ', DATE_FORMAT(accounts.banneduser.expire, GET_FORMAT(DATETIME,'ISO')), ']'), accounts.banneduser.expire = NOW()");
                stringBuilder.append("WHERE accounts.banneduser.AccountID = ").append(gee2.aiww[0].aol).append(" ");
                stringBuilder.append("AND accounts.banneduser.expire > NOW()");
                mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
                mam2.blg("Darkfall");
                mam2.blh(stringBuilder.toString());
                mam2.dmf(this.ddz);
                this.MessageDelegator.aab(mam2);
                this.dkc.put(this.ddz, feg2);
                ++this.ddz;
                this.dkd.remove(feg2.dqb);
                break;
            }
            case 7: {
                SFMiddlewareMessage sFMiddlewareMessage;
                if (feg2.ahab) {
                    sFMiddlewareMessage = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
                    ((mam)sFMiddlewareMessage).blg("Darkfall");
                    ((mam)sFMiddlewareMessage).blh("call banuser(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + feg2.aej().getObjectSpaceGUID() + "," + gee2.aiww[0].aol + "," + feg2.agzz + ", " + ebq.aoj(feg2.agzy) + ")");
                    ((mam)sFMiddlewareMessage).dmf(this.ddz);
                    this.MessageDelegator.aab(sFMiddlewareMessage);
                    this.dkb.put(this.ddz, feg2);
                    ++this.ddz;
                }
                if (gee2.aiww[0].fac != null) {
                    this.aab(gee2.aiww[0].NodeID, feg2.agzy);
                }
                this.aae(feg2.aej(), "Kicked " + (feg2.ahab ? "and banned '" : "'") + string + "'");
                sFMiddlewareMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, feg2.aej(), net.bovn);
                ((SFMiddlewareLogMessage)sFMiddlewareMessage).aol = gee2.aiww[0].aol;
                ((SFMiddlewareLogMessage)sFMiddlewareMessage).dfe = gee2.aiww[0].dbz.getObjectSpaceGUID();
                ((SFMiddlewareLogMessage)sFMiddlewareMessage).biur = String.valueOf(feg2.aej());
                ((SFMiddlewareLogMessage)sFMiddlewareMessage).biur = ((SFMiddlewareLogMessage)sFMiddlewareMessage).biur + ": " + gee2.aiww[0].aai;
                ((SFMiddlewareLogMessage)sFMiddlewareMessage).biur = ((SFMiddlewareLogMessage)sFMiddlewareMessage).biur + " [" + gee2.aiww[0].aoo + "]";
                ((SFMiddlewareLogMessage)sFMiddlewareMessage).gnq = feg2.agzy;
                ((SFMiddlewareLogMessage)sFMiddlewareMessage).aaa(SFMiddlewareLogMessage$LogEventType.Account);
                ((SFMiddlewareLogMessage)sFMiddlewareMessage).aaa(feg2.ahab ? SFMiddlewareLogMessage$LogEventSubType.Account_Ban : SFMiddlewareLogMessage$LogEventSubType.Account_Kick);
                this.MessageDelegator.aab(sFMiddlewareMessage);
                this.dkd.remove(feg2.dqb);
                break;
            }
        }
    }

    private void aag(man man2) {
        if (man2.qqw() == 0) {
            this.aae(man2);
            return;
        }
        if (man2.qqw() == 1) {
            this.aaf(man2);
            return;
        }
        etf etf2 = (etf)this.chrx.remove(man2.qqw());
        if (etf2 != null) {
            this.aaa(man2, etf2);
            return;
        }
        feg feg2 = (feg)this.dka.remove(man2.qqw());
        if (feg2 != null) {
            this.aac(man2, feg2);
            return;
        }
        feg2 = (feg)this.dkb.remove(man2.qqw());
        if (feg2 != null) {
            this.aad(man2, feg2);
            return;
        }
        feg2 = (feg)this.dkc.remove(man2.qqw());
        if (feg2 != null) {
            this.aae(man2, feg2);
            return;
        }
        SFResponseBase sFResponseBase = (SFResponseBase)this.dke.remove(man2.qqw());
        if (sFResponseBase != null) {
            if (man2.qrc().lrj() != 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleQueryResultMessage() : Result Indicates an Error Occurred Inserting Engine Response Data into the Database!!!... Error Code = " + man2.qrc().lrj() + ", Engine Response = " + String.valueOf(sFResponseBase));
            }
            return;
        }
        nhv.aav(5, "SFGamelogicDistributor", "handleQueryResultMessage() There is no pending request for ID " + man2.qqw());
        assert (false);
    }

    private void aac(man man2, feg feg2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            assert (false);
            return;
        }
        String string = feg2.dqb;
        String string2 = feg2.agzy;
        String[] stringArray = string2.split(" ");
        if (stringArray.length != 2) {
            nhv.aav(5, "SFGamelogicDistributor", "handleQueryResultMessage() Changing player name failed.Invalid NewPlayerName");
            assert (false);
            return;
        }
        String string3 = string.toLowerCase().trim();
        ahr ahr2 = (ahr)this.dir.get(string3);
        if (ahr2 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleQueryResultMessage() Changing player name failed.There is no player with name : " + string3);
            assert (false);
            return;
        }
        SFGUID sFGUID = net.dwn(ahr2.dlq);
        if (!this.djz.remove(sFGUID)) {
            nhv.aav(5, "SFGamelogicDistributor", "handleQueryResultMessage() There is no pending request for player : " + String.valueOf(sFGUID) + " with name :" + string3);
            assert (false);
            return;
        }
        if (!this.djy.remove(string2.toLowerCase())) {
            nhv.aav(5, "SFGamelogicDistributor", "handleQueryResultMessage() There is no reserved name : " + string2.toLowerCase());
            assert (false);
            return;
        }
        if (noo2.lrj() == 0) {
            ahr ahr3 = (ahr)this.diq.get(sFGUID.getObjectSpaceGUID());
            if (ahr3 == null) {
                nhv.aav(5, "SFGamelogicDistributor", "handleQueryResultMessage() There is no client info for PSOGUID : " + String.valueOf(sFGUID));
                assert (false);
                return;
            }
            ahr3.aai = string2;
            this.dir.remove(string3);
            this.dir.put(string2.toLowerCase(), ahr3);
            feg2.bfa(sFGUID);
            this.MessageDelegator.abd(feg2);
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            euj2.agbe = new nlg[]{new nmc("Player name changed from '" + feg2.dqb + "' to '" + feg2.agzy + "'")};
            this.MessageDelegator.abc(euj2);
        } else {
            euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
            euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            euj3.agbe = new nlg[]{new nmc("Player name change failed due to database failure.'")};
            this.MessageDelegator.abc(euj3);
        }
    }

    private void aad(man man2, feg feg2) {
        noo noo2 = man2.qrc();
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFGamelogicDistributor", "handleQueryResultMessageForKickBan() : SQL result from db-function 'banuser' indicates an error ocurred! Error Code:" + noo2.lrj());
            assert (false);
            this.aad(feg2.aej(), "Kicking " + (feg2.ahab ? "and banning " : "") + "of player, '" + feg2.dqb + "', failed, due to database error!");
        }
    }

    private void aae(man man2, feg feg2) {
        noo noo2 = man2.qrc();
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFGamelogicDistributor", "handleQueryResultMessageForUnban() : SQL result from unban query indicates an error ocurred! Error Code:" + noo2.lrj());
            assert (false);
            this.aad(feg2.aej(), "Unbanning of player, '" + feg2.dqb + "', failed, due to database error!");
        }
        if (noo2.sqm() > 0) {
            this.aae(feg2.aej(), "Player, '" + feg2.dqb + "' was unbanned successfully");
        } else {
            this.aae(feg2.aej(), "Player, '" + feg2.dqb + "' had no active ban");
        }
    }

    private void aad(SFGUID sFGUID, String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abc(euj2);
    }

    private void aae(SFGUID sFGUID, String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abc(euj2);
    }

    private void aaf(SFGUID sFGUID, String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_SINGLE_PARAM_SYSTEM);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abc(euj2);
    }

    private void aaa(etf etf2) {
        int n = etf2.aej().getNodeID();
        String string = etf2.afzy;
        String string2 = etf2.afzz;
        SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult = this.aac(string, string2, n);
        nhv.aav(3, this.getClass().getSimpleName(), "Check NAME with " + string + " " + string2 + ", result: " + sFCharacterCreatorUtility$SFNameCheckResult.name());
        if (sFCharacterCreatorUtility$SFNameCheckResult == SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
            this.aaa(etf2, string, string2);
            return;
        }
        this.aaa(etf2, sFCharacterCreatorUtility$SFNameCheckResult);
    }

    private void aaa(etf etf2, SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult) {
        etg etg2 = (etg)this.MessageDelegator.aap(14344, this.GUID, etf2.aej());
        etg2.agaa = etf2.agaa;
        etg2.aaa(sFCharacterCreatorUtility$SFNameCheckResult);
        this.MessageDelegator.abc(etg2);
    }

    private void aaa(etf etf2, String string, String string2) {
        String string3 = ebq.aoj(string.trim());
        String string4 = ebq.aoj(string2.trim());
        String string5 = ebq.aoj((string.trim() + " " + string2.trim()).toLowerCase());
        String string6 = "SELECT CharacterID FROM darkfall.login_characters WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND FirstName=" + string3 + " AND LastName=" + string4 + " UNION SELECT CharacterID FROM darkfall.player_aliases WHERE Active=1 AND LOWER(PreviousName)=" + string5 + " LIMIT 1";
        if (this.ddz <= 1) {
            this.ddz = 2;
        }
        int n = this.ddz++;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string6);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
        this.chrx.put(n, etf2);
    }

    private void aaa(man man2, etf etf2) {
        noo noo2 = man2.qrc();
        SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult = SFCharacterCreatorUtility$SFNameCheckResult.NameOK;
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFGamelogicDistributor", "handleParkedNameCheckResult() : SQL error " + noo2.lrj() + " checking parked names");
            sFCharacterCreatorUtility$SFNameCheckResult = SFCharacterCreatorUtility$SFNameCheckResult.ServerError;
        } else if (noo2.sql() != null && noo2.sql().length > 0) {
            sFCharacterCreatorUtility$SFNameCheckResult = SFCharacterCreatorUtility$SFNameCheckResult.AlreadyInUse;
        }
        this.aaa(etf2, sFCharacterCreatorUtility$SFNameCheckResult);
    }

    private SFCharacterCreatorUtility$SFNameCheckResult aac(String string, String string2, int n) {
        agw agw2 = (agw)this.dix.get(n);
        if (agw2 == null) {
            return SFCharacterCreatorUtility$SFNameCheckResult.ServerError;
        }
        if (this.aaa(agw2.aol, string, string2)) {
            return SFCharacterCreatorUtility$SFNameCheckResult.AlreadyInUse;
        }
        return SFCharacterCreatorUtility.aaa(string, string2, agw2.asc(), this.dir.keySet());
    }

    private boolean aaa(int n, String string, String string2) {
        String string3 = (string.trim() + " " + string2.trim()).toLowerCase().trim();
        String string4 = (String)this.dis.get(n);
        if (string4 != null && string4.equals(string3)) {
            return false;
        }
        boolean bl = this.dis.values().contains(string3);
        if (bl) {
            // empty if block
        }
        return bl;
    }

    private void aaa(gwf gwf2) {
        if (!gwf2.ajzj) {
            if (gwf2.NodeID < 0) {
                return;
            }
            this.aab(gwf2.NodeID, gwf2.fte);
        }
    }

    private void aaa(epn epn2) {
        if (!epn2.afsy) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleBoardCharacterCreateResponseMessage() Board user creation FAILED for CharacterID [" + epn2.dfe + "] !");
            assert (false);
        }
    }

    private void aaa(gie gie2) {
        lzp lzp2 = (lzp)this.djf.remove(gie2.nhn);
        if (lzp2 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handlePersistenceManagerNewCharacterResponseMessage(): Can't find SFMiddlewareCharacterCreateMessage for tag " + gie2.nhn);
            assert (false);
            return;
        }
        if (gie2.fte != null) {
            nhv.aav(5, "SFGamelogicDistributor", "handlePersistenceManagerNewCharacterResponseMessage(): Error '" + gie2.fte + "' creating character");
            this.aab(lzp2.aej().getNodeID(), gie2.fte);
            return;
        }
        lzq lzq2 = (lzq)this.MessageDelegator.aaq(263, this.GUID, lzp2.aej());
        lzq2.aam(gie2.aom);
        lzq2.avt(net.dwn(gie2.dfe));
        this.MessageDelegator.aab(lzq2);
        int n = lzp2.aej().getNodeID();
        agw agw2 = (agw)this.dix.get(n);
        if (agw2 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handlePersistenceManagerNewCharacterResponseMessage(): AccountInfo is null for NodeID [" + n + "].");
            return;
        }
        agw2.dfe = gie2.dfe;
        assert (agw2.aon != null);
        epm epm2 = (epm)this.MessageDelegator.aap(21505, this.GUID, net.bozk);
        epm2.dfe = agw2.dfe;
        epm2.aon = agw2.aon;
        epm2.FirstName = gie2.ajcz;
        epm2.LastName = gie2.ajda;
        epm2.Race = gie2.drn;
        epm2.Gender = gie2.ajcy;
        this.MessageDelegator.abd(epm2);
        SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
        sFMiddlewareLogMessage.aol = agw2.aol;
        sFMiddlewareLogMessage.dfe = agw2.dfe;
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.CharacterCreation);
        sFMiddlewareLogMessage.biur = SFDarkfallConstants.aal(gie2.drn) + " " + SFDarkfallConstants.aau(gie2.ajcy);
        this.MessageDelegator.aab(sFMiddlewareLogMessage);
    }

    private void aaa(gpo gpo2) {
        lzq lzq2 = (lzq)this.MessageDelegator.aaq(263, this.GUID, gpo2.llw());
        lzq2.aam(gpo2.aek());
        lzq2.avt(gpo2.boo());
        this.MessageDelegator.aab(lzq2);
        int n = gpo2.llw().getNodeID();
        agw agw2 = (agw)this.dix.get(n);
        if (agw2 == null) {
            return;
        }
        agw2.dfe = gpo2.aek().getObjectSpaceGUID();
        assert (agw2.aon != null);
        epm epm2 = (epm)this.MessageDelegator.aap(21505, this.GUID, net.bozk);
        epm2.dfe = agw2.dfe;
        epm2.aon = agw2.aon;
        epm2.FirstName = gpo2.ajcz;
        epm2.LastName = gpo2.ajda;
        epm2.Race = gpo2.drn;
        epm2.Gender = gpo2.ajcy;
        this.MessageDelegator.abd(epm2);
        SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
        sFMiddlewareLogMessage.aol = agw2.aol;
        sFMiddlewareLogMessage.dfe = agw2.dfe;
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.CharacterCreation);
        sFMiddlewareLogMessage.biur = SFDarkfallConstants.aal(gpo2.drn) + " " + SFDarkfallConstants.aau(gpo2.ajcy);
        this.MessageDelegator.aab(sFMiddlewareLogMessage);
    }

    private void aaa(gpp gpp2) {
        int n = gpp2.aej().getNodeID();
        agw agw2 = (agw)this.dix.get(n);
        if (agw2 == null) {
            this.aab(n, "Invalid login state from server. ErrorCode: 101");
            return;
        }
        assert (gpp2.bnx() == agw2.dfe) : "Invalid charID. FromMsg = " + gpp2.bnx() + ", AccountInfo.CharacterID = " + agw2.dfe;
        agw2.dfi = false;
        this.dix.remove(n);
        aht aht2 = (aht)this.diy.get(n);
        if (aht2 == null) {
            this.aab(n, "Invalid login state from server. ErrorCode: 102");
            return;
        }
        lzu lzu2 = (lzu)this.MessageDelegator.aaq(258, this.GUID, null);
        lzu2.abk(agw2.aol);
        lzu2.aiv(agw2.dfe);
        lzu2.bji(true);
        lzu2.setNodeID(n);
        lzu2.aaz(agw2.aoo);
        lzu2.blf(agw2.aon);
        lzu2.afm(agw2.asc() == SFPlayerAccessLevelType.ADMIN);
        lzu2.dmb(this.aab(agw2.asc()));
        lzu2.dmc(agw2.dff);
        lzu2.chz(agw2.cezp);
        this.aaa(lzu2);
        aht2 = (aht)this.diy.remove(n);
        if (aht2 == null) {
            assert (false) : "ServerAssignedClient is null for ClientNodeID = " + n;
            return;
        }
    }

    private int aab(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        switch (sFPlayerAccessLevelType) {
            case ADMIN: {
                return 0;
            }
            case PLAYER: {
                return 0;
            }
            case GAME_MASTER_01: {
                return 1;
            }
            case GAME_MASTER_02: {
                return 2;
            }
            case GAME_MASTER_03: {
                return 3;
            }
            case GAME_MASTER_04: {
                return 4;
            }
            case GAME_MASTER_05: {
                return 5;
            }
            case GAME_MASTER_06: {
                return 6;
            }
            case GAME_MASTER_07: {
                return 7;
            }
            case GAME_MASTER_08: {
                return 8;
            }
            case GAME_MASTER_09: {
                return 9;
            }
            case GAME_MASTER_10: {
                return 10;
            }
            case GAME_MASTER_11: {
                return 11;
            }
            case GAME_MASTER_12: {
                return 12;
            }
            case GAME_MASTER_13: {
                return 13;
            }
            case GAME_MASTER_14: {
                return 14;
            }
            case GAME_MASTER_15: {
                return 15;
            }
        }
        assert (false);
        return -1;
    }

    private void aab(int n, String string) {
        lzs lzs2 = (lzs)this.MessageDelegator.aaq(265, this.getGUID(), new SFGUID(n, 1800, 1));
        lzs2.fte = string;
        this.MessageDelegator.aab(lzs2);
    }

    private void asy() {
        if (this.djn) {
            return;
        }
        this.djn = true;
        for (SFNodeInfo sFNodeInfo : this.dij) {
            gvj gvj2 = (gvj)this.MessageDelegator.aap(11090, this.GUID, sFNodeInfo.getLoginManagerGUID());
            this.MessageDelegator.abc(gvj2);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 258: {
                this.aaa((lzu)sFMiddlewareMessage);
                break;
            }
            case 257: {
                this.aaa((mag)sFMiddlewareMessage);
                break;
            }
            case 262: {
                this.aaa((lzp)sFMiddlewareMessage, false);
                break;
            }
            case 269: {
                this.aaa((mao)sFMiddlewareMessage);
                break;
            }
            case 283: {
                this.aaa((qov)sFMiddlewareMessage);
                break;
            }
            case 270: {
                this.aab((lzy)sFMiddlewareMessage);
                break;
            }
            case 260: {
                this.aag((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aab(lzy lzy2) {
    }

    private void aaa(qov qov2) {
        int n = qov2.dfe;
        ahr ahr2 = (ahr)this.diq.get(n);
        if (ahr2 == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientResumeMessage() : No ClientInfo for CharacterID = " + n + ". Cannot trigger re-sync.");
            return;
        }
        if (!ahr2.dls) {
            if (!this.diz.containsKey(n)) {
                nhv.aav(4, this.getClass().getSimpleName(), "handleClientResumeMessage() : [#478] resume for CharacterID = " + n + " after the GLD already processed its disconnect - REFUSING the fan-out and disconnecting client NodeID = " + qov2.NodeID);
                if (qov2.NodeID > 0) {
                    this.aab(qov2.NodeID, "Your connection was restored after your character had started logging out. Please log in again. Reason: #478");
                }
                return;
            }
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientResumeMessage() : [#328] resume for CharacterID = " + n + " whose ClientInfo is NOT marked Connected - proceeding, but the GLD and frontend disagree about this client");
        }
        int n2 = qov2.NodeID;
        agw agw2 = (agw)this.diz.get(n);
        if (agw2 != null) {
            if (agw2.NodeID != qov2.NodeID) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleClientResumeMessage() : [#328] NodeID mismatch for CharacterID = " + n + " - frontend says " + qov2.NodeID + ", GLD has " + agw2.NodeID + "; REFUSING the fan-out rather than repainting the wrong client");
                return;
            }
        } else {
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientResumeMessage() : [#478] no ConnectedCharacters entry for CharacterID = " + n + " (frontend NodeID " + qov2.NodeID + ") - REFUSING the fan-out; the GLD cannot vouch for this client");
            return;
        }
        n2 = agw2.NodeID;
        Integer n3 = n;
        this.cguk.put(n3, n2);
        if (this.cgui.contains(n3)) {
            return;
        }
        this.cgui.add(n3);
        nhv.aav(2, this.getClass().getSimpleName(), "handleClientResumeMessage() : [#328] resume fan-out queued for CharacterID = " + n + " on client NodeID = " + n2 + " (" + this.cgui.size() + " pending)");
    }

    private void wio() {
        if (this.clwu.isEmpty()) {
            return;
        }
        if (this.dij == null || this.dij.length == 0) {
            return;
        }
        nhv.aav(2, this.getClass().getSimpleName(), "drainPendingAssignments() : gamelogic nodes are known - replaying " + this.clwu.size() + " held assignment request(s).");
        LinkedList linkedList = new LinkedList(this.clwu);
        this.clwu.clear();
        for (mao mao2 : linkedList) {
            this.aaa(mao2);
        }
    }

    private void vef() {
        double d;
        if (this.cgui.isEmpty()) {
            return;
        }
        if (this.dij == null || this.dij.length == 0) {
            nhv.aav(4, this.getClass().getSimpleName(), "drainResumeQueue() : [#328] " + this.cgui.size() + " resume fan-out(s) pending but no gamelogic nodes are known yet");
            return;
        }
        if (this.cguj.size() > 256) {
            d = this.MessageDelegator.fcs().TotalTime;
            Iterator iterator = this.cguj.entrySet().iterator();
            while (iterator.hasNext()) {
                if (!(d - (Double)iterator.next().getValue() > 100.0)) continue;
                iterator.remove();
            }
        }
        if ((d = this.MessageDelegator.fcs().TotalTime) - this.cguf < 0.125) {
            return;
        }
        int n = 1;
        int n2 = this.cgui.size();
        while (n > 0 && n2-- > 0 && !this.cgui.isEmpty()) {
            Integer n3 = (Integer)this.cgui.removeFirst();
            agw agw2 = (agw)this.diz.get(n3);
            Integer n4 = (Integer)this.cguk.get(n3);
            if (agw2 == null || n4 == null || agw2.NodeID != n4) {
                this.cguk.remove(n3);
                nhv.aav(4, this.getClass().getSimpleName(), "drainResumeQueue() : [#478] dropping queued resume for CharacterID = " + n3 + " - queued client NodeID " + n4 + ", GLD now has " + (String)(agw2 == null ? "no connected entry" : "NodeID " + agw2.NodeID));
                continue;
            }
            Double d2 = (Double)this.cguj.get(n3);
            if (d2 != null && d - d2 < 10.0) {
                this.cgui.addLast(n3);
                continue;
            }
            this.cguj.put(n3, d);
            this.cguf = d;
            --n;
            int n5 = n3;
            Integer n6 = (Integer)this.cguk.remove(n3);
            nhv.aav(2, this.getClass().getSimpleName(), "drainResumeQueue() : [#328] fanning resync for CharacterID = " + n5 + " (client NodeID = " + n6 + ") out to " + this.dij.length + " gamelogic nodes");
            for (SFNodeInfo sFNodeInfo : this.dij) {
                qou qou2 = (qou)this.MessageDelegator.aap(11125, this.GUID, sFNodeInfo.getLoginManagerGUID());
                qou2.dfe = n5;
                qou2.NodeID = n6 == null ? 0 : n6;
                this.MessageDelegator.abc(qou2);
            }
        }
    }

    private void aaa(mao mao2) {
        int n = mao2.dfe;
        int n2 = -1;
        if (this.dij == null || this.dij.length == 0) {
            if (this.clwu.size() >= 256) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleServerAssignmentMessage() : no gamelogic node has registered and 256 assignment requests are already held - dropping the one from NodeID " + mao2.NodeID + ". That node will never start.");
                return;
            }
            this.clwu.add(mao2);
            nhv.aav(4, this.getClass().getSimpleName(), "handleServerAssignmentMessage() : no gamelogic node has registered yet - holding the assignment request from NodeID " + mao2.NodeID + " (" + this.clwu.size() + " held).");
            return;
        }
        if (n == 0) {
            aht aht2 = new aht(this);
            aht2.dcl = mao2.NodeID;
            if (mao2.NodeID >= 1024) {
                int n3 = this.dji.ble();
                for (SFNodeInfo sFNodeInfo : this.dij) {
                    if (sFNodeInfo.getNodeID() != n3) continue;
                    aht2.dlv = sFNodeInfo;
                    break;
                }
            }
            if (aht2.dlv == null) {
                aht2.dlv = this.ate();
            }
            aht2.azy = this.CurrentTime.TotalTime;
            this.diy.put(mao2.NodeID, aht2);
            n2 = aht2.dlv.getLoginManagerGUID().getNodeID();
        } else {
            ahr ahr2 = (ahr)this.diq.get(n);
            if (ahr2 == null) {
                ahr2 = this.aaf(n);
            }
            if (ahr2 == null) {
                mao2.bfa(mao2.aej());
                mao2.aal(this.getGUID());
                mao2.adp = this.atd().getNodeID();
                this.MessageDelegator.aab(mao2);
                return;
            }
            n2 = ahr2.dlr.getNodeID();
        }
        assert (n2 != -1) : "ServerNodeID not assigned!";
        mao2.bfa(mao2.aej());
        mao2.aal(this.getGUID());
        mao2.adp = n2;
        this.MessageDelegator.aab(mao2);
    }

    public void aaa(gpr gpr2) {
        lzp lzp2 = gpr2.ajnx;
        int n = gpr2.ajny;
        if (n != 0) {
            this.aab(lzp2.aej().getNodeID(), "Character limit exceeded.");
            return;
        }
        this.aaa(lzp2, true);
    }

    private void aaa(lzp lzp2, boolean bl) {
        if (lzp2.qqh() == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleCharacterCreateMessage2() CharacterData is null.");
            return;
        }
        agw agw2 = (agw)this.dix.get(lzp2.aej().getNodeID());
        if (agw2 == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleCharacterCreateMessage2() AcountInfo Null for NodeID in GUID = " + String.valueOf(lzp2.aej()));
            this.aab(lzp2.aej().getNodeID(), "Invalid login state from server. ErrorCode: 104");
            return;
        }
        if (agw2.dfi) {
            nhv.aav(5, "SFGamelogicDistributor", "handleCharacterCreateMessage2(): Double character create");
            this.aab(agw2.NodeID, "Invalid login state from server. ErrorCode: 103");
            return;
        }
        aht aht2 = (aht)this.diy.get(agw2.NodeID);
        if (aht2 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleCharacterCreateMessage2(): No ServerAssignedClient for Client node " + agw2.NodeID);
            this.aab(agw2.NodeID, "Invalid login state from server. ErrorCode: 102");
            return;
        }
        agw2.dfi = true;
        gid gid2 = (gid)this.MessageDelegator.aap(7183, this.getGUID(), net.acu(net.tzr, aht2.dlv.NodeID));
        gid2.nhn = ++this.djg;
        gid2.aol = agw2.aol;
        gid2.fne = agw2.dfj;
        gid2.ajcx = lzp2.qqh();
        this.djf.put(gid2.nhn, lzp2);
        this.MessageDelegator.abc(gid2);
    }

    private int afp(int n) {
        int n2;
        aht aht2 = (aht)this.diy.get(n);
        assert (aht2 != null);
        SFNodeInfo sFNodeInfo = aht2.dlv;
        if (sFNodeInfo == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "getNewCharacterID() : NodeInfo for ServerAssignedClient with NodeID [" + n + "] is null!");
            return -1;
        }
        List list = sFNodeInfo.getFreeList();
        if (list.isEmpty()) {
            nhv.aav(5, this.getClass().getSimpleName(), "getNewCharacterID() : FreeList for Node [" + String.valueOf(sFNodeInfo) + "] is empty! Selecting new GLServer Node!");
            int n3 = this.dij.length;
            for (n2 = 0; n2 < n3; ++n2) {
                aht2.dlv = sFNodeInfo = this.dij[n2];
                list = sFNodeInfo.getFreeList();
                if (!list.isEmpty()) break;
            }
            if (list.isEmpty()) {
                nhv.aav(5, this.getClass().getSimpleName(), "getNewCharacterID() : WE ARE IN SERIOUS TROUBLE. No GL Servers WITH FREE NODES! Cannot make more characters.");
                return -1;
            }
        }
        n2 = (Integer)list.remove(0);
        return n2;
    }

    private void aaa(mag mag2) {
        this.dii = mag2.qqs();
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = null;
        SFGUID sFGUID3 = null;
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < this.dii.length; ++i) {
            if (!this.dii[i].getNodeType().equals("GameLogic")) continue;
            sFGUID = net.acu(net.dob, this.dii[i].getNodeID());
            this.dii[i].setServerDataManagerGUID(sFGUID);
            sFGUID2 = net.acu(net.dlr, this.dii[i].getNodeID());
            this.dii[i].setLoginManagerGUID(sFGUID2);
            sFGUID3 = net.acu(net.bpgm, this.dii[i].getNodeID());
            this.dii[i].setLevelManagerGUID(sFGUID3);
            arrayList.add(this.dii[i]);
        }
        this.dij = arrayList.toArray(new SFNodeInfo[arrayList.size()]);
        assert (this.dij != null && this.dij.length != 0) : "GameLogicServerNodes array is null or empty!";
        if (nju.cjmg) {
            qun.aco(this.dij.length, "the native node list");
        }
        this.dil = new Random().nextInt(this.dij.length);
        this.asz();
    }

    private void asz() {
        fyc fyc2 = (fyc)this.MessageDelegator.aap(11531, this.GUID, net.bowh);
        fyc2.avp(SFDarkfallConfig.bpmi);
        this.MessageDelegator.abd(fyc2);
    }

    private void aaa(ewr ewr2) {
        if (ewr2.gql == null) {
            ews ews2 = (ews)this.MessageDelegator.aap(18734, this.getGUID(), ewr2.aej());
            ews2.nhn = ewr2.nhn;
            ews2.gql = ewr2.gql;
            ews2.Position = null;
            this.MessageDelegator.abc(ews2);
            return;
        }
        ahq ahq2 = new ahq(this);
        ahq2.dlo = ewr2;
        ahq2.Position = null;
        int n = this.djc++;
        ahq2.dlp = this.dij.length;
        this.djb.put(n, ahq2);
        for (SFNodeInfo sFNodeInfo : this.dij) {
            ewr ewr3 = (ewr)this.MessageDelegator.aap(18733, this.getGUID(), net.acu(net.bpcc, sFNodeInfo.NodeID));
            ewr3.gql = ewr2.gql;
            ewr3.nhn = n;
            this.MessageDelegator.abc(ewr3);
        }
    }

    private void aaa(ewp ewp2) {
        if (this.dij != null && this.dij.length > 0) {
            int n = this.dkj++;
            for (SFNodeInfo sFNodeInfo : this.dij) {
                SFGUID sFGUID = net.acu(net.bpcc, sFNodeInfo.NodeID);
                ewp ewp3 = (ewp)this.MessageDelegator.aap(18737, this.getGUID(), sFGUID);
                ewp3.nhn = n;
                ewp3.acom = true;
                this.MessageDelegator.abc(ewp3);
            }
            this.dki.put(n, new nlc(this.dij.length, ewp2, new ahp(this)));
            return;
        }
        ewq ewq2 = (ewq)this.MessageDelegator.aap(18738, this.getGUID(), ewp2.aej());
        this.MessageDelegator.aab(ewp2, ewq2);
        this.MessageDelegator.abd(ewq2);
    }

    private void aaa(ewq ewq2) {
        Object[] objectArray;
        Object[] objectArray2;
        int[] nArray;
        int n = ewq2.nhn;
        nlc nlc2 = (nlc)this.dki.get(n);
        if (nlc2 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleCityListResponseMessage(): No entry for tag " + ewq2.nhn);
            assert (false);
            return;
        }
        ahp ahp2 = (ahp)nlc2.bszx;
        if (ewq2.aght != null) {
            nArray = ewq2.aghq;
            objectArray2 = ewq2.aghr;
            SFVector3[] sFVector3Array = ewq2.aghs;
            objectArray = ewq2.aght;
            float[] fArray = ewq2.aghu;
            String[] stringArray = ewq2.aghv;
            SFGUID[] sFGUIDArray = ewq2.aghw;
            int[] nArray2 = ewq2.cdqs;
            if (nArray2 == null || nArray2.length < objectArray.length) {
                ahp2.arsz = false;
            }
            for (int i = 0; i < objectArray.length; ++i) {
                int n2 = nArray[i];
                String string = objectArray2[i];
                SFVector3 sFVector3 = sFVector3Array[i];
                SFGUID sFGUID = objectArray[i];
                float f = fArray[i];
                String string2 = stringArray[i];
                SFGUID sFGUID2 = sFGUIDArray[i];
                ahp2.dlh.add(n2);
                ahp2.dli.add(string);
                ahp2.dlj.add(sFVector3);
                ahp2.dlk.add(sFGUID);
                ahp2.dll.add(Float.valueOf(f));
                ahp2.dlm.add(string2);
                ahp2.dln.add(sFGUID2);
                ahp2.arsx.add(nArray2 != null && i < nArray2.length ? nArray2[i] : 0);
            }
        }
        nlc2.bszv = (Integer)nlc2.bszv - 1;
        if ((Integer)nlc2.bszv > 0) {
            return;
        }
        this.dki.remove(n);
        nArray = new int[ahp2.dlh.size()];
        objectArray2 = new float[ahp2.dlh.size()];
        for (int i = 0; i < ahp2.dlh.size(); ++i) {
            nArray[i] = (Integer)ahp2.dlh.get(i);
            objectArray2[i] = (String)((Float)ahp2.dll.get(i)).floatValue();
        }
        ewq ewq3 = (ewq)this.MessageDelegator.aap(18738, this.getGUID(), ((ewp)nlc2.bszw).aej());
        this.MessageDelegator.aab((SFMessageBase)nlc2.bszw, ewq3);
        ewq3.aghq = nArray;
        ewq3.aghr = ahp2.dli.toArray(new String[ahp2.dli.size()]);
        ewq3.aghs = ahp2.dlj.toArray(new SFVector3[ahp2.dlj.size()]);
        ewq3.aght = ahp2.dlk.toArray(new SFGUID[ahp2.dlk.size()]);
        ewq3.aghu = (float[])objectArray2;
        ewq3.aghv = ahp2.dlm.toArray(new String[ahp2.dlm.size()]);
        ewq3.aghw = ahp2.dln.toArray(new SFGUID[ahp2.dln.size()]);
        if (ahp2.arsz) {
            objectArray = new int[ahp2.arsx.size()];
            for (int i = 0; i < ahp2.arsx.size(); ++i) {
                objectArray[i] = (SFGUID)((Object)((Integer)ahp2.arsx.get(i)));
            }
            ewq3.cdqs = (int[])objectArray;
        }
        this.MessageDelegator.abd(ewq3);
    }

    private void aaa(fbj fbj2) {
        String string = fbj2.fjk;
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFGamelogicDistributor", "handleClanNameCheckRequestMessage(): Clan name " + string + " FromGUID " + String.valueOf(fbj2.aej()));
            this.aaa(false, fbj2.aej());
            return;
        }
        if (this.dij == null || this.dij.length == 0) {
            nhv.aav(5, "SFGamelogicDistributor", "handleClanNameCheckRequestMessage(): There is no gl nodes");
            this.aaa(false, fbj2.aej());
            return;
        }
        for (SFNodeInfo sFNodeInfo : this.dij) {
            SFGUID sFGUID = net.acu(net.bpfz, sFNodeInfo.NodeID);
            fbj fbj3 = (fbj)this.MessageDelegator.aap(13931, this.getGUID(), sFGUID);
            fbj3.acom = true;
            fbj3.fjk = string;
            fbj3.nhn = this.dkz;
            this.MessageDelegator.abc(fbj3);
        }
        this.dky.put(this.dkz, new nlc(this.dij.length, fbj2, Boolean.FALSE));
        ++this.dkz;
    }

    private void aaa(fbk fbk2) {
        int n = fbk2.nhn;
        nlc nlc2 = (nlc)this.dky.get(n);
        if (nlc2 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleClanNameCheckResponseMessage(): There is no entry for tag " + n);
            assert (false);
            return;
        }
        if (fbk2.agmt) {
            nlc2.bszx = Boolean.TRUE;
        }
        nlc2.bszv = (Integer)nlc2.bszv - 1;
        if ((Integer)nlc2.bszv > 0) {
            return;
        }
        this.dky.remove(n);
        this.aaa((boolean)((Boolean)nlc2.bszx), ((fbj)nlc2.bszw).aej());
    }

    private void aaa(enc enc2) {
        nhv.brk("~ [Alliance] handle [Alliance] name check request");
        String string = enc2.ckl();
        if (string == null || string.trim().equals("")) {
            this.aab(false, enc2.aej());
            return;
        }
        if (this.dij == null || this.dij.length == 0) {
            nhv.aav(5, "SFGamelogicDistributor", "handleAllianceNameCheckRequestMessage(): There is no gl nodes");
            this.aab(false, enc2.aej());
            return;
        }
        for (SFNodeInfo sFNodeInfo : this.dij) {
            SFGUID sFGUID = net.acu(net.bpga, sFNodeInfo.NodeID);
            enc enc3 = (enc)this.MessageDelegator.aap(30211, this.getGUID(), sFGUID);
            enc3.acom = true;
            enc3.ajo(string);
            enc3.blt(this.dld);
            this.MessageDelegator.abc(enc3);
        }
        nhv.brk("~ [Alliance] adding to name check request map");
        this.dlc.put(this.dld, new nlc(this.dij.length, enc2, false));
        ++this.dld;
    }

    private void aaa(end end2) {
        nhv.brk("~ [Alliance] handle alliance name check response");
        int n = end2.hqo();
        nlc nlc2 = (nlc)this.dlc.get(n);
        if (nlc2 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "~ handleClanNameCheckResponseMessage(): There is no entry for tag " + n);
            assert (false);
            return;
        }
        if (end2.kpl()) {
            nlc2.bszx = Boolean.TRUE;
        }
        nlc2.bszv = (Integer)nlc2.bszv - 1;
        if ((Integer)nlc2.bszv > 0) {
            return;
        }
        this.dlc.remove(n);
        nhv.brk("~ [Alliance] sending back name check response to " + String.valueOf(((enc)nlc2.bszw).aej()));
        this.aab((Boolean)nlc2.bszx, ((enc)nlc2.bszw).aej());
    }

    private void aaa(boolean bl, SFGUID sFGUID) {
        fbk fbk2 = (fbk)this.MessageDelegator.aap(13932, this.getGUID(), sFGUID);
        fbk2.agmt = bl;
        this.MessageDelegator.abd(fbk2);
    }

    private void aab(boolean bl, SFGUID sFGUID) {
        end end2 = (end)this.MessageDelegator.aap(30212, this.getGUID(), sFGUID);
        end2.avi(bl);
        this.MessageDelegator.abd(end2);
    }

    private void aaa(fbl fbl2) {
        String string = fbl2.fjk;
        String string2 = fbl2.aave;
        if (string == null || string.trim().equals("") || string2 == null || string2.trim().equals("")) {
            nhv.aav(5, "SFGamelogicDistributor", "handleClanNameUpdateRequestMessage(): Clan name " + string + " FromGUID " + String.valueOf(fbl2.aej()));
            this.aac(false, fbl2.aej());
            return;
        }
        if (this.dij == null || this.dij.length == 0) {
            nhv.aav(5, "SFGamelogicDistributor", "handleClanNameUpdateRequestMessage(): There is no gl nodes");
            this.aac(false, fbl2.aej());
            return;
        }
        for (SFNodeInfo sFNodeInfo : this.dij) {
            SFGUID sFGUID = net.acu(net.bpfz, sFNodeInfo.NodeID);
            fbl fbl3 = (fbl)this.MessageDelegator.aap(13943, this.getGUID(), sFGUID);
            fbl3.acom = true;
            fbl3.fjk = string;
            fbl3.aave = string2;
            fbl3.nhn = this.dlb;
            this.MessageDelegator.abc(fbl3);
        }
        this.dla.put(this.dlb, new nlc(this.dij.length, fbl2, Boolean.FALSE));
        ++this.dlb;
    }

    private void aaa(fbm fbm2) {
        int n = fbm2.nhn;
        nlc nlc2 = (nlc)this.dla.get(n);
        if (nlc2 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleClanNameUpdateResponseMessage(): There is no entry for tag " + n);
            assert (false);
            return;
        }
        if (fbm2.agmt) {
            nlc2.bszx = Boolean.TRUE;
        }
        nlc2.bszv = (Integer)nlc2.bszv - 1;
        if ((Integer)nlc2.bszv > 0) {
            return;
        }
        this.dla.remove(n);
        this.aac((Boolean)nlc2.bszx, ((fbl)nlc2.bszw).aej());
    }

    private void aac(boolean bl, SFGUID sFGUID) {
        fbm fbm2 = (fbm)this.MessageDelegator.aap(13944, this.getGUID(), sFGUID);
        fbm2.agmt = bl;
        this.MessageDelegator.abd(fbm2);
    }

    private void aaa(ews ews2) {
        ahq ahq2 = (ahq)this.djb.get(ews2.nhn);
        if (ahq2 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleCityLocateResponseMessage(): No CityLocateState for tag " + ews2.nhn);
            return;
        }
        if (ews2.Position != null) {
            ahq2.Position = ews2.Position;
        }
        --ahq2.dlp;
        if (ahq2.dlp > 0) {
            return;
        }
        this.djb.remove(ews2.nhn);
        ews ews3 = (ews)this.MessageDelegator.aap(18734, this.getGUID(), ahq2.dlo.aej());
        ews3.nhn = ahq2.dlo.nhn;
        ews3.gql = ahq2.dlo.gql;
        ews3.Position = ahq2.Position;
        this.MessageDelegator.abc(ews3);
    }

    private void aaa(gen gen2) {
        ahr ahr2;
        ahr ahr3 = (ahr)this.diq.remove(gen2.dbz.getObjectSpaceGUID());
        if (ahr3 == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleObjectInfoManagerUnregisterPlayerMessage(): Nothing registered for " + String.valueOf(gen2.dbz));
            return;
        }
        if (!nju.cjmg && ahr3.dlr != null) {
            this.cflz.put(ahr3.dlq, ahr3.dlr);
        }
        if ((ahr2 = (ahr)this.dir.get(ahr3.aai.toLowerCase())) == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleObjectInfoManagerUnregisterPlayerMessage(): Nothing registered for " + ahr3.aai);
            return;
        }
        if (ahr2.dlq == ahr3.dlq) {
            this.dir.remove(ahr3.aai.toLowerCase());
        } else {
            nhv.aav(5, "SFGamelogicDistributor", "handleObjectInfoManagerUnregisterPlayerMessage(): Ignoring CharNameToClientInfoMap, Map contains CharID " + ((ahr)this.dir.get((Object)ahr3.aai.toLowerCase())).dlq + " CI contains " + ahr3.dlq);
        }
    }

    private ahr aaf(Integer n) {
        SFGUID sFGUID = (SFGUID)this.cflz.get(n);
        if (sFGUID == null || nju.cjmg) {
            return null;
        }
        ahr ahr2 = new ahr(this);
        ahr2.dlq = n;
        ahr2.aoo = "";
        ahr2.aai = "";
        ahr2.dls = false;
        ahr2.dlr = sFGUID;
        this.diq.put(n, ahr2);
        nhv.aav(3, this.getClass().getSimpleName(), "provisionalReleasedCharacter() character " + n + " was released on this cluster - routing its login to node " + sFGUID.getNodeID() + " to re-materialise it.");
        return ahr2;
    }

    public boolean eml(int n) {
        return this.diq.containsKey(n);
    }

    private ahr aaa(Integer n, agw agw2) {
        if (this.dij == null || this.dij.length == 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "assignArrivingInstanceCharacter() no gamelogic nodes to place character " + n + " on - refusing the arrival.");
            return null;
        }
        int n2 = net.dwk(n);
        SFNodeInfo sFNodeInfo = null;
        for (int i = 0; i < this.dij.length; ++i) {
            if (this.dij[i].getNodeID() != n2) continue;
            sFNodeInfo = this.dij[i];
            break;
        }
        if (sFNodeInfo == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "assignArrivingInstanceCharacter() character " + n + " resolves to node " + n2 + " which is not running here - check InstanceGamelogicNodeCount against the gamelogic nodes this instance starts.");
            return null;
        }
        ahr ahr2 = new ahr(this);
        ahr2.dlq = n;
        ahr2.aoo = agw2.aoo;
        ahr2.aai = "";
        ahr2.dls = false;
        ahr2.dlr = sFNodeInfo.getLoginManagerGUID();
        this.diq.put(n, ahr2);
        nhv.aav(3, this.getClass().getSimpleName(), "assignArrivingInstanceCharacter() character " + n + " has no PSO on this cluster - routing its login to node " + sFNodeInfo.getNodeID() + " so the lease can be checked and the PSO materialised.");
        return ahr2;
    }

    private void aaa(gei gei2) {
        Integer n = gei2.dbz.getObjectSpaceGUID();
        this.cflz.remove(n);
        ahr ahr2 = (ahr)this.diq.get(n);
        if (ahr2 == null) {
            ahr2 = new ahr(this);
            ahr2.dlq = n;
            ahr2.dls = false;
        }
        ahr2.aoo = gei2.aoo;
        ahr2.aai = gei2.aai;
        ahr2.dlr = net.acu(net.dlr, gei2.aej().getNodeID());
        this.diq.put(ahr2.dlq, ahr2);
        this.dir.put(ahr2.aai.toLowerCase(), ahr2);
        this.aaa((int)ahr2.dlq, (agw)this.diz.get(ahr2.dlq));
    }

    private void aaa(fmy fmy2) {
        if (!fmy2.agf) {
            nhv.aav(5, "SFGamelogicDistributor", "handleFortressSystemCreateResponseMessage(): Create failed");
            assert (false);
        }
    }

    private void aaa(fne fne2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFGamelogicDistributor", "handleFortressSystemListRequestMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.dkg == null) {
            this.dkg = ner.rzl();
        }
        this.dkg.add(fne2.aej());
        if (this.dkh == null) {
            this.dkf = this.dij.length;
            this.dkh = ner.rzl();
            for (SFNodeInfo sFNodeInfo : this.dij) {
                SFGUID sFGUID = net.acu(net.bpat, sFNodeInfo.NodeID);
                fne fne3 = (fne)this.MessageDelegator.aap(24849, this.GUID, sFGUID);
                this.MessageDelegator.abc(fne3);
            }
        }
        if (this.dkf == 0) {
            this.ata();
        }
    }

    private void aaa(fnf fnf2) {
        if (this.dkh == null || this.dkf == 0) {
            nhv.aav(5, "SFGamelogicDistributor", "handleFortressSystemListResponseMessage() : List Response Received Before List Requests Have been Sent!");
            assert (false);
            return;
        }
        --this.dkf;
        if (fnf2.fux != null) {
            for (int i = 0; i < fnf2.fux.length; ++i) {
                this.dkh.add(new nhz(fnf2.fux[i], fnf2.aghr[i]));
            }
        }
        if (this.dkf == 0) {
            this.ata();
        }
    }

    private void ata() {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFGamelogicDistributor", "sendFortressSystemListResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.dkh == null || this.dkf > 0) {
            nhv.aav(5, "SFGamelogicDistributor", "sendFortressSystemListResponseMessage() : List Response Sending Requested Before Fortress List Has Been Compiled!");
            assert (false);
            return;
        }
        if (this.dkg == null || this.dkg.isEmpty()) {
            return;
        }
        int n = 0;
        SFGUID[] sFGUIDArray = new SFGUID[this.dkh.size()];
        String[] stringArray = new String[this.dkh.size()];
        for (Comparable comparable : this.dkh) {
            sFGUIDArray[n] = (SFGUID)comparable.bszv;
            stringArray[n++] = (String)comparable.bszw;
        }
        for (Comparable comparable : this.dkg) {
            fnf fnf2 = (fnf)this.MessageDelegator.aap(24850, this.GUID, (SFGUID)comparable);
            fnf2.fux = sFGUIDArray;
            fnf2.aghr = stringArray;
            this.MessageDelegator.abd(fnf2);
        }
        this.dkg.clear();
    }

    private void aaa(gld gld2) {
        SFGUID[] sFGUIDArray = new SFGUID[this.dio.size()];
        String[] stringArray = new String[this.dio.size()];
        boolean[] blArray = new boolean[this.dio.size()];
        SFVector3[] sFVector3Array = new SFVector3[this.dio.size()];
        int[] nArray = new int[this.dio.size()];
        int n = 0;
        for (ahu ahu2 : this.dio.values()) {
            sFGUIDArray[n] = ahu2.GUID;
            stringArray[n] = ahu2.Name;
            blArray[n] = ahu2.dlx;
            sFVector3Array[n] = ahu2.Position;
            nArray[n] = ahu2.dly;
            ++n;
        }
        gle gle2 = (gle)this.MessageDelegator.aap(24329, gld2.ess(), gld2.aej());
        gle2.ahye = sFGUIDArray;
        gle2.aghr = stringArray;
        gle2.aghj = blArray;
        gle2.aghs = sFVector3Array;
        gle2.ajgw = nArray;
        this.MessageDelegator.abc(gle2);
    }

    private void aaa(glf glf2) {
        ahu ahu2 = new ahu(this);
        ahu2.GUID = glf2.fmt;
        ahu2.Name = glf2.rah;
        ahu2.Position = glf2.rai;
        ahu2.dlx = glf2.dlx;
        ahu2.dly = glf2.dly;
        this.dio.put(ahu2.GUID, ahu2);
    }

    private void aaa(ewn ewn2) {
        for (SFNodeInfo sFNodeInfo : this.dij) {
            ewn ewn3 = (ewn)this.MessageDelegator.aap(18741, this.getGUID(), net.acu(net.bpcd, sFNodeInfo.NodeID));
            ewn3.agfy = ewn2.agfy;
            this.MessageDelegator.abc(ewn3);
        }
    }

    private void aaa(fia fia2) {
        if (fia2.kyl() == 1) {
            ++this.dim;
            if (this.dim == this.dik.length) {
                // empty if block
            }
        } else if (fia2.kyl() == 2) {
            // empty if block
        }
    }

    private void aaa(gdz gdz2) {
        gdz gdz3 = (gdz)this.MessageDelegator.aap(5639, gdz2.ess(), gdz2.aej());
        gdz3.nhn = gdz2.nhn;
        if (gdz2.dbz != null) {
            ahr ahr2 = (ahr)this.diq.get(gdz2.dbz.getObjectSpaceGUID());
            gdz3.dbz = gdz2.dbz;
            if (ahr2 != null) {
                gdz3.aai = ahr2.aai;
            }
        } else if (gdz2.aai != null) {
            ahr ahr3 = (ahr)this.dir.get(gdz2.aai.trim().toLowerCase());
            gdz3.aai = gdz2.aai;
            if (ahr3 != null) {
                gdz3.dbz = net.ajp(ahr3.dlr.getNodeID(), ahr3.dlq);
            }
        } else {
            return;
        }
        this.MessageDelegator.abc(gdz3);
    }

    private void aaa(gds gds2) {
        agw agw2;
        ahr ahr2;
        gds gds3 = (gds)this.MessageDelegator.aap(5642, gds2.ess(), gds2.aej());
        gds3.nhn = gds2.nhn;
        gds3.dbz = gds2.dbz;
        gds3.aai = gds2.aai;
        gds3.NodeID = -1;
        if (gds2.dbz != null) {
            agw agw3 = (agw)this.diz.get(gds2.dbz.getObjectSpaceGUID());
            if (agw3 != null) {
                gds3.NodeID = agw3.NodeID;
            }
        } else if (gds2.aai != null && (ahr2 = (ahr)this.dir.get(gds2.aai.trim().toLowerCase())) != null && (agw2 = (agw)this.diz.get(ahr2.dlq)) != null) {
            gds3.NodeID = agw2.NodeID;
        }
        this.MessageDelegator.abc(gds3);
    }

    private void aaa(fyc fyc2) {
        this.dik = fyc2.lfl();
        if (this.dik == null || this.dik.length == 0) {
            return;
        }
        SFGUID sFGUID = null;
        for (int i = 0; i < this.dik.length; ++i) {
            sFGUID = this.atc();
            this.aag(sFGUID, this.dik[i]);
        }
    }

    private String atb() {
        char[] cArray = new char[32];
        for (int i = 0; i < 32; ++i) {
            cArray[i] = dig[this.cba.nextInt(36)];
        }
        return new String(cArray);
    }

    private void aaa(lzu lzu2) {
        agw agw2 = this.aab(lzu2);
        if (lzu2.aei() == 0 && lzu2.aen().equals("AI")) {
            if (lzu2.qqj()) {
                this.aaa(agw2);
                return;
            }
            this.aab(agw2);
            return;
        }
        if (lzu2.qqj()) {
            this.aac(agw2);
            return;
        }
        this.aad(agw2);
    }

    private void aaa(agw agw2) {
        aht aht2 = (aht)this.diy.remove(agw2.NodeID);
        if (aht2 == null) {
            String string = "NodeID = " + agw2.NodeID;
            assert (false) : string;
            return;
        }
        if (aht2.dcl != agw2.NodeID) {
            String string = "sas.ClientNodeID = " + aht2.dcl + ", Message.getNodeID() = " + agw2.NodeID;
            assert (false) : string;
            return;
        }
        ahr ahr2 = new ahr(this);
        ahr2.dlq = 0;
        ahr2.dlr = aht2.dlv.getLoginManagerGUID();
        ahr2.aai = "AI";
        this.dip.put(aht2.dcl, ahr2);
        gwe gwe2 = (gwe)this.MessageDelegator.aap(11059, this.GUID, aht2.dlv.getLoginManagerGUID());
        gwe2.ajzi = true;
        gwe2.ajzh = agw2;
        this.MessageDelegator.abd(gwe2);
        gwe gwe3 = (gwe)this.MessageDelegator.aap(11059, this.GUID, net.bpcm);
        gwe3.ajzi = true;
        gwe3.ajzh = agw2;
        this.MessageDelegator.abd(gwe3);
    }

    private void aab(agw agw2) {
        ahr ahr2 = (ahr)this.dip.remove(agw2.NodeID);
        if (ahr2 == null) {
            String string = "AI not found for NodeID = " + agw2.NodeID;
            nhv.aav(5, this.getClass().getSimpleName(), "handleAIConnectionChanged() : " + string);
            assert (false) : string;
            return;
        }
        gwe gwe2 = (gwe)this.MessageDelegator.aap(11059, this.GUID, ahr2.dlr);
        gwe2.ajzi = false;
        gwe2.ajzh = agw2;
        this.MessageDelegator.abd(gwe2);
        gwe gwe3 = (gwe)this.MessageDelegator.aap(11059, this.GUID, net.bpcm);
        gwe3.ajzi = false;
        gwe3.ajzh = agw2;
        this.MessageDelegator.abd(gwe3);
    }

    private void aac(agw agw2) {
        Object object;
        Object object2;
        boolean bl;
        int n = agw2.dfe;
        Object object3 = (agw)this.diw.get(agw2.aol);
        if (object3 != null && ((agw)object3).NodeID != agw2.NodeID && (bl = hur.aaa((object2 = (ahr)this.diq.get(object = Integer.valueOf(((agw)object3).dfe))) != null, object2 != null && ((ahr)object2).dls, this.diz.containsKey(object), this.cflz.containsKey(object)))) {
            this.diw.remove(agw2.aol);
            this.diz.remove(object);
            nhv.aav(3, this.getClass().getSimpleName(), "handleClientConnect() : AccountID [" + agw2.aol + "] was still recorded as connected on client node " + ((agw)object3).NodeID + " with character " + ((agw)object3).dfe + ", which this cluster no longer holds - dropped the stale record, admitting the login.");
        }
        if (this.diw.containsKey(agw2.aol)) {
            agw agw3;
            object = (lzs)this.MessageDelegator.aaq(265, this.getGUID(), new SFGUID(agw2.NodeID, 1800, 1));
            ((lzs)object).dfe = n;
            ((lzs)object).fte = "Your account is still logged in - if your previous session was disconnected, please try again in a minute.";
            this.MessageDelegator.aab((SFMiddlewareMessage)object);
            object2 = (agw)this.diw.get(agw2.aol);
            if (object2 != null && ((agw)object2).NodeID > 0 && ((agw)object2).NodeID != agw2.NodeID) {
                nhv.aav(4, this.getClass().getSimpleName(), "handleClientConnect() [#478] AccountID [" + agw2.aol + "] relogging on client node " + agw2.NodeID + " while client node " + ((agw)object2).NodeID + " (CharID " + ((agw)object2).dfe + ") still holds the account - asking its frontend to drop that session if it is parked");
                lzs lzs2 = (lzs)this.MessageDelegator.aaq(265, this.getGUID(), new SFGUID(((agw)object2).NodeID, 1800, 1));
                lzs2.dfe = ((agw)object2).dfe;
                lzs2.fte = "EVICT_IF_PARKED|Replaced by a new login";
                this.MessageDelegator.aab(lzs2);
            }
            if ((agw3 = (agw)this.diw.get(agw2.aol)) == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleClientConnect() : Bad Shit. Eh. ConnectedAccounts.containsKey == true for AccountID = " + agw2.aol + ", but Value is null. Removing the Key");
                this.diw.remove(agw2.aol);
                return;
            }
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientConnect() : AcountID [" + agw2.aol + "] already connected. Connecting CharID [" + n + "]. AlreadyConnected CharID [" + agw3.dfe + "]. Sent disconnect request to " + String.valueOf(((SFMiddlewareMessage)object).ess()));
            return;
        }
        if (n == 0) {
            this.dix.put(agw2.NodeID, agw2);
            return;
        }
        object3 = n;
        object = (ahr)this.diq.get(object3);
        if (object == null) {
            object = this.aaf((Integer)object3);
        }
        if (object == null && (nju.cjmg || nju.cjmj)) {
            object = this.aaa((Integer)object3, agw2);
        }
        if (object == null) {
            object2 = "ClientInfo is null for CharacterID = " + n + ". AccountID [" + agw2.aol + "]. Probably using a non-existant CharID to Connect. Trying to disconnect client. ";
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientConnect() : " + (String)object2);
            object2 = (lzs)this.MessageDelegator.aaq(265, this.getGUID(), new SFGUID(agw2.NodeID, 1800, 1));
            ((lzs)object2).dfe = n;
            ((lzs)object2).fte = "Character does not exist on server.";
            this.MessageDelegator.aab((SFMiddlewareMessage)object2);
            return;
        }
        if (((ahr)object).dls) {
            object2 = "Character with CharacterID = " + (Integer)object3 + " is already connected. AccountID [" + agw2.aol + "]. Trying to disconnect client.";
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientConnect() : " + (String)object2);
            object2 = (lzs)this.MessageDelegator.aaq(265, this.getGUID(), new SFGUID(agw2.NodeID, 1800, 1));
            ((lzs)object2).dfe = n;
            ((lzs)object2).fte = "Character is already connected.";
            this.MessageDelegator.aab((SFMiddlewareMessage)object2);
            return;
        }
        this.diw.put(agw2.aol, agw2);
        this.diz.put(object3, agw2);
        ((ahr)object).dls = true;
        this.aaa(((Integer)object3).intValue(), agw2);
        if (this.CurrentTime != null) {
            this.ckwd.put(object3, this.CurrentTime.TotalTime + 45.0);
        }
        ((ahr)object).aoo = agw2.aoo;
        this.aaa(true, (Integer)object3);
        agw2.dfh = object2 = this.atb();
        gwe gwe2 = (gwe)this.MessageDelegator.aap(11059, this.GUID, ((ahr)object).dlr);
        gwe2.ajzi = true;
        gwe2.ajzh = agw2;
        this.MessageDelegator.abc(gwe2);
        gvq gvq2 = (gvq)this.MessageDelegator.aap(11053, this.GUID, net.bpgn);
        gvq2.dbz = net.ajp(((ahr)object).dlr.getNodeID(), ((ahr)object).dlq);
        gvq2.dfh = object2;
        this.MessageDelegator.abc(gvq2);
        SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
        sFMiddlewareLogMessage.aol = agw2.aol;
        sFMiddlewareLogMessage.dfe = agw2.dfe;
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Connect);
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Connect_Connect);
        this.MessageDelegator.aab(sFMiddlewareLogMessage);
    }

    private void aad(agw agw2) {
        Integer n = agw2.dfe;
        this.diy.remove(agw2.NodeID);
        this.dix.remove(agw2.NodeID);
        Object object = (agw)this.diw.get(agw2.aol);
        if (object != null && agw2.NodeID != ((agw)object).NodeID) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientDisconnect() : Not doing the disconnect procedure. Disconnecting from a different NodeID than the connected account. Double Logging, or delayed disconnect. AccountID [" + agw2.aol + "] , CharID = " + n);
            return;
        }
        if (agw2.dfe == 0) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientDisconnect() AccountID [" + agw2.aol + "] disconnected while creating new char. ( CharID=0 ).");
            if (this.diw.remove(agw2.aol) == null) {
                nhv.aav(4, this.getClass().getSimpleName(), "handleClientDisconnect() AccountID [" + agw2.aol + "] not in ConnectedAccounts map because New Character [CharID=0].");
            } else {
                nhv.aav(4, this.getClass().getSimpleName(), "handleClientDisconnect() AccountID [" + agw2.aol + "] already in ConnectedAccounts map. Hanging connection or trying to double-login.");
            }
            return;
        }
        object = (ahr)this.diq.get(n);
        if (object == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientDisconnect() : Cannot disconnect CharacterID [" + n + "], with Account ID [" + agw2.aol + "], and name [" + agw2.aoo + "]. ClientInfo not found in PSOLocationMap!");
            agw agw3 = (agw)this.diw.get(agw2.aol);
            if (agw3 != null && agw3.NodeID == agw2.NodeID) {
                this.diw.remove(agw2.aol);
                this.diz.remove(n);
                nhv.aav(3, this.getClass().getSimpleName(), "handleClientDisconnect() : cleared the connected-account record of AccountID [" + agw2.aol + "] on client node " + agw2.NodeID + " - its character " + n + " had already been released from this cluster.");
            }
            return;
        }
        if (!((ahr)object).dls) {
            if (this.diw.containsKey(agw2.aol)) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleClientDisconnect() : Cannot disconnect CharacterID [" + n + "], with Account ID [" + agw2.aol + "], and name [" + agw2.aoo + "]. Character was already disconnect. Account is Logged in. Something is fucked. Multiple logins?");
            } else {
                nhv.aav(4, this.getClass().getSimpleName(), "handleClientDisconnect() : Cannot disconnect CharacterID [" + n + "], with Account ID [" + agw2.aol + "], and name [" + agw2.aoo + "]. Character was already disconnect. Account not logged in. Prolly an incomplete/timed out login?");
            }
            if (nju.cjmg && ((ahr)object).dlr != null && this.diw.containsKey(agw2.aol)) {
                nhv.aav(3, this.getClass().getSimpleName(), "handleClientDisconnect() : instance node - account " + agw2.aol + " is still bookkept as connected on node " + agw2.NodeID + "; running the full disconnect for character " + n + " anyway so its PSO logs out and stops holding the lease.");
            } else {
                agw agw4 = (agw)this.diw.get(agw2.aol);
                if (hur.aaa(nju.cjmg, agw4 != null, agw4 != null ? agw4.NodeID : 0, agw4 != null ? agw4.dfe : 0, agw2.NodeID, agw2.dfe)) {
                    this.diw.remove(agw2.aol);
                    this.diz.remove(n);
                    nhv.aav(3, this.getClass().getSimpleName(), "handleClientDisconnect() : cleared the connected-account record of AccountID [" + agw2.aol + "] on client node " + agw2.NodeID + " - its character " + n + " was released from this cluster and never connected again here.");
                }
                return;
            }
        }
        if (this.diw.remove(agw2.aol) == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleClientDisconnect() AccoundID [" + agw2.aol + "] not in ConnectedAccounts map.");
        }
        ((ahr)object).dls = false;
        gwe gwe2 = (gwe)this.MessageDelegator.aap(11059, this.GUID, ((ahr)object).dlr);
        gwe2.ajzi = false;
        gwe2.ajzh = agw2;
        this.MessageDelegator.abd(gwe2);
        gvr gvr2 = (gvr)this.MessageDelegator.aap(11054, this.GUID, net.bpgn);
        gvr2.dbz = net.ajp(((ahr)object).dlr.getNodeID(), ((ahr)object).dlq);
        this.MessageDelegator.abc(gvr2);
        epo epo2 = (epo)this.MessageDelegator.aap(21507, this.getGUID(), net.bozk);
        epo2.dfe = ((ahr)object).dlq;
        this.MessageDelegator.abc(epo2);
        agw agw5 = (agw)this.diz.remove(n);
        this.ckwd.remove(n);
        if (this.cgui.remove(n)) {
            nhv.aav(2, this.getClass().getSimpleName(), "handleClientDisconnect() : [#478] dropped the queued resume fan-out for CharacterID = " + n + " - client disconnected");
        }
        this.cguk.remove(n);
        this.aaa(false, n);
        if (agw5 == null) {
            // empty if block
        }
        SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
        sFMiddlewareLogMessage.aol = agw2.aol;
        sFMiddlewareLogMessage.dfe = agw2.dfe;
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Connect);
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Connect_Disconnect);
        this.MessageDelegator.aab(sFMiddlewareLogMessage);
    }

    private agw aab(lzu lzu2) {
        SFPlayerAccessLevelType sFPlayerAccessLevelType = null;
        if (lzu2.isAdmin()) {
            sFPlayerAccessLevelType = SFPlayerAccessLevelType.ADMIN;
        } else {
            switch (lzu2.qql()) {
                case 0: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.PLAYER;
                    break;
                }
                case 1: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_01;
                    break;
                }
                case 2: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_02;
                    break;
                }
                case 3: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_03;
                    break;
                }
                case 4: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_04;
                    break;
                }
                case 5: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_05;
                    break;
                }
                case 6: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_06;
                    break;
                }
                case 7: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_07;
                    break;
                }
                case 8: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_08;
                    break;
                }
                case 9: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_09;
                    break;
                }
                case 10: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_10;
                    break;
                }
                case 11: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_11;
                    break;
                }
                case 12: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_12;
                    break;
                }
                case 13: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_13;
                    break;
                }
                case 14: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_14;
                    break;
                }
                case 15: {
                    sFPlayerAccessLevelType = SFPlayerAccessLevelType.GAME_MASTER_15;
                    break;
                }
                default: {
                    assert (false) : "Wrong accessLevel number = " + lzu2.qql();
                    break;
                }
            }
        }
        assert (sFPlayerAccessLevelType != null) : "AccessLevel is null for GMLevel = " + lzu2.qql();
        agw agw2 = new agw(sFPlayerAccessLevelType);
        agw2.NodeID = lzu2.getNodeID();
        agw2.aol = lzu2.aei();
        agw2.dfe = lzu2.bnx();
        agw2.aoo = lzu2.aen();
        agw2.aon = lzu2.qqk();
        agw2.dff = lzu2.qqm();
        agw2.dfg = lzu2.qqn();
        if (lzu2.yrf() != null) {
            agw2.cezp = lzu2.yrf();
        }
        return agw2;
    }

    private SFGUID atc() {
        return this.ate().getServerDataManagerGUID();
    }

    public SFNodeInfo afq(int n) {
        int n2 = net.dwk(n);
        assert (n2 != -1);
        for (SFNodeInfo sFNodeInfo : this.dij) {
            if (sFNodeInfo.getNodeID() != n2) continue;
            return sFNodeInfo;
        }
        assert (false) : "CharacterID [" + n + "] should be on ServerNodeID [" + n2 + "], but this Node does not exist in current server setup!";
        return this.ate();
    }

    private SFGUID atd() {
        return this.ate().getLoginManagerGUID();
    }

    public SFNodeInfo ate() {
        SFNodeInfo sFNodeInfo = this.dij[this.dil];
        ++this.dil;
        if (this.dil == this.dij.length) {
            this.dil = 0;
        }
        return sFNodeInfo;
    }

    private void aag(SFGUID sFGUID, String string) {
        fju fju2 = (fju)this.MessageDelegator.aap(22274, this.GUID, sFGUID);
        fju2.Filename = string;
        this.MessageDelegator.abc(fju2);
    }

    private void atf() {
        if (SFDarkfallConfig.ccgl) {
            // empty if block
        }
        this.atg();
        this.atk();
        this.atl();
        this.atp();
        if (!SFDarkfallConfig.ccgl) {
            this.atn();
        }
        this.ato();
        if (!SFDarkfallConfig.ccgl) {
            this.atj();
        }
        if (!SFDarkfallConfig.ccgl) {
            this.ath();
        }
        if (!SFDarkfallConfig.ccgl) {
            this.ati();
        }
        if (!SFDarkfallConfig.ccgl) {
            this.atm();
        }
    }

    private void atg() {
        cgb cgb2 = (cgb)ahe.dhd.get(SFDarkfallConfig.bpks);
        if (cgb2 == null) {
            assert (false);
            return;
        }
        if (cgb2.fuy() == null) {
            return;
        }
        List list = cgb2.fux();
        if (list == null) {
            assert (false);
            return;
        }
        for (cfp cfp2 : list) {
            if (cfp2 == null) continue;
            mph mph2 = (mph)this.MessageDelegator.aag(16);
            mph2.bmn(cfp2.fuc());
            mph2.blu(this.GUID);
            mph2.bnt(true);
            this.MessageDelegator.aaa(mph2);
        }
    }

    public void aas(List list) {
        ArrayList arrayList = ner.rzj();
        for (mbk mbk2 : list) {
            arrayList.add(mbk2.aggw);
        }
        this.aaa(arrayList, true);
    }

    public void aaa(List list, boolean bl) {
        lts lts2 = new lts();
        List list2 = lts2.qop();
        if (list == null || list.isEmpty()) {
            for (String string : list2) {
                SFGUID sFGUID = this.atc();
                fjp fjp2 = (fjp)this.MessageDelegator.aap(22278, this.GUID, sFGUID);
                fjp2.kxo = string;
                this.MessageDelegator.abd(fjp2);
            }
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (bml bml2 : list) {
            arrayList.add(bml2.dxa());
        }
        ltt ltt2 = new ltt();
        int n = 0;
        for (String string : list2) {
            bml bml3 = ltt2.bhr(string);
            if (bml3 == null) {
                assert (false);
                continue;
            }
            String string2 = bml3.dxa();
            if (arrayList.contains(string2)) {
                this.aaa((bml)list.get(arrayList.indexOf(string2)), bml3);
                ++n;
                continue;
            }
            if (!bl) continue;
            SFGUID sFGUID = this.atc();
            fjp fjp3 = (fjp)this.MessageDelegator.aap(22278, this.GUID, sFGUID);
            fjp3.kxo = string;
            this.MessageDelegator.abd(fjp3);
        }
    }

    private void aaa(bml bml2, bml bml3) {
        int n;
        int n2;
        Object object;
        if (bml3 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "checkCityForUpdates() : CityFromFile is null!");
            assert (false);
            return;
        }
        if (bml2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "checkCityForUpdates() : CityFromPersistence is null!");
            assert (false);
            return;
        }
        int n3 = 0;
        boolean bl = false;
        List list = bml2.dzu();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            object = (bmk)iterator.next();
            boolean bl2 = false;
            for (bmk bmk2 : bml3.dzu()) {
                if (((bmk)object).dzm() == null) {
                    if (!bmk2.dyy().equals(((bmk)object).dyy()) || !bmk2.getPosition().equalsEpsilon(((bmk)object).getPosition()) || !bmk2.getRotation().shq().equalsEpsilon(((bmk)object).getRotation().shq())) continue;
                    ((bmk)object).aka(bmk2.dzm());
                    bl2 = true;
                    break;
                }
                if (!((bmk)object).dzm().equals(bmk2.dzm())) continue;
                ((bmk)object).setPosition(bmk2.getPosition());
                ((bmk)object).setRotation(bmk2.getRotation());
                bl2 = true;
                break;
            }
            if (bl2) {
                ++n3;
                continue;
            }
            iterator.remove();
            bl = true;
        }
        object = ner.rzj();
        for (Object object2 : bml3.dzu()) {
            boolean bl3 = false;
            for (bmk bmk3 : bml2.dzu()) {
                if (bmk3.dzm() == null) {
                    if (!((bmk)object2).dyy().equals(bmk3.dyy()) || !((bmk)object2).getPosition().equalsEpsilon(bmk3.getPosition()) || !((bmk)object2).getRotation().shq().equalsEpsilon(bmk3.getRotation().shq())) continue;
                    bl3 = true;
                    break;
                }
                if (!bmk3.dzm().equals(((bmk)object2).dzm())) continue;
                bl3 = true;
                break;
            }
            if (bl3) continue;
            ((bmk)object2).dyt();
            object.add(object2);
        }
        if (!object.isEmpty()) {
            list.addAll(object);
            bl = true;
        }
        if (bl) {
            bml2.abk(list);
        }
        if ((n2 = bml3.dzu().size()) != (n = bml2.dzu().size()) || n2 != n3 || n != n3) {
            // empty if block
        }
    }

    public void ath() {
    }

    public void ati() {
        lvd lvd2 = new lvd();
        List list = lvd2.qop();
        for (String string : list) {
            SFGUID sFGUID = this.atc();
            fjx fjx2 = (fjx)this.MessageDelegator.aap(22281, this.getGUID(), sFGUID);
            fjx2.ywl = string;
            this.MessageDelegator.abd(fjx2);
        }
    }

    public void atj() {
    }

    private void atk() {
        Map map2 = ahe.dgw;
        if (map2.isEmpty()) {
            return;
        }
        cgb cgb2 = (cgb)ahe.dhd.get(SFDarkfallConfig.bpks);
        assert (cgb2 != null);
        List list = cgb2.fux();
        for (cfp cfp2 : list) {
            List list2 = (List)map2.get(cfp2.fud());
            if (list2 == null) continue;
            for (SFLevelObject sFLevelObject : list2) {
                assert (sFLevelObject instanceof cfv) : "Object =" + sFLevelObject.getClass().getSimpleName();
                SFGUID sFGUID = this.atc();
                fjy fjy2 = (fjy)this.MessageDelegator.aap(22273, this.GUID, sFGUID);
                fjy2.Filename = ((cfv)sFLevelObject).fum();
                fjy2.Position = ((cfv)sFLevelObject).getPosition();
                fjy2.Rotation = ((cfv)sFLevelObject).getRotation();
                this.MessageDelegator.abd(fjy2);
            }
        }
    }

    private void atl() {
        Map map2 = ahe.dgx;
        if (map2.isEmpty()) {
            return;
        }
        cgb cgb2 = (cgb)ahe.dhd.get(SFDarkfallConfig.bpks);
        assert (cgb2 != null);
        for (List list : map2.values()) {
            if (list == null) continue;
            for (SFLevelObject sFLevelObject : list) {
                assert (sFLevelObject instanceof cfs);
                cfs cfs2 = (cfs)sFLevelObject;
                if (rep.alh(cfs2.getPosition())) {
                    nhv.aav(3, this.getClass().getSimpleName(), "loadBindstonesDistributed() : Not creating bindstone '" + cfs2.getName() + "' - it stands on the tutorial island, which this zone does not load.");
                    continue;
                }
                SFGUID sFGUID = this.atc();
                fjo fjo2 = (fjo)this.MessageDelegator.aap(22275, this.GUID, sFGUID);
                fjo2.Filename = cfs2.getResourceName();
                fjo2.Name = cfs2.getName();
                fjo2.Position = cfs2.getPosition();
                fjo2.Rotation = cfs2.getRotation();
                this.MessageDelegator.abd(fjo2);
            }
        }
    }

    private void atm() {
        Map map2 = ahe.dhc;
        if (map2.isEmpty()) {
            return;
        }
        cgb cgb2 = (cgb)ahe.dhd.get(SFDarkfallConfig.bpks);
        assert (cgb2 != null);
        List list = cgb2.fux();
        for (cfp cfp2 : list) {
            List list2 = (List)map2.get(cfp2.fud());
            if (list2 == null) continue;
            for (SFLevelObject sFLevelObject : list2) {
                assert (sFLevelObject instanceof cfw);
                cfw cfw2 = (cfw)sFLevelObject;
                SFGUID sFGUID = this.atc();
                fjt fjt2 = (fjt)this.MessageDelegator.aap(22282, this.GUID, sFGUID);
                fjt2.gql = cfw2.dxa();
                fjt2.Position = cfw2.getPosition();
                fjt2.Radius = cfw2.getRadius();
                this.MessageDelegator.abd(fjt2);
            }
        }
    }

    private void atn() {
        Map map2 = ahe.dgz;
        if (map2.isEmpty()) {
            return;
        }
        cgb cgb2 = (cgb)ahe.dhd.get(SFDarkfallConfig.bpks);
        assert (cgb2 != null);
        List list = cgb2.fux();
        for (cfp cfp2 : list) {
            List list2 = (List)map2.get(cfp2.fud());
            if (list2 == null) continue;
            for (SFLevelObject sFLevelObject : list2) {
                assert (sFLevelObject instanceof cfu);
                cfu cfu2 = (cfu)sFLevelObject;
                SFGUID sFGUID = this.atc();
                fjs fjs2 = (fjs)this.MessageDelegator.aap(22276, this.GUID, sFGUID);
                fjs2.Filename = cfu2.getResourceName();
                fjs2.Position = cfu2.getPosition();
                fjs2.Rotation = cfu2.getRotation();
                this.MessageDelegator.abd(fjs2);
            }
        }
    }

    private void ato() {
        Map map2 = ahe.dha;
        if (map2.isEmpty()) {
            return;
        }
        cgb cgb2 = (cgb)ahe.dhd.get(SFDarkfallConfig.bpks);
        assert (cgb2 != null);
        List list = cgb2.fux();
        for (cfp cfp2 : list) {
            List list2 = (List)map2.get(cfp2.fud());
            if (list2 == null) continue;
            for (SFLevelObject sFLevelObject : list2) {
                assert (sFLevelObject instanceof cfx);
                cfx cfx2 = (cfx)sFLevelObject;
                SFGUID sFGUID = this.atc();
                fjw fjw2 = (fjw)this.MessageDelegator.aap(22277, this.GUID, sFGUID);
                fjw2.ResourceName = cfx2.ResourceName;
                fjw2.Position = cfx2.Position;
                fjw2.Rotation = cfx2.Rotation;
                fjw2.oun = cfx2.oun;
                fjw2.ouo = cfx2.ouo;
                fjw2.oup = cfx2.oup;
                fjw2.DisplayName = cfx2.DisplayName;
                this.MessageDelegator.abd(fjw2);
            }
        }
    }

    private void atp() {
        Map map2 = ahe.dgy;
        if (map2.isEmpty()) {
            return;
        }
        cgb cgb2 = (cgb)ahe.dhd.get(SFDarkfallConfig.bpks);
        assert (cgb2 != null);
        List list = cgb2.fux();
        for (cfp cfp2 : list) {
            List list2 = (List)map2.get(cfp2.fud());
            if (list2 == null) continue;
            for (SFLevelObject sFLevelObject : list2) {
                assert (sFLevelObject instanceof cft);
                cft cft2 = (cft)sFLevelObject;
                SFGUID sFGUID = this.atc();
                int n = SFGamelogicInfo.sby().arm(cft2.ResourceName);
                assert (n != -1);
                fjr fjr2 = (fjr)this.MessageDelegator.aap(22283, this.GUID, sFGUID);
                fjr2.ResourceName = cft2.ResourceName;
                fjr2.Position = cft2.Position;
                fjr2.Rotation = cft2.Rotation;
                fjr2.DisplayName = "Slots";
                this.MessageDelegator.abd(fjr2);
            }
        }
    }

    private void aaa(gyb gyb2) {
        gyc gyc2 = (gyc)this.MessageDelegator.aap(11101, this.getGUID(), gyb2.aej());
        this.MessageDelegator.aab(gyb2, gyc2);
        gyc2.akco = this.dii;
        if (!this.dip.isEmpty()) {
            int n;
            int n2 = this.dii != null ? this.dii.length : 0;
            SFNodeInfo[] sFNodeInfoArray = new SFNodeInfo[n2 + this.dip.size()];
            for (n = 0; n < n2; ++n) {
                sFNodeInfoArray[n] = this.dii[n];
            }
            n = n2;
            for (Integer n3 : this.dip.keySet()) {
                SFNodeInfo sFNodeInfo = new SFNodeInfo();
                sFNodeInfo.setNodeID(n3);
                sFNodeInfo.setNodeType("AIGameLogic");
                sFNodeInfo.setNodeState(4);
                sFNodeInfoArray[n] = sFNodeInfo;
                ++n;
            }
            gyc2.akco = sFNodeInfoArray;
        }
        this.MessageDelegator.abd(gyc2);
    }

    public SFNodeInfo[] atq() {
        return this.dij;
    }

    public SFNodeInfo[] getNodeInfoObjects() {
        return this.dii;
    }

    protected void errorExit(String string) {
        nsf.sum().errorExit(string);
    }

    private void aaa(fap fap2) {
        if (this.dij != null && this.dij.length > 0) {
            for (SFNodeInfo sFNodeInfo : this.dij) {
                SFGUID sFGUID = net.acu(net.bpfz, sFNodeInfo.NodeID);
                fap fap3 = (fap)this.MessageDelegator.aap(13935, this.GUID, sFGUID);
                fap3.blt(this.dkl);
                this.MessageDelegator.abc(fap3);
            }
            Set faq2 = ner.rzl();
            this.dkk.put(this.dkl++, new nlc(this.dij.length, fap2, faq2));
        } else {
            faq faq2 = (faq)this.MessageDelegator.aap(13936, this.GUID, fap2.aej());
            faq2.blt(fap2.hqo());
            this.MessageDelegator.abd(faq2);
        }
    }

    private void aaa(faq faq2) {
        nlc nlc2 = (nlc)this.dkk.get(faq2.hqo());
        if (nlc2 != null) {
            SFGUID[] sFGUIDArray = faq2.btb();
            String[] stringArray = faq2.kuu();
            if (sFGUIDArray != null) {
                for (int i = 0; i < sFGUIDArray.length; ++i) {
                    ((Set)nlc2.bszx).add(new nhz(sFGUIDArray[i], stringArray[i]));
                }
            }
            nlc2.bszv = (Integer)nlc2.bszv - 1;
            if ((Integer)nlc2.bszv == 0) {
                this.dkk.remove(faq2.hqo());
                SFGUID[] sFGUIDArray2 = new SFGUID[((Set)nlc2.bszx).size()];
                String[] stringArray2 = new String[((Set)nlc2.bszx).size()];
                int n = 0;
                for (nhz nhz2 : (Set)nlc2.bszx) {
                    sFGUIDArray2[n] = (SFGUID)nhz2.bszv;
                    stringArray2[n] = (String)nhz2.bszw;
                    ++n;
                }
                faq faq3 = (faq)this.MessageDelegator.aap(13936, this.GUID, ((fap)nlc2.bszw).aej());
                faq3.blt(((fap)nlc2.bszw).hqo());
                faq3.aac(sFGUIDArray2);
                faq3.aay(stringArray2);
                this.MessageDelegator.abd(faq3);
            }
            return;
        }
    }

    private void aaa(fgw fgw2) {
        if (this.dij != null && this.dij.length > 0 || this.dkq != null) {
            this.dkq = fgw2.aej();
            this.dko = 0;
            this.dkp = true;
            for (SFNodeInfo sFNodeInfo : this.dij) {
                SFGUID sFGUID = net.acu(net.bpgb, sFNodeInfo.NodeID);
                fgw fgw3 = (fgw)fgw2.clone();
                fgw3.aal(this.GUID);
                fgw3.bfa(sFGUID);
                this.MessageDelegator.abd(fgw3);
                ++this.dko;
            }
        } else {
            this.aad(fgw2.aej(), false);
        }
    }

    private void aaa(fgx fgx2) {
        this.dkp &= fgx2.kpl();
        --this.dko;
        if (this.dko <= 0) {
            this.aad(this.dkq, this.dkp);
            this.dkq = null;
        }
    }

    private void aad(SFGUID sFGUID, boolean bl) {
        fgx fgx2 = (fgx)this.MessageDelegator.aap(20021, this.GUID, sFGUID);
        fgx2.cib(bl ? 1 : 0);
        this.MessageDelegator.abd(fgx2);
    }

    private void aaa(qco qco2) {
        if (this.dij == null || this.dij.length == 0) {
            return;
        }
        for (SFNodeInfo sFNodeInfo : this.dij) {
            SFGUID sFGUID = net.acu(net.bpco, sFNodeInfo.NodeID);
            qco qco3 = (qco)qco2.clone();
            qco3.aal(this.GUID);
            qco3.bfa(sFGUID);
            this.MessageDelegator.abd(qco3);
        }
        this.aab(qco2);
    }

    private void aaa(int n, agw agw2) {
        if (this.bdjl == null || agw2 == null || agw2.NodeID <= 0) {
            return;
        }
        SFGUID sFGUID = net.aal(net.bpct, agw2.NodeID, n);
        qco qco2 = (qco)this.bdjl.clone();
        if (qco2 == null) {
            return;
        }
        if (this.CurrentTime != null) {
            this.aaa(qco2, this.CurrentTime.TotalTime);
        }
        qco2.aal(this.GUID);
        qco2.bfa(sFGUID);
        this.MessageDelegator.abd(qco2);
    }

    private void aaa(qco qco2, double d) {
        if (qco2 == null || this.cluk <= 0.0) {
            return;
        }
        int n = (int)(d - this.cluk);
        if (n <= 0) {
            return;
        }
        qco2.cdrb = ahn.aaf(qco2.cdrb, n);
        qco2.cqzb = ahn.aaf(qco2.cqzb, n);
    }

    private static boolean aaa(qco qco2, qco qco3) {
        if (qco2 == null || qco3 == null) {
            return true;
        }
        return !Arrays.equals(qco2.cdqd, qco3.cdqd) || !Arrays.equals(qco2.cqyz, qco3.cqyz) || !Arrays.equals(qco2.cqza, qco3.cqza) || !Arrays.equals(qco2.cqzc, qco3.cqzc) || !Arrays.equals(qco2.cqzd, qco3.cqzd) || !Arrays.equals(qco2.cqze, qco3.cqze);
    }

    private static int[] aaf(int[] nArray, int n) {
        if (nArray == null) {
            return null;
        }
        int[] nArray2 = new int[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            nArray2[i] = nArray[i] > 0 ? Math.max(0, nArray[i] - n) : nArray[i];
        }
        return nArray2;
    }

    private void whs() {
        if (this.ckwd.isEmpty() || this.bdjl == null || this.CurrentTime == null) {
            return;
        }
        double d = this.CurrentTime.TotalTime;
        if (d - this.cluj < 5.0) {
            return;
        }
        this.cluj = d;
        Iterator iterator = this.ckwd.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (entry.getValue() == null || d >= (Double)entry.getValue()) {
                iterator.remove();
                continue;
            }
            agw agw2 = (agw)this.diz.get(entry.getKey());
            if (agw2 == null) {
                iterator.remove();
                continue;
            }
            this.aaa((int)((Integer)entry.getKey()), agw2);
        }
    }

    private void aab(qco qco2) {
        boolean bl;
        boolean bl2 = qco2 == this.bdjl;
        qco qco3 = null;
        if (!bl2 && (qco3 = qco2.wie()) != null) {
            qco3.cdqd = rpo.aad(qco3.cdqd);
            rpb.aaf(qco3);
            qco2 = qco3;
        }
        boolean bl3 = bl = !bl2 && ahn.aaa(this.bdjl, qco2);
        if (!bl2) {
            this.bdjl = qco3;
            double d = this.cluk = this.CurrentTime != null ? this.CurrentTime.TotalTime : 0.0;
        }
        if (this.diz.isEmpty()) {
            return;
        }
        if (this.CurrentTime == null) {
            return;
        }
        double d = this.CurrentTime.TotalTime;
        if (!bl && this.arsv > 0.0 && d - this.arsv < 15.0) {
            this.bdjr = true;
            return;
        }
        this.arsv = d;
        this.bdjr = false;
        int n = 0;
        for (Map.Entry entry : this.diz.entrySet()) {
            agw agw2 = (agw)entry.getValue();
            if (agw2 == null || agw2.NodeID <= 0) continue;
            int n2 = (Integer)entry.getKey();
            SFGUID sFGUID = net.aal(net.bpct, agw2.NodeID, n2);
            qco qco4 = (qco)qco2.clone();
            this.aaa(qco4, d);
            qco4.aal(this.GUID);
            qco4.bfa(sFGUID);
            this.MessageDelegator.abd(qco4);
            ++n;
        }
    }

    private void aaa(fgi fgi2) {
        if (this.dij != null && this.dij.length > 0) {
            for (SFNodeInfo sFNodeInfo : this.dij) {
                SFGUID sFGUID = net.acu(net.bpgb, sFNodeInfo.NodeID);
                fgi fgi3 = (fgi)fgi2.clone();
                fgi3.aal(this.GUID);
                fgi3.bfa(sFGUID);
                fgi3.blt(this.dks);
                this.MessageDelegator.abd(fgi3);
            }
            Integer n = this.dks++;
            Integer n2 = this.dij.length;
            Set set2 = ner.rzl();
            nlc nlc2 = new nlc(n2, fgi2, set2);
            if (this.dkr == null) {
                this.dkr = ner.rzk();
            }
            this.dkr.put(n, nlc2);
        } else {
            this.aaa(fgi2, null);
        }
    }

    private void aaa(fgj fgj2) {
        nlc nlc2;
        nlc nlc3 = nlc2 = this.dkr == null ? null : (nlc)this.dkr.get(fgj2.hqo());
        if (nlc2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestListResponseMessage() : Conquest list response received, but no matching request can be found!... Response = " + String.valueOf(fgj2));
            assert (false);
            return;
        }
        for (bon bon2 : fgj2.kze()) {
            ((Set)nlc2.bszx).add(bon2);
        }
        nlc2.bszv = (Integer)nlc2.bszv - 1;
        if ((Integer)nlc2.bszv <= 0) {
            bon[] bonArray = new bon[((Set)nlc2.bszx).size()];
            if (bonArray.length > 0) {
                bonArray = ((Set)nlc2.bszx).toArray(bonArray);
            }
            this.aaa((fgi)nlc2.bszw, bonArray);
            this.dkr.remove(fgj2.hqo());
        }
    }

    private void aaa(fgi fgi2, bon[] bonArray) {
        fgj fgj2 = (fgj)this.MessageDelegator.aap(20023, this.GUID, fgi2.aej());
        this.MessageDelegator.aab(fgi2, fgj2);
        fgj2.aaa(bonArray == null ? new bon[]{} : bonArray);
        this.MessageDelegator.abd(fgj2);
    }

    private void aaa(gro gro2) {
        if (this.dkt != null) {
            if (gro2.lms()) {
                float[] fArray = new float[gro2.lmn().length];
                for (int i = 0; i < fArray.length; ++i) {
                    fArray[i] = -1.0f;
                }
                int[] nArray = new int[fArray.length];
                int[] nArray2 = new int[fArray.length];
                for (int i = 0; i < fArray.length; ++i) {
                    nArray[i] = 1;
                    nArray2[i] = 0;
                }
                grp grp2 = (grp)this.MessageDelegator.aap(4636, this.GUID, gro2.aej());
                this.MessageDelegator.aab(gro2, grp2);
                grp2.aaa(gro2.lmn(), fArray, fArray, nArray2, nArray);
                grp2.awd("Another Skill XP-Gain Modifiers Set Command is Currently Being Processed!!!");
                this.MessageDelegator.abd(grp2);
            }
            return;
        }
        this.dkt = gro2;
        if (this.dij != null && this.dij.length > 0) {
            for (SFNodeInfo sFNodeInfo : this.dij) {
                SFGUID sFGUID = net.acu(net.bpfy, sFNodeInfo.NodeID);
                gro gro3 = (gro)this.dkt.clone();
                gro3.aal(this.GUID);
                gro3.bfa(sFGUID);
                gro3.ayp(false);
                gro3.aam(true);
                this.MessageDelegator.abd(gro3);
            }
            this.dku = ner.rzl();
        } else if (gro2.lms()) {
            float[] fArray = new float[gro2.lmn().length];
            for (int i = 0; i < fArray.length; ++i) {
                fArray[i] = -1.0f;
            }
            int[] nArray = new int[fArray.length];
            int[] nArray3 = new int[fArray.length];
            for (int i = 0; i < fArray.length; ++i) {
                nArray[i] = 1;
                nArray3[i] = 0;
            }
            grp grp3 = (grp)this.MessageDelegator.aap(4636, this.GUID, gro2.aej());
            this.MessageDelegator.aab(gro2, grp3);
            grp3.aaa(gro2.lmn(), fArray, fArray, nArray3, nArray);
            grp3.awd("Gamelogic Nodes Are Not Ready Yet!!!");
            this.MessageDelegator.abd(grp3);
        }
    }

    private void aaa(grp grp2) {
        if (this.dku == null) {
            return;
        }
        this.dku.add(grp2);
        if (this.dku.size() == this.dij.length) {
            if (this.dkt.lms()) {
                float[] fArray = null;
                float[] fArray2 = null;
                int[] nArray = new int[this.dkt.lmn().length];
                int[] nArray2 = new int[this.dkt.lmn().length];
                Object object = "";
                for (grp grp3 : this.dku) {
                    if (fArray == null) {
                        fArray = grp3.lmt();
                    }
                    if (fArray2 == null) {
                        fArray2 = grp3.lmu();
                    }
                    for (int i = 0; i < nArray.length; ++i) {
                        int n = i;
                        nArray[n] = nArray[n] + grp3.lmv()[i];
                        int n2 = i;
                        nArray2[n2] = nArray2[n2] + grp3.lmw()[i];
                    }
                    if (grp3.ezv() == null) continue;
                    object = (String)object + grp3.ezv();
                }
                grp grp4 = (grp)this.MessageDelegator.aap(4636, this.GUID, this.dkt.aej());
                this.MessageDelegator.aab(grp2, grp4);
                grp4.aaa(grp2.lmn(), fArray, fArray2, nArray, nArray2);
                grp4.awd((String)(((String)object).isEmpty() ? null : object));
                this.MessageDelegator.abd(grp4);
            }
            this.dkt = null;
            this.dku.clear();
            this.dku = null;
        }
    }

    private void aaa(grm grm2) {
        if (this.dij == null || this.dij.length == 0) {
            grn grn2 = (grn)this.MessageDelegator.aap(4634, this.GUID, grm2.aej());
            this.MessageDelegator.aab(grm2, grn2);
            float[] fArray = new float[grm2.lmn().length];
            for (int i = 0; i < fArray.length; ++i) {
                fArray[i] = 1.0f;
            }
            grn2.aaa(grm2.lmn(), fArray);
            this.MessageDelegator.abd(grn2);
            return;
        }
        if (this.dkv == null) {
            this.dkv = ner.rzk();
        }
        this.dkv.put(this.dkw, grm2);
        grm grm3 = (grm)grm2.clone();
        grm3.aal(this.GUID);
        grm3.bfa(net.acu(net.bpfy, this.dij[0].NodeID));
        grm3.ayo(false);
        grm3.ayp(false);
        grm3.ayn(true);
        grm3.blt(this.dkw++);
        this.MessageDelegator.abd(grm3);
    }

    private void aaa(grn grn2) {
        grm grm2;
        grm grm3 = grm2 = this.dkv == null ? null : (grm)this.dkv.remove(grn2.hqo());
        if (grm2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSkillXPGainModifierPrintResponseMessage() : No Request Found for Received Response!!!... Response = " + String.valueOf(grn2));
            assert (false);
            return;
        }
        if (grm2.lmp()) {
            for (int i = 0; i < grn2.lmn().length; ++i) {
                nhv.aav(2, this.getClass().getSimpleName(), "handleSkillXPGainModifierPrintResponseMessage() : Skill Modifier '" + String.valueOf((Object)grn2.lmn()[i]) + "' is " + Float.toString(grn2.lmr()[i]));
            }
        }
        if (grm2.lmo()) {
            grn grn3 = (grn)this.MessageDelegator.aap(4634, this.GUID, grm2.aej());
            this.MessageDelegator.aab(grm2, grn3);
            grn3.aaa(grm2.lmn(), grn2.lmr());
            this.MessageDelegator.abd(grn3);
        }
    }
}

