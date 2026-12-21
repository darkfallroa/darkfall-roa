// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class fxa
extends jpg {
    private SFGUID cOB = null;

    public fxa() {
        super(false);
    }

    @Override
    protected void a(ggz ggz2) {
        if (this.cOB == null) {
            this.cOB = ((lht)this.fZT).mI(this.GUID);
        }
        ggz2.l(this.GUID);
        ggz2.hD(this.cOB);
        this.MessageDelegator.d(ggz2);
    }

    @Override
    protected void a(ard ard2) {
        if (ard2.aXH) {
            this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_ITEMS_WERE_BOUGHT);
        } else {
            this.d(ard2.Ch());
        }
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.cOB = null;
    }
}

