// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqd
implements ndk {
    static final /* synthetic */ boolean anxk;
    final /* synthetic */ SFGuiDarkfall anxl;

    public hqd(SFGuiDarkfall sFGuiDarkfall) {
        this.anxl = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!anxk && this.anxl.anwh == null) {
            throw new AssertionError();
        }
        this.anxl.anvb.mdu().bqe(this.anxl.anwh.mqr());
        this.anxl.anwh.ous();
        this.anxl.anwh = null;
        if (!anxk && this.anxl.anwh != null) {
            throw new AssertionError();
        }
    }

    static {
        anxk = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

