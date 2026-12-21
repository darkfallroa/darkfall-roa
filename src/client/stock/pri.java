// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class pri
extends MouseAdapter {
    final /* synthetic */ prf cbdp;

    pri(prf prf2) {
        this.cbdp = prf2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Component component;
        if (mouseEvent.getModifiers() == 4) {
            this.cbdp.cbdg.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component2 = (Component)mouseEvent.getSource();
            if (component2.equals(this.cbdp.cbdi)) {
                int n = this.cbdp.cbdi.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                int n2 = this.cbdp.cbdi.getSelectedRowCount();
                if (n2 == 0) {
                    this.cbdp.cbdi.setRowSelectionInterval(n, n);
                }
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (component = (Component)mouseEvent.getSource()).equals(this.cbdp.cbdi)) {
            this.cbdp.ucc();
        }
    }
}

