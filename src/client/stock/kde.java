// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFStateTransitor;

public class kde
implements ndk {
    static final /* synthetic */ boolean axrf;
    final /* synthetic */ SFStateTransitor axrg;

    public kde(SFStateTransitor sFStateTransitor) {
        this.axrg = sFStateTransitor;
    }

    @Override
    public final void observeEvent() {
        if (!axrf && !this.axrg.amkw) {
            throw new AssertionError();
        }
        if (!axrf && !this.axrg.pcj()) {
            throw new AssertionError();
        }
        this.axrg.aaa(this.axrg.axqy.withoutTransition());
    }

    static {
        axrf = !SFStateTransitor.class.desiredAssertionStatus();
    }
}

