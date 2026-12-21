// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class hlt
implements ndk {
    public final SFChatUIConfig$ChatOption altn;
    final /* synthetic */ hlr alto;

    public hlt(hlr hlr2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.alto = hlr2;
        this.altn = sFChatUIConfig$ChatOption;
    }

    @Override
    public void observeEvent() {
        ldc ldc2 = (ldc)this.alto.alte.get((Object)this.altn);
        if (ldc2 == null) {
            return;
        }
        int n = ldc2.bbks.pca();
        SFChatHighlightLevel sFChatHighlightLevel = SFChatHighlightLevel.VALUES[n];
        this.alto.altd.put(this.altn, sFChatHighlightLevel);
        this.alto.alrm.psm();
    }
}

