// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hpq
implements ndk {
    static final /* synthetic */ boolean anwo;
    final /* synthetic */ SFGuiDarkfall anwp;

    public hpq(SFGuiDarkfall sFGuiDarkfall) {
        this.anwp = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!anwo && !this.anwp.amkw) {
            throw new AssertionError();
        }
        this.anwp.anur.mgs();
    }

    static {
        anwo = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

