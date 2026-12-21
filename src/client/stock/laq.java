// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewslit;

public class laq
implements ndk {
    static final /* synthetic */ boolean bbbz;
    final /* synthetic */ SFComponentViewslit bbca;

    public laq(SFComponentViewslit sFComponentViewslit) {
        this.bbca = sFComponentViewslit;
    }

    @Override
    public final void observeEvent() {
        if (!bbbz && !this.bbca.Initialized) {
            throw new AssertionError();
        }
        this.bbca.psb();
    }

    static {
        bbbz = !SFComponentViewslit.class.desiredAssertionStatus();
    }
}

