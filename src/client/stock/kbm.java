// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFDragDropServer;

public class kbm
implements ndk {
    static final /* synthetic */ boolean axjk;
    final /* synthetic */ SFDragDropServer axjl;

    public kbm(SFDragDropServer sFDragDropServer) {
        this.axjl = sFDragDropServer;
    }

    @Override
    public final void observeEvent() {
        switch (this.axjl.axix.ordinal()) {
            case 1: 
            case 2: {
                if (!axjk && this.axjl.axin.pad()) {
                    throw new AssertionError();
                }
                this.axjl.czk();
                break;
            }
        }
    }

    static {
        axjk = !SFDragDropServer.class.desiredAssertionStatus();
    }
}

