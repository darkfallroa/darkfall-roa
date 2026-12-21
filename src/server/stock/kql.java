// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kql
extends esw {
    private static final int kHd = 0;
    private static final int kHe = 1;
    private static final int kHf = 0;
    private static final int uY = 1;
    private final jis gT;
    private boolean kHg = false;
    private static final boolean kHh = false;
    private SFGUID dt = null;
    private Map kHi = kvs.cgz();
    private Map kHj = kvs.cgz();
    private static final int kHk = 5000;
    private hcv kHl = null;
    private static final int exO = 1;
    private int kHm = 2;
    private Map kHn = kvs.cgz();

    public kql(jis jis2) {
        this.gT = jis2;
    }

    public void a(duc duc2) {
        if (this.kHj.isEmpty()) {
            return;
        }
        assert (this.gT.bQR() != null);
        if (!this.kHj.isEmpty()) {
            this.nZ(false);
        }
        for (cmr cmr2 : this.kHj.values()) {
            int n2 = (int)((float)cmr2.eo() * cmr2.ahu());
            if (n2 <= 0) continue;
            ft[] ftArray = new ft[]{new ft()};
            ftArray[0].ResourceType = cmr2.br();
            ftArray[0].jW = n2;
            duc2.c(ftArray);
        }
        this.kHj.clear();
    }

    public void cex() {
        if (this.kHj.isEmpty()) {
            return;
        }
        assert (this.gT.bQR() != null);
        if (!this.kHj.isEmpty()) {
            this.nZ(false);
        }
        if (this.kHg) {
            return;
        }
        for (cmr cmr2 : this.kHj.values()) {
            int n2 = (int)((float)cmr2.eo() * cmr2.ahx());
            if (n2 <= 0) continue;
            ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), this.gT.getGUID());
            int[] nArray = new int[1];
            int[] nArray2 = new int[1];
            nArray[0] = cmr2.br();
            nArray2[0] = n2;
            ceu2.ResourceTypes = nArray;
            ceu2.aMt = nArray2;
            this.gT.receiveMessage(ceu2);
        }
        this.kHj.clear();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25606: {
                this.a((hwi)sFMessageBase);
                break;
            }
            case 25614: {
                this.a((dzn)sFMessageBase);
                break;
            }
            case 25605: {
                this.a((hcv)sFMessageBase);
                break;
            }
            case 25608: {
                this.a((anv)sFMessageBase);
                break;
            }
            case 25611: {
                this.a((aop)sFMessageBase);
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
            case 18180: {
                this.b((hzt)sFMessageBase);
                break;
            }
            case 25613: {
                this.a((dne)sFMessageBase);
                break;
            }
            case 22788: {
                this.a((fnn)sFMessageBase);
                break;
            }
            case 7994: {
                this.b((bpj)sFMessageBase);
                break;
            }
            case 7956: {
                this.a((lmd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hwi hwi2) {
        if (this.kHg) {
            return;
        }
        if (hwi2.ewQ == null) {
            return;
        }
        if (hsj.bvJ().isDescendant(hwi2.ResourceType, lft.lgU)) {
            this.b(hwi2);
        } else if (hsj.bvJ().isDescendant(hwi2.ResourceType, lft.lgV)) {
            this.c(hwi2);
        } else assert (false);
    }

    private void a(dzn dzn2) {
        hna hna2 = (hna)this.MessageDelegator.a(25615, this.getGUID(), dzn2.cC());
        this.MessageDelegator.a(dzn2, hna2);
        if (this.kHn.isEmpty()) {
            this.MessageDelegator.w(hna2);
            return;
        }
        int[] nArray = new int[this.kHn.size()];
        int[] nArray2 = new int[this.kHn.size()];
        int n2 = 0;
        for (Map.Entry entry : this.kHn.entrySet()) {
            nArray[n2] = (Integer)entry.getKey();
            nArray2[n2] = ((lth)entry.getValue()).intValue();
            ++n2;
        }
        hna2.ipW = nArray;
        hna2.ipX = nArray2;
        this.MessageDelegator.w(hna2);
    }

    public boolean cey() {
        return !this.kHj.isEmpty();
    }

    private void b(hwi hwi2) {
        if (!this.kHj.isEmpty()) {
            int n2 = 0;
            for (cmr cmr2 : this.kHj.values()) {
                n2 += cmr2.eo();
            }
            if (n2 >= 5000) {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_MAX_DELIVERY_REACHED);
                return;
            }
        }
        gtr gtr2 = (gtr)this.MessageDelegator.a(25604, this.getGUID(), hwi2.ewQ);
        gtr2.mD = this.gT.getGUID();
        this.MessageDelegator.w(gtr2);
        this.kHg = true;
    }

    private void c(hwi hwi2) {
        if (this.kHj.isEmpty()) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_YOU_DONT_HAVE_ANYTHING_TO_DELIVER);
            return;
        }
        ilb ilb2 = (ilb)this.MessageDelegator.a(25612, this.getGUID(), hwi2.ewQ);
        ilb2.mD = this.gT.getGUID();
        this.MessageDelegator.w(ilb2);
        this.kHg = true;
    }

    private void a(dne dne2) {
        assert (dne2.ewQ != null);
        assert (this.kHg);
        if (!this.kHj.containsKey(dne2.ewQ)) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_WRONG_ENDSTATION);
            this.kHg = false;
            return;
        }
        cmr cmr2 = (cmr)this.kHj.get(dne2.ewQ);
        assert (cmr2 != null);
        jed jed2 = (jed)this.MessageDelegator.a(25610, this.getGUID(), dne2.ewQ);
        jed2.mD = this.gT.getGUID();
        jed2.ResourceType = cmr2.br();
        jed2.jW = cmr2.eo();
        jed2.dNe = cmr2.aht();
        this.MessageDelegator.w(jed2);
    }

    private void a(aop aop2) {
        assert (this.kHg);
        this.kHg = false;
        assert (this.kHj.containsKey(aop2.cC()));
        switch (aop2.cW) {
            case 1: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_WRONG_ENDSTATION);
                return;
            }
            case 4: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_NOT_ACCEPTED);
                return;
            }
            case 3: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_TOO_LATE);
                this.mh(aop2.cC());
                return;
            }
            case 2: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_TOO_SOON);
                return;
            }
        }
        if (aop2.cW != 5) {
            assert (false);
            return;
        }
        cmr cmr2 = (cmr)this.kHj.get(aop2.cC());
        int n2 = this.mg(aop2.cC());
        assert (aop2.ResourceTypes != null);
        assert (aop2.aMt != null);
        assert (aop2.ResourceTypes.length > 0);
        assert (aop2.ResourceTypes.length == aop2.aMt.length);
        hbe hbe2 = ((hxb)hsj.bwQ().get(cmr2.ahv())).byB();
        fsj fsj2 = new fsj(ete.ru(n2));
        ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), this.gT.getGUID());
        int[] nArray = new int[1];
        int[] nArray2 = new int[1];
        nArray[0] = aop2.ResourceTypes[0];
        nArray2[0] = aop2.aMt[0];
        ceu2.aMt = nArray2;
        ceu2.ResourceTypes = nArray;
        ceu2.jse = true;
        this.gT.receiveMessage(ceu2);
        if (aop2.aMu) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_SUCCESSFUL_WITH_REWARD_AND_BONUS, fsj2, hbe2, new fsj(Integer.toString(aop2.aMt[0])), new fsj(lft.Jn(aop2.ResourceTypes[0])));
        } else {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_SUCCESSFUL_WITH_REWARD, fsj2, hbe2, new fsj(Integer.toString(aop2.aMt[0])), new fsj(lft.Jn(aop2.ResourceTypes[0])));
        }
        for (int i2 = 1; i2 < aop2.ResourceTypes.length; ++i2) {
            ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), this.gT.getGUID());
            nArray = new int[1];
            nArray2 = new int[1];
            nArray[0] = aop2.ResourceTypes[i2];
            nArray2[0] = aop2.aMt[i2];
            ceu2.aMt = nArray2;
            ceu2.ResourceTypes = nArray;
            ceu2.jse = true;
            this.gT.receiveMessage(ceu2);
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_SUCCESSFUL_WITH_ADDITIONAL_REWARD, hbe2, new fsj(Integer.toString(aop2.aMt[i2])), new fsj(lft.Jn(aop2.ResourceTypes[i2])));
        }
    }

    private void b(bpj bpj2) {
        assert (bpj2.cKw);
    }

    private void a(lmd lmd2) {
        assert (lmd2.lny);
    }

    private int mg(SFGUID sFGUID) {
        cmr cmr2 = this.mh(sFGUID);
        if (cmr2 == null) {
            return -1;
        }
        this.a(cmr2);
        return this.b(cmr2);
    }

    private cmr mh(SFGUID sFGUID) {
        assert (this.kHj.containsKey(sFGUID));
        cmr cmr2 = (cmr)this.kHj.remove(sFGUID);
        if (cmr2 == null) {
            return null;
        }
        if (cmr2.ahn() != null) {
            this.c(cmr2.ahn());
        }
        if (this.kHj.isEmpty()) {
            this.nZ(false);
        }
        return cmr2;
    }

    private void a(cmr cmr2) {
        assert (cmr2 != null);
        lth lth2 = (lth)this.kHn.get(cmr2.ahv());
        if (lth2 == null) {
            lth2 = new lth(0);
            this.kHn.put(cmr2.ahv(), lth2);
        }
        lth2.setValue(lth2.intValue() + 1);
        this.HM(cmr2.ahv());
    }

    private int b(cmr cmr2) {
        lth lth2 = (lth)this.kHn.get(cmr2.ahv());
        if (lth2 == null) {
            assert (false);
            return 0;
        }
        return lth2.intValue();
    }

    private void nZ(boolean bl2) {
        exf exf2 = this.gT.bQR().baZ().pq(10496);
        if (exf2 == null) {
            assert (false);
        } else if (exf2.getBooleanValue() != bl2) {
            exf2.hL(bl2);
        }
    }

    private void a(hcv hcv2) {
        assert (this.kHg);
        switch (hcv2.cW) {
            case 1: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_NOT_OPEN, new fsj(hcv2.dNc), new fsj(SFGameTime.getFormattedDateStringFromSeconds(hcv2.hTO)));
                this.kHg = false;
                return;
            }
            case 3: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_EMPTY, new fsj(hcv2.dNc));
                this.kHg = false;
                return;
            }
        }
        if (!this.gT.bQJ() || this.gT.bQE()) {
            this.kHg = false;
            return;
        }
        if (this.gT.bQR() == null) {
            this.kHg = false;
            return;
        }
        if (!this.gT.bQR().cdd().LI().isAlive()) {
            this.kHg = false;
            return;
        }
        gxu gxu2 = (gxu)this.gT.bQR().eR().rK();
        int n2 = gxu2.ccY().sN(lft.las);
        if (n2 < hcv2.hTP) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_NOT_ENOUGH_GOLD, new fsj(hcv2.dNc), new fsj(Integer.toString(hcv2.hTP)));
            this.kHg = false;
            return;
        }
        this.kHl = hcv2;
        this.F(hcv2.dNc, hcv2.hTP);
    }

    private void F(String string, int n2) {
        double d2 = this.MessageDelegator.yx().TotalTime + 60.0;
        String[] stringArray = hnm.irB;
        String string2 = "Do you want to spend " + n2 + " Gold for a Trade Route Run?";
        aws aws2 = new aws(this.GUID, d2, string2, stringArray);
        aws2.Title = "";
        SFGUID sFGUID = bvd.f(bvd.cXc, this.gT.uD(), this.gT.getGUID().getObjectSpaceGUID());
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.GUID, sFGUID);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.H(60.0);
    }

    private void H(double d2) {
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = 1;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = d2;
        this.MessageDelegator.w(bbw2);
    }

    private void a(dzr dzr2) {
        assert (this.dt == null);
        if (dzr2.dt == null) {
            return;
        }
        this.dt = dzr2.dt;
    }

    private void a(idt idt2) {
        assert (this.dt != null);
        if (idt2.dt == null) {
            assert (false);
            return;
        }
        if (!this.dt.equals(idt2.dt)) {
            assert (false);
            return;
        }
        this.dt = null;
        this.kHl = null;
        this.kHg = false;
    }

    private void cez() {
        assert (this.kHl != null);
        gxu gxu2 = (gxu)this.gT.bQR().eR().rK();
        int n2 = this.kHl.hTP;
        if (gxu2.ccY().sN(lft.las) < n2) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_NOT_ENOUGH_GOLD, new fsj(this.kHl.dNc), new fsj(Integer.toString(this.kHl.hTP)));
            this.kHg = false;
            this.kHl = null;
            return;
        }
        djf djf2 = (djf)this.MessageDelegator.a(25607, this.getGUID(), this.kHl.dMU);
        djf2.esG = this.kHl.hTP;
        djf2.mD = this.gT.getGUID();
        this.MessageDelegator.w(djf2);
    }

    private void a(anv anv2) {
        assert (this.kHg);
        assert (this.kHl != null);
        switch (anv2.cW) {
            case 1: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_NOT_OPEN, new fsj(this.kHl.dNc), new fsj(SFGameTime.getFormattedDateStringFromSeconds(this.kHl.hTO)));
                this.kHg = false;
                this.kHl = null;
                return;
            }
            case 2: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_EMPTY, new fsj(this.kHl.dNc));
                this.kHg = false;
                this.kHl = null;
                return;
            }
        }
        gxu gxu2 = (gxu)this.gT.bQR().eR().rK();
        int n2 = anv2.jW;
        if (!gxu2.ccY().aU(lft.las, n2)) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_NOT_ENOUGH_GOLD, new fsj(this.kHl.dNc), new fsj(Integer.toString(this.kHl.hTP)));
            this.kHg = false;
            this.kHl = null;
            return;
        }
        cmr cmr2 = (cmr)this.kHj.get(this.kHl.dMU);
        if (cmr2 != null) {
            cmr2.lL(anv2.jW);
        } else {
            cmr2 = new cmr();
            cmr2.lM(this.kHm);
            cmr2.dB(this.kHl.dMX);
            cmr2.dD(this.kHl.dMY);
            cmr2.dC(this.kHl.dMZ);
            cmr2.dE(this.kHl.dNa);
            cmr2.aa(anv2.jW);
            cmr2.S(this.kHl.hTQ);
            cmr2.eE(this.kHl.dMU);
            cmr2.fq(anv2.aLD);
            cmr2.lN(this.kHl.dNf);
            cmr2.fr(this.kHl.dNc);
            cmr2.aj(anv2.TargetPosition);
            cmr2.X(this.MessageDelegator.yx().TotalTime);
            this.kHj.put(this.kHl.dMU, cmr2);
            this.a(lft.lcc, cmr2.ahq(), cmr2.ahs(), this.kHm);
            ++this.kHm;
        }
        int n3 = (int)((float)cmr2.eo() * cmr2.ahp());
        int n4 = (int)((float)cmr2.eo() * cmr2.ahw());
        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_ACCEPTED, new fsj(anv2.aLD), new fsj(Integer.toString(n3)), new fsj(Integer.toString(n4)));
        this.nZ(true);
        this.kHg = false;
        this.kHl = null;
    }

    private void b(hzt hzt2) {
        if (hzt2.dAn == null) {
            return;
        }
        if (this.dt == null) {
            return;
        }
        if (this.kHl == null) {
            return;
        }
        this.cx(this.dt);
        this.dt = null;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getPersonalTradeRouteButtonType(n2);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.DECLINE;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    this.cez();
                    return;
                }
                case DECLINE: {
                    this.kHl = null;
                    this.kHg = false;
                    break;
                }
                default: {
                    this.kHl = null;
                    this.kHg = false;
                    break;
                }
            }
        } else if (sk2 instanceof klt) {
            this.kHl = null;
            this.kHg = false;
        } else {
            this.kHl = null;
            this.kHg = false;
        }
    }

    private void cx(SFGUID sFGUID) {
        assert (sFGUID != null);
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = 1;
        cju2.dt = sFGUID;
        cju2.dGW = false;
        this.MessageDelegator.w(cju2);
    }

    private void a(int n2, String string, SFVector3 sFVector3, int n3) {
        cfw cfw2 = (cfw)this.MessageDelegator.a(22785, this.getGUID(), this.gT.getGUID());
        cfw2.Position = sFVector3;
        cfw2.bD = string;
        cfw2.ResourceType = n2;
        cfw2.dCB = false;
        cfw2.bu = n3;
        this.gT.receiveMessage(cfw2);
    }

    private void c(igf igf2) {
        fky fky2 = (fky)this.MessageDelegator.a(22786, this.getGUID(), this.gT.getGUID());
        fky2.ggu = igf2.ID;
        fky2.bu = 1;
        this.gT.receiveMessage(fky2);
    }

    private void a(fnn fnn2) {
        if (fnn2.ac() == 1) {
            if (fnn2.TQ != 3) {
                return;
            }
            return;
        }
        if (fnn2.TQ != 2) {
            assert (false);
            return;
        }
        if (fnn2.gjr == null || fnn2.gjr.length != 1) {
            assert (false);
            return;
        }
        cmr cmr2 = null;
        for (cmr cmr3 : this.kHj.values()) {
            if (cmr3.aho() != fnn2.ac()) continue;
            cmr2 = cmr3;
            break;
        }
        if (cmr2 == null) {
            this.c(fnn2.gjr[0]);
            assert (false);
            return;
        }
        cmr2.d(fnn2.gjr[0]);
    }

    public void ceA() {
        if (this.gT != null && this.gT.getGUID() != null) {
            String string = "Select TraderouteType,Counter From player_traderoutes Where GameID=" + hip.bba + " And   WorldID=" + hip.bbb + " And   CharacterID=" + this.gT.getGUID().getObjectSpaceGUID();
            bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
            bck2.dw("Darkfall_Read");
            bck2.dx(string);
            bck2.setContext(0);
            this.MessageDelegator.b(bck2);
        } else {
            dkh.c(5, "SFPersonalTradeRouteManager", "loadTraderoutes() Traderoutes loading failed.");
            assert (false);
        }
    }

    private void HM(int n2) {
        if (this.gT != null && this.gT.getGUID() != null) {
            String string = "Insert Into player_traderoutes(GameID,WorldID,CharacterID,TraderouteType,Counter) Values (" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + n2 + "," + 1 + ")" + " On Duplicate Key Update Counter=Counter + 1";
            bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
            bck2.dw("Darkfall");
            bck2.dx(string);
            bck2.setContext(1);
            this.MessageDelegator.b(bck2);
        } else {
            dkh.c(5, "SFPersonalTradeRouteManager", "loadTraderoutes() Traderoutes saving failed.");
            assert (false);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        int n2 = sFMiddlewareMessage.getMessageType();
        switch (n2) {
            case 260: {
                this.j((ekn)sFMiddlewareMessage);
            }
        }
    }

    private void j(ekn ekn2) {
        lps[] lpsArray = ekn2.aDP().bxa();
        hiu[] hiuArray = ekn2.aDP().bxb();
        int n2 = ekn2.getContext();
        int n3 = ekn2.aDP().getErrorCode();
        if (n3 != 0) {
            dkh.c(5, "SFPersonalTradeRouteManager", "handleMiddlewareSQLResultMessage() Query " + n2 + " failed with error code :" + n3);
            assert (false);
            return;
        }
        switch (n2) {
            case 0: {
                this.c(hiuArray, lpsArray);
                break;
            }
            case 1: {
                break;
            }
            default: {
                assert (false) : "Unknown Response :" + n2;
                break;
            }
        }
    }

    private void c(hiu[] hiuArray, lps[] lpsArray) {
        if (hiuArray != null && hiuArray.length > 0) {
            for (int i2 = 0; i2 < hiuArray.length; ++i2) {
                int n2 = -1;
                lth lth2 = null;
                czn[] cznArray = hiuArray[i2].bqM();
                assert (lpsArray.length == cznArray.length);
                for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    try {
                        switch (i3) {
                            case 0: {
                                n2 = Integer.parseInt(cznArray[i3].toString());
                                break;
                            }
                            case 1: {
                                lth2 = lth.sh(cznArray[i3].toString());
                            }
                        }
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        assert (false) : "Parsing problem in :" + cznArray[i3];
                        n2 = -1;
                        lth2 = null;
                        break;
                    }
                }
                if (n2 == -1 || lth2 == null) continue;
                this.kHn.put(n2, lth2);
            }
        }
    }
}

