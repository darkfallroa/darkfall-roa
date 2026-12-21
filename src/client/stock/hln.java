// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class hln
implements ndk {
    public final SFChatUIConfig$ChatOption alsn;
    final /* synthetic */ hll also;

    public hln(hll hll2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.also = hll2;
        this.alsn = sFChatUIConfig$ChatOption;
    }

    @Override
    public void observeEvent() {
        this.also.alrt.put(this.alsn, (Boolean)this.also.alrt.get((Object)this.alsn) == false);
        this.also.aaa(this.alsn);
        this.also.alrm.psm();
    }
}

