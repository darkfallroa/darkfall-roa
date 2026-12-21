// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class hlw
implements ndk {
    public final SFChatUIConfig$ChatOption alue;
    final /* synthetic */ hlv aluf;

    public hlw(hlv hlv2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.aluf = hlv2;
        this.alue = sFChatUIConfig$ChatOption;
    }

    @Override
    public void observeEvent() {
        this.aluf.altz.put(this.alue, (Boolean)this.aluf.altz.get((Object)this.alue) == false);
        this.aluf.aaa(this.alue);
        this.aluf.alrm.psm();
    }
}

