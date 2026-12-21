// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class asa
extends cgf {
    private nhw abk = new nhw("SFPersonalTradeRouteManager");
    private static final int gjy = 0;
    private static final int gjz = 1;
    private static final int gka = 0;
    private static final int gkb = 1;
    private static final int gkc = 1;
    private static final int gkd = 2;
    private final aiq gke;
    private boolean gkf = false;
    private static final boolean gkg = false;
    private SFGUID evk = null;
    private Map gkh = ner.rzk();
    private Map gki = ner.rzk();
    private static final int gkj = 1;
    private hcf gkk = null;
    private static final int gkl = 1;
    private int gkm = 2;
    private Map gkn = ner.rzk();
    private hcr gko;

    public asa(aiq aiq2) {
        this.gke = aiq2;
    }

    public void aaa(cxf cxf2) {
        if (this.gki.isEmpty()) {
            return;
        }
        assert (this.gke.axi() != null);
        if (!this.gki.isEmpty()) {
            this.aeu(false);
        }
        for (arz arz2 : this.gki.values()) {
            int n = (int)((float)arz2.byq() * arz2.byy());
            if (n <= 0) continue;
            ddr[] ddrArray = new ddr[]{new ddr()};
            ddrArray[0].ResourceType = arz2.byp();
            ddrArray[0].gjm = n;
            cxf2.aae(ddrArray);
        }
        this.gki.clear();
    }

    public void bxt() {
        if (this.gki.isEmpty()) {
            return;
        }
        assert (this.gke.axi() != null);
        if (!this.gki.isEmpty()) {
            this.aeu(false);
        }
        if (this.gkf) {
            return;
        }
        for (arz arz2 : this.gki.values()) {
            int n = (int)((float)arz2.byq() * arz2.bzb());
            if (n <= 0) continue;
            fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), this.gke.getGUID());
            int[] nArray = new int[1];
            int[] nArray2 = new int[1];
            nArray[0] = arz2.byp();
            nArray2[0] = n;
            fww2.ResourceTypes = nArray;
            fww2.ahtg = nArray2;
            this.gke.receiveMessage(fww2);
        }
        this.gki.clear();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25606: {
                this.aaa((hcr)sFMessageBase);
                break;
            }
            case 25614: {
                this.aaa((hcp)sFMessageBase);
                break;
            }
            case 25605: {
                this.aaa((hcf)sFMessageBase);
                break;
            }
            case 25608: {
                this.aaa((hcd)sFMessageBase);
                break;
            }
            case 25611: {
                this.aaa((hck)sFMessageBase);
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
            case 18180: {
                this.aab((ffd)sFMessageBase);
                break;
            }
            case 25613: {
                this.aaa((hcm)sFMessageBase);
                break;
            }
            case 22788: {
                this.aaa((enr)sFMessageBase);
                break;
            }
            case 7994: {
                this.aaa((fwv)sFMessageBase);
                break;
            }
            case 7956: {
                this.aaa((fwx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hcr hcr2) {
        nhv.acv("SFPersonalTradeRouteManager", "handleTradeRouteSystemPlayerUseRequestMessage() Resource: " + SFGamelogicInfo.sby().dww(hcr2.ResourceType));
        if (hcr2.ywm == null) {
            return;
        }
        if (this.gkf) {
            return;
        }
        if (SFGamelogicInfo.sby().adz(hcr2.ResourceType, SFResourceConstants.vgk)) {
            if (this.gke.bas()) {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_TRADE_ROUTE_FREEMIUM);
                return;
            }
            this.aab(hcr2);
        } else if (SFGamelogicInfo.sby().adz(hcr2.ResourceType, SFResourceConstants.vgl)) {
            this.aac(hcr2);
        } else if (SFGamelogicInfo.sby().adz(hcr2.ResourceType, SFResourceConstants.vgm)) {
            this.aad(hcr2);
        } else assert (false);
    }

    private void aaa(hcp hcp2) {
        hcq hcq2 = (hcq)this.MessageDelegator.aap(25615, this.getGUID(), hcp2.aej());
        this.MessageDelegator.aab(hcp2, hcq2);
        if (this.gkn.isEmpty()) {
            this.MessageDelegator.abd(hcq2);
            return;
        }
        int[] nArray = new int[this.gkn.size()];
        int[] nArray2 = new int[this.gkn.size()];
        int n = 0;
        for (Map.Entry entry : this.gkn.entrySet()) {
            nArray[n] = (Integer)entry.getKey();
            nArray2[n] = ((ngj)entry.getValue()).sfm();
            ++n;
        }
        hcq2.akgz = nArray;
        hcq2.akha = nArray2;
        this.MessageDelegator.abd(hcq2);
    }

    public boolean bzd() {
        return !this.gki.isEmpty();
    }

    public List uti() {
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.gkn.entrySet()) {
            arrayList.add(new int[]{(Integer)entry.getKey(), ((ngj)entry.getValue()).sfm()});
        }
        return arrayList;
    }

    private void aab(hcr hcr2) {
        if (!this.gki.isEmpty()) {
            int n = 0;
            for (arz arz2 : this.gki.values()) {
                n += arz2.byq();
            }
            if (n >= 1) {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_MAX_DELIVERY_REACHED);
                return;
            }
        }
        hce hce2 = (hce)this.MessageDelegator.aap(25604, this.getGUID(), hcr2.ywm);
        hce2.mvx = this.gke.getGUID();
        this.MessageDelegator.abd(hce2);
        this.gkf = true;
    }

    private void aac(hcr hcr2) {
        if (this.gki.isEmpty()) {
            this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_YOU_DONT_HAVE_ANYTHING_TO_DELIVER);
            return;
        }
        hcl hcl2 = (hcl)this.MessageDelegator.aap(25612, this.getGUID(), hcr2.ywm);
        hcl2.mvx = this.gke.getGUID();
        this.MessageDelegator.abd(hcl2);
    }

    private void aad(hcr hcr2) {
        if (this.gki.isEmpty()) {
            this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_YOU_DONT_HAVE_ANYTHING_TO_DELIVER);
            return;
        }
        hcl hcl2 = (hcl)this.MessageDelegator.aap(25612, this.getGUID(), hcr2.ywm);
        hcl2.mvx = this.gke.getGUID();
        this.MessageDelegator.abd(hcl2);
        this.gkf = true;
    }

    private void aaa(hcm hcm2) {
        assert (hcm2.ywm != null);
        assert (this.gkf);
        if (!this.gki.containsKey(hcm2.ywm)) {
            this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_WRONG_ENDSTATION);
            this.gkf = false;
            return;
        }
        arz arz2 = (arz)this.gki.get(hcm2.ywm);
        assert (arz2 != null);
        hcj hcj2 = (hcj)this.MessageDelegator.aap(25610, this.getGUID(), hcm2.ywm);
        hcj2.mvx = this.gke.getGUID();
        hcj2.ResourceType = arz2.byp();
        hcj2.gjm = arz2.byq();
        hcj2.gjv = arz2.byx();
        hcj2.tbf = this.gke.axk();
        this.MessageDelegator.abd(hcj2);
    }

    private void aaa(hck hck2) {
        Object object;
        int[] nArray;
        Object object2;
        assert (this.gkf);
        this.gkf = false;
        assert (this.gki.containsKey(hck2.aej()));
        switch (hck2.agn) {
            case 1: {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_WRONG_ENDSTATION);
                return;
            }
            case 4: {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_NOT_ACCEPTED);
                return;
            }
            case 3: {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_TOO_LATE);
                this.aid(hck2.aej());
                return;
            }
            case 2: {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_TOO_SOON);
                return;
            }
        }
        if (hck2.agn != 5) {
            assert (false);
            return;
        }
        arz arz2 = (arz)this.gki.get(hck2.aej());
        int n = this.aic(hck2.aej());
        assert (hck2.ResourceTypes != null);
        assert (hck2.ahtg != null);
        assert (hck2.ResourceTypes.length > 0);
        assert (hck2.ResourceTypes.length == hck2.ahtg.length);
        nlg nlg2 = ((dre)SFGamelogicInfo.ses().get(arz2.byz())).jme();
        nmc nmc2 = new nmc(Integer.toString(n));
        if (hck2.ResourceTypes != null && hck2.ahtg != null && hck2.ResourceTypes.length > 0 && hck2.ahtg.length > 0) {
            fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), this.gke.getGUID());
            object2 = new int[1];
            nArray = new int[1];
            object2[0] = hck2.ResourceTypes[0];
            nArray[0] = hck2.ahtg[0];
            fww2.ahtg = nArray;
            fww2.ResourceTypes = object2;
            fww2.acom = true;
            this.gke.receiveMessage(fww2);
            object = SFResourceConstants.bru(hck2.ResourceTypes[0]);
            if (object == null) {
                object = nly.bube;
            }
            if (hck2.akgx) {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_SUCCESSFUL_WITH_REWARD_AND_BONUS_NUMBERED, new nlg[]{nmc2, nlg2, new nmc(Integer.toString(hck2.ahtg[0])), object});
            } else {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_SUCCESSFUL_WITH_REWARD_NUMBERED, new nlg[]{nmc2, nlg2, new nmc(Integer.toString(hck2.ahtg[0])), object});
            }
        } else {
            this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_SUCCESSFUL_WITHOUT_REWARD_NUMBERED, nmc2, nlg2);
        }
        for (int i = 1; i < hck2.ResourceTypes.length; ++i) {
            object2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), this.gke.getGUID());
            nArray = new int[1];
            object = new int[1];
            nArray[0] = hck2.ResourceTypes[i];
            object[0] = hck2.ahtg[i];
            object2.ahtg = object;
            object2.ResourceTypes = nArray;
            object2.acom = true;
            this.gke.receiveMessage((SFMessageBase)object2);
            nlg nlg3 = SFResourceConstants.bru(hck2.ResourceTypes[i]);
            if (nlg3 == null) {
                nlg3 = nly.bube;
            }
            this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_DELIVERY_SUCCESSFUL_WITH_ADDITIONAL_REWARD, nlg2, new nmc(Integer.toString(hck2.ahtg[i])), nlg3);
        }
    }

    private void aaa(fwv fwv2) {
        assert (fwv2.aikm);
    }

    private void aaa(fwx fwx2) {
        assert (fwx2.aikq);
    }

    private int aic(SFGUID sFGUID) {
        arz arz2 = this.aid(sFGUID);
        if (arz2 == null) {
            return -1;
        }
        this.aaa(arz2);
        return this.aab(arz2);
    }

    private arz aid(SFGUID sFGUID) {
        assert (this.gki.containsKey(sFGUID));
        arz arz2 = (arz)this.gki.remove(sFGUID);
        if (arz2 == null) {
            return null;
        }
        if (arz2.byr() != null) {
            this.aaa(arz2.byr());
        }
        if (this.gki.isEmpty()) {
            this.aeu(false);
        }
        return arz2;
    }

    private void aaa(arz arz2) {
        assert (arz2 != null);
        ngj ngj2 = (ngj)this.gkn.get(arz2.byz());
        if (ngj2 == null) {
            ngj2 = new ngj(0);
            this.gkn.put(arz2.byz(), ngj2);
        }
        ngj2.setValue(ngj2.sfm() + 1);
        this.alb(arz2.byz());
    }

    private int aab(arz arz2) {
        ngj ngj2 = (ngj)this.gkn.get(arz2.byz());
        if (ngj2 == null) {
            assert (false);
            return 0;
        }
        return ngj2.sfm();
    }

    private void aeu(boolean bl) {
        afs afs2 = this.gke.axi().gvz().acz(10496);
        if (afs2 == null) {
            assert (false);
        } else if (afs2.aoa() != bl) {
            afs2.acc(bl);
        }
    }

    private void aaa(hcf hcf2) {
        int n;
        assert (this.gkf);
        switch (hcf2.agn) {
            case 1: {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_NOT_OPEN, new nmc(hcf2.gjt), new nmc(SFGameTime.getFormattedDateStringFromSeconds(hcf2.akgq)));
                this.gkf = false;
                return;
            }
            case 3: {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_EMPTY, new nmc(hcf2.gjt));
                this.gkf = false;
                return;
            }
        }
        if (!this.gke.awu() || this.gke.avm()) {
            this.gkf = false;
            return;
        }
        if (this.gke.axi() == null) {
            this.gkf = false;
            return;
        }
        if (!this.gke.axi().hfk().goy().fnf()) {
            this.gkf = false;
            return;
        }
        cec cec2 = (cec)this.gke.axi().hag().fgb();
        int n2 = SFResourceConstants.vgq;
        if (hcf2.gjt.toLowerCase().contains("galder")) {
            n2 = SFResourceConstants.vgp;
        }
        if ((n = cec2.fmk().bck(n2)) < hcf2.yxt) {
            this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_NOT_ENOUGH_RESOURCE, new nmc(hcf2.gjt), new nmc(Integer.toString(hcf2.yxt)), new nmc(SFResourceConstants.brt(n2)));
            this.gkf = false;
            return;
        }
        this.gkk = hcf2;
        this.aag(hcf2.gjt, hcf2.yxt);
    }

    private void aag(String string, int n) {
        double d = this.MessageDelegator.fcs().TotalTime + 60.0;
        String[] stringArray = SFConfirmationDialogConstants.meo;
        String string2 = "Do you want to spend " + n + " Trade Pack for a Trade Route Run?";
        bpy bpy2 = new bpy(this.GUID, d, string2, stringArray);
        bpy2.aft = 1;
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, this.gke.axt(), this.gke.getGUID().getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.aao(60.0);
    }

    private void aao(double d) {
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        this.MessageDelegator.abd(hbm2);
    }

    private void aaa(hbn hbn2) {
        assert (this.evk == null);
        if (hbn2.evk == null) {
            return;
        }
        this.evk = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        assert (this.evk != null);
        if (this.evk == null || hbt2.evk == null) {
            nhv.aav(5, "SFPersonalTradeRouteManager", "handleTimerTimeoutMessage() TimerGUID is null.");
            assert (false);
            return;
        }
        if (!this.evk.equals(hbt2.evk)) {
            nhv.aav(5, "SFPersonalTradeRouteManager", "handleTimerTimeoutMessage() TimerGUID is not equal to Message.TimerGUID.");
            nhv.aav(5, "SFPersonalTradeRouteManager", "handleTimerTimeoutMessage() TimerGUID=" + String.valueOf(this.evk) + " Message.TimerGUID=" + String.valueOf(hbt2.evk));
            assert (false);
            return;
        }
        this.evk = null;
        this.gkk = null;
        this.gkf = false;
    }

    private void bze() {
        assert (this.gkk != null);
        cec cec2 = (cec)this.gke.axi().hag().fgb();
        int n = SFResourceConstants.vgq;
        if (this.gkk.gjt.toLowerCase().contains("galder")) {
            n = SFResourceConstants.vgp;
        }
        int n2 = this.gkk.yxt;
        if (cec2.fmk().bck(n) < n2) {
            this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_NOT_ENOUGH_RESOURCE, new nmc(this.gkk.gjt), new nmc(Integer.toString(this.gkk.yxt)), new nmc(SFResourceConstants.brt(n)));
            this.gkf = false;
            this.gkk = null;
            return;
        }
        hcc hcc2 = (hcc)this.MessageDelegator.aap(25607, this.getGUID(), this.gkk.gjl);
        hcc2.ajtc = this.gkk.yxt;
        hcc2.mvx = this.gke.getGUID();
        this.MessageDelegator.abd(hcc2);
    }

    private void aaa(hcd hcd2) {
        assert (this.gkf);
        assert (this.gkk != null);
        switch (hcd2.agn) {
            case 1: {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_SYSTEM_NOT_OPEN, new nmc(this.gkk.gjt), new nmc(SFGameTime.getFormattedDateStringFromSeconds(this.gkk.akgq)));
                this.gkf = false;
                this.gkk = null;
                return;
            }
            case 2: {
                this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_EMPTY, new nmc(this.gkk.gjt));
                this.gkf = false;
                this.gkk = null;
                return;
            }
            case 4: {
                this.aab(hcd2);
                return;
            }
        }
        arz arz2 = (arz)this.gki.get(this.gkk.gjl);
        int n = SFResourceConstants.vgq;
        if (this.gkk.gjt.toLowerCase().contains("galder")) {
            n = SFResourceConstants.vgp;
        }
        cec cec2 = (cec)this.gke.axi().hag().fgb();
        int n2 = hcd2.gjm;
        if (!cec2.fmk().acv(n, n2)) {
            this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_NOT_ENOUGH_RESOURCE, new nmc(this.gkk.gjt), new nmc(Integer.toString(this.gkk.yxt)), new nmc(SFResourceConstants.brt(n)));
            this.gkf = false;
            this.gkk = null;
            return;
        }
        if (arz2 != null) {
            arz2.aky(hcd2.gjm);
        } else {
            arz2 = new arz();
            arz2.akz(this.gkm);
            arz2.abk(this.gkk.gjo);
            arz2.abm(this.gkk.gjp);
            arz2.abl(this.gkk.gjq);
            arz2.abn(this.gkk.gjr);
            arz2.akx(hcd2.gjm);
            arz2.akw(this.gkk.yxu);
            arz2.aib(this.gkk.gjl);
            arz2.aer(hcd2.oal);
            arz2.ala(this.gkk.gjw);
            arz2.aes(this.gkk.gjt);
            arz2.abo(hcd2.TargetPosition);
            arz2.aay(this.MessageDelegator.fcs().TotalTime);
            this.gki.put(this.gkk.gjl, arz2);
            this.aaa(SFResourceConstants.upy, arz2.byu(), arz2.byw(), this.gkm);
            ++this.gkm;
        }
        int n3 = (int)((float)arz2.byq() / 500.0f) - 1;
        int n4 = dre.yyf[0];
        if (n3 > 0 && n3 < dre.yyf.length) {
            n4 = dre.yyf[n3];
        }
        int n5 = (int)((float)n4 * arz2.byt());
        int n6 = (int)((float)n4 * arz2.bza());
        if (n5 < 1) {
            n5 = 1;
        }
        this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_ACCEPTED, new nmc(hcd2.oal), new nmc(Integer.toString(n5)), new nmc(Integer.toString(n6)));
        this.aeu(true);
        this.gkf = false;
        this.gkk = null;
    }

    private void aab(hcd hcd2) {
        arz arz2 = (arz)this.gki.get(hcd2.gjl);
        if (arz2 == null) {
            this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_YOU_DONT_HAVE_ANYTHING_TO_DELIVER);
            this.gkf = false;
            this.gkk = null;
            return;
        }
        arz2.akz(this.gkm);
        arz2.aer(hcd2.oal);
        arz2.abo(hcd2.TargetPosition);
        arz2.aet(true);
        this.gke.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRADE_ROUTE_PROCEED_TO_END, new nmc(hcd2.oal));
        this.gki.put(hcd2.gjl, arz2);
        this.aaa(arz2.byr());
        this.aaa(SFResourceConstants.upy, arz2.byu(), arz2.byw(), this.gkm);
        ++this.gkm;
        this.gkf = false;
        this.gkk = null;
    }

    private void aab(ffd ffd2) {
        if (ffd2.ahcs == null) {
            return;
        }
        if (this.evk == null) {
            return;
        }
        if (this.gkk == null && ffd2.nhn == 1) {
            return;
        }
        this.ags(this.evk);
        this.evk = null;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            this.abk.brm("handleConfirmationResponse() message received with tag: " + ffd2.ahcs.aft);
            if (ffd2.ahcs.aft == 1) {
                int n = ((bqa)bpz2).mfe;
                SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getPersonalTradeRouteButtonType(n);
                if (sFConfirmationDialogConstants$ButtonTypes == null) {
                    sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
                }
                switch (sFConfirmationDialogConstants$ButtonTypes) {
                    case Accept: {
                        this.bze();
                        return;
                    }
                    case Decline: {
                        this.gkk = null;
                        this.gkf = false;
                        break;
                    }
                    default: {
                        this.gkk = null;
                        this.gkf = false;
                        break;
                    }
                }
            } else if (ffd2.ahcs.aft == 2) {
                int n = ((bqa)bpz2).mfe;
                SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getPersonalTradeRouteButtonType(n);
                if (sFConfirmationDialogConstants$ButtonTypes == null) {
                    sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
                }
                this.abk.brm("handleConfirmationResponse() pvp flag response received: " + String.valueOf((Object)sFConfirmationDialogConstants$ButtonTypes));
                switch (sFConfirmationDialogConstants$ButtonTypes) {
                    case Accept: {
                        this.aaa(this.gko);
                        return;
                    }
                    case Decline: {
                        this.abk.brm("handleConfirmationResponse(PVP_FLAG) Declined.");
                        this.gkk = null;
                        this.gkf = false;
                        this.gko = null;
                        break;
                    }
                    default: {
                        this.gkk = null;
                        this.gkf = false;
                        this.gko = null;
                        break;
                    }
                }
            }
        } else if (bpz2 instanceof bqb) {
            this.gkk = null;
            this.gkf = false;
        } else {
            this.gkk = null;
            this.gkf = false;
        }
    }

    private void ags(SFGUID sFGUID) {
        assert (sFGUID != null);
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = sFGUID;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
    }

    private void aaa(int n, String string, SFVector3 sFVector3, int n2) {
        enm enm2 = (enm)this.MessageDelegator.aap(22785, this.getGUID(), this.gke.getGUID());
        enm2.Position = sFVector3;
        enm2.gnq = string;
        enm2.ResourceType = n;
        enm2.gnr = false;
        enm2.nhn = n2;
        this.gke.receiveMessage(enm2);
    }

    private void aaa(bgw bgw2) {
        enq enq2 = (enq)this.MessageDelegator.aap(22786, this.getGUID(), this.gke.getGUID());
        enq2.afrk = bgw2.ID;
        enq2.nhn = 1;
        this.gke.receiveMessage(enq2);
    }

    private void aaa(enr enr2) {
        if (enr2.hqo() == 1) {
            if (enr2.ago != 3) {
                return;
            }
            return;
        }
        if (enr2.ago != 2) {
            assert (false);
            return;
        }
        if (enr2.dsi == null || enr2.dsi.length != 1) {
            assert (false);
            return;
        }
        arz arz2 = null;
        for (arz arz3 : this.gki.values()) {
            if (arz3.bys() != enr2.hqo()) continue;
            arz2 = arz3;
            break;
        }
        if (arz2 == null) {
            this.aaa(enr2.dsi[0]);
            assert (false);
            return;
        }
        arz2.aab(enr2.dsi[0]);
    }

    public void bzf() {
        if (this.gke != null && this.gke.getGUID() != null) {
            String string = "Select TraderouteType,Counter From player_traderoutes Where GameID=" + SFDarkfallConfig.abkw + " And   WorldID=" + SFDarkfallConfig.abkx + " And   CharacterID=" + this.gke.getGUID().getObjectSpaceGUID();
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall_Read");
            mam2.blh(string);
            mam2.dmf(0);
            this.MessageDelegator.aab(mam2);
        } else {
            nhv.aav(5, "SFPersonalTradeRouteManager", "loadTraderoutes() Traderoutes loading failed.");
            assert (false);
        }
    }

    private void alb(int n) {
        if (this.gke != null && this.gke.getGUID() != null) {
            String string = "Insert Into player_traderoutes(GameID,WorldID,CharacterID,TraderouteType,Counter) Values (" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.gke.getGUID().getObjectSpaceGUID() + "," + n + ",1) On Duplicate Key Update Counter=Counter + 1";
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh(string);
            mam2.dmf(1);
            this.MessageDelegator.aab(mam2);
        } else {
            nhv.aav(5, "SFPersonalTradeRouteManager", "loadTraderoutes() Traderoutes saving failed.");
            assert (false);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        int n = sFMiddlewareMessage.log();
        switch (n) {
            case 260: {
                this.aah((man)sFMiddlewareMessage);
            }
        }
    }

    private void aah(man man2) {
        noh[] nohArray = man2.qrc().sqk();
        nop[] nopArray = man2.qrc().sql();
        int n = man2.qqw();
        int n2 = man2.qrc().lrj();
        if (n2 != 0) {
            nhv.aav(5, "SFPersonalTradeRouteManager", "handleMiddlewareSQLResultMessage() Query " + n + " failed with error code :" + n2);
            assert (false);
            return;
        }
        switch (n) {
            case 0: {
                this.aaa(nopArray, nohArray);
                break;
            }
            case 1: {
                break;
            }
            default: {
                assert (false) : "Unknown Response :" + n;
                break;
            }
        }
    }

    private void aaa(nop[] nopArray, noh[] nohArray) {
        if (nopArray != null && nopArray.length > 0) {
            for (int i = 0; i < nopArray.length; ++i) {
                int n = -1;
                ngj ngj2 = null;
                noj[] nojArray = nopArray[i].sqn();
                assert (nohArray.length == nojArray.length);
                for (int j = 0; j < nojArray.length; ++j) {
                    try {
                        switch (j) {
                            case 0: {
                                n = Integer.parseInt(nojArray[j].toString());
                                break;
                            }
                            case 1: {
                                ngj2 = ngj.bre(nojArray[j].toString());
                            }
                        }
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        assert (false) : "Parsing problem in :" + String.valueOf(nojArray[j]);
                        n = -1;
                        ngj2 = null;
                        break;
                    }
                }
                if (n == -1 || ngj2 == null) continue;
                this.gkn.put(n, ngj2);
            }
        }
    }
}

