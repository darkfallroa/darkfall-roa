// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewport;

public class lan
implements ndk {
    static final /* synthetic */ boolean bbbh;
    final /* synthetic */ SFComponentViewport bbbi;

    public lan(SFComponentViewport sFComponentViewport) {
        this.bbbi = sFComponentViewport;
    }

    @Override
    public final void observeEvent() {
        if (!bbbh && !this.bbbi.Initialized) {
            throw new AssertionError();
        }
        this.bbbi.prz();
    }

    static {
        bbbh = !SFComponentViewport.class.desiredAssertionStatus();
    }
}

