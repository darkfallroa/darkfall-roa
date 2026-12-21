// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class qwt
extends qws {
    private SFGUID nvq = null;

    public qwt() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11805: {
                this.aaa((qwz)sFMessageBase);
                break;
            }
            case 11806: {
                this.aaa((qxa)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.nvq = null;
    }

    private void aaa(qwz qwz2) {
        if (qwz2.aihv == null || qwz2.aihv.length <= 0) {
            nhv.aav(5, "SFInteractionLogicRepairClient", "handleRepairItemsRequest() ItemGUIDs array is null or empty.");
            return;
        }
        if (this.nvq == null) {
            this.nvq = ((cad)this.nuz).aql(this.GUID);
        }
        qwz2.aal(this.GUID);
        qwz2.bfa(this.nvq);
        this.MessageDelegator.abc(qwz2);
    }

    private void aaa(qxa qxa2) {
        if (qxa2.aigr) {
            this.abb(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_REPAIR_COMPLETED, new nlg[]{new nlv(qxa2.cjsh)});
        } else if (qxa2.cjsg) {
            this.abb(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_REPAIR_NOT_ENOUGH_GOLD, null);
        } else if (qxa2.agmi == 1) {
            this.abb(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_FOUND_PENDING_TRANSACTION, null);
        } else if (qxa2.agmi == 2) {
            this.abb(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_TOO_FAST, null);
        } else {
            this.abb(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_REPAIR_NOTHING_TO_REPAIR, null);
        }
    }

    private void abb(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }
}

