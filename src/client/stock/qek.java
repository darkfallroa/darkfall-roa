// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentTargeting;

public class qek
implements ndk {
    final /* synthetic */ SFComponentTargeting ceel;

    public qek(SFComponentTargeting sFComponentTargeting) {
        this.ceel = sFComponentTargeting;
    }

    @Override
    public final void observeEvent() {
        if (!this.ceel.Initialized) {
            return;
        }
        this.ceel.uvj();
    }
}

