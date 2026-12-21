// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class fkg
extends MouseAdapter {
    final /* synthetic */ kea dEo;

    fkg(kea kea2) {
        this.dEo = kea2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        int n2;
        dkh.c(0, this.getClass().getName(), "mousePressed() : MousePressed");
        if (mouseEvent.getModifiers() == 4) {
            kea.o(this.dEo).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(kea.l(this.dEo))) {
                int n3 = kea.l(this.dEo).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                int n4 = kea.l(this.dEo).getSelectedRowCount();
                if (n4 == 0) {
                    kea.l(this.dEo).setRowSelectionInterval(n3, n3);
                }
            }
        } else if (mouseEvent.getModifiers() != 16 || mouseEvent.getClickCount() != 2 || !mouseEvent.getComponent().equals(kea.l(this.dEo)) || (n2 = kea.l(this.dEo).getSelectedRow()) != -1) {
            // empty if block
        }
    }
}

