// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class db
extends aay {
    @Override
    public aay bF() {
        return new db();
    }

    @Override
    public void a(exf exf2) {
        if (exf2.getType() != 1312) {
            return;
        }
        if (exf2.getBooleanValue()) {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_SUSPICIOUS_TRUE, null);
        } else {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_SUSPICIOUS_FALSE, null);
        }
    }

    @Override
    public void a(biu biu2, int n2) {
        if (biu2.getType() != 1296) {
            return;
        }
        int n3 = biu2.NS();
        int n4 = n3 - n2;
        if (n2 < 0 && n3 >= 0) {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_GOOD_CHANGE, null);
            this.Jd(n3);
            return;
        }
        if (n2 >= 0 && n3 < 0) {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_EVIL_CHANGE, null);
            this.Jd(n3);
            return;
        }
        if ((float)n4 < 0.0f) {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_NEGATIVE_CHANGE, null);
            return;
        }
        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_EVENT_ALIGNMENT_POSITIVE_CHANGE, null);
    }

    private void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, bvd.cXO);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void Jd(int n2) {
        if (SFChatConstants.RestrictRedsChatAccess) {
            exs exs2 = (exs)this.MessageDelegator.a(2348, this.GUID, bvd.cWb);
            exs2.m(bvd.cXO);
            exs2.setAlignment(n2);
            this.MessageDelegator.w(exs2);
        }
    }
}

