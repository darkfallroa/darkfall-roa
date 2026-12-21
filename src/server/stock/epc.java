// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class epc
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    public final py dIl;
    final /* synthetic */ koo fuE;

    public epc(koo koo2, py py2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.fuE = koo2;
        this.lw = sFChatUIConfig$ChatOption;
        this.dIl = py2;
    }

    @Override
    public void w() {
        int n2 = (int)this.dIl.lT().bpd();
        koo.a(this.fuE).put(this.lw, n2);
        this.fuE.hAf.refresh();
    }
}

