// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bfp
extends mh {
    private static final int coC = 0;
    private static final int coD = 3;
    private static final int coE = 4;
    private static final int coF = 1;
    private static final int coG = 0;
    private static final int coH = 0;
    private static final int coI = 2;
    private int coJ = -1;
    private int coK = -1;
    private int coL = -1;
    private int coM = SFClanAccessLevelType.NoMember.ordinal();
    private SFGUID coN = null;
    private String OO = null;
    private int[] ad = null;

    public bfp(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.L == null && this.bMN().eKK == null) {
            this.coJ = 0;
            this.Lt();
            return;
        }
        if (this.L == null && this.bMN().eKK != null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (this.L != null && this.L.equals(this.bMN().eKK)) {
            this.coM = this.bMN().coM;
            if (this.bMN().coM >= SFClanAccessLevelType.getRequiredRankToSeeAdministratorsSection().ordinal()) {
                this.coJ = 3;
                this.coK = 4;
            } else {
                this.coJ = 0;
                this.coK = 4;
            }
            this.coL = 1;
        } else {
            this.coL = 0;
        }
        this.coN = this.L;
        this.c();
    }

    private void c() {
        SFClanAccessLevelType sFClanAccessLevelType;
        SFWebGateClanRequest sFWebGateClanRequest;
        List list;
        if (this.coN != null && (list = (sFWebGateClanRequest = SFWebGateClanRequest.Boards).getChildren(sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.coM))) != null && !list.isEmpty()) {
            int[] nArray = new int[list.size()];
            for (int i2 = 0; i2 < list.size(); ++i2) {
                nArray[i2] = ((SFWebGateClanRequest)((Object)list.get(i2))).getForumItem().ordinal();
            }
            cwk cwk2 = (cwk)this.MessageDelegator.a(13854, this.getGUID(), this.coN);
            cwk2.eeX = nArray;
            this.MessageDelegator.w(cwk2);
            return;
        }
        this.d();
        this.Dt();
    }

    private void a(exi exi2) {
        this.ad = exi2.eeX;
        this.OO = this.bMN().eNN.bpi().kw(this.bMN().eNN.EC());
        if (this.OO == null) {
            this.OO = this.bMN().eNN.bpi().kx(this.bMN().eNN.EC());
            this.Lq();
        } else {
            this.d();
            this.Dt();
        }
    }

    private void Lq() {
        String string = "UPDATE dfautologin set token='" + this.OO + "' WHERE charid=" + this.bMN().eNN.EC().getObjectSpaceGUID();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Boards");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.b((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void b(ekn ekn2) {
        assert (ekn2.aDP() != null);
        assert (ekn2.aDP().getErrorCode() == 0);
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        this.Dv().bi(this.Dw());
        if (this.coN != null) {
            this.Dv().b(this.coN, true);
            this.Lr();
            return;
        }
        this.Ls();
    }

    private void Lr() {
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.Root;
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.coM);
        List list = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        if (list != null) {
            block3: for (int i2 = 0; i2 < list.size(); ++i2) {
                SFWebGateClanRequest sFWebGateClanRequest2 = (SFWebGateClanRequest)((Object)list.get(i2));
                if (!this.coN.equals(this.bMN().eKK) && sFWebGateClanRequest2.ordinal() == SFWebGateClanRequest.Personal.ordinal() || sFWebGateClanRequest2.getChildren(sFClanAccessLevelType).size() == 0) continue;
                String string = sFWebGateClanRequest2.getDisplayName();
                Element element = this.Dv().b("Menu", true);
                if (string.contains(SFWebGateClanRequest.Administrators.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(0));
                }
                if (string.contains(SFWebGateClanRequest.Information.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(this.coL));
                }
                if (string.contains(SFWebGateClanRequest.Statistics.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(2));
                }
                if (string.contains(SFWebGateClanRequest.Boards.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(this.coK));
                }
                if (string.contains(SFWebGateClanRequest.Personal.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(this.coJ));
                }
                Element element2 = this.Dv().b(string, "MenuParent", false);
                element.appendChild(element2);
                switch (sFWebGateClanRequest2) {
                    case Boards: {
                        List list2 = sFWebGateClanRequest2.getChildren(sFClanAccessLevelType);
                        if (list2 == null || list2.isEmpty()) continue block3;
                        boolean bl2 = this.bMO().bxV();
                        String string2 = bl2 ? hip.ikp + "/forumdisplay.php" : hip.ikp + "/game_browser.php";
                        for (int i3 = 0; i3 < list2.size(); ++i3) {
                            String string3 = string2;
                            int n2 = 1;
                            if (this.ad != null && this.ad.length > i3) {
                                n2 = this.ad[i3];
                            }
                            if (this.OO != null && !this.OO.trim().equals("")) {
                                string3 = string3 + "?f=" + n2 + "&autologin=" + this.OO;
                            }
                            Element element3 = this.Dv().b("MenuItem", false);
                            element.appendChild(element3);
                            Element element4 = this.Dv().b(((SFWebGateClanRequest)((Object)list2.get(i3))).getDisplayName(), "MenuItemName", false);
                            element3.appendChild(element4);
                            Element element5 = this.Dv().b(string3, "ClanURL", false);
                            element3.appendChild(element5);
                        }
                        continue block3;
                    }
                    default: {
                        this.a(element, (SFWebGateClanRequest)((Object)list.get(i2)), sFClanAccessLevelType);
                    }
                }
            }
        }
    }

    private void a(Element element, SFWebGateClanRequest sFWebGateClanRequest, SFClanAccessLevelType sFClanAccessLevelType) {
        List list = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        if (list != null) {
            SFGUID sFGUID = this.bMN().eKK;
            for (SFWebGateClanRequest sFWebGateClanRequest2 : list) {
                int n2;
                List list2 = sFWebGateClanRequest2.getChildren(sFClanAccessLevelType);
                if (list2 != null && list2.size() == 0 || (n2 = sFWebGateClanRequest2.ordinal()) == SFWebGateClanRequest.CreateClanStartHarvester.ordinal() && sFGUID != null || n2 == SFWebGateClanRequest.RecruitmentHarvester.ordinal() && sFGUID != null) continue;
                Element element2 = this.Dv().b("MenuItem", false);
                element.appendChild(element2);
                Element element3 = this.Dv().b(sFWebGateClanRequest2.getDisplayName(), "MenuItemName", false);
                element2.appendChild(element3);
                Element element4 = this.Dv().b(String.valueOf(n2), "MenuItemID", false);
                element2.appendChild(element4);
                if (n2 != SFWebGateClanRequest.OverviewHarvester.ordinal()) continue;
                element2.appendChild(this.Dv().b(Boolean.TRUE.toString(), "MenuSelected", false));
            }
        }
    }

    private void Ls() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.coM);
        Element element = this.Dv().b("Menu", true);
        element.setAttribute("Index".toLowerCase(), String.valueOf(this.coJ));
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.Personal;
        String string = sFWebGateClanRequest.toString();
        Element element2 = this.Dv().b(string, "MenuParent", false);
        element.appendChild(element2);
        List list = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        if (list != null) {
            int n2 = SFWebGateClanRequest.CreateClanStartHarvester.ordinal();
            SFGUID sFGUID = this.bMN().eKK;
            for (SFWebGateClanRequest sFWebGateClanRequest2 : list) {
                boolean bl2;
                boolean bl3;
                boolean bl4 = this.bMN().eNN.bpg();
                boolean bl5 = bl3 = (double)(this.MessageDelegator.aKo().getTimeInMillis() - this.bMN().eoG) > 8.64E7;
                boolean bl6 = !this.bMN().cJz;
                boolean bl7 = bl2 = sFWebGateClanRequest2.ordinal() == n2;
                if (bl2 && (sFGUID != null || !bl3 || !bl4 || !bl6)) continue;
                Element element3 = this.Dv().b("MenuItem", false);
                element.appendChild(element3);
                Element element4 = this.Dv().b(sFWebGateClanRequest2.toString(), "MenuItemName", false);
                element3.appendChild(element4);
                Element element5 = this.Dv().b(String.valueOf(sFWebGateClanRequest2.ordinal()), "MenuItemID", false);
                element3.appendChild(element5);
            }
        }
        this.Dt();
    }

    private void Lt() {
        this.Dv().bi(this.Dw());
        this.Ls();
        this.Dt();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 13855: {
                this.a((exi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.coN = null;
        this.ad = null;
        fin.iV(this.bMO().bpk());
        this.MessageDelegator.bv(this.getGUID());
    }
}

