// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class fpo
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    final /* synthetic */ koo fuE;

    public fpo(koo koo2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.fuE = koo2;
        this.lw = sFChatUIConfig$ChatOption;
    }

    @Override
    public void w() {
        eyp eyp2 = (eyp)koo.b(this.fuE).get((Object)this.lw);
        if (eyp2 == null) {
            return;
        }
        int n2 = eyp2.aJK.aEY();
        SFChatHighlightLevel sFChatHighlightLevel = SFChatHighlightLevel.VALUES[n2];
        koo.a(this.fuE).put(this.lw, sFChatHighlightLevel);
        this.fuE.hAf.refresh();
    }
}

