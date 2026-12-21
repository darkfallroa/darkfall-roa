// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class edt
extends ecb {
    private static final int abun = 0;
    private static final int abuo = 1;
    private List abup = ner.rzj();
    private int dpu = 0;
    private List abuq = ner.rzj();

    public edt(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (!this.esz.equals(this.klx().abny)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        Object object;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canPerformKillOnSightOperation()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        if (this.aayr == null || this.aayr.length() < 3) {
            this.kls();
            this.kjz();
            return;
        }
        Object object2 = "";
        if (this.aayr != null && !this.aayr.trim().isEmpty()) {
            object2 = " And  FirstName='" + this.aayr + "'";
        }
        Object object3 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object3 = " Order By " + (String)object + " " + this.lfs;
        }
        object = " LIMIT " + this.lfq + ",20";
        String string = "SELECT CharacterID,(SELECT COUNT(*) FROM login_characters WHERE WorldID=" + SFDarkfallConfig.abkx + " AND GameID=" + SFDarkfallConfig.abkw + " AND CharacterID Not In      (" + this.klx().abob.kle().getObjectSpaceGUID() + ") AND Enabled=1" + (String)object2 + ") AS `ROWS` FROM login_characters WHERE WorldID=" + SFDarkfallConfig.abkx + " AND GameID=" + SFDarkfallConfig.abkw + " AND CharacterID Not In      (" + this.klx().abob.kle().getObjectSpaceGUID() + ") AND Enabled=1" + (String)object2 + (String)object3 + (String)object;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        Object object;
        int n;
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.kjz();
            return;
        }
        if (nopArray == null || nopArray.length == 0) {
            this.kls();
            this.kjz();
            return;
        }
        this.lfu = nopArray.length;
        ArrayList arrayList = ner.rzj();
        for (n = 0; n < nopArray.length; ++n) {
            object = nopArray[n].sqn();
            assert (nohArray.length == ((noj[])object).length);
            block8: for (int i = 0; i < ((noj[])object).length; ++i) {
                try {
                    switch (i) {
                        case 0: {
                            int n2 = Integer.valueOf(object[i].toString());
                            SFGUID sFGUID = net.dwn(n2);
                            arrayList.add(sFGUID);
                            break;
                        }
                        case 1: {
                            if (this.lfv != 0) continue block8;
                            this.lfv = Integer.valueOf(object[i].toString());
                            break;
                        }
                        default: {
                            assert (false) : "Field Value:" + object[i].toString();
                            continue block8;
                        }
                    }
                    continue;
                }
                catch (NullPointerException nullPointerException) {
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        if (arrayList.isEmpty()) {
            this.kls();
            this.kjz();
            return;
        }
        for (n = 0; n < arrayList.size(); ++n) {
            object = (SFGUID)arrayList.get(n);
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), (SFGUID)object);
            ery2.avf(true);
            ery2.nhn = this.dpu;
            this.MessageDelegator.abd(ery2);
            this.abup.add(this.dpu);
            ++this.dpu;
        }
    }

    private void aaa(erz erz2) {
        int n = erz2.hqo();
        if (!this.abup.contains(n)) {
            return;
        }
        this.abup.remove((Object)n);
        this.abuq.add(erz2);
        if (this.abup.isEmpty()) {
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.GetAllPlayersInGame.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.GetAllPlayersInGame.getName();
            return;
        }
        Integer n = ebr.bfq(this.klx().abny);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Players", true);
        for (int i = 0; i < this.abuq.size(); ++i) {
            erz erz2 = (erz)this.abuq.get(i);
            SFGUID sFGUID = erz2.aej();
            String string = erz2.avy();
            String string2 = erz2.avw();
            String string3 = SFDarkfallConstants.aal(erz2.axu());
            String string4 = SFDarkfallConstants.aau(erz2.axw());
            String string5 = erz2.awc();
            SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(erz2.ava());
            String string6 = sFClanAccessLevelType != SFClanAccessLevelType.NoMember ? sFClanAccessLevelType.getAccessLevelName() : "";
            Element element2 = this.kka().aal("Player", false);
            element2.appendChild(this.kka().aax(sFGUID.getObjectSpaceGUID(), false));
            element2.appendChild(this.kka().aac(string2 + " " + string, "FullName", false));
            element2.appendChild(this.kka().aac(string3, "Race", false));
            element2.appendChild(this.kka().aac(string4, "Gender", false));
            if (this.esz != null && !this.esz.equals(net.boys)) {
                element2.appendChild(this.kka().aac(string5, "Clan", false));
                element2.appendChild(this.kka().aac(string6, "RankName", false));
            }
            element.appendChild(element2);
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                int n = gxy2.akcj;
                int n2 = gxy2.akci;
                if (n2 != 12812) {
                    return;
                }
                if (!this.abup.contains(n)) {
                    return;
                }
                this.abup.remove((Object)n);
                if (!this.abup.isEmpty()) break;
                this.kls();
                this.kjz();
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abuq = null;
        this.abup = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

