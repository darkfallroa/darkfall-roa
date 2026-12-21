// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

class jud
implements ndk {
    final /* synthetic */ jub avxe;

    jud(jub jub2) {
        this.avxe = jub2;
    }

    @Override
    public void observeEvent() {
        if (this.avxe.avwx.mfz().aofz.xav() && this.avxe.mfm()) {
            this.avxe.bay(false);
            this.avxe.avwx.mfz().aaa(new nlg[]{nfb.cxpq}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        }
    }
}

