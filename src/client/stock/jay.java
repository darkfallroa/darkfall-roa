// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentVitalstats;

public class jay
implements ndk {
    static final /* synthetic */ boolean atcq;
    final /* synthetic */ SFComponentVitalstats atcr;

    public jay(SFComponentVitalstats sFComponentVitalstats) {
        this.atcr = sFComponentVitalstats;
    }

    @Override
    public final void observeEvent() {
        if (!atcq && !this.atcr.Initialized) {
            throw new AssertionError();
        }
        this.atcr.nrt();
    }

    static {
        atcq = !SFComponentVitalstats.class.desiredAssertionStatus();
    }
}

