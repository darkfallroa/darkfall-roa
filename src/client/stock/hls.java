// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class hls
implements ndk {
    public final SFChatUIConfig$ChatOption altl;
    final /* synthetic */ hlr altm;

    public hls(hlr hlr2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.altm = hlr2;
        this.altl = sFChatUIConfig$ChatOption;
    }

    @Override
    public void observeEvent() {
        this.altm.altd.put(this.altl, (Boolean)this.altm.altd.get((Object)this.altl) == false);
        this.altm.aaa(this.altl);
        this.altm.alrm.psm();
    }
}

