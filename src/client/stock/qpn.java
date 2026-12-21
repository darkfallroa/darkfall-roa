// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class qpn
implements ndk {
    final /* synthetic */ SFGuiDarkfall cgyt;

    public qpn(SFGuiDarkfall sFGuiDarkfall) {
        this.cgyt = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (this.cgyt.cris) {
            return;
        }
        if (this.cgyt.criu < 0.0) {
            this.cgyt.axkj.rym().aaa(true, this.cgyt.criw);
        }
        this.cgyt.criu = this.cgyt.axkj.ryj();
    }
}

