// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewport;

public class lam
implements ndk {
    static final /* synthetic */ boolean bbbf;
    final /* synthetic */ SFComponentViewport bbbg;

    public lam(SFComponentViewport sFComponentViewport) {
        this.bbbg = sFComponentViewport;
    }

    @Override
    public final void observeEvent() {
        if (!bbbf && !this.bbbg.Initialized) {
            throw new AssertionError();
        }
        this.bbbg.prz();
    }

    static {
        bbbf = !SFComponentViewport.class.desiredAssertionStatus();
    }
}

