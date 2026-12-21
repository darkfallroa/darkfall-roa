// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ewj
extends esw
implements lct {
    private static final boolean bX = true;
    private static final boolean fEN = false;
    private static final char[] fEO = "abcdefghijklmnopqrstuvwxyz0123456789".toCharArray();
    private Random cmN = new Random();
    private boolean fEP = false;
    private SFNodeInfo[] fEQ = null;
    private SFNodeInfo[] fER = null;
    private String[] fES = null;
    private int fET;
    private int fEU = 0;
    private boolean fEV = false;
    private Map fEW = kvs.cgz();
    private Map fEX = kvs.cgz();
    private Map fEY = kvs.cgz();
    private Map fEZ = kvs.cgz();
    private Map fFa = kvs.cgz();
    private Map fFb = kvs.cgz();
    private Map fFc = kvs.cgz();
    private List fFd = kvs.cgy();
    private Map fFe = kvs.cgz();
    private int fFf = 1;
    private Map fFg = kvs.cgz();
    private int fFh = 1;
    private Map fFi = kvs.cgz();
    private int fFj = 1;
    private boolean fFk;
    private jao fFl;
    private int fFm;
    private SFGameTime CurrentTime;
    private double fFn = 0.0;
    private double fFo = 30.0;
    private boolean fFp;
    private int fFq = 0;
    private SFGUID fFr;
    private double fFs;
    private double fFt;
    private boolean fFu;
    private irf fFv;
    private boolean fFw;
    private static final boolean fFx = false;
    final List fFy = kvs.cgy();
    private List fFz = kvs.cgy();
    private Map fFA = kvs.cgz();
    private Map fFB = kvs.cgz();
    private int fFC = 0;
    private Map fFD = kvs.cgz();
    private int fFE = 0;
    private Set fFF = null;
    private Set fFG = null;
    private Map fFH = kvs.cgz();
    private int fFI = 0;
    private Map fFJ = kvs.cgz();
    private int fFK = 0;
    private static final boolean fFL = true;
    private gnj fFM = null;
    private final Map fFN = kvs.cgz();
    private int fFO = 0;

    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.fFl = new jao();
            this.fFl.setGUID(bvd.cEh);
            this.MessageDelegator.aKm().bkz().a((kof)this.fFl);
            this.a(SFObject.States.INITIALIZED);
            this.fFM = new gnj();
            this.fFM.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)this.fFM);
        }
        this.fFn = this.MessageDelegator.yx().TotalTime;
        this.fFv = new irf(this.MessageDelegator.yx().TotalTime, 20.0);
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.fFv != null && this.fFv.bs(sFGameTime.TotalTime)) {
            if (this.fFl.bNQ()) {
                this.fFv = null;
                this.fFM.a(this);
            } else {
                this.fFv.bt(sFGameTime.TotalTime);
            }
        }
        this.CurrentTime = sFGameTime;
        if (this.CurrentObjectState == SFObject.States.INITIALIZED) {
            if (this.isReadyToRun()) {
                this.a(SFObject.States.READY);
            }
        } else if (this.CurrentObjectState == SFObject.States.READY) {
            this.a(SFObject.States.RUNNING);
        } else if (this.CurrentObjectState == SFObject.States.RUNNING) {
            gfn gfn2;
            if (sFGameTime.TotalTime > this.fFn + this.fFo) {
                this.fFn = sFGameTime.TotalTime;
                dkh.c((int)3, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("doTick() : Clients = " + this.fEZ.size() + ", Chars = " + this.fFc.size() + ", AI = " + this.fEW.size() + ",PSOs loaded = " + this.fEX.size() + ", Pending = " + this.fFa.size() + ", ServerAssigned = " + this.fFb.size()));
            }
            if (!this.fEP) {
                gfn2 = (gfn)this.MessageDelegator.ef(3331);
                gfn2.i(this.GUID);
                SFGUID sFGUID = new SFGUID(65531, SFGUID.RESERVED_GUID.getObjectSpaceGUID(), SFGUID.RESERVED_GUID.getObjectGUID());
                gfn2.c(sFGUID);
                gfn2.hiu = 236;
                gfn2.hiw = false;
                gfn2.hix = new fcx();
                gfn2.hix.fWU = hip.idP;
                gfn2.hix.fWU.x += 1.0f;
                gfn2.hix.fWU.z += 1.0f;
                gfn2.hix.fWV = hip.idQ;
                gfn2.hix.fWV.x -= 1.0f;
                gfn2.hix.fWV.z -= 1.0f;
                gfn2.hiC = true;
                gfn2.hiB = false;
                gfn2.fin = false;
                this.MessageDelegator.a((jad)gfn2);
                this.fEP = true;
            }
            if (!this.fFw) {
                gfn2 = new izk();
                gfn2.b(this);
                this.MessageDelegator.a((kof)gfn2);
                this.fFw = true;
            }
        }
    }

    public boolean isReadyToRun() {
        if (this.CurrentObjectState == SFObject.States.INITIALIZED) {
            if (!this.fFk) {
                this.fFm = this.CurrentTime.TickCount;
                this.aJE();
                this.fFk = true;
                return false;
            }
            if (this.fES != null && this.fEU != this.fES.length) {
                dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("isReadyToRun() : Not Ready to Run. Still loading objects. OKOSLoadCount = " + this.fEU + ", NrOfFilenames = " + this.fES.length));
                return false;
            }
        }
        return true;
    }

    private final void a(SFObject.States states) {
        if (states == null) {
            assert (false);
            return;
        }
        switch (grd.aKg[states.ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                if (this.fFm + 50 > this.MessageDelegator.yx().TickCount) {
                    return;
                }
                if (!this.fEV && hip.idE >= 4) {
                    assert (this.fER != null && this.fER.length > 0) : "GL Servers are invalid!";
                    this.fFl.a(this.fER);
                    this.fFl.bNS();
                    this.fEV = true;
                }
                if (!this.fFl.bNQ()) {
                    return;
                }
                this.aJx();
                break;
            }
            case 5: {
                this.ScheduledForRemoval = true;
                break;
            }
            case 6: {
                break;
            }
            default: {
                dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("changeState() : Unknown State type = " + states));
                assert (false) : "Unknown state type!";
                return;
            }
        }
        dkh.c((int)0, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("changeState() : OS " + this.GUID + ", NewState [" + states + "]. OldState [" + this.CurrentObjectState + "]"));
        this.CurrentObjectState = states;
    }

    public SFNodeInfo rN(int n) {
        lio lio2 = (lio)this.fFb.get(n);
        if (lio2 == null) {
            String string = "Could not find ServerAssigneClient for NodeID = " + n + ". Size of ServerAssignedClients map = " + this.fFb.size();
            return null;
        }
        return lio2.iIX;
    }

    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            case 8: {
                this.a((csa)sFResourceResponseBase);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    private void a(csa csa2) {
        if (csa2.getResult() != 0) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleResourceLevelAssembleResponse() : ERROR Level [" + csa2.ajk() + "]. Result = " + csa2.getResult()));
            assert (false);
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8711: {
                this.a((cwm)sFMessageBase);
                break;
            }
            case 11531: {
                this.a((gtu)sFMessageBase);
                break;
            }
            case 7683: {
                this.a((dob)sFMessageBase);
                break;
            }
            case 7684: {
                this.a((khi)sFMessageBase);
                break;
            }
            case 21506: {
                this.a((dys)sFMessageBase);
                break;
            }
            case 5639: {
                this.a((lh)sFMessageBase);
                break;
            }
            case 5642: {
                this.a((qz)sFMessageBase);
                break;
            }
            case 11071: {
                this.a((lde)sFMessageBase);
                break;
            }
            case 14343: {
                this.a((dib)sFMessageBase);
                break;
            }
            case 11074: {
                this.a((wu)sFMessageBase);
                break;
            }
            case 11085: {
                this.a((aen)sFMessageBase);
                break;
            }
            case 16645: {
                this.a((gnw)sFMessageBase);
                break;
            }
            case 11091: {
                this.a((cwb)sFMessageBase);
                break;
            }
            case 7682: {
                this.a((fyx)sFMessageBase);
                break;
            }
            case 11100: {
                this.a((hnq)sFMessageBase);
                break;
            }
            case 24834: {
                this.b((jux)sFMessageBase);
                break;
            }
            case 24849: {
                this.a((drb)sFMessageBase);
                break;
            }
            case 24850: {
                this.a((bkj)sFMessageBase);
                break;
            }
            case 18733: {
                this.a((bec)sFMessageBase);
                break;
            }
            case 18734: {
                this.a((kkl)sFMessageBase);
                break;
            }
            case 26881: {
                this.a((jwd)sFMessageBase);
                break;
            }
            case 26882: {
                this.a((amc)sFMessageBase);
                break;
            }
            case 7184: {
                this.a((jdy)sFMessageBase);
                break;
            }
            case 18737: {
                this.a((ax)sFMessageBase);
                break;
            }
            case 18738: {
                this.a((efm)sFMessageBase);
                break;
            }
            case 13931: {
                this.a((grt)sFMessageBase);
                break;
            }
            case 13932: {
                this.a((dlx)sFMessageBase);
                break;
            }
            case 7176: {
                this.a((bqt)sFMessageBase);
                break;
            }
            case 26885: {
                this.a((fgk)sFMessageBase);
                break;
            }
            case 13935: {
                this.a((tz)sFMessageBase);
                break;
            }
            case 13936: {
                this.a((bhr)sFMessageBase);
                break;
            }
        }
    }

    private void a(bqt bqt2) {
        if (!bqt2.fm) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleTriggerGLServerSaveAllResponseMessage(): Save all failed: " + bqt2.ml));
        }
    }

    private void w(String string, String string2) {
        jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
        jlr2.gP = 0;
        jlr2.M = 0;
        jlr2.bD = string;
        jlr2.jKd = string2;
        jlr2.a(SFMiddlewareLogMessage.LogEventType.System);
        jlr2.a(SFMiddlewareLogMessage.LogEventSubType.System_Persistence);
        this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
    }

    private void a(cwb cwb2) {
        SFGUID[] sFGUIDArray = cwb2.bsL;
        assert (sFGUIDArray != null);
        int[] nArray = new int[sFGUIDArray.length];
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            Integer n2 = sFGUIDArray[i].getObjectSpaceGUID();
            nArray[i] = this.fFc.containsKey(n2) ? 1 : 0;
        }
        bam bam2 = (bam)this.MessageDelegator.a(11092, this.GUID, cwb2.cC());
        bam2.bsL = sFGUIDArray;
        bam2.bsM = nArray;
        this.MessageDelegator.d((SFMessageBase)bam2);
    }

    private void a(aen aen2) {
        bkk bkk2 = (bkk)this.MessageDelegator.a(11086, this.getGUID(), aen2.cC());
        bkk2.cxD = this.fFc.size();
        this.MessageDelegator.y((SFMessageBase)bkk2);
    }

    private void a(wu wu2) {
        if (wu2.Vz) {
            this.fFd.add(wu2.ab);
            bm bm2 = (bm)this.MessageDelegator.a(11075, this.GUID, wu2.ab);
            int n = this.fFc.size();
            SFGUID[] sFGUIDArray = new SFGUID[n];
            String[] stringArray = new String[n];
            String[] stringArray2 = new String[n];
            String[] stringArray3 = new String[n];
            int n2 = 0;
            for (Integer n3 : this.fFc.keySet()) {
                hkr hkr2 = (hkr)this.fEX.get(n3);
                assert (hkr2 != null);
                sFGUIDArray[n2] = new SFGUID(hkr2.cVV.getNodeID(), n3.intValue(), 50);
                stringArray[n2] = hkr2.rH;
                stringArray2[n2] = hkr2.gS;
                stringArray3[n2] = "Info";
                ++n2;
            }
            bm2.cr = true;
            bm2.cs = sFGUIDArray;
            bm2.ct = stringArray;
            bm2.cu = stringArray2;
            bm2.cv = stringArray3;
            bm2.Type = 0;
            this.MessageDelegator.w((SFMessageBase)bm2);
            return;
        }
        boolean bl = this.fFd.remove(wu2.ab);
        if (!bl) {
            // empty if block
        }
    }

    private void a(boolean bl, Integer n) {
        if (this.fFd.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : this.fFd) {
            bm bm2 = (bm)this.MessageDelegator.a(11075, this.GUID, sFGUID);
            hkr hkr2 = (hkr)this.fEX.get(n);
            assert (hkr2 != null);
            SFGUID[] sFGUIDArray = new SFGUID[]{new SFGUID(hkr2.cVV.getNodeID(), n.intValue(), 50)};
            String[] stringArray = new String[]{hkr2.rH};
            String[] stringArray2 = new String[]{hkr2.gS};
            String[] stringArray3 = new String[]{"Info"};
            bm2.cr = bl;
            bm2.cs = sFGUIDArray;
            bm2.ct = stringArray;
            bm2.cv = stringArray3;
            bm2.cu = stringArray2;
            this.MessageDelegator.w((SFMessageBase)bm2);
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

    private void a(gnw gnw2) {
        SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)gnw2.cC().getNodeID());
        if (gnw2.FO == 19) {
            int n = 0;
            String string = gnw2.cV.toLowerCase().trim();
            for (String string2 : this.fEY.keySet()) {
                if (!string2.contains(string)) continue;
                if (++n >= 11) {
                    this.h(sFGUID, "There are more players matching '" + gnw2.cV + "', be more specific");
                    break;
                }
                this.h(sFGUID, "Match " + n + ": " + string2);
            }
            if (n == 0) {
                this.h(sFGUID, "No matches found for '" + gnw2.cV + "'");
            } else {
                this.h(sFGUID, "End of list for '" + gnw2.cV + "'");
            }
            return;
        }
        String string = gnw2.cV.toLowerCase().trim();
        hkr hkr2 = (hkr)this.fEY.get(string);
        if (hkr2 == null) {
            this.g(sFGUID, "Could not find character '" + string + "'");
            return;
        }
        if (gnw2.FO == 7) {
            this.k(gnw2);
        } else if (gnw2.FO == 27) {
            SFGUID sFGUID2 = bvd.jH((int)hkr2.inO);
            if (this.fFz.contains(sFGUID2)) {
                dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleCommandGameMasterMessage() Changing player name failed OldPlayerName " + gnw2.cV + " There is already a pending request."));
                heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), gnw2.cC());
                heu2.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                heu2.aKO = new hbe[]{new fsj("There is already a pending request for player '" + gnw2.cV + "'")};
                this.MessageDelegator.d((SFMessageBase)heu2);
                return;
            }
            String string3 = gnw2.cV;
            String string4 = gnw2.hwi;
            if (string3 == null || string4 == null) {
                dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleCommandGameMasterMessage() Changing player name failed.Invalid parameters");
                heu heu3 = (heu)this.MessageDelegator.a(2305, this.getGUID(), gnw2.cC());
                heu3.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                heu3.aKO = new hbe[]{new fsj("Invalid parameters '" + gnw2.cV + "'")};
                this.MessageDelegator.d((SFMessageBase)heu3);
                assert (false);
                return;
            }
            if (this.fFy.contains(string4.toLowerCase())) {
                dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleCommandGameMasterMessage() Changing player name failed.Name is reserved.");
                heu heu4 = (heu)this.MessageDelegator.a(2305, this.getGUID(), gnw2.cC());
                heu4.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                heu4.aKO = new hbe[]{new fsj("Another player has requested already this name '" + gnw2.hwi + "'")};
                this.MessageDelegator.d((SFMessageBase)heu4);
                return;
            }
            String[] stringArray = string4.split(" ");
            if (stringArray.length != 2) {
                dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleCommandGameMasterMessage() Changing player name failed.Invalid NewPlayerName");
                heu heu5 = (heu)this.MessageDelegator.a(2305, this.getGUID(), gnw2.cC());
                heu5.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                heu5.aKO = new hbe[]{new fsj("Invalid parameters")};
                this.MessageDelegator.d((SFMessageBase)heu5);
                assert (false);
                return;
            }
            SFCharacterCreatorUtility.SFNameCheckResult sFNameCheckResult = ehz.a(stringArray[0], stringArray[1], null, this.fEY.keySet());
            if (sFNameCheckResult != SFCharacterCreatorUtility.SFNameCheckResult.NameOK) {
                dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleCommandGameMasterMessage() Changing player name failed OldPlayerName :" + string3 + " NewPlayerName :" + string4 + " Reason :" + sFNameCheckResult.name()));
                heu heu6 = (heu)this.MessageDelegator.a(2305, this.getGUID(), gnw2.cC());
                heu6.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
                heu6.aKO = new hbe[]{new fsj("Changing the name for player '" + string3 + "'" + " To '" + string4 + "' failed.Reason :" + sFNameCheckResult.name())};
                this.MessageDelegator.d((SFMessageBase)heu6);
                return;
            }
            String string5 = "Call updatePlayerName(" + hip.bba + "," + hip.bbb + "," + sFGUID2.getObjectSpaceGUID() + "," + sFGUID2.getGUID() + ",'" + stringArray[0] + "','" + stringArray[1] + "')";
            bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
            bck2.dw("Darkfall");
            bck2.dx(string5);
            bck2.setContext(this.fFC);
            this.MessageDelegator.b((SFMiddlewareMessage)bck2);
            this.fFy.add(string4.toLowerCase());
            this.fFA.put(this.fFC, gnw2);
            this.fFz.add(sFGUID2);
            ++this.fFC;
        }
    }

    private void k(gnw gnw2) {
        if (this.fFD.containsKey(gnw2.cV)) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleKickBanPlayerMessage() : Kick/Ban player command failed for player, " + gnw2.cV + ". There is already a pending request for this player!"));
            this.h(gnw2.cC(), "There is already a pending kick " + (gnw2.hwl ? "and ban " : "") + "request for player, '" + gnw2.cV + "'!");
            return;
        }
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        this.fFD.put(gnw2.cV, gnw2);
        icx icx2 = (icx)this.MessageDelegator.a(26884, this.GUID, bvd.cWd);
        fxo fxo2 = new fxo();
        fxo2.gYN = 3;
        fxo2.gYO = gnw2.cV;
        icx2.dzq = fxo2;
        this.MessageDelegator.w((SFMessageBase)icx2);
    }

    private void a(fgk fgk2) {
        bck bck2;
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.fFD.get(fgk2.dzq.gYO);
        String string = gnw2.cV.toLowerCase();
        if (fgk2.gbP == null || fgk2.gbP.length == 0) {
            this.g(gnw2.cC(), "Could not find account for character '" + string + "'");
            return;
        }
        if (gnw2.hwl) {
            bck2 = (bck)this.MessageDelegator.b(259, this.GUID, crh.dTO);
            bck2.dw("Darkfall");
            bck2.dx("call banuser(" + hip.bba + ", " + hip.bbb + ", " + gnw2.cC().getObjectSpaceGUID() + "," + fgk2.gbP[0].gP + "," + gnw2.hwj + ", " + this.ah(gnw2.hwi) + ")");
            bck2.setContext(this.fFC);
            this.MessageDelegator.b((SFMiddlewareMessage)bck2);
            this.fFB.put(this.fFC, gnw2);
            ++this.fFC;
        }
        if (fgk2.gbP[0].hFC != null) {
            this.u(fgk2.gbP[0].NodeID, gnw2.hwi);
        }
        this.h(gnw2.cC(), "Kicked " + (gnw2.hwl ? "and banned '" : "'") + string + "'");
        bck2 = (jlr)this.MessageDelegator.b(278, gnw2.cC(), bvd.cUw);
        bck2.gP = fgk2.gbP[0].gP;
        bck2.M = fgk2.gbP[0].kT.getObjectSpaceGUID();
        bck2.jKd = "" + gnw2.cC();
        bck2.jKd = bck2.jKd + ": " + fgk2.gbP[0].rH;
        bck2.jKd = bck2.jKd + " [" + fgk2.gbP[0].gS + "]";
        bck2.bD = gnw2.hwi;
        bck2.a(SFMiddlewareLogMessage.LogEventType.Account);
        bck2.a(gnw2.hwl ? SFMiddlewareLogMessage.LogEventSubType.Account_Ban : SFMiddlewareLogMessage.LogEventSubType.Account_Kick);
        this.MessageDelegator.b((SFMiddlewareMessage)bck2);
        this.fFD.remove(gnw2.cV);
    }

    private void l(ekn ekn2) {
        gnw gnw2 = (gnw)this.fFA.remove(ekn2.getContext());
        if (gnw2 != null) {
            this.a(ekn2, gnw2);
            return;
        }
        gnw2 = (gnw)this.fFB.remove(ekn2.getContext());
        if (gnw2 != null) {
            this.b(ekn2, gnw2);
            return;
        }
        dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleQueryResultMessage() There is no pending request for ID " + ekn2.getContext()));
        assert (false);
    }

    private void a(ekn ekn2, gnw gnw2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            assert (false);
            return;
        }
        String string = gnw2.cV;
        String string2 = gnw2.hwi;
        String[] stringArray = string2.split(" ");
        if (stringArray.length != 2) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleQueryResultMessage() Changing player name failed.Invalid NewPlayerName");
            assert (false);
            return;
        }
        String string3 = string.toLowerCase().trim();
        hkr hkr2 = (hkr)this.fEY.get(string3);
        if (hkr2 == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleQueryResultMessage() Changing player name failed.There is no player with name : " + string3));
            assert (false);
            return;
        }
        SFGUID sFGUID = bvd.jH((int)hkr2.inO);
        if (!this.fFz.remove(sFGUID)) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleQueryResultMessage() There is no pending request for player : " + sFGUID + " with name :" + string3));
            assert (false);
            return;
        }
        if (!this.fFy.remove(string2.toLowerCase())) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleQueryResultMessage() There is no reserved name : " + string2.toLowerCase()));
            assert (false);
            return;
        }
        if (hsy2.getErrorCode() == 0) {
            hkr hkr3 = (hkr)this.fEX.get(sFGUID.getObjectSpaceGUID());
            if (hkr3 == null) {
                dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleQueryResultMessage() There is no client info for PSOGUID : " + sFGUID));
                assert (false);
                return;
            }
            hkr3.rH = string2;
            this.fEY.remove(string3);
            this.fEY.put(string2.toLowerCase(), hkr3);
            gnw2.hD(sFGUID);
            this.MessageDelegator.w((SFMessageBase)gnw2);
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), gnw2.cC());
            heu2.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            heu2.aKO = new hbe[]{new fsj("Player name changed from '" + gnw2.cV + "' to '" + gnw2.hwi + "'")};
            this.MessageDelegator.d((SFMessageBase)heu2);
        } else {
            heu heu3 = (heu)this.MessageDelegator.a(2305, this.getGUID(), gnw2.cC());
            heu3.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            heu3.aKO = new hbe[]{new fsj("Player name change failed due to database failure.'")};
            this.MessageDelegator.d((SFMessageBase)heu3);
        }
    }

    private void b(ekn ekn2, gnw gnw2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2.getErrorCode() != 0) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleQueryResultMessageForKickBan() : SQL result from db-function 'banuser' indicates an error ocurred! Error Code:" + hsy2.getErrorCode()));
            assert (false);
            this.g(gnw2.cC(), "Kicking " + (gnw2.hwl ? "and banning " : "") + "of player, '" + gnw2.cV + "', failed, due to database error!");
        }
    }

    private void g(SFGUID sFGUID, String string) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.d((SFMessageBase)heu2);
    }

    private void h(SFGUID sFGUID, String string) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{new lns(string)};
        this.MessageDelegator.d((SFMessageBase)heu2);
    }

    private void a(dib dib2) {
        int n = dib2.cC().getNodeID();
        String string = dib2.esh;
        String string2 = dib2.esi;
        SFCharacterCreatorUtility.SFNameCheckResult sFNameCheckResult = this.c(string, string2, n);
        gam gam2 = (gam)this.MessageDelegator.a(14344, this.GUID, dib2.cC());
        gam2.bxN = dib2.bxN;
        gam2.a(sFNameCheckResult);
        this.MessageDelegator.d((SFMessageBase)gam2);
    }

    private SFCharacterCreatorUtility.SFNameCheckResult c(String string, String string2, int n) {
        cyr cyr2 = (cyr)this.fFa.get(n);
        if (cyr2 == null) {
            return SFCharacterCreatorUtility.SFNameCheckResult.ServerError;
        }
        return ehz.a(string, string2, cyr2.rD(), this.fEY.keySet());
    }

    private void a(lde lde2) {
        if (!lde2.kVq) {
            if (lde2.NodeID < 0) {
                return;
            }
            this.u(lde2.NodeID, lde2.ml);
        }
    }

    private void a(dys dys2) {
        if (!dys2.eKL) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleBoardCharacterCreateResponseMessage() Board user creation FAILED for CharacterID [" + dys2.M + "] !"));
            assert (false);
        }
    }

    private void a(jdy jdy2) {
        evo evo2 = (evo)this.fFi.remove(jdy2.bu);
        if (evo2 == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handlePersistenceManagerNewCharacterResponseMessage(): Can't find SFMiddlewareCharacterCreateMessage for tag " + jdy2.bu));
            assert (false);
            return;
        }
        if (jdy2.ml != null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handlePersistenceManagerNewCharacterResponseMessage(): Error '" + jdy2.ml + "' creating character"));
            this.u(evo2.cC().getNodeID(), jdy2.ml);
            return;
        }
        akj akj2 = (akj)this.MessageDelegator.b(263, this.GUID, evo2.cC());
        akj2.m(jdy2.gQ);
        akj2.bq(bvd.jH((int)jdy2.M));
        this.MessageDelegator.b((SFMiddlewareMessage)akj2);
        int n = evo2.cC().getNodeID();
        cyr cyr2 = (cyr)this.fFa.get(n);
        if (cyr2 == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handlePersistenceManagerNewCharacterResponseMessage(): AccountInfo is null for NodeID [" + n + "]."));
            return;
        }
        cyr2.M = jdy2.M;
        assert (cyr2.gR != null);
        irz irz2 = (irz)this.MessageDelegator.a(21505, this.GUID, bvd.cWk);
        irz2.M = cyr2.M;
        irz2.gR = cyr2.gR;
        irz2.FirstName = jdy2.exw;
        irz2.LastName = jdy2.exx;
        irz2.Race = jdy2.kX;
        irz2.Gender = jdy2.exv;
        this.MessageDelegator.w((SFMessageBase)irz2);
        jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
        jlr2.gP = cyr2.gP;
        jlr2.M = cyr2.M;
        jlr2.a(SFMiddlewareLogMessage.LogEventType.CharacterCreation);
        jlr2.jKd = igs.Cq(jdy2.kX) + " " + igs.Cy(jdy2.exv);
        this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
    }

    private void a(dob dob2) {
        akj akj2 = (akj)this.MessageDelegator.b(263, this.GUID, dob2.arG());
        akj2.m(dob2.cD());
        akj2.bq(dob2.yc());
        this.MessageDelegator.b((SFMiddlewareMessage)akj2);
        int n = dob2.arG().getNodeID();
        cyr cyr2 = (cyr)this.fFa.get(n);
        if (cyr2 == null) {
            return;
        }
        cyr2.M = dob2.cD().getObjectSpaceGUID();
        assert (cyr2.gR != null);
        irz irz2 = (irz)this.MessageDelegator.a(21505, this.GUID, bvd.cWk);
        irz2.M = cyr2.M;
        irz2.gR = cyr2.gR;
        irz2.FirstName = dob2.exw;
        irz2.LastName = dob2.exx;
        irz2.Race = dob2.kX;
        irz2.Gender = dob2.exv;
        this.MessageDelegator.w((SFMessageBase)irz2);
        jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
        jlr2.gP = cyr2.gP;
        jlr2.M = cyr2.M;
        jlr2.a(SFMiddlewareLogMessage.LogEventType.CharacterCreation);
        jlr2.jKd = igs.Cq(dob2.kX) + " " + igs.Cy(dob2.exv);
        this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
    }

    private void a(khi khi2) {
        int n = khi2.cC().getNodeID();
        cyr cyr2 = (cyr)this.fFa.get(n);
        if (cyr2 == null) {
            this.u(n, "Invalid login state from server. ErrorCode: 101");
            return;
        }
        assert (khi2.IB() == cyr2.M) : "Invalid charID. FromMsg = " + khi2.IB() + ", AccountInfo.CharacterID = " + cyr2.M;
        cyr2.ehG = false;
        this.fFa.remove(n);
        lio lio2 = (lio)this.fFb.get(n);
        if (lio2 == null) {
            this.u(n, "Invalid login state from server. ErrorCode: 102");
            return;
        }
        cmq cmq2 = (cmq)this.MessageDelegator.b(258, this.GUID, null);
        cmq2.L(cyr2.gP);
        cmq2.gW(cyr2.M);
        cmq2.eA(true);
        cmq2.setNodeID(n);
        cmq2.s(cyr2.gS);
        cmq2.fp(cyr2.gR);
        cmq2.eB(cyr2.rD() == SFPlayerAccessLevelType.ADMIN);
        cmq2.lJ(this.b(cyr2.rD()));
        cmq2.lK(cyr2.dMR);
        this.a(cmq2);
        lio2 = (lio)this.fFb.remove(n);
        if (lio2 == null) {
            assert (false) : "ServerAssignedClient is null for ClientNodeID = " + n;
            return;
        }
    }

    private int b(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        switch (grd.cKo[sFPlayerAccessLevelType.ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return 0;
            }
            case 3: {
                return 1;
            }
            case 4: {
                return 2;
            }
            case 5: {
                return 3;
            }
            case 6: {
                return 4;
            }
            case 7: {
                return 5;
            }
            case 8: {
                return 6;
            }
            case 9: {
                return 7;
            }
            case 10: {
                return 8;
            }
            case 11: {
                return 9;
            }
            case 12: {
                return 10;
            }
            case 13: {
                return 11;
            }
            case 14: {
                return 12;
            }
            case 15: {
                return 13;
            }
            case 16: {
                return 14;
            }
            case 17: {
                return 15;
            }
        }
        assert (false);
        return -1;
    }

    private void u(int n, String string) {
        fjo fjo2 = (fjo)this.MessageDelegator.b(265, this.getGUID(), new SFGUID(n, 1800, 1));
        fjo2.ml = string;
        this.MessageDelegator.b((SFMiddlewareMessage)fjo2);
    }

    private void aJx() {
        if (this.fFp) {
            return;
        }
        this.fFp = true;
        for (SFNodeInfo sFNodeInfo : this.fER) {
            ejr ejr2 = (ejr)this.MessageDelegator.a(11090, this.GUID, sFNodeInfo.getLoginManagerGUID());
            this.MessageDelegator.d((SFMessageBase)ejr2);
        }
    }

    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 258: {
                this.a((cmq)sFMiddlewareMessage);
                break;
            }
            case 257: {
                this.a((koe)sFMiddlewareMessage);
                break;
            }
            case 262: {
                this.a((evo)sFMiddlewareMessage, false);
                break;
            }
            case 269: {
                this.a((gxb)sFMiddlewareMessage);
                break;
            }
            case 270: {
                this.a((dky)sFMiddlewareMessage);
                break;
            }
            case 260: {
                this.l((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(dky dky2) {
    }

    private void a(gxb gxb2) {
        int n = gxb2.M;
        int n2 = -1;
        if (n == 0) {
            lio lio2 = new lio(this, null);
            lio2.ano = gxb2.NodeID;
            if (gxb2.NodeID >= 1024) {
                int n3 = this.fFl.bNO();
                for (SFNodeInfo sFNodeInfo : this.fER) {
                    if (sFNodeInfo.getNodeID() != n3) continue;
                    lio2.iIX = sFNodeInfo;
                    break;
                }
            }
            if (lio2.iIX == null) {
                lio2.iIX = this.aJD();
            }
            lio2.brE = this.CurrentTime.TotalTime;
            this.fFb.put(gxb2.NodeID, lio2);
            n2 = lio2.iIX.getLoginManagerGUID().getNodeID();
        } else {
            hkr hkr2 = (hkr)this.fEX.get(n);
            if (hkr2 == null) {
                gxb2.hD(gxb2.cC());
                gxb2.l(this.getGUID());
                gxb2.lf = this.aJC().getNodeID();
                this.MessageDelegator.b((SFMiddlewareMessage)gxb2);
                return;
            }
            n2 = hkr2.cVV.getNodeID();
        }
        assert (n2 != -1) : "ServerNodeID not assigned!";
        gxb2.hD(gxb2.cC());
        gxb2.l(this.getGUID());
        gxb2.lf = n2;
        this.MessageDelegator.b((SFMiddlewareMessage)gxb2);
    }

    public void a(fyx fyx2) {
        evo evo2 = fyx2.gZE;
        int n = fyx2.gZF;
        if (n != 0) {
            this.u(evo2.cC().getNodeID(), "Character limit exceeded.");
            return;
        }
        this.a(evo2, true);
    }

    private void a(evo evo2, boolean bl) {
        if (evo2.aIS() == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleCharacterCreateMessage2() CharacterData is null.");
            return;
        }
        cyr cyr2 = (cyr)this.fFa.get(evo2.cC().getNodeID());
        if (cyr2 == null) {
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleCharacterCreateMessage2() AcountInfo Null for NodeID in GUID = " + evo2.cC()));
            this.u(evo2.cC().getNodeID(), "Invalid login state from server. ErrorCode: 104");
            return;
        }
        if (cyr2.ehG) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleCharacterCreateMessage2(): Double character create");
            this.u(cyr2.NodeID, "Invalid login state from server. ErrorCode: 103");
            return;
        }
        lio lio2 = (lio)this.fFb.get(cyr2.NodeID);
        if (lio2 == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleCharacterCreateMessage2(): No ServerAssignedClient for Client node " + cyr2.NodeID));
            this.u(cyr2.NodeID, "Invalid login state from server. ErrorCode: 102");
            return;
        }
        cyr2.ehG = true;
        cov cov2 = (cov)this.MessageDelegator.a(7183, this.getGUID(), bvd.i((SFGUID)bvd.cEh, (int)lio2.iIX.NodeID));
        cov2.bu = ++this.fFj;
        cov2.gP = cyr2.gP;
        cov2.O = cyr2.ehH;
        cov2.dSl = evo2.aIS();
        this.fFi.put(cov2.bu, evo2);
        this.MessageDelegator.d((SFMessageBase)cov2);
    }

    private int rO(int n) {
        int n2;
        lio lio2 = (lio)this.fFb.get(n);
        assert (lio2 != null);
        SFNodeInfo sFNodeInfo = lio2.iIX;
        if (sFNodeInfo == null) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("getNewCharacterID() : NodeInfo for ServerAssignedClient with NodeID [" + n + "] is null!"));
            return -1;
        }
        List list = sFNodeInfo.getFreeList();
        if (list.isEmpty()) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("getNewCharacterID() : FreeList for Node [" + sFNodeInfo + "] is empty! Selecting new GLServer Node!"));
            int n3 = this.fER.length;
            for (n2 = 0; n2 < n3; ++n2) {
                lio2.iIX = sFNodeInfo = this.fER[n2];
                list = sFNodeInfo.getFreeList();
                if (!list.isEmpty()) break;
            }
            if (list.isEmpty()) {
                dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"getNewCharacterID() : WE ARE IN SERIOUS TROUBLE. No GL Servers WITH FREE NODES! Cannot make more characters.");
                return -1;
            }
        }
        n2 = (Integer)list.remove(0);
        return n2;
    }

    private void a(koe koe2) {
        this.fEQ = koe2.cdn();
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = null;
        SFGUID sFGUID3 = null;
        ArrayList arrayList = kvs.cgy();
        for (int i = 0; i < this.fEQ.length; ++i) {
            if (!this.fEQ[i].getNodeType().equals("GameLogic")) continue;
            sFGUID = bvd.i((SFGUID)bvd.cWe, (int)this.fEQ[i].getNodeID());
            this.fEQ[i].setServerDataManagerGUID(sFGUID);
            sFGUID2 = bvd.i((SFGUID)bvd.cVV, (int)this.fEQ[i].getNodeID());
            this.fEQ[i].setLoginManagerGUID(sFGUID2);
            sFGUID3 = bvd.i((SFGUID)bvd.cZo, (int)this.fEQ[i].getNodeID());
            this.fEQ[i].setLevelManagerGUID(sFGUID3);
            arrayList.add(this.fEQ[i]);
        }
        this.fER = arrayList.toArray(new SFNodeInfo[arrayList.size()]);
        assert (this.fER != null && this.fER.length != 0) : "GameLogicServerNodes array is null or empty!";
        this.fET = new Random().nextInt(this.fER.length);
        this.aJy();
    }

    private void aJy() {
        gtu gtu2 = (gtu)this.MessageDelegator.a(11531, this.GUID, bvd.cUQ);
        gtu2.kP(hip.ieP);
        this.MessageDelegator.w((SFMessageBase)gtu2);
    }

    private void a(bec bec2) {
        if (bec2.fG == null) {
            kkl kkl2 = (kkl)this.MessageDelegator.a(18734, this.getGUID(), bec2.cC());
            kkl2.bu = bec2.bu;
            kkl2.fG = bec2.fG;
            kkl2.Position = null;
            this.MessageDelegator.d((SFMessageBase)kkl2);
            return;
        }
        grh grh2 = new grh(this, null);
        grh2.hBN = bec2;
        grh2.Position = null;
        int n = this.fFf++;
        grh2.hBO = this.fER.length;
        this.fFe.put(n, grh2);
        for (SFNodeInfo sFNodeInfo : this.fER) {
            bec bec3 = (bec)this.MessageDelegator.a(18733, this.getGUID(), bvd.i((SFGUID)bvd.cXs, (int)sFNodeInfo.NodeID));
            bec3.fG = bec2.fG;
            bec3.bu = n;
            this.MessageDelegator.d((SFMessageBase)bec3);
        }
    }

    private void a(ax ax2) {
        if (this.fER != null && this.fER.length > 0) {
            int n = this.fFI++;
            for (SFNodeInfo sFNodeInfo : this.fER) {
                SFGUID sFGUID = bvd.i((SFGUID)bvd.cXs, (int)sFNodeInfo.NodeID);
                ax ax3 = (ax)this.MessageDelegator.a(18737, this.getGUID(), sFGUID);
                ax3.bu = n;
                ax3.jse = true;
                this.MessageDelegator.d((SFMessageBase)ax3);
            }
            this.fFH.put(n, new hir((Object)this.fER.length, (Object)ax2, (Object)new dp(this)));
            return;
        }
        efm efm2 = (efm)this.MessageDelegator.a(18738, this.getGUID(), ax2.cC());
        this.MessageDelegator.a((SFMessageBase)ax2, (SFMessageBase)efm2);
        this.MessageDelegator.w((SFMessageBase)efm2);
    }

    private void a(efm efm2) {
        Object object;
        Object object2;
        int n = efm2.bu;
        hir hir2 = (hir)this.fFH.get(n);
        if (hir2 == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleCityListResponseMessage(): No entry for tag " + efm2.bu));
            assert (false);
            return;
        }
        dp dp2 = (dp)hir2.fGK;
        if (efm2.fiC != null) {
            object2 = efm2.fiB;
            object = efm2.csK;
            SFVector3[] sFVector3Array = efm2.cKs;
            SFGUID[] sFGUIDArray = efm2.fiC;
            float[] fArray = efm2.fiD;
            String[] stringArray = efm2.anE;
            SFGUID[] sFGUIDArray2 = efm2.boo;
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                int n2 = object2[i];
                String string = object[i];
                SFVector3 sFVector3 = sFVector3Array[i];
                SFGUID sFGUID = sFGUIDArray[i];
                float f = fArray[i];
                String string2 = stringArray[i];
                SFGUID sFGUID2 = sFGUIDArray2[i];
                dp2.fP.add(n2);
                dp2.fQ.add(string);
                dp2.fR.add(sFVector3);
                dp2.fS.add(sFGUID);
                dp2.fT.add(Float.valueOf(f));
                dp2.fU.add(string2);
                dp2.fV.add(sFGUID2);
            }
        }
        object2 = hir2.fGI;
        hir2.fGI = (Integer)hir2.fGI - 1;
        object = hir2.fGI;
        if ((Integer)hir2.fGI > 0) {
            return;
        }
        this.fFH.remove(n);
        object2 = new int[dp2.fP.size()];
        object = new float[dp2.fP.size()];
        for (int i = 0; i < dp2.fP.size(); ++i) {
            object2[i] = (Integer)dp2.fP.get(i);
            object[i] = (String)((Float)dp2.fT.get(i)).floatValue();
        }
        efm efm3 = (efm)this.MessageDelegator.a(18738, this.getGUID(), ((ax)hir2.fGJ).cC());
        this.MessageDelegator.a((SFMessageBase)hir2.fGJ, (SFMessageBase)efm3);
        efm3.fiB = object2;
        efm3.csK = dp2.fQ.toArray(new String[dp2.fQ.size()]);
        efm3.cKs = dp2.fR.toArray(new SFVector3[dp2.fR.size()]);
        efm3.fiC = dp2.fS.toArray(new SFGUID[dp2.fS.size()]);
        efm3.fiD = (float[])object;
        efm3.anE = dp2.fU.toArray(new String[dp2.fU.size()]);
        efm3.boo = dp2.fV.toArray(new SFGUID[dp2.fV.size()]);
        this.MessageDelegator.w((SFMessageBase)efm3);
    }

    private void a(grt grt2) {
        String string = grt2.K;
        if (string == null || string.trim().equals("")) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleClanNameCheckRequestMessage(): Clan name " + string + " FromGUID " + grt2.cC()));
            this.a(false, grt2.cC());
            return;
        }
        if (this.fER == null || this.fER.length == 0) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleClanNameCheckRequestMessage(): There is no gl nodes");
            this.a(false, grt2.cC());
            return;
        }
        for (SFNodeInfo sFNodeInfo : this.fER) {
            SFGUID sFGUID = bvd.i((SFGUID)bvd.cZd, (int)sFNodeInfo.NodeID);
            grt grt3 = (grt)this.MessageDelegator.a(13931, this.getGUID(), sFGUID);
            grt3.jse = true;
            grt3.K = string;
            grt3.bu = this.fFO;
            this.MessageDelegator.d((SFMessageBase)grt3);
        }
        this.fFN.put(this.fFO, new hir((Object)this.fER.length, (Object)grt2, (Object)Boolean.FALSE));
        ++this.fFO;
    }

    private void a(dlx dlx2) {
        int n = dlx2.bu;
        hir hir2 = (hir)this.fFN.get(n);
        if (hir2 == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleClanNameCheckResponseMessage(): There is no entry for tag " + n));
            assert (false);
            return;
        }
        if (dlx2.kO) {
            hir2.fGK = Boolean.TRUE;
        }
        Object object = hir2.fGI;
        hir2.fGI = (Integer)hir2.fGI - 1;
        Integer n2 = hir2.fGI;
        if ((Integer)hir2.fGI > 0) {
            return;
        }
        this.fFN.remove(n);
        this.a((boolean)((Boolean)hir2.fGK), ((grt)hir2.fGJ).cC());
    }

    private void a(boolean bl, SFGUID sFGUID) {
        dlx dlx2 = (dlx)this.MessageDelegator.a(13932, this.getGUID(), sFGUID);
        dlx2.kO = bl;
        this.MessageDelegator.w((SFMessageBase)dlx2);
    }

    private void a(kkl kkl2) {
        grh grh2 = (grh)this.fFe.get(kkl2.bu);
        if (grh2 == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleCityLocateResponseMessage(): No CityLocateState for tag " + kkl2.bu));
            return;
        }
        if (kkl2.Position != null) {
            grh2.Position = kkl2.Position;
        }
        --grh2.hBO;
        if (grh2.hBO > 0) {
            return;
        }
        this.fFe.remove(kkl2.bu);
        kkl kkl3 = (kkl)this.MessageDelegator.a(18734, this.getGUID(), grh2.hBN.cC());
        kkl3.bu = grh2.hBN.bu;
        kkl3.fG = grh2.hBN.fG;
        kkl3.Position = grh2.Position;
        this.MessageDelegator.d((SFMessageBase)kkl3);
    }

    private void a(amc amc2) {
        hkr hkr2 = (hkr)this.fEX.remove(amc2.kT.getObjectSpaceGUID());
        if (hkr2 == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleObjectInfoManagerUnregisterPlayerMessage(): Nothing registered for " + amc2.kT));
            return;
        }
        hkr hkr3 = (hkr)this.fEY.get(hkr2.rH.toLowerCase());
        if (hkr3 == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleObjectInfoManagerUnregisterPlayerMessage(): Nothing registered for " + hkr2.rH));
            return;
        }
        if (hkr3.inO == hkr2.inO) {
            this.fEY.remove(hkr2.rH.toLowerCase());
        } else {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)("handleObjectInfoManagerUnregisterPlayerMessage(): Ignoring CharNameToClientInfoMap, Map contains CharID " + ((hkr)this.fEY.get((Object)hkr2.rH.toLowerCase())).inO + " CI contains " + hkr2.inO));
        }
    }

    private void a(jwd jwd2) {
        hkr hkr2 = new hkr(this, null);
        hkr2.inO = jwd2.kT.getObjectSpaceGUID();
        hkr2.gS = jwd2.gS;
        hkr2.rH = jwd2.rH;
        hkr2.inP = false;
        hkr2.cVV = bvd.i((SFGUID)bvd.cVV, (int)jwd2.cC().getNodeID());
        assert (!this.fEX.containsKey(hkr2.inO));
        this.fEX.put(hkr2.inO, hkr2);
        this.fEY.put(hkr2.rH.toLowerCase(), hkr2);
    }

    private void b(jux jux2) {
        if (!jux2.fm) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleFortressSystemCreateResponseMessage(): Create failed");
            assert (false);
        }
    }

    private void a(drb drb2) {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleFortressSystemListRequestMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.fFF == null) {
            this.fFF = kvs.cgA();
        }
        this.fFF.add(drb2.cC());
        if (this.fFG == null) {
            this.fFE = this.fER.length;
            this.fFG = kvs.cgA();
            for (SFNodeInfo sFNodeInfo : this.fER) {
                SFGUID sFGUID = bvd.i((SFGUID)bvd.cWN, (int)sFNodeInfo.NodeID);
                drb drb3 = (drb)this.MessageDelegator.a(24849, this.GUID, sFGUID);
                this.MessageDelegator.d((SFMessageBase)drb3);
            }
        }
        if (this.fFE == 0) {
            this.aJz();
        }
    }

    private void a(bkj bkj2) {
        if (this.fFG == null || this.fFE == 0) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"handleFortressSystemListResponseMessage() : List Response Received Before List Requests Have been Sent!");
            assert (false);
            return;
        }
        --this.fFE;
        if (bkj2.aCu != null) {
            for (int i = 0; i < bkj2.aCu.length; ++i) {
                this.fFG.add(new gms((Object)bkj2.aCu[i], (Object)bkj2.csK[i]));
            }
        }
        if (this.fFE == 0) {
            this.aJz();
        }
    }

    private void aJz() {
        if (this.MessageDelegator == null) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"sendFortressSystemListResponseMessage() : MessageDelegator is null!");
            assert (false);
            return;
        }
        if (this.fFG == null || this.fFE > 0) {
            dkh.c((int)5, (String)"SFGamelogicDistributor", (String)"sendFortressSystemListResponseMessage() : List Response Sending Requested Before Fortress List Has Been Compiled!");
            assert (false);
            return;
        }
        if (this.fFF == null || this.fFF.isEmpty()) {
            return;
        }
        int n = 0;
        SFGUID[] sFGUIDArray = new SFGUID[this.fFG.size()];
        String[] stringArray = new String[this.fFG.size()];
        for (gms gms2 : this.fFG) {
            sFGUIDArray[n] = (SFGUID)gms2.fGI;
            stringArray[n++] = (String)gms2.fGJ;
        }
        for (gms gms2 : this.fFF) {
            bkj bkj2 = (bkj)this.MessageDelegator.a(24850, this.GUID, (SFGUID)gms2);
            bkj2.aCu = sFGUIDArray;
            bkj2.csK = stringArray;
            this.MessageDelegator.w((SFMessageBase)bkj2);
        }
        this.fFF.clear();
    }

    private void a(cwm cwm2) {
        if (cwm2.akV() == 1) {
            ++this.fEU;
            if (this.fEU == this.fES.length) {
                // empty if block
            }
        } else if (cwm2.akV() == 2) {
            // empty if block
        }
    }

    private void a(lh lh2) {
        lh lh3 = (lh)this.MessageDelegator.a(5639, lh2.alC(), lh2.cC());
        lh3.bu = lh2.bu;
        if (lh2.kT != null) {
            hkr hkr2 = (hkr)this.fEX.get(lh2.kT.getObjectSpaceGUID());
            lh3.kT = lh2.kT;
            if (hkr2 != null) {
                lh3.rH = hkr2.rH;
            }
        } else if (lh2.rH != null) {
            hkr hkr3 = (hkr)this.fEY.get(lh2.rH.trim().toLowerCase());
            lh3.rH = lh2.rH;
            if (hkr3 != null) {
                lh3.kT = bvd.T((int)hkr3.cVV.getNodeID(), (int)hkr3.inO);
            }
        } else {
            return;
        }
        this.MessageDelegator.d((SFMessageBase)lh3);
    }

    private void a(qz qz2) {
        cyr cyr2;
        hkr hkr2;
        qz qz3 = (qz)this.MessageDelegator.a(5642, qz2.alC(), qz2.cC());
        qz3.bu = qz2.bu;
        qz3.kT = qz2.kT;
        qz3.rH = qz2.rH;
        qz3.NodeID = -1;
        if (qz2.kT != null) {
            cyr cyr3 = (cyr)this.fFc.get(qz2.kT.getObjectSpaceGUID());
            if (cyr3 != null) {
                qz3.NodeID = cyr3.NodeID;
            }
        } else if (qz2.rH != null && (hkr2 = (hkr)this.fEY.get(qz2.rH.trim().toLowerCase())) != null && (cyr2 = (cyr)this.fFc.get(hkr2.inO)) != null) {
            qz3.NodeID = cyr2.NodeID;
        }
        this.MessageDelegator.d((SFMessageBase)qz3);
    }

    private void a(gtu gtu2) {
        this.fES = gtu2.bjv();
        if (this.fES == null || this.fES.length == 0) {
            return;
        }
        SFGUID sFGUID = null;
        for (int i = 0; i < this.fES.length; ++i) {
            sFGUID = this.aJB();
            this.i(sFGUID, this.fES[i]);
        }
    }

    private String aJA() {
        char[] cArray = new char[32];
        for (int i = 0; i < 32; ++i) {
            cArray[i] = fEO[this.cmN.nextInt(36)];
        }
        return new String(cArray);
    }

    private void a(cmq cmq2) {
        cyr cyr2 = this.b(cmq2);
        if (cmq2.cB() == 0 && cmq2.cF().equals("AI")) {
            if (cmq2.ahi()) {
                this.b(cyr2);
                return;
            }
            this.c(cyr2);
            return;
        }
        if (cmq2.ahi()) {
            this.d(cyr2);
            return;
        }
        this.e(cyr2);
    }

    private void b(cyr cyr2) {
        lio lio2 = (lio)this.fFb.remove(cyr2.NodeID);
        if (lio2 == null) {
            String string = "NodeID = " + cyr2.NodeID;
            assert (false) : string;
            return;
        }
        if (lio2.ano != cyr2.NodeID) {
            String string = "sas.ClientNodeID = " + lio2.ano + ", Message.getNodeID() = " + cyr2.NodeID;
            assert (false) : string;
            return;
        }
        hkr hkr2 = new hkr(this, null);
        hkr2.inO = 0;
        hkr2.cVV = lio2.iIX.getLoginManagerGUID();
        hkr2.rH = "AI";
        this.fEW.put(lio2.ano, hkr2);
        ljo ljo2 = (ljo)this.MessageDelegator.a(11059, this.GUID, lio2.iIX.getLoginManagerGUID());
        ljo2.dMP = true;
        ljo2.llP = cyr2;
        this.MessageDelegator.w((SFMessageBase)ljo2);
        ljo ljo3 = (ljo)this.MessageDelegator.a(11059, this.GUID, bvd.cXA);
        ljo3.dMP = true;
        ljo3.llP = cyr2;
        this.MessageDelegator.w((SFMessageBase)ljo3);
    }

    private void c(cyr cyr2) {
        hkr hkr2 = (hkr)this.fEW.remove(cyr2.NodeID);
        if (hkr2 == null) {
            String string = "AI not found for NodeID = " + cyr2.NodeID;
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleAIConnectionChanged() : " + string));
            assert (false) : string;
            return;
        }
        ljo ljo2 = (ljo)this.MessageDelegator.a(11059, this.GUID, hkr2.cVV);
        ljo2.dMP = false;
        ljo2.llP = cyr2;
        this.MessageDelegator.w((SFMessageBase)ljo2);
        ljo ljo3 = (ljo)this.MessageDelegator.a(11059, this.GUID, bvd.cXA);
        ljo3.dMP = false;
        ljo3.llP = cyr2;
        this.MessageDelegator.w((SFMessageBase)ljo3);
    }

    private void d(cyr cyr2) {
        String string;
        int n = cyr2.M;
        if (this.fEZ.containsKey(cyr2.gP)) {
            fjo fjo2 = (fjo)this.MessageDelegator.b(265, this.getGUID(), new SFGUID(cyr2.NodeID, 1800, 1));
            fjo2.M = n;
            fjo2.ml = "Account is already connected.";
            this.MessageDelegator.b((SFMiddlewareMessage)fjo2);
            cyr cyr3 = (cyr)this.fEZ.get(cyr2.gP);
            if (cyr3 == null) {
                dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientConnect() : Bad Shit. Eh. ConnectedAccounts.containsKey == true for AccountID = " + cyr2.gP + ", but Value is null. Removing the Key"));
                this.fEZ.remove(cyr2.gP);
                return;
            }
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientConnect() : AcountID [" + cyr2.gP + "] already connected. Connecting CharID [" + n + "]. AlreadyConnected CharID [" + cyr3.M + "]. Sent disconnect request to " + fjo2.alC()));
            return;
        }
        if (n == 0) {
            this.fFa.put(cyr2.NodeID, cyr2);
            return;
        }
        Integer n2 = n;
        hkr hkr2 = (hkr)this.fEX.get(n2);
        if (hkr2 == null) {
            String string2 = "ClientInfo is null for CharacterID = " + n + ". AccountID [" + cyr2.gP + "]. Probably using a non-existant CharID to Connect. Trying to disconnect client. ";
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientConnect() : " + string2));
            string2 = (fjo)this.MessageDelegator.b(265, this.getGUID(), new SFGUID(cyr2.NodeID, 1800, 1));
            ((fjo)string2).M = n;
            ((fjo)string2).ml = "Character does not exist on server.";
            this.MessageDelegator.b((SFMiddlewareMessage)string2);
            return;
        }
        if (hkr2.inP) {
            String string3 = "Character with CharacterID = " + n2 + " is already connected. AccountID [" + cyr2.gP + "]. Trying to disconnect client.";
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientConnect() : " + string3));
            string3 = (fjo)this.MessageDelegator.b(265, this.getGUID(), new SFGUID(cyr2.NodeID, 1800, 1));
            ((fjo)string3).M = n;
            ((fjo)string3).ml = "Character is already connected.";
            this.MessageDelegator.b((SFMiddlewareMessage)string3);
            return;
        }
        this.fEZ.put(cyr2.gP, cyr2);
        this.fFc.put(n2, cyr2);
        hkr2.inP = true;
        hkr2.gS = cyr2.gS;
        this.a(true, n2);
        cyr2.OO = string = this.aJA();
        ljo ljo2 = (ljo)this.MessageDelegator.a(11059, this.GUID, hkr2.cVV);
        ljo2.dMP = true;
        ljo2.llP = cyr2;
        this.MessageDelegator.d((SFMessageBase)ljo2);
        fyh fyh2 = (fyh)this.MessageDelegator.a(11053, this.GUID, bvd.cZp);
        fyh2.kT = bvd.T((int)hkr2.cVV.getNodeID(), (int)hkr2.inO);
        fyh2.OO = string;
        this.MessageDelegator.d((SFMessageBase)fyh2);
        jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
        jlr2.gP = cyr2.gP;
        jlr2.M = cyr2.M;
        jlr2.a(SFMiddlewareLogMessage.LogEventType.Connect);
        jlr2.a(SFMiddlewareLogMessage.LogEventSubType.Connect_Connect);
        this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
    }

    private void e(cyr cyr2) {
        Integer n = cyr2.M;
        this.fFb.remove(cyr2.NodeID);
        this.fFa.remove(cyr2.NodeID);
        cyr cyr3 = (cyr)this.fEZ.get(cyr2.gP);
        if (cyr3 != null && cyr2.NodeID != cyr3.NodeID) {
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientDisconnect() : Not doing the disconnect procedure. Disconnecting from a different NodeID than the connected account. Double Logging, or delayed disconnect. AccountID [" + cyr2.gP + "] , CharID = " + n));
            return;
        }
        if (cyr2.M == 0) {
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientDisconnect() AccountID [" + cyr2.gP + "] disconnected while creating new char. ( CharID=0 )."));
            if (this.fEZ.remove(cyr2.gP) == null) {
                dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientDisconnect() AccountID [" + cyr2.gP + "] not in ConnectedAccounts map because New Character [CharID=0]."));
            } else {
                dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientDisconnect() AccountID [" + cyr2.gP + "] already in ConnectedAccounts map. Hanging connection or trying to double-login."));
            }
            return;
        }
        cyr3 = (hkr)this.fEX.get(n);
        if (cyr3 == null) {
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientDisconnect() : Cannot disconnect CharacterID [" + n + "], with Account ID [" + cyr2.gP + "], and name [" + cyr2.gS + "]. ClientInfo not found in PSOLocationMap!"));
            return;
        }
        if (!cyr3.inP) {
            if (this.fEZ.containsKey(cyr2.gP)) {
                dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientDisconnect() : Cannot disconnect CharacterID [" + n + "], with Account ID [" + cyr2.gP + "], and name [" + cyr2.gS + "]. Character was already disconnect. Account is Logged in. Something is fucked. Multiple logins?"));
            } else {
                dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientDisconnect() : Cannot disconnect CharacterID [" + n + "], with Account ID [" + cyr2.gP + "], and name [" + cyr2.gS + "]. Character was already disconnect. Account not logged in. Prolly an incomplete/timed out login?"));
            }
            return;
        }
        if (this.fEZ.remove(cyr2.gP) == null) {
            dkh.c((int)4, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleClientDisconnect() AccoundID [" + cyr2.gP + "] not in ConnectedAccounts map."));
        }
        cyr3.inP = false;
        ljo ljo2 = (ljo)this.MessageDelegator.a(11059, this.GUID, cyr3.cVV);
        ljo2.dMP = false;
        ljo2.llP = cyr2;
        this.MessageDelegator.w((SFMessageBase)ljo2);
        jhn jhn2 = (jhn)this.MessageDelegator.a(11054, this.GUID, bvd.cZp);
        jhn2.kT = bvd.T((int)cyr3.cVV.getNodeID(), (int)cyr3.inO);
        this.MessageDelegator.d((SFMessageBase)jhn2);
        gfr gfr2 = (gfr)this.MessageDelegator.a(21507, this.getGUID(), bvd.cWk);
        gfr2.M = cyr3.inO;
        this.MessageDelegator.d((SFMessageBase)gfr2);
        cyr cyr4 = (cyr)this.fFc.remove(n);
        this.a(false, n);
        if (cyr4 == null) {
            // empty if block
        }
        jlr jlr2 = (jlr)this.MessageDelegator.b(278, this.getGUID(), bvd.cUw);
        jlr2.gP = cyr2.gP;
        jlr2.M = cyr2.M;
        jlr2.a(SFMiddlewareLogMessage.LogEventType.Connect);
        jlr2.a(SFMiddlewareLogMessage.LogEventSubType.Connect_Disconnect);
        this.MessageDelegator.b((SFMiddlewareMessage)jlr2);
    }

    private cyr b(cmq cmq2) {
        SFPlayerAccessLevelType sFPlayerAccessLevelType = null;
        if (cmq2.isAdmin()) {
            sFPlayerAccessLevelType = SFPlayerAccessLevelType.ADMIN;
        } else {
            switch (cmq2.ahk()) {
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
                    assert (false) : "Wrong accessLevel number = " + cmq2.ahk();
                    break;
                }
            }
        }
        assert (sFPlayerAccessLevelType != null) : "AccessLevel is null for GMLevel = " + cmq2.ahk();
        cyr cyr2 = new cyr(sFPlayerAccessLevelType);
        cyr2.NodeID = cmq2.getNodeID();
        cyr2.gP = cmq2.cB();
        cyr2.M = cmq2.IB();
        cyr2.gS = cmq2.cF();
        cyr2.gR = cmq2.ahj();
        cyr2.dMR = cmq2.ahl();
        return cyr2;
    }

    private SFGUID aJB() {
        return this.aJD().getServerDataManagerGUID();
    }

    public SFNodeInfo rP(int n) {
        int n2 = bvd.jE((int)n);
        assert (n2 != -1);
        for (SFNodeInfo sFNodeInfo : this.fER) {
            if (sFNodeInfo.getNodeID() != n2) continue;
            return sFNodeInfo;
        }
        assert (false) : "CharacterID [" + n + "] should be on ServerNodeID [" + n2 + "], but this Node does not exist in current server setup!";
        return this.aJD();
    }

    private SFGUID aJC() {
        return this.aJD().getLoginManagerGUID();
    }

    public SFNodeInfo aJD() {
        SFNodeInfo sFNodeInfo = this.fER[this.fET];
        ++this.fET;
        if (this.fET == this.fER.length) {
            this.fET = 0;
        }
        return sFNodeInfo;
    }

    private void i(SFGUID sFGUID, String string) {
        fvl fvl2 = (fvl)this.MessageDelegator.a(22274, this.GUID, sFGUID);
        fvl2.Filename = string;
        this.MessageDelegator.d((SFMessageBase)fvl2);
    }

    private void aJE() {
        this.aJF();
        this.aJJ();
        this.aJK();
        this.aJL();
        this.aJM();
        this.aJI();
        this.aJG();
        this.aJH();
    }

    private void aJF() {
        fzs fzs2 = (fzs)krb.iYS.get(hip.idZ);
        if (fzs2 == null) {
            assert (false);
            return;
        }
        if (fzs2.aZM() == null) {
            return;
        }
        List list = fzs2.aZL();
        if (list == null) {
            assert (false);
            return;
        }
        for (kic kic2 : list) {
            if (kic2 == null) continue;
            kkc kkc2 = (kkc)this.MessageDelegator.eh(16);
            kkc2.fG(kic2.cbi());
            kkc2.i(this.GUID);
            kkc2.aH(true);
            this.MessageDelegator.a((egv)kkc2);
        }
    }

    public void aj(List list) {
        ArrayList arrayList = kvs.cgy();
        for (fdy fdy2 : list) {
            arrayList.add(fdy2.fXY);
        }
        this.b(arrayList, true);
    }

    public void b(List list, boolean bl) {
        jkb jkb2 = new jkb();
        List list2 = jkb2.nj();
        if (list == null || list.isEmpty()) {
            for (String string : list2) {
                SFGUID sFGUID = this.aJB();
                dup dup2 = (dup)this.MessageDelegator.a(22278, this.GUID, sFGUID);
                dup2.aHa = string;
                this.MessageDelegator.w((SFMessageBase)dup2);
            }
            return;
        }
        ArrayList arrayList = kvs.cgy();
        for (alr alr2 : list) {
            arrayList.add(alr2.pe());
        }
        aie aie2 = new aie();
        int n = 0;
        for (String string : list2) {
            alr alr3 = aie2.cd(string);
            if (alr3 == null) {
                assert (false);
                continue;
            }
            String string2 = alr3.pe();
            if (arrayList.contains(string2)) {
                this.b((alr)list.get(arrayList.indexOf(string2)), alr3);
                ++n;
                continue;
            }
            if (!bl) continue;
            SFGUID sFGUID = this.aJB();
            dup dup3 = (dup)this.MessageDelegator.a(22278, this.GUID, sFGUID);
            dup3.aHa = string;
            this.MessageDelegator.w((SFMessageBase)dup3);
        }
    }

    private void b(alr alr2, alr alr3) {
        int n;
        int n2;
        ArrayList arrayList;
        DfCityTerrain.align(alr2, alr3);
        if (alr3 == null) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"checkCityForUpdates() : CityFromFile is null!");
            assert (false);
            return;
        }
        if (alr2 == null) {
            dkh.c((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)"checkCityForUpdates() : CityFromPersistence is null!");
            assert (false);
            return;
        }
        int n3 = 0;
        boolean bl = false;
        List list = alr2.zk();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            arrayList = (gfh)iterator.next();
            boolean bl2 = false;
            for (gfh gfh2 : alr3.zk()) {
                if (arrayList.bdb() == null) {
                    if (!gfh2.bcM().equals(arrayList.bcM()) || !gfh2.getPosition().equalsEpsilon(arrayList.getPosition()) || !gfh2.getRotation().bPb().equalsEpsilon(arrayList.getRotation().bPb())) continue;
                    arrayList.hP(gfh2.bdb());
                    bl2 = true;
                    break;
                }
                if (!arrayList.bdb().equals((Object)gfh2.bdb())) continue;
                arrayList.setPosition(gfh2.getPosition());
                arrayList.setRotation(gfh2.getRotation());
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
        arrayList = kvs.cgy();
        for (gfh gfh3 : alr3.zk()) {
            boolean bl3 = false;
            for (gfh gfh4 : alr2.zk()) {
                if (gfh4.bdb() == null) {
                    if (!gfh3.bcM().equals(gfh4.bcM()) || !gfh3.getPosition().equalsEpsilon(gfh4.getPosition()) || !gfh3.getRotation().bPb().equalsEpsilon(gfh4.getRotation().bPb())) continue;
                    bl3 = true;
                    break;
                }
                if (!gfh4.bdb().equals((Object)gfh3.bdb())) continue;
                bl3 = true;
                break;
            }
            if (bl3) continue;
            gfh3.bcH();
            arrayList.add(gfh3);
        }
        if (!arrayList.isEmpty()) {
            list.addAll(arrayList);
            bl = true;
        }
        if (bl) {
            alr2.v(list);
        }
        if ((n2 = alr3.zk().size()) != (n = alr2.zk().size()) || n2 != n3 || n != n3) {
            // empty if block
        }
    }

    public void aJG() {
    }

    public void aJH() {
        te te2 = new te();
        List list = te2.nj();
        for (String string : list) {
            SFGUID sFGUID = this.aJB();
            fed fed2 = (fed)this.MessageDelegator.a(22281, this.getGUID(), sFGUID);
            fed2.eHW = string;
            this.MessageDelegator.w((SFMessageBase)fed2);
        }
    }

    public void aJI() {
    }

    private void aJJ() {
        Map map2 = krb.kHT;
        if (map2.isEmpty()) {
            return;
        }
        fzs fzs2 = (fzs)krb.iYS.get(hip.idZ);
        assert (fzs2 != null);
        List list = fzs2.aZL();
        for (kic kic2 : list) {
            List list2 = (List)map2.get(kic2.cbj());
            if (list2 == null) continue;
            for (ckm ckm2 : list2) {
                assert (ckm2 instanceof git) : "Object =" + ckm2.getClass().getSimpleName();
                SFGUID sFGUID = this.aJB();
                edu edu2 = (edu)this.MessageDelegator.a(22273, this.GUID, sFGUID);
                edu2.Filename = ((git)ckm2).bi();
                edu2.Position = ((git)ckm2).getPosition();
                edu2.Rotation = ((git)ckm2).getRotation();
                this.MessageDelegator.w((SFMessageBase)edu2);
            }
        }
    }

    private void aJK() {
        Map map2 = krb.kHU;
        if (map2.isEmpty()) {
            return;
        }
        fzs fzs2 = (fzs)krb.iYS.get(hip.idZ);
        assert (fzs2 != null);
        for (List list : map2.values()) {
            if (list == null) continue;
            for (ckm ckm2 : list) {
                assert (ckm2 instanceof dzy);
                dzy dzy2 = (dzy)ckm2;
                SFGUID sFGUID = this.aJB();
                bzz bzz2 = (bzz)this.MessageDelegator.a(22275, this.GUID, sFGUID);
                bzz2.Filename = dzy2.getResourceName();
                bzz2.Name = dzy2.getName();
                bzz2.Position = dzy2.getPosition();
                bzz2.Rotation = dzy2.getRotation();
                this.MessageDelegator.w((SFMessageBase)bzz2);
            }
        }
    }

    private void aJL() {
        Map map2 = krb.kHV;
        if (map2.isEmpty()) {
            return;
        }
        fzs fzs2 = (fzs)krb.iYS.get(hip.idZ);
        assert (fzs2 != null);
        List list = fzs2.aZL();
        for (kic kic2 : list) {
            List list2 = (List)map2.get(kic2.cbj());
            if (list2 == null) continue;
            for (ckm ckm2 : list2) {
                assert (ckm2 instanceof bgt);
                bgt bgt2 = (bgt)ckm2;
                SFGUID sFGUID = this.aJB();
                jfo jfo2 = (jfo)this.MessageDelegator.a(22276, this.GUID, sFGUID);
                jfo2.Filename = bgt2.getResourceName();
                jfo2.Position = bgt2.getPosition();
                jfo2.Rotation = bgt2.getRotation();
                this.MessageDelegator.w((SFMessageBase)jfo2);
            }
        }
    }

    private void aJM() {
        Map map2 = krb.kHW;
        if (map2.isEmpty()) {
            return;
        }
        fzs fzs2 = (fzs)krb.iYS.get(hip.idZ);
        assert (fzs2 != null);
        List list = fzs2.aZL();
        for (kic kic2 : list) {
            List list2 = (List)map2.get(kic2.cbj());
            if (list2 == null) continue;
            for (ckm ckm2 : list2) {
                assert (ckm2 instanceof kjx);
                kjx kjx2 = (kjx)ckm2;
                SFGUID sFGUID = this.aJB();
                bz bz2 = (bz)this.MessageDelegator.a(22277, this.GUID, sFGUID);
                bz2.ResourceName = kjx2.ResourceName;
                bz2.Position = kjx2.Position;
                bz2.Rotation = kjx2.Rotation;
                bz2.da = kjx2.da;
                bz2.db = kjx2.db;
                bz2.dc = kjx2.dc;
                bz2.DisplayName = kjx2.DisplayName;
                this.MessageDelegator.w((SFMessageBase)bz2);
            }
        }
    }

    private void a(hnq hnq2) {
        gzc gzc2 = (gzc)this.MessageDelegator.a(11101, this.getGUID(), hnq2.cC());
        this.MessageDelegator.a((SFMessageBase)hnq2, (SFMessageBase)gzc2);
        gzc2.hOP = this.fEQ;
        this.MessageDelegator.w((SFMessageBase)gzc2);
    }

    public SFNodeInfo[] aJN() {
        return this.fER;
    }

    public SFNodeInfo[] getNodeInfoObjects() {
        return this.fEQ;
    }

    protected void errorExit(String string) {
        cze.ams().errorExit(string);
    }

    private void a(tz tz2) {
        if (this.fER != null && this.fER.length > 0) {
            for (SFNodeInfo sFNodeInfo : this.fER) {
                SFGUID sFGUID = bvd.i((SFGUID)bvd.cZd, (int)sFNodeInfo.NodeID);
                tz tz3 = (tz)this.MessageDelegator.a(13935, this.GUID, sFGUID);
                tz3.j(this.fFK);
                this.MessageDelegator.d((SFMessageBase)tz3);
            }
            Set bhr2 = kvs.cgA();
            this.fFJ.put(this.fFK++, new hir((Object)this.fER.length, (Object)tz2, (Object)bhr2));
        } else {
            bhr bhr2 = (bhr)this.MessageDelegator.a(13936, this.GUID, tz2.cC());
            bhr2.j(tz2.ac());
            this.MessageDelegator.w((SFMessageBase)bhr2);
        }
    }

    private void a(bhr bhr2) {
        SFGUID[] sFGUIDArray = (SFGUID[])this.fFJ.get(bhr2.ac());
        if (sFGUIDArray != null) {
            SFGUID[] sFGUIDArray2 = bhr2.Mo();
            String[] stringArray = bhr2.getNames();
            if (sFGUIDArray2 != null) {
                for (int i = 0; i < sFGUIDArray2.length; ++i) {
                    ((Set)sFGUIDArray.fGK).add(new gms((Object)sFGUIDArray2[i], (Object)stringArray[i]));
                }
            }
            SFGUID[] sFGUIDArray3 = sFGUIDArray;
            sFGUIDArray3.fGI = (Integer)sFGUIDArray3.fGI - 1;
            if ((Integer)sFGUIDArray.fGI == 0) {
                this.fFJ.remove(bhr2.ac());
                sFGUIDArray3 = new SFGUID[((Set)sFGUIDArray.fGK).size()];
                String[] stringArray2 = new String[((Set)sFGUIDArray.fGK).size()];
                int n = 0;
                for (gms gms2 : (Set)sFGUIDArray.fGK) {
                    sFGUIDArray3[n] = (SFGUID)gms2.fGI;
                    stringArray2[n] = (String)gms2.fGJ;
                    ++n;
                }
                bhr bhr3 = (bhr)this.MessageDelegator.a(13936, this.GUID, ((tz)sFGUIDArray.fGJ).cC());
                bhr3.j(((tz)sFGUIDArray.fGJ).ac());
                bhr3.c(sFGUIDArray3);
                bhr3.i(stringArray2);
                this.MessageDelegator.w((SFMessageBase)bhr3);
            }
            return;
        }
    }
}

