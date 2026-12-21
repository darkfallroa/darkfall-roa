// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;

public class lco
implements ndn {
    static final /* synthetic */ boolean bbje;
    final /* synthetic */ SFControlButton bbjf;

    public lco(SFControlButton sFControlButton) {
        this.bbjf = sFControlButton;
    }

    @Override
    public final boolean lwu() {
        if (!bbje && !this.bbjf.Initialized) {
            throw new AssertionError();
        }
        if (!this.bbjf.cxcs) {
            return false;
        }
        this.bbjf.lys();
        return true;
    }

    static {
        bbje = !SFControlButton.class.desiredAssertionStatus();
    }
}

