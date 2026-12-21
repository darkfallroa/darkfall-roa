// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class cwl
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    final /* synthetic */ iva lx;

    public cwl(iva iva2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.lx = iva2;
        this.lw = sFChatUIConfig$ChatOption;
    }

    @Override
    public void w() {
        iva.a(this.lx).put(this.lw, (Boolean)iva.a(this.lx).get((Object)this.lw) == false);
        iva.a(this.lx, this.lw);
        this.lx.hAf.refresh();
    }
}

