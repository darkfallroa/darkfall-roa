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

public class aos
extends mh {
    private String bD = "";
    private int aNc = SFClanAccessLevelType.NoMember.ordinal();

    public aos(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (this.bMN().eKK == null || !this.L.equals(this.bMN().eKK)) {
            this.c();
            return;
        }
        this.aNc = this.bMN().coM;
        this.c();
    }

    private void c() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.aNc).canSeeCharter()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string = "SELECT CharterText From clan_info WHERE ClanGUID=" + this.L.getGUID() + " AND WorldID=" + hip.bbb + " AND GameID=" + hip.bba;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void b(ekn ekn2) {
        czn[] cznArray;
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray.length != 0 && (cznArray = hiuArray[0].bqM()) != null && cznArray.length > 0) {
            this.bD = cznArray[0].toString();
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Element element;
        boolean bl2 = SFClanAccessLevelType.getValueByOrdinal(this.aNc).canEditCharter();
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.CharterHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.CharterHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        if (bl2) {
            node.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Editable", false));
            element = this.Dv().b("PostData", false);
            element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.UpdateCharterAction.ordinal()), "PostSave", false));
            node.appendChild(element);
        } else {
            node.appendChild(this.Dv().b(Boolean.FALSE.toString(), "Editable", false));
        }
        this.Dv().b(String.valueOf(200), "TextLength", true);
        element = this.Dv().b("CharterNode", false);
        element.appendChild(this.Dv().c(this.bD, "Charter", false));
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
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

    @Override
    protected void e() {
        this.L = null;
        this.bD = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

