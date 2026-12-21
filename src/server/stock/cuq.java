// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class cuq
extends MouseAdapter {
    final /* synthetic */ aia dTr;

    cuq(aia aia2) {
        this.dTr = aia2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            this.dTr.azl = aia.a(this.dTr).getFirstCellForLocation(mouseEvent.getX(), mouseEvent.getY());
            if (this.dTr.azl != null) {
                this.dTr.azl = aia.a(this.dTr).getSelectionCell();
                aia.f(this.dTr).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            } else {
                dkh.print("POPUP NOT POPUP");
            }
        }
    }
}

