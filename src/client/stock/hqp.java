// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqp
implements ndk {
    static final /* synthetic */ boolean anyf;
    final /* synthetic */ SFGuiDarkfall anyg;

    public hqp(SFGuiDarkfall sFGuiDarkfall) {
        this.anyg = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!anyf && !this.anyg.amkw) {
            throw new AssertionError();
        }
        if (!anyf && this.anyg.anwf == null) {
            throw new AssertionError();
        }
        this.anyg.anwf = null;
    }

    static {
        anyf = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

