// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFCraftingQuestIndicator;

public class rtb
implements ndk {
    final /* synthetic */ SFCraftingQuestIndicator craf;

    public rtb(SFCraftingQuestIndicator sFCraftingQuestIndicator) {
        this.craf = sFCraftingQuestIndicator;
    }

    @Override
    public final void observeEvent() {
        if (!this.craf.afns || this.craf.ckea) {
            return;
        }
        this.craf.xru();
        if (!this.craf.ckea) {
            this.craf.amkp.axkj.aag(this.craf.crad);
        }
    }
}

