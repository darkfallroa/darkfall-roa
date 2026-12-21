// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class cum
extends ctq {
    @Override
    public ctq hci() {
        return new cum();
    }

    @Override
    public void aab(afs afs2) {
        if (afs2.getType() != 1312) {
            return;
        }
        if (afs2.aoa()) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_SUSPICIOUS_TRUE, null);
        } else {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_SUSPICIOUS_FALSE, null);
        }
    }

    @Override
    public void aab(afx afx2, int n) {
        switch (afx2.getType()) {
            case 1296: {
                this.aad(afx2, n);
                break;
            }
            case 11104: {
                this.aab(afx2);
            }
        }
    }

    private void aab(afx afx2) {
        int n = afx2.aop();
        this.bjr(n);
    }

    private void aad(afx afx2, int n) {
        int n2 = afx2.aop();
        int n3 = n2 - n;
        this.bjq(n2);
        if (n < 0 && n2 >= 0) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_GOOD_CHANGE, null);
            return;
        }
        if (n >= 0 && n2 < 0) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_EVIL_CHANGE, null);
            return;
        }
        if ((float)n3 < 0.0f) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_NEGATIVE_CHANGE, null);
            return;
        }
        this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_POSITIVE_CHANGE, null);
    }

    private void aad(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void bjq(int n) {
        if (SFChatConstants.RestrictRedsChatAccess) {
            eto eto2 = (eto)this.MessageDelegator.aap(2348, this.GUID, net.bozb);
            eto2.aam(net.bpdb);
            eto2.afb(n);
            this.MessageDelegator.abd(eto2);
        }
    }

    private void bjr(int n) {
        if (SFChatConstants.RestrictRedsChatAccess) {
            eus eus2 = (eus)this.MessageDelegator.aap(2349, this.GUID, net.bozb);
            eus2.ckc(n);
            eus2.aam(net.bpdb);
            this.MessageDelegator.abd(eus2);
        }
    }
}

