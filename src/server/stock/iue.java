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
import spenefett.util.SFGUID;

public class iue
extends mh {
    private static String jhF;

    public iue(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (!this.L.equals(sFGUID)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.cN(this.bMN().coM);
    }

    private void cN(int n2) {
        if (!SFClanAccessLevelType.getValueByOrdinal(n2).canEditMotto()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string = "SELECT ClanMotto FROM clan_info WHERE ClanGUID=" + this.bMN().eKK.getGUID() + " AND   WorldID=" + hip.bbb + " AND   GameID=" + hip.bba;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void u(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (lpsArray != null && hiuArray != null && lpsArray.length > 0 && hiuArray.length > 0) {
            jhF = hiuArray[0].bqM()[0].toString();
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Element element;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.MottoHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.MottoHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        boolean bl2 = this.bMN().coM > SFWebGateClanRequest.UpdateMottoAction.getRequiredAccessLevel().ordinal();
        Node node = this.Dv().oT();
        if (bl2) {
            node.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Editable", false));
            element = this.Dv().b("PostData", false);
            element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.UpdateMottoAction.ordinal()), "PostSave", false));
            node.appendChild(element);
        } else {
            node.appendChild(this.Dv().b(Boolean.FALSE.toString(), "Editable", false));
        }
        element = this.Dv().b("MottoNode", false);
        Element element2 = this.Dv().c(jhF, "Motto", false);
        element.appendChild(element2);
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
        ekn ekn2 = (ekn)sFMiddlewareMessage;
        this.u(ekn2);
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

