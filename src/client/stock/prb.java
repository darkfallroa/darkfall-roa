// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class prb
extends MouseAdapter {
    final /* synthetic */ pqx cbdb;

    prb(pqx pqx2) {
        this.cbdb = pqx2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            this.cbdb.cbcu.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.cbdb.cbct)) {
                int n = this.cbdb.cbct.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                int n2 = this.cbdb.cbct.getSelectedRowCount();
                if (n2 == 0) {
                    this.cbdb.cbct.setRowSelectionInterval(n, n);
                }
            } else {
                nhv.aav(4, this.getClass().getName(), "Selected popup area is not over a JTable");
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.cbdb.cbct)) {
                int n = this.cbdb.cbct.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                this.cbdb.abq(((prd)this.cbdb.cbct.getModel()).edv(n));
            } else {
                nhv.aav(4, this.getClass().getName(), "Selected popup area is not over a JTable");
            }
        }
    }
}

