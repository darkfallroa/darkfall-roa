// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class cjt
extends MouseAdapter {
    final /* synthetic */ dzb oF;

    cjt(dzb dzb2) {
        this.oF = dzb2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            dzb.d(this.oF).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(dzb.c(this.oF))) {
                int n2 = dzb.c(this.oF).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                int n3 = dzb.c(this.oF).getSelectedRowCount();
                if (n3 == 0) {
                    dzb.c(this.oF).setRowSelectionInterval(n2, n2);
                }
            } else {
                dkh.c(4, this.getClass().getName(), "Selected popup area is not over a JTable");
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(dzb.c(this.oF))) {
                int n4 = dzb.c(this.oF).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                dzb.a(this.oF, ((hvv)dzb.c(this.oF).getModel()).Bd(n4));
            } else {
                dkh.c(4, this.getClass().getName(), "Selected popup area is not over a JTable");
            }
        }
    }
}

