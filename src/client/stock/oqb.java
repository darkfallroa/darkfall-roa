// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

class oqb
implements MouseMotionListener {
    final /* synthetic */ ops bygh;
    final /* synthetic */ oqa bygi;

    oqb(oqa oqa2, ops ops2) {
        this.bygi = oqa2;
        this.bygh = ops2;
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        int n = (int)mouseEvent.getPoint().getX();
        if (n < 0) {
            n = 0;
        }
        if (n > this.bygi.getWidth() - 1) {
            n = this.bygi.getWidth() - 1;
        }
        if (this.bygi.byge) {
            this.bygi.bygg.byft = n;
        } else if (this.bygi.bygf) {
            this.bygi.bygg.byfu = n;
        }
        if (this.bygi.byge || this.bygi.bygf) {
            this.bygi.repaint();
        }
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
    }
}

