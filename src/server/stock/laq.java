// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class laq
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    final /* synthetic */ koo fuE;

    public laq(koo koo2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.fuE = koo2;
        this.lw = sFChatUIConfig$ChatOption;
    }

    @Override
    public void w() {
        koo.a(this.fuE).put(this.lw, (Boolean)koo.a(this.fuE).get((Object)this.lw) == false);
        koo.a(this.fuE, this.lw);
        this.fuE.hAf.refresh();
    }
}

