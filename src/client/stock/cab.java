// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cab
extends bzp {
    private SFGUID nvq = null;
    private SFGUID nwf;
    private boolean nwg;

    public cab() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11781: {
                this.aaa((fun)sFMessageBase);
                break;
            }
            case 11782: {
                this.aaa((fuo)sFMessageBase);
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

    private void aaa(fun fun2) {
        if (fun2.SkillType <= 0) {
            nhv.aav(5, "SFInteractionLogicSkillExtensionClient", "handleTransactionRequest() SkillType is invalid.");
            return;
        }
        if (fun2.afvc < 0) {
            nhv.aav(5, "SFInteractionLogicSkillExtensionClient", "handleTransactionRequest() ExtensionTypeOrdinal is invalid.");
            return;
        }
        if (this.nvq == null) {
            this.nvq = ((cad)this.nuz).aql(this.GUID);
        }
        this.nwf = fun2.aej();
        this.nwg = fun2.yzq == 5;
        fun2.aal(this.GUID);
        fun2.bfa(this.nvq);
        this.MessageDelegator.abc(fun2);
    }

    private void aaa(fuo fuo2) {
        if (this.nwg) {
            if (fuo2.aigr) {
                this.aag(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_WAS_REMOVED);
            } else {
                this.aag(fuo2.cen());
            }
        } else if (fuo2.aigr) {
            this.aag(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_WAS_BOUGHT);
        } else {
            this.aag(fuo2.cen());
        }
        if (this.nwf != null) {
            fuo2.aal(this.getGUID());
            fuo2.bfa(this.nwf);
            this.MessageDelegator.abc(fuo2);
            this.nwf = null;
        }
    }
}

