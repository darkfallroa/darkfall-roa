// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFHideBackgroundBinding$Mode;

public class ser
implements ndk {
    final /* synthetic */ sev cvbw;
    final /* synthetic */ SFHideBackgroundBinding$Mode cvbx;

    public ser(sev sev2, SFHideBackgroundBinding$Mode sFHideBackgroundBinding$Mode) {
        this.cvbw = sev2;
        this.cvbx = sFHideBackgroundBinding$Mode;
    }

    @Override
    public final void observeEvent() {
        this.cvbw.aab(this.cvbx);
    }
}

