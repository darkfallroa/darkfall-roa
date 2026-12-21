// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class hlx
implements ndk {
    public final SFChatUIConfig$ChatOption alug;
    final /* synthetic */ hlv aluh;

    public hlx(hlv hlv2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.aluh = hlv2;
        this.alug = sFChatUIConfig$ChatOption;
    }

    @Override
    public void observeEvent() {
        ldc ldc2 = (ldc)this.aluh.alua.get((Object)this.alug);
        if (ldc2 == null) {
            return;
        }
        int n = ldc2.bbks.pca();
        SFChatHighlightLevel sFChatHighlightLevel = SFChatHighlightLevel.VALUES[n];
        this.aluh.altz.put(this.alug, sFChatHighlightLevel);
        this.aluh.alrm.psm();
    }
}

