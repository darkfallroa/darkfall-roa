// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPersistentStore$Direction;

public class htk
implements ndk {
    static final /* synthetic */ boolean aokr;
    final /* synthetic */ SFGuiManagerDarkfall aoks;

    public htk(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aoks = sFGuiManagerDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!aokr && !SFGuiManagerDarkfall.aae(this.aoks)) {
            throw new AssertionError();
        }
        this.aoks.aac(SFPersistentStore$Direction.OUTPUT);
    }

    static {
        aokr = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

