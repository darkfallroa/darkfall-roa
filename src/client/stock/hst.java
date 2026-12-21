// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hst
implements ndk {
    static final /* synthetic */ boolean aojp;
    final /* synthetic */ SFGuiManagerDarkfall aojq;

    public hst(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aojq = sFGuiManagerDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!aojp && !SFGuiManagerDarkfall.aab(this.aojq)) {
            throw new AssertionError();
        }
        if (this.aojq.aois == null) {
            return;
        }
        int n = nsf.sum().getFileTime("xml-files/client/gui/gui_config.xml");
        if (n <= this.aojq.aoir) {
            return;
        }
        this.aojq.aoiq = true;
    }

    static {
        aojp = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

