// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFDarkfallConfig;

public class hte
implements ndk {
    static final /* synthetic */ boolean aokh;
    final /* synthetic */ SFGuiManagerDarkfall aoki;

    public hte(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aoki = sFGuiManagerDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!aokh && !SFGuiManagerDarkfall.aac(this.aoki)) {
            throw new AssertionError();
        }
        SFDarkfallConfig.bpim = this.aoki.aofn.mco().sse();
    }

    static {
        aokh = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

