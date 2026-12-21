// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class eey
extends ecb {
    private eez abxi = new eez(this);

    public eey(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (this.esz.equals(sFGUID)) {
            this.abxi.abqz = sFGUID;
            this.chq(this.klx().abnz);
            return;
        }
        this.abxi.abqz = this.esz;
        this.chq(SFClanAccessLevelType.NoMember.ordinal());
    }

    private void chq(int n) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n);
        if (!sFClanAccessLevelType.canSeeOverview()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), this.abxi.abqz);
        this.MessageDelegator.abd(fag2);
    }

    private void aab(fah fah2) {
        this.abxi.dak = fah2.eff();
        this.abxi.abxl = fah2.ees();
        this.abxi.rip = fah2.kus();
        this.abxi.abxo = fah2.efg();
        this.abxi.Name = fah2.awc();
        this.abxi.abxp = fah2.eel();
        this.abxi.abrb = fah2.kut();
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), this.abxi.abxl);
        this.MessageDelegator.abd(ery2);
    }

    private void aac(erz erz2) {
        this.abxi.abxk = erz2.avw();
        this.abxi.abxm = erz2.avy();
        String string = " SELECT ClanMotto FROM clan_info WHERE  GameID=" + SFDarkfallConfig.abkw + " AND    WorldID=" + SFDarkfallConfig.abkx + " AND    ClanGUID=" + this.abxi.abqz.getGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void abr(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nohArray != null && nopArray != null && nohArray.length > 0 && nopArray.length > 0 && nopArray[0] != null && nopArray[0].sqn() != null && nopArray[0].sqn().length > 0 && nopArray[0].sqn()[0] != null) {
            this.abxi.abxn = nopArray[0].sqn()[0].toString();
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.OverviewHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.OverviewHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("OverviewNode", false);
        if (this.abxi.abxn == null || this.abxi.abxn.trim().equals("")) {
            this.abxi.abxn = "Motto not set";
        }
        Element element2 = this.kka().aac(this.abxi.abxn, "Motto", false);
        element.appendChild(element2);
        element2 = this.kka().aac(this.abxi.Name, "ClanName", false);
        element.appendChild(element2);
        Element element3 = this.kka().aal("Player", false);
        element3.appendChild(this.kka().aax(this.abxi.abxl.getObjectSpaceGUID(), false));
        element3.appendChild(this.kka().aac(this.abxi.abxk + " " + this.abxi.abxm, "FullName", false));
        element.appendChild(element3);
        element2 = this.kka().aac(String.valueOf(this.abxi.rip), "MembersNumber", false);
        element.appendChild(element2);
        element2 = this.kka().aac(String.valueOf(this.abxi.abrb), "Holdings", false);
        element.appendChild(element2);
        element2 = this.kka().aac(String.valueOf(this.abxi.abxo), "PopularityScore", false);
        element.appendChild(element2);
        element2 = this.kka().aac(String.valueOf(this.abxi.dak), "Alignment", false);
        element.appendChild(element2);
        String[] stringArray = this.abxi.abxp;
        if (this.abxi.abxp != null) {
            StringBuffer stringBuffer = new StringBuffer();
            for (String string : stringArray) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append("," + string);
                    continue;
                }
                stringBuffer.append(string);
            }
            element2 = this.kka().aac(stringBuffer.toString(), "Races", false);
            element.appendChild(element2);
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 13826: {
                this.aab((fah)sFMessageBase);
                break;
            }
            case 12813: {
                this.aac((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.abr((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abxi = null;
        ebs.atq(this.kly().kkz());
        this.MessageDelegator.aoi(this.getGUID());
    }
}

