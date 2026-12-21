// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class gv
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    final /* synthetic */ iva lx;

    public gv(iva iva2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.lx = iva2;
        this.lw = sFChatUIConfig$ChatOption;
    }

    @Override
    public void w() {
        eyp eyp2 = (eyp)iva.b(this.lx).get((Object)this.lw);
        if (eyp2 == null) {
            return;
        }
        int n2 = eyp2.aJK.aEY();
        SFChatHighlightLevel sFChatHighlightLevel = SFChatHighlightLevel.VALUES[n2];
        iva.a(this.lx).put(this.lw, sFChatHighlightLevel);
        this.lx.hAf.refresh();
    }
}

