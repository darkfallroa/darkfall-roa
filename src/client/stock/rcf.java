// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class rcf
implements ndk {
    public final SFChatUIConfig$ChatOption clfi;
    final /* synthetic */ qhq clfj;

    public rcf(qhq qhq2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.clfj = qhq2;
        this.clfi = sFChatUIConfig$ChatOption;
    }

    @Override
    public void observeEvent() {
        ldc ldc2 = (ldc)this.clfj.cleu.get((Object)this.clfi);
        if (ldc2 == null) {
            return;
        }
        int n = ldc2.bbks.pca();
        this.clfj.clet.put(this.clfi, SFChatHighlightLevel.VALUES[n]);
        this.clfj.alrm.psm();
    }
}

