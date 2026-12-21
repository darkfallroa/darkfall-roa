// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oje
extends MouseAdapter {
    final /* synthetic */ oip bxic;

    oje(oip oip2) {
        this.bxic = oip2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            this.bxic.bxgt = this.bxic.bxgv.getFirstCellForLocation(mouseEvent.getX(), mouseEvent.getY());
            if (this.bxic.bxgt != null) {
                this.bxic.bxgt = this.bxic.bxgv.getSelectionCell();
                this.bxic.bxgu.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            } else {
                nhv.brk("POPUP NOT POPUP");
            }
        }
    }
}

