// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentTargeting;

public class ixu
implements ndk {
    static final /* synthetic */ boolean cjpz;
    final /* synthetic */ SFComponentTargeting ceej;

    public ixu(SFComponentTargeting sFComponentTargeting) {
        this.ceej = sFComponentTargeting;
    }

    @Override
    public final void observeEvent() {
        if (!cjpz && !this.ceej.Initialized) {
            throw new AssertionError();
        }
        this.ceej.nny();
        this.ceej.imx();
    }

    static {
        cjpz = !SFComponentTargeting.class.desiredAssertionStatus();
    }
}

