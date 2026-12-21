// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class hly
implements ndk {
    public final SFChatUIConfig$ChatOption alui;
    public final leg aluj;
    final /* synthetic */ hlv aluk;

    public hly(hlv hlv2, leg leg2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.aluk = hlv2;
        this.alui = sFChatUIConfig$ChatOption;
        this.aluj = leg2;
    }

    @Override
    public void observeEvent() {
        int n = (int)this.aluj.pvh().oub();
        this.aluk.altz.put(this.alui, n);
        this.aluk.alrm.psm();
    }
}

