// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentTargeting;

public class ixr
implements ndk {
    static final /* synthetic */ boolean asqc;
    final /* synthetic */ SFComponentTargeting asqd;

    public ixr(SFComponentTargeting sFComponentTargeting) {
        this.asqd = sFComponentTargeting;
    }

    @Override
    public final void observeEvent() {
        if (!asqc && !this.asqd.Initialized) {
            throw new AssertionError();
        }
        double d = this.asqd.aspn.skn();
        double d2 = d * (double)this.asqd.npa().amua;
        d2 = Math.sin(d2);
        if (!(asqc || d2 >= -1.0 && d2 <= 1.0)) {
            throw new AssertionError();
        }
        d2 = Math.abs(d2);
        this.asqd.ate((float)d2);
    }

    static {
        asqc = !SFComponentTargeting.class.desiredAssertionStatus();
    }
}

