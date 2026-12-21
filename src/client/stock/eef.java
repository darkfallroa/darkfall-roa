// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eef
extends ecb {
    private int aaza = 0;
    private List abuq = ner.rzj();
    private boolean aazl = false;

    public eef(ecf ecf2) {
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
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (!sFClanAccessLevelType.canSeeCityPopulation()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        SFGUID sFGUID = this.kly().bod();
        if (sFGUID == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        evm evm2 = (evm)this.MessageDelegator.aap(18718, this.getGUID(), sFGUID);
        evm2.ager = this.klx().abob.kle();
        evm2.aget = this.klx().abnz;
        evm2.ages = this.klx().abny;
        evm2.afxe = this.lfq;
        evm2.afxf = 20;
        this.MessageDelegator.abd(evm2);
    }

    private void aab(evn evn2) {
        int n = evn2.agn;
        switch (n) {
            case 0: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
                this.kjz();
                return;
            }
            case 1: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
                this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                this.kjz();
                return;
            }
        }
        SFGUID[] sFGUIDArray = evn2.agev;
        this.lfu = 0;
        this.lfv = 0;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.kls();
            this.kjz();
            return;
        }
        this.lfu = sFGUIDArray.length;
        this.lfv = evn2.agew;
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUIDArray[i]);
            this.MessageDelegator.abd(ery2);
            ++this.aaza;
        }
    }

    private void aaa(erz erz2) {
        --this.aaza;
        this.abuq.add(erz2);
        if (this.aaza == 0) {
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        String string = this.aazl ? SFWebGateClanRequest.CityPopulationHarvester.getName() : SFWebGateClanRequest.HoldingsCityPopulationHarvester.getName();
        Document document = (Document)ebs.abko.get(string);
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + string;
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        this.knc();
    }

    private void knc() {
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Players", true);
        for (int i = 0; i < this.abuq.size(); ++i) {
            Element element2 = this.kka().aal("Player", false);
            erz erz2 = (erz)this.abuq.get(i);
            String string = erz2.awc();
            String string2 = SFClanAccessLevelType.getValueByOrdinal(erz2.ava()).getAccessLevelName();
            String string3 = SFDarkfallConstants.aal(erz2.axu());
            String string4 = erz2.avw() + " " + erz2.avy();
            int n = erz2.aqf();
            Element element3 = this.kka().aax(erz2.aej().getObjectSpaceGUID(), false);
            Element element4 = this.kka().aac(string4, "FullName", false);
            Element element5 = this.kka().aac(string3, "Race", false);
            Element element6 = this.kka().aac(string, "ClanName", false);
            Element element7 = this.kka().aac(string2, "RankName", false);
            Element element8 = this.kka().aac(String.valueOf(n), "Alignment", false);
            element2.appendChild(element3);
            element2.appendChild(element4);
            element2.appendChild(element5);
            element2.appendChild(element6);
            element2.appendChild(element7);
            element2.appendChild(element8);
            element.appendChild(element2);
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                int n = gxy2.lpb();
                if (n == 12812) {
                    --this.aaza;
                    if (this.aaza == 0) {
                        this.kls();
                        this.kjz();
                    }
                    return;
                }
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 18719: {
                this.aab((evn)sFMessageBase);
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
        this.MessageDelegator.aoi(this.getGUID());
    }

    public void avc(boolean bl) {
        this.aazl = bl;
    }
}

