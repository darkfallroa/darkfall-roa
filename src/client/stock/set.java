// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFHideBackgroundBinding;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding$Mode;

public class set
implements sev {
    final /* synthetic */ SFHideBackgroundBinding cvbz;

    public set(SFHideBackgroundBinding sFHideBackgroundBinding) {
        this.cvbz = sFHideBackgroundBinding;
    }

    @Override
    public SFHideBackgroundBinding$Mode ydd() {
        return this.cvbz.cvbo.sse() ? SFHideBackgroundBinding$Mode.HiddenAlways : (this.cvbz.cvbn.sse() ? SFHideBackgroundBinding$Mode.HiddenInCombat : SFHideBackgroundBinding$Mode.Shown);
    }

    @Override
    public void aab(SFHideBackgroundBinding$Mode sFHideBackgroundBinding$Mode) {
        this.cvbz.cvbo.bqe(sFHideBackgroundBinding$Mode == SFHideBackgroundBinding$Mode.HiddenAlways);
        this.cvbz.cvbn.bqe(sFHideBackgroundBinding$Mode != SFHideBackgroundBinding$Mode.Shown);
    }
}

