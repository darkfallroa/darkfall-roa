// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ScrollerLocation;

class fxq
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    final /* synthetic */ gqc Zs;

    public fxq(gqc gqc2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        this.Zs = gqc2;
        this.lw = sFChatUIConfig$ChatOption;
    }

    @Override
    public void w() {
        eyp eyp2 = (eyp)gqc.b(this.Zs).get((Object)this.lw);
        if (eyp2 == null) {
            return;
        }
        int n2 = eyp2.aJK.aEY();
        SFChatUIConfig$ScrollerLocation sFChatUIConfig$ScrollerLocation = SFChatUIConfig$ScrollerLocation.VALUES[n2];
        gqc.a(this.Zs).put(this.lw, sFChatUIConfig$ScrollerLocation);
        this.Zs.hAf.refresh();
    }
}

