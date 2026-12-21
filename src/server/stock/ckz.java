// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class ckz
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    public final py dIl;
    final /* synthetic */ gqc Zs;

    public ckz(gqc gqc2, py py2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.Zs = gqc2;
        this.lw = sFChatUIConfig$ChatOption;
        this.dIl = py2;
    }

    @Override
    public void w() {
        int n2 = (int)this.dIl.lT().bpd();
        gqc.a(this.Zs).put(this.lw, n2);
        this.Zs.hAf.refresh();
    }
}

