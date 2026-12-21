// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFDragDropServer;
import spenefett.gui.framework.SFDragDropServer$STATE;

public class kbj
implements ndk {
    static final /* synthetic */ boolean axjf;
    final /* synthetic */ SFDragDropServer axjg;

    public kbj(SFDragDropServer sFDragDropServer) {
        this.axjg = sFDragDropServer;
    }

    @Override
    public final void observeEvent() {
        if (!axjf && this.axjg.axix == SFDragDropServer$STATE.IDLE) {
            throw new AssertionError();
        }
        this.axjg.otm();
    }

    static {
        axjf = !SFDragDropServer.class.desiredAssertionStatus();
    }
}

