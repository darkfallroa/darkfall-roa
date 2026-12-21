// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class fjx
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    public final py dIl;
    final /* synthetic */ iva lx;

    public fjx(iva iva2, py py2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.lx = iva2;
        this.lw = sFChatUIConfig$ChatOption;
        this.dIl = py2;
    }

    @Override
    public void w() {
        int n2 = (int)this.dIl.lT().bpd();
        iva.a(this.lx).put(this.lw, n2);
        this.lx.hAf.refresh();
    }
}

