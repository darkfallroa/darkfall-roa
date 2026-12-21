// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewport;
import spenefett.util.SFDimension;

public class lak
implements ndk {
    static final /* synthetic */ boolean bbbb;
    final /* synthetic */ SFComponentViewport bbbc;

    public lak(SFComponentViewport sFComponentViewport) {
        this.bbbc = sFComponentViewport;
    }

    @Override
    public final void observeEvent() {
        if (!bbbb && !this.bbbc.Initialized) {
            throw new AssertionError();
        }
        this.bbbc.aap(SFDimension.VERTICAL);
    }

    static {
        bbbb = !SFComponentViewport.class.desiredAssertionStatus();
    }
}

