// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class zi
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    final /* synthetic */ gqc Zs;

    public zi(gqc gqc2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.Zs = gqc2;
        this.lw = sFChatUIConfig$ChatOption;
    }

    @Override
    public void w() {
        gqc.a(this.Zs).put(this.lw, (Boolean)gqc.a(this.Zs).get((Object)this.lw) == false);
        gqc.a(this.Zs, this.lw);
        this.Zs.hAf.refresh();
    }
}

