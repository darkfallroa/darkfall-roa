// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ehn
extends ye {
    private SFGUID cOB = null;
    private SFGUID fmJ;
    private boolean fmK;

    public ehn() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11781: {
                this.a((ggz)sFMessageBase);
                break;
            }
            case 11782: {
                this.a((ard)sFMessageBase);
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
        this.cOB = null;
    }

    private void a(ggz ggz2) {
        if (ggz2.SkillType <= 0) {
            dkh.c(5, "SFInteractionLogicSkillExtensionClient", "handleTransactionRequest() SkillType is invalid.");
            return;
        }
        if (ggz2.hnG < 0) {
            dkh.c(5, "SFInteractionLogicSkillExtensionClient", "handleTransactionRequest() ExtensionTypeOrdinal is invalid.");
            return;
        }
        if (this.cOB == null) {
            this.cOB = ((lht)this.fZT).mI(this.GUID);
        }
        this.fmJ = ggz2.cC();
        this.fmK = ggz2.hnB == 5;
        ggz2.l(this.GUID);
        ggz2.hD(this.cOB);
        this.MessageDelegator.d(ggz2);
    }

    private void a(ard ard2) {
        if (this.fmK) {
            if (ard2.aXH) {
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_WAS_REMOVED);
            } else {
                this.d(ard2.Ch());
            }
        } else if (ard2.aXH) {
            this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_WAS_BOUGHT);
        } else {
            this.d(ard2.Ch());
        }
        if (this.fmJ != null) {
            ard2.l(this.getGUID());
            ard2.hD(this.fmJ);
            this.MessageDelegator.d(ard2);
            this.fmJ = null;
        }
    }
}

