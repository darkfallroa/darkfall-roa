// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oku
extends MouseAdapter {
    final /* synthetic */ oka bxlv;

    oku(oka oka2) {
        this.bxlv = oka2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Component component;
        if (mouseEvent.getModifiers() == 4) {
            this.bxlv.bxko.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component2 = (Component)mouseEvent.getSource();
            if (component2.equals(this.bxlv.bxkp)) {
                int n = this.bxlv.bxkp.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                this.bxlv.bxkp.setRowSelectionInterval(n, n);
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (component = (Component)mouseEvent.getSource()).equals(this.bxlv.bxkp)) {
            if (this.bxlv.bxkp.getSelectedColumn() == 2) {
                return;
            }
            int n = this.bxlv.bxkp.getSelectedRow();
            oju oju2 = ((ojs)this.bxlv.bxkp.getModel()).ecn(n);
            ojv ojv2 = new ojv(oju2);
            this.bxlv.bwdk.tdt().add(ojv2);
            ojv2.setVisible(true);
        }
    }
}

