// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class rcg
implements ndk {
    public final SFChatUIConfig$ChatOption clfk;
    public final leg clfl;
    final /* synthetic */ qhq clfm;

    public rcg(qhq qhq2, leg leg2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.clfm = qhq2;
        this.clfk = sFChatUIConfig$ChatOption;
        this.clfl = leg2;
    }

    @Override
    public void observeEvent() {
        int n = (int)this.clfl.pvh().oub();
        this.clfm.clet.put(this.clfk, n);
        this.clfm.alrm.psm();
    }
}

