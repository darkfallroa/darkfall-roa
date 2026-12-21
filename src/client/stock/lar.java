// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewslit;

public class lar
implements ndk {
    static final /* synthetic */ boolean bbcb;
    final /* synthetic */ SFComponentViewslit bbcc;

    public lar(SFComponentViewslit sFComponentViewslit) {
        this.bbcc = sFComponentViewslit;
    }

    @Override
    public final void observeEvent() {
        if (!bbcb && !this.bbcc.Initialized) {
            throw new AssertionError();
        }
        this.bbcc.psb();
    }

    static {
        bbcb = !SFComponentViewslit.class.desiredAssertionStatus();
    }
}

