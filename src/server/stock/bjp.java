// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class bjp
extends MouseAdapter {
    final /* synthetic */ aoq ii;

    bjp(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Component component;
        if (mouseEvent.getModifiers() == 4) {
            aoq.g(this.ii).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component2 = (Component)mouseEvent.getSource();
            if (component2.equals(this.ii.aMP)) {
                int n2 = this.ii.aMP.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                this.ii.aMP.setRowSelectionInterval(n2, n2);
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (component = (Component)mouseEvent.getSource()).equals(this.ii.aMP)) {
            if (this.ii.aMP.getSelectedColumn() == 2) {
                return;
            }
            int n3 = this.ii.aMP.getSelectedRow();
            cpp cpp2 = ((fnd)this.ii.aMP.getModel()).tR(n3);
            bfr bfr2 = new bfr(cpp2);
            aoq.h(this.ii).aVC().add(bfr2);
            bfr2.setVisible(true);
        }
    }
}

