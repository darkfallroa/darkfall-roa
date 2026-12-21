// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class qke
extends kay {
    private final ndk cfkx;

    qke(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize, SFComponent sFComponent, ndk ndk2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, sFSize);
        this.cfkx = ndk2;
        this.aal(sFComponent);
    }

    @Override
    public void lyq() {
        if (this.aaa(this.ovk(), SFComponent.class) == null) {
            this.cfkx.observeEvent();
            return;
        }
        super.lyq();
    }
}

