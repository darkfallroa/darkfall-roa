// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewport;
import spenefett.util.SFDimension;

public class laj
implements ndk {
    static final /* synthetic */ boolean bbaz;
    final /* synthetic */ SFComponentViewport bbba;

    public laj(SFComponentViewport sFComponentViewport) {
        this.bbba = sFComponentViewport;
    }

    @Override
    public final void observeEvent() {
        if (!bbaz && !this.bbba.Initialized) {
            throw new AssertionError();
        }
        this.bbba.aap(SFDimension.HORIZONTAL);
    }

    static {
        bbaz = !SFComponentViewport.class.desiredAssertionStatus();
    }
}

