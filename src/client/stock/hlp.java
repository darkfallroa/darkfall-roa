// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ScrollerLocation;

class hlp
implements ndk {
    public final SFChatUIConfig$ChatOption alsr;
    final /* synthetic */ hll alss;

    public hlp(hll hll2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.alss = hll2;
        this.alsr = sFChatUIConfig$ChatOption;
    }

    @Override
    public void observeEvent() {
        ldc ldc2 = (ldc)this.alss.alru.get((Object)this.alsr);
        if (ldc2 == null) {
            return;
        }
        int n = ldc2.bbks.pca();
        SFChatUIConfig$ScrollerLocation sFChatUIConfig$ScrollerLocation = SFChatUIConfig$ScrollerLocation.VALUES[n];
        this.alss.alrt.put(this.alsr, sFChatUIConfig$ScrollerLocation);
        this.alss.alrm.psm();
    }
}

