// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class loe
extends mh {
    public loe(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.bMN().eKK != null) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN, new String[0]));
            Node node = this.Dv().oU();
            node.appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        if ((double)(this.MessageDelegator.aKo().getTimeInMillis() - this.bMN().eoG) < 8.64E7) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CAN_CREATE_ONE_CLAN_PER_DAY, new String[0]));
            this.Dt();
            return;
        }
        boolean bl2 = this.bMN().eNN.bpg();
        if (!bl2) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CAN_BE_CREATED_ONLY_FROM_INTERNAL, new String[0]));
            this.Dt();
            return;
        }
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.bMN().eNN.EC());
        gmi2.jse = true;
        this.MessageDelegator.w(gmi2);
    }

    private void a(aem aem2) {
        SFGUID sFGUID = aem2.cD();
        if (sFGUID == null) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME, new String[0]));
            this.Dt();
            return;
        }
        if (aem2.ur()) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOOB_CAN_NOT_CREATE_CLAN, new String[0]));
            this.Dt();
            return;
        }
        if (aem2.IM()) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN, new String[0]));
            this.Dt();
            return;
        }
        fuk fuk2 = (fuk)this.MessageDelegator.a(7964, this.getGUID(), sFGUID);
        fuk2.ResourceTypes = new int[]{lft.las};
        fuk2.aMt = new int[]{2000};
        fuk2.gUv = false;
        fuk2.gUu = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        this.MessageDelegator.w(fuk2);
    }

    private void c(csc csc2) {
        boolean bl2 = csc2.dYw;
        if (bl2) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD, new String[0]));
            this.Dt();
            return;
        }
        this.d();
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
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 7965: {
                this.c((csc)sFMessageBase);
            }
        }
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.CreateClanStartHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.CreateClanStartHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("PostData", false);
        node.appendChild(element);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.CreateClanAction.ordinal()), "PostSave", false));
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

