// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentTargeting;

public class ixs
implements ndk {
    static final /* synthetic */ boolean asqe;
    final /* synthetic */ SFComponentTargeting asqf;

    public ixs(SFComponentTargeting sFComponentTargeting) {
        this.asqf = sFComponentTargeting;
    }

    @Override
    public final void observeEvent() {
        if (!asqe && !this.asqf.Initialized) {
            throw new AssertionError();
        }
        this.asqf.yjc();
        float f = this.asqf.noz().aogf.vce();
        int n = (int)Math.ceil(f);
        if (n != this.asqf.cfqc) {
            this.asqf.cfqc = n;
            this.asqf.imx();
        }
    }

    static {
        asqe = !SFComponentTargeting.class.desiredAssertionStatus();
    }
}

