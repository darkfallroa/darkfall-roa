// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewport;

public class lal
implements ndk {
    static final /* synthetic */ boolean bbbd;
    final /* synthetic */ SFComponentViewport bbbe;

    public lal(SFComponentViewport sFComponentViewport) {
        this.bbbe = sFComponentViewport;
    }

    @Override
    public final void observeEvent() {
        if (!bbbd && !this.bbbe.Initialized) {
            throw new AssertionError();
        }
        this.bbbe.prz();
    }

    static {
        bbbd = !SFComponentViewport.class.desiredAssertionStatus();
    }
}

