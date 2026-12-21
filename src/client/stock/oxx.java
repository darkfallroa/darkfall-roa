// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

class oxx
extends MouseMotionAdapter {
    final /* synthetic */ oxh bzaq;

    oxx(oxh oxh2) {
        this.bzaq = oxh2;
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        if (this.bzaq.byzl) {
            this.bzaq.aaj(mouseEvent.getPoint());
            this.bzaq.byzi.repaint();
        }
    }
}

