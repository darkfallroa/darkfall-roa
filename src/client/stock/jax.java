// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentVitalstats;

public class jax
implements ndk {
    static final /* synthetic */ boolean atco;
    final /* synthetic */ SFComponentVitalstats atcp;

    public jax(SFComponentVitalstats sFComponentVitalstats) {
        this.atcp = sFComponentVitalstats;
    }

    @Override
    public final void observeEvent() {
        if (!atco && !this.atcp.Initialized) {
            throw new AssertionError();
        }
        this.atcp.nrr();
    }

    static {
        atco = !SFComponentVitalstats.class.desiredAssertionStatus();
    }
}

