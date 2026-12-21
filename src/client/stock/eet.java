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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class eet
extends ecb {
    private static final int abwj = 0;
    private static final int abwk = 3;
    private static final int abwl = 4;
    private static final int abwm = 1;
    private static final int abwn = 0;
    private static final int abwo = 0;
    private static final int abwp = 2;
    private int abwq = -1;
    private int abwr = -1;
    private int abws = -1;
    private int abnz = SFClanAccessLevelType.NoMember.ordinal();
    private SFGUID abwt = null;
    private String dfh = null;
    private int[] ldm = null;

    public eet(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.esz == null && this.klx().abny == null) {
            this.abwq = 0;
            this.kni();
            return;
        }
        if (this.esz == null && this.klx().abny != null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (this.esz != null && this.esz.equals(this.klx().abny)) {
            this.abnz = this.klx().abnz;
            if (this.klx().abnz >= SFClanAccessLevelType.getRequiredRankToSeeAdministratorsSection().ordinal()) {
                this.abwq = 3;
                this.abwr = 4;
            } else {
                this.abwq = 0;
                this.abwr = 4;
            }
            this.abws = 1;
        } else {
            this.abws = 0;
        }
        this.abwt = this.esz;
        this.kjd();
    }

    private void kjd() {
        SFClanAccessLevelType sFClanAccessLevelType;
        SFWebGateClanRequest sFWebGateClanRequest;
        List list;
        if (this.abwt != null && (list = (sFWebGateClanRequest = SFWebGateClanRequest.Boards).getChildren(sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.abnz))) != null && !list.isEmpty()) {
            int[] nArray = new int[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                nArray[i] = ((SFWebGateClanRequest)((Object)list.get(i))).getForumItem().ordinal();
            }
            ezd ezd2 = (ezd)this.MessageDelegator.aap(13854, this.getGUID(), this.abwt);
            ezd2.jni = nArray;
            this.MessageDelegator.abd(ezd2);
            return;
        }
        this.kls();
        this.kjz();
    }

    private void aaa(eze eze2) {
        this.ldm = eze2.jni;
        this.dfh = this.klx().abob.kld().bft(this.klx().abob.kle());
        if (this.dfh == null) {
            this.dfh = this.klx().abob.kld().bfu(this.klx().abob.kle());
            this.knf();
        } else {
            this.kls();
            this.kjz();
        }
    }

    private void knf() {
        String string = "UPDATE dfautologin set token='" + this.dfh + "' WHERE charid=" + this.klx().abob.kle().getObjectSpaceGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Boards");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aax(man man2) {
        assert (man2.qrc() != null);
        assert (man2.qrc().lrj() == 0);
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        this.kka().aub(this.kkb());
        if (this.abwt != null) {
            this.kka().abj(this.abwt, true);
            this.kng();
            return;
        }
        this.knh();
    }

    private void kng() {
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.Root;
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.abnz);
        List list = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        if (list != null) {
            block3: for (int i = 0; i < list.size(); ++i) {
                SFWebGateClanRequest sFWebGateClanRequest2 = (SFWebGateClanRequest)((Object)list.get(i));
                if (!this.abwt.equals(this.klx().abny) && sFWebGateClanRequest2.ordinal() == SFWebGateClanRequest.Personal.ordinal() || sFWebGateClanRequest2.getChildren(sFClanAccessLevelType).size() == 0) continue;
                String string = sFWebGateClanRequest2.getDisplayName();
                Element element = this.kka().aal("Menu", true);
                if (string.contains(SFWebGateClanRequest.Administrators.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(0));
                }
                if (string.contains(SFWebGateClanRequest.Information.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(this.abws));
                }
                if (string.contains(SFWebGateClanRequest.Statistics.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(2));
                }
                if (string.contains(SFWebGateClanRequest.Boards.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(this.abwr));
                }
                if (string.contains(SFWebGateClanRequest.Personal.getName())) {
                    element.setAttribute("Index".toLowerCase(), String.valueOf(this.abwq));
                }
                Element element2 = this.kka().aac(string, "MenuParent", false);
                element.appendChild(element2);
                switch (sFWebGateClanRequest2) {
                    case Boards: {
                        List list2 = sFWebGateClanRequest2.getChildren(sFClanAccessLevelType);
                        if (list2 == null || list2.isEmpty()) continue block3;
                        boolean bl = this.kly().kkx();
                        String string2 = bl ? SFDarkfallConfig.bpys + "/forumdisplay.php" : SFDarkfallConfig.bpys + "/game_browser.php";
                        for (int j = 0; j < list2.size(); ++j) {
                            String string3 = string2;
                            int n = 1;
                            if (this.ldm != null && this.ldm.length > j) {
                                n = this.ldm[j];
                            }
                            if (this.dfh != null && !this.dfh.trim().equals("")) {
                                string3 = string3 + "?f=" + n + "&autologin=" + this.dfh;
                            }
                            Element element3 = this.kka().aal("MenuItem", false);
                            element.appendChild(element3);
                            Element element4 = this.kka().aac(((SFWebGateClanRequest)((Object)list2.get(j))).getDisplayName(), "MenuItemName", false);
                            element3.appendChild(element4);
                            Element element5 = this.kka().aac(string3, "ClanURL", false);
                            element3.appendChild(element5);
                        }
                        continue block3;
                    }
                    default: {
                        this.aaa(element, (SFWebGateClanRequest)((Object)list.get(i)), sFClanAccessLevelType);
                    }
                }
            }
        }
    }

    private void aaa(Element element, SFWebGateClanRequest sFWebGateClanRequest, SFClanAccessLevelType sFClanAccessLevelType) {
        List list = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        if (list != null) {
            SFGUID sFGUID = this.klx().abny;
            for (SFWebGateClanRequest sFWebGateClanRequest2 : list) {
                int n;
                List list2 = sFWebGateClanRequest2.getChildren(sFClanAccessLevelType);
                if (list2 != null && list2.size() == 0 || (n = sFWebGateClanRequest2.ordinal()) == SFWebGateClanRequest.CreateClanStartHarvester.ordinal() && sFGUID != null || n == SFWebGateClanRequest.RecruitmentHarvester.ordinal() && sFGUID != null) continue;
                Element element2 = this.kka().aal("MenuItem", false);
                element.appendChild(element2);
                Element element3 = this.kka().aac(sFWebGateClanRequest2.getDisplayName(), "MenuItemName", false);
                element2.appendChild(element3);
                Element element4 = this.kka().aac(String.valueOf(n), "MenuItemID", false);
                element2.appendChild(element4);
                if (n != SFWebGateClanRequest.OverviewHarvester.ordinal()) continue;
                element2.appendChild(this.kka().aac(Boolean.TRUE.toString(), "MenuSelected", false));
            }
        }
    }

    private void knh() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.abnz);
        Element element = this.kka().aal("Menu", true);
        element.setAttribute("Index".toLowerCase(), String.valueOf(this.abwq));
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.Personal;
        String string = sFWebGateClanRequest.toString();
        Element element2 = this.kka().aac(string, "MenuParent", false);
        element.appendChild(element2);
        List list = sFWebGateClanRequest.getChildren(sFClanAccessLevelType);
        if (list != null) {
            int n = SFWebGateClanRequest.CreateClanStartHarvester.ordinal();
            SFGUID sFGUID = this.klx().abny;
            for (SFWebGateClanRequest sFWebGateClanRequest2 : list) {
                boolean bl;
                boolean bl2;
                boolean bl3 = this.klx().abob.klb();
                boolean bl4 = bl2 = (double)(this.MessageDelegator.kbz().getTimeInMillis() - this.klx().fyk) > 8.64E7;
                boolean bl5 = !this.klx().drr;
                boolean bl6 = bl = sFWebGateClanRequest2.ordinal() == n;
                if (bl && (sFGUID != null || !bl2 || !bl3 || !bl5)) continue;
                Element element3 = this.kka().aal("MenuItem", false);
                element.appendChild(element3);
                Element element4 = this.kka().aac(sFWebGateClanRequest2.toString(), "MenuItemName", false);
                element3.appendChild(element4);
                Element element5 = this.kka().aac(String.valueOf(sFWebGateClanRequest2.ordinal()), "MenuItemID", false);
                element3.appendChild(element5);
            }
        }
        this.kjz();
    }

    private void kni() {
        this.kka().aub(this.kkb());
        this.knh();
        this.kjz();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 13855: {
                this.aaa((eze)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abwt = null;
        this.ldm = null;
        ebs.atq(this.kly().kkz());
        this.MessageDelegator.aoi(this.getGUID());
    }
}

