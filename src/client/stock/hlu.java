// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class hlu
implements ndk {
    public final SFChatUIConfig$ChatOption altp;
    public final leg altq;
    final /* synthetic */ hlr altr;

    public hlu(hlr hlr2, leg leg2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.altr = hlr2;
        this.altp = sFChatUIConfig$ChatOption;
        this.altq = leg2;
    }

    @Override
    public void observeEvent() {
        int n = (int)this.altq.pvh().oub();
        this.altr.altd.put(this.altp, n);
        this.altr.alrm.psm();
    }
}

