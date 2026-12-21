// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqe
implements ndk {
    static final /* synthetic */ boolean anxm;
    final /* synthetic */ SFGuiDarkfall anxn;

    public hqe(SFGuiDarkfall sFGuiDarkfall) {
        this.anxn = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!anxm && this.anxn.anwh == null) {
            throw new AssertionError();
        }
        this.anxn.anvb.mdu().bqe(this.anxn.anwh.mqr());
        this.anxn.anwh = null;
    }

    static {
        anxm = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

