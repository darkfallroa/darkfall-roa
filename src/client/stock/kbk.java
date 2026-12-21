// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFDragDropServer;
import spenefett.gui.framework.SFDragDropServer$STATE;

public class kbk
implements ndk {
    static final /* synthetic */ boolean axjh;
    final /* synthetic */ SFDragDropServer axji;

    public kbk(SFDragDropServer sFDragDropServer) {
        this.axji = sFDragDropServer;
    }

    @Override
    public final void observeEvent() {
        if (this.axji.axix == SFDragDropServer$STATE.IDLE) {
            return;
        }
        if (this.axji.axiz != null && !this.axji.axiz.ouu()) {
            this.axji.oyl();
            if (!axjh && this.axji.axiz != null && !this.axji.axiz.ouu()) {
                throw new AssertionError();
            }
        }
    }

    static {
        axjh = !SFDragDropServer.class.desiredAssertionStatus();
    }
}

