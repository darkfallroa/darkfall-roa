// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class htj
implements ndk {
    static final /* synthetic */ boolean aokp;
    final /* synthetic */ SFGuiManagerDarkfall aokq;

    public htj(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aokq = sFGuiManagerDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!aokp && !SFGuiManagerDarkfall.aad(this.aokq)) {
            throw new AssertionError();
        }
        boolean bl = this.aokq.aofn.mct().sse();
        this.aokq.aofi.bhn(bl);
    }

    static {
        aokp = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

