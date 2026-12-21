// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oxw
extends MouseAdapter {
    final /* synthetic */ oxh bzap;

    oxw(oxh oxh2) {
        this.bzap = oxh2;
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        this.bzap.byya = true;
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        this.bzap.byya = false;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 3) {
            this.bzap.ttp();
        }
    }
}

