// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class edo
extends ecb {
    public edo(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.klx().abny != null) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN, new String[0]));
            Node node = this.kka().klp();
            node.appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        if ((double)(this.MessageDelegator.kbz().getTimeInMillis() - this.klx().fyk) < 8.64E7) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CAN_CREATE_ONE_CLAN_PER_DAY, new String[0]));
            this.kjz();
            return;
        }
        boolean bl = this.klx().abob.klb();
        if (!bl) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CAN_BE_CREATED_ONLY_FROM_INTERNAL, new String[0]));
            this.kjz();
            return;
        }
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), this.klx().abob.kle());
        ery2.acom = true;
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        SFGUID sFGUID = erz2.aek();
        if (sFGUID == null) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME, new String[0]));
            this.kjz();
            return;
        }
        if (erz2.krr()) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NOOB_CAN_NOT_CREATE_CLAN, new String[0]));
            this.kjz();
            return;
        }
        if (erz2.bas()) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN, new String[0]));
            this.kjz();
            return;
        }
        fwq fwq2 = (fwq)this.MessageDelegator.aap(7964, this.getGUID(), sFGUID);
        fwq2.ResourceTypes = new int[]{SFResourceConstants.ukv};
        fwq2.ahtg = new int[]{2000};
        fwq2.aikd = false;
        fwq2.aikc = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        this.MessageDelegator.abd(fwq2);
    }

    private void aab(fwr fwr2) {
        boolean bl = fwr2.aike;
        if (bl) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD, new String[0]));
            this.kjz();
            return;
        }
        this.kls();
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
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 7965: {
                this.aab((fwr)sFMessageBase);
            }
        }
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.CreateClanStartHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.CreateClanStartHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), null, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("PostData", false);
        node.appendChild(element);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.CreateClanAction.ordinal()), "PostSave", false));
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

