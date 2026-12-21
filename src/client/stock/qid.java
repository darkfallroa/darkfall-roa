// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class qid
implements ndk {
    static final /* synthetic */ boolean cgyr;
    final /* synthetic */ SFGuiDarkfall cezf;

    public qid(SFGuiDarkfall sFGuiDarkfall) {
        this.cezf = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!cgyr && !this.cezf.amkw) {
            throw new AssertionError();
        }
        this.cezf.mgc();
    }

    static {
        cgyr = !SFGuiDarkfall.class.desiredAssertionStatus();
    }
}

