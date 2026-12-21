// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

class idc
implements ndk {
    final /* synthetic */ ida aprm;

    idc(ida ida2) {
        this.aprm = ida2;
    }

    @Override
    public final void observeEvent() {
        this.aprm.mxg();
        this.aprm.aprb.bga(true);
        this.aprm.mxf().aaa(new nlg[]{nfb.brbm}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        this.aprm.apra.observeEvent();
    }
}

