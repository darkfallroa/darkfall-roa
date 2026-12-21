// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hpt
implements ndk {
    static final /* synthetic */ boolean cgyp;
    final /* synthetic */ SFGuiDarkfall anwu;

    public hpt(SFGuiDarkfall sFGuiDarkfall) {
        this.anwu = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!cgyp && !this.anwu.amkw) {
            throw new AssertionError();
        }
        this.anwu.mgs();
        this.anwu.xts();
    }

    static {
        cgyp = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

