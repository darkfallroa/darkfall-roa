// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class rce
implements ndk {
    public final SFChatUIConfig$ChatOption clfg;
    final /* synthetic */ qhq clfh;

    public rce(qhq qhq2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.clfh = qhq2;
        this.clfg = sFChatUIConfig$ChatOption;
    }

    @Override
    public void observeEvent() {
        this.clfh.clet.put(this.clfg, (Boolean)this.clfh.clet.get((Object)this.clfg) == false);
        this.clfh.aaa(this.clfg);
        this.clfh.alrm.psm();
    }
}

