// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class peu
extends MouseAdapter {
    final /* synthetic */ ped bzut;

    peu(ped ped2) {
        this.bzut = ped2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        int n;
        nhv.aav(0, this.getClass().getName(), "mousePressed() : MousePressed");
        if (mouseEvent.getModifiers() == 4) {
            this.bzut.bzrf.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.bzut.bzre)) {
                int n2 = this.bzut.bzre.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                int n3 = this.bzut.bzre.getSelectedRowCount();
                if (n3 == 0) {
                    this.bzut.bzre.setRowSelectionInterval(n2, n2);
                }
            }
        } else if (mouseEvent.getModifiers() != 16 || mouseEvent.getClickCount() != 2 || !mouseEvent.getComponent().equals(this.bzut.bzre) || (n = this.bzut.bzre.getSelectedRow()) != -1) {
            // empty if block
        }
    }
}

