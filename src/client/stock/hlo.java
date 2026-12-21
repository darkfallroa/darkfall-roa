// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.util.SFGamelogicInfo;

class hlo
implements ndk {
    public final SFChatUIConfig$ChatOption alsp;
    final /* synthetic */ hll alsq;

    public hlo(hll hll2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.alsq = hll2;
        this.alsp = sFChatUIConfig$ChatOption;
    }

    @Override
    public void observeEvent() {
        ldc ldc2 = (ldc)this.alsq.alru.get((Object)this.alsp);
        if (ldc2 == null) {
            return;
        }
        int n = ldc2.bbks.pca();
        this.alsq.alrt.put(this.alsp, ((hyi)SFGamelogicInfo.btdi.get((int)n)).apcl);
        this.alsq.alrm.psm();
    }
}

