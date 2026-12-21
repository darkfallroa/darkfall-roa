// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class hlq
implements ndk {
    public final SFChatUIConfig$ChatOption alst;
    public final leg alsu;
    final /* synthetic */ hll alsv;

    public hlq(hll hll2, leg leg2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.alsv = hll2;
        this.alst = sFChatUIConfig$ChatOption;
        this.alsu = leg2;
    }

    @Override
    public void observeEvent() {
        int n = (int)this.alsu.pvh().oub();
        this.alsv.alrt.put(this.alst, n);
        this.alsv.alrm.psm();
    }
}

