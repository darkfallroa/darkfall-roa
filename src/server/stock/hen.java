// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class hen
extends MouseAdapter {
    final /* synthetic */ bwc aze;

    private hen(bwc bwc2) {
        this.aze = bwc2;
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        bwc.b(this.aze, true);
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        bwc.b(this.aze, false);
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 3) {
            bwc.i(this.aze);
        }
    }

    /* synthetic */ hen(bwc bwc2, kid kid2) {
        this(bwc2);
    }
}

