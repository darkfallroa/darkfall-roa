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

public class edb
extends ecb {
    private String gnq = "";
    private int abrs = SFClanAccessLevelType.NoMember.ordinal();

    public edb(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (this.klx().abny == null || !this.esz.equals(this.klx().abny)) {
            this.kjd();
            return;
        }
        this.abrs = this.klx().abnz;
        this.kjd();
    }

    private void kjd() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.abrs).canSeeCharter()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        String string = "SELECT CharterText From clan_info WHERE ClanGUID=" + this.esz.getGUID() + " AND WorldID=" + SFDarkfallConfig.abkx + " AND GameID=" + SFDarkfallConfig.abkw;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aax(man man2) {
        noj[] nojArray;
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray.length != 0 && (nojArray = nopArray[0].sqn()) != null && nojArray.length > 0) {
            this.gnq = nojArray[0].toString();
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Element element;
        boolean bl = SFClanAccessLevelType.getValueByOrdinal(this.abrs).canEditCharter();
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.CharterHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.CharterHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        if (bl) {
            node.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Editable", false));
            element = this.kka().aal("PostData", false);
            element.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.UpdateCharterAction.ordinal()), "PostSave", false));
            node.appendChild(element);
        } else {
            node.appendChild(this.kka().aac(Boolean.FALSE.toString(), "Editable", false));
        }
        this.kka().aac(String.valueOf(200), "TextLength", true);
        element = this.kka().aal("CharterNode", false);
        element.appendChild(this.kka().aad(this.gnq, "Charter", false));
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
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

    @Override
    protected void kiy() {
        this.esz = null;
        this.gnq = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

