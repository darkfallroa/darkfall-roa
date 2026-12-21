// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;

public class lcm
implements ndk {
    final /* synthetic */ SFControlButton bbjc;

    public lcm(SFControlButton sFControlButton) {
        this.bbjc = sFControlButton;
    }

    @Override
    public final void observeEvent() {
        if (this.bbjc.pjr()) {
            return;
        }
        if (this.bbjc.ptl()) {
            this.bbjc.axfv.aaa(this.bbjc.bbix.bbjj);
            this.bbjc.lys();
        }
    }
}

