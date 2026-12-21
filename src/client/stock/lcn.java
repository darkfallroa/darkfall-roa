// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;

public class lcn
implements ndk {
    final /* synthetic */ SFControlButton bbjd;

    public lcn(SFControlButton sFControlButton) {
        this.bbjd = sFControlButton;
    }

    @Override
    public final void observeEvent() {
        if (this.bbjd.bbja <= 0) {
            return;
        }
        --this.bbjd.bbja;
        if (this.bbjd.bbja == 0) {
            this.bbjd.bgo(false);
            this.bbjd.lys();
        }
    }
}

