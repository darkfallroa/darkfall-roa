// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

class oxf
extends MouseMotionAdapter {
    final /* synthetic */ oxc byyn;

    oxf(oxc oxc2) {
        this.byyn = oxc2;
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        this.byyn.aaj(mouseEvent.getPoint());
        this.byyn.repaint();
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        this.byyn.aaj(mouseEvent.getPoint());
        if (!this.byyn.byyd) {
            if ((mouseEvent.getModifiers() & 0x10) != 0) {
                this.byyn.aaa(mouseEvent.getPoint(), true);
            } else if ((mouseEvent.getModifiers() & 4) != 0) {
                this.byyn.aaa(mouseEvent.getPoint(), false);
            }
            this.byyn.repaint();
        }
    }
}

