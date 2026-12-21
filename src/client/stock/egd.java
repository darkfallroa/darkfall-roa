// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class egd
extends ecb {
    private static final int acan = 0;
    private static final int acao = 1;
    private static final int acap = 2;
    private List Resources = ner.rzj();

    public egd(ecf ecf2) {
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

    protected void kjd() {
        Object object;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeInventoryContent()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        Object object2 = "";
        this.aayr = this.kly().kku();
        if (this.aayr != null && !this.aayr.trim().equals("")) {
            object2 = " And ResourceName Like '%" + this.aayr + "%'";
        }
        Object object3 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object3 = " Order By " + (String)object + " " + this.lfs;
        }
        object = " LIMIT " + this.lfr + ",28";
        String string = "(SELECT COUNT(*) FROM clan_vault WHERE WorldID=" + SFDarkfallConfig.abkx + " AND GameID=" + SFDarkfallConfig.abkw + " And Quantity>0 AND ClanGUID=" + this.klx().abny.getGUID() + (String)object2 + ") AS `ROWS`";
        String string2 = "Select ResourceName,Quantity, " + string + " From clan_vault Where GameID=" + abkw + " And WorldID=" + abkx + " And Quantity>0 And ClanGUID=" + this.klx().abny.getGUID() + (String)object2 + (String)object3 + (String)object;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        if (nopArray.length == 0) {
            this.kls();
            this.kjz();
            return;
        }
        ege ege2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            ege2 = new ege(this);
            try {
                block10: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            String string = nojArray[j].toString();
                            int n = SFGamelogicInfo.sby().arm(string);
                            njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
                            String string2 = njb2.sav();
                            try {
                                if (string2 != null) {
                                    int n2 = njb2.sav().lastIndexOf("/");
                                    if (n2 != -1) {
                                        string2 = string2.substring(n2 + 1);
                                    }
                                    string2 = string2.replace(".dds", "");
                                } else {
                                    string2 = "";
                                }
                            }
                            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                                nhv.aav(5, "SFPlayerClanVaultItemsHarvester", "handleSqlResultMessage() Icon File Name [" + string2 + "] For Resource [" + string + "]");
                            }
                            ege2.Name = SFResourceConstants.aqc(string);
                            ege2.acas = string2;
                            continue block10;
                        }
                        case 1: {
                            ege2.gjm = (int)Float.parseFloat(nojArray[j].toString());
                            continue block10;
                        }
                        case 2: {
                            if (this.lfv != 0) continue block10;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                        }
                    }
                }
                this.Resources.add(ege2);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanVaultItemsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ClanVaultItemsHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aab(node, this.lfr + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Resources", true);
        for (int i = 0; i < this.Resources.size(); ++i) {
            ege ege2 = (ege)this.Resources.get(i);
            if (ege2.gjm <= 0) continue;
            Element element2 = this.kka().aal("Resource", false);
            Element element3 = this.kka().aac(ege2.Name, "ResourceName", false);
            Element element4 = this.kka().aac(ege2.acas, "IconFileName", false);
            Element element5 = this.kka().aac(String.valueOf(Math.abs(ege2.gjm)), "Quantity", false);
            element2.appendChild(element3);
            element2.appendChild(element5);
            element2.appendChild(element4);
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
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.Resources = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

