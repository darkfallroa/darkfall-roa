// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;

class hig
implements ndk {
    public int akyg;
    private SFControlButton alce = null;
    private boolean alcf;
    final /* synthetic */ hib alcg;

    hig(hib hib2, int n) {
        this.alcg = hib2;
        this.akyg = n;
    }

    @Override
    public final void observeEvent() {
        if (this.alcf) {
            this.alce.bga(true);
        }
        if (this.akyg != 0) {
            this.alcg.cwp(this.akyg);
        }
    }

    public void aaa(SFControlButton sFControlButton) {
        this.alce = sFControlButton;
    }
}

