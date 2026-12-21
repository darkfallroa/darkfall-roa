// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFStateTransitor;

public class kdd
implements ndk {
    static final /* synthetic */ boolean axrd;
    final /* synthetic */ SFStateTransitor axre;

    public kdd(SFStateTransitor sFStateTransitor) {
        this.axre = sFStateTransitor;
    }

    @Override
    public final void observeEvent() {
        if (!axrd && !this.axre.amkw) {
            throw new AssertionError();
        }
        if (!axrd && !this.axre.pcj()) {
            throw new AssertionError();
        }
        this.axre.axqz = this.axre.axqw.sft();
        if (!(axrd || this.axre.axqz >= 0.0 && this.axre.axqz <= 1.0)) {
            throw new AssertionError();
        }
        this.axre.ahj(this.axre.axqz);
    }

    static {
        axrd = !SFStateTransitor.class.desiredAssertionStatus();
    }
}

