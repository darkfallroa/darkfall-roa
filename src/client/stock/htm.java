// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPersistentStore$Direction;

public class htm
implements ndk {
    static final /* synthetic */ boolean aokv;
    final /* synthetic */ SFGuiManagerDarkfall aokw;

    public htm(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aokw = sFGuiManagerDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!aokv && !SFGuiManagerDarkfall.aag(this.aokw)) {
            throw new AssertionError();
        }
        if (this.aokw.aogv.avbx.jkl) {
            return;
        }
        this.aokw.aac(SFPersistentStore$Direction.OUTPUT);
    }

    static {
        aokv = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

