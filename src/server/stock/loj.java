// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;

class loj
implements hcz {
    public final SFChatUIConfig$ChatOption lw;
    final /* synthetic */ gqc Zs;

    public loj(gqc gqc2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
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
        gqc.a(this.Zs).put(this.lw, ((ejn)hsj.ixV.get((int)n2)).DisplayName);
        this.Zs.hAf.refresh();
    }
}

