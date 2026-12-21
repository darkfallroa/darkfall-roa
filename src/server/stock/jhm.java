// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jhm
extends gvn {
    private SFGUID cOB = null;
    private ggz jAw = null;

    public jhm() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7978: {
                this.a((hgu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(ggz ggz2) {
        if (this.jAw != null) {
            return;
        }
        this.jAw = ggz2;
        ac ac2 = (ac)this.MessageDelegator.a(7977, this.GUID, ggz2.gce);
        ac2.aI = ((lht)this.fZT).clK();
        this.MessageDelegator.w(ac2);
    }

    @Override
    protected void a(ard ard2) {
        if (ard2.aXH) {
            this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_ITEMS_WERE_SOLD);
        } else {
            this.d(ard2.Ch());
        }
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.cOB = null;
        this.jAw = null;
    }

    private void a(hgu hgu2) {
        if (hgu2.lv == null) {
            return;
        }
        if (this.jAw == null) {
            return;
        }
        if (this.cOB == null) {
            this.cOB = ((lht)this.fZT).mI(this.GUID);
        }
        this.jAw.l(this.GUID);
        this.jAw.hD(this.cOB);
        this.jAw.hnC = hgu2.lv;
        this.MessageDelegator.d(this.jAw);
        this.jAw = null;
    }
}

