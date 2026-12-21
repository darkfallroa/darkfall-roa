// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

class sqa
extends MouseMotionAdapter {
    final /* synthetic */ spr cyvz;
    final /* synthetic */ spy cywa;

    sqa(spy spy2, spr spr2) {
        this.cywa = spy2;
        this.cyvz = spr2;
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        this.cywa.aax(mouseEvent);
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        this.cywa.aaw(mouseEvent);
    }
}

