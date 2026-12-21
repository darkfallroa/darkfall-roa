// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentTargeting;

public class ixt
implements ndk {
    static final /* synthetic */ boolean cfqe;
    final /* synthetic */ SFComponentTargeting asqg;

    public ixt(SFComponentTargeting sFComponentTargeting) {
        this.asqg = sFComponentTargeting;
    }

    @Override
    public final void observeEvent() {
        if (!cfqe && !this.asqg.Initialized) {
            throw new AssertionError();
        }
        this.asqg.imx();
    }

    static {
        cfqe = !SFComponentTargeting.class.desiredAssertionStatus();
    }
}

