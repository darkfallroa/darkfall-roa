// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPersistentStore$Direction;

public class htl
implements ndk {
    static final /* synthetic */ boolean aokt;
    final /* synthetic */ SFGuiManagerDarkfall aoku;

    public htl(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aoku = sFGuiManagerDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!aokt && !SFGuiManagerDarkfall.aaf(this.aoku)) {
            throw new AssertionError();
        }
        this.aoku.aac(SFPersistentStore$Direction.OUTPUT);
    }

    static {
        aokt = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

