// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
class ehk
extends MouseAdapter {
    final /* synthetic */ bqa if;

    ehk(bqa bqa2) {
        this.if = bqa2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Component component;
        if (mouseEvent.getModifiers() == 4) {
            bqa.b(this.if).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            Component component2 = (Component)mouseEvent.getSource();
            if (component2.equals(bqa.c(this.if))) {
                int n2 = bqa.c(this.if).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                int n3 = bqa.c(this.if).getSelectedRowCount();
                if (n3 == 0) {
                    bqa.c(this.if).setRowSelectionInterval(n2, n2);
                }
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && (component = (Component)mouseEvent.getSource()).equals(bqa.c(this.if))) {
            bqa.d(this.if);
        }
    }
}

