// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oxe
extends MouseAdapter {
    final /* synthetic */ oxc byym;

    oxe(oxc oxc2) {
        this.byym = oxc2;
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        this.byym.byya = true;
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        if (!this.byym.byyd) {
            this.byym.byyb = "";
        }
        this.byym.byya = false;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (!this.byym.byyd) {
            if (mouseEvent.getButton() == 1) {
                this.byym.aaa(mouseEvent.getPoint(), true);
            } else if (mouseEvent.getButton() == 3) {
                this.byym.aaa(mouseEvent.getPoint(), false);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            if (mouseEvent.getClickCount() == 1 && this.byym.byyd) {
                this.byym.byye = mouseEvent.getPoint();
            }
        } else if (mouseEvent.getButton() == 3 && this.byym.byyh) {
            if (this.byym.byyd) {
                this.byym.byyd = false;
                this.byym.byye = null;
                this.byym.byyf.clear();
            } else {
                this.byym.bygo = null;
                this.byym.byyd = true;
            }
        }
    }
}

