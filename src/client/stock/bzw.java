// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class bzw
extends bzm {
    private SFGUID nvq = null;

    public bzw() {
        super(false);
    }

    @Override
    protected void aaa(fun fun2) {
        if (this.nvq == null) {
            this.nvq = ((cad)this.nuz).aql(this.GUID);
        }
        fun2.aal(this.GUID);
        fun2.bfa(this.nvq);
        this.MessageDelegator.abc(fun2);
    }

    @Override
    protected void aaa(fuo fuo2) {
        if (fuo2.aigr) {
            this.aag(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_ITEMS_WERE_BOUGHT);
        } else {
            this.aag(fuo2.cen());
        }
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.nvq = null;
    }
}

