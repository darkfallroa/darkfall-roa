// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class goo
extends MouseAdapter {
    final /* synthetic */ con eIe;

    goo(con con2) {
        this.eIe = con2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            esx esx2;
            int n2 = con.c((con)this.eIe).locationToIndex(mouseEvent.getPoint());
            if (n2 == -1) {
                return;
            }
            esx2.setSelected(!(esx2 = (esx)con.c((con)this.eIe).getModel().getElementAt(n2)).isSelected());
            Rectangle rectangle = con.c((con)this.eIe).getCellBounds(n2, n2);
            con.c((con)this.eIe).repaint(rectangle);
        } else if (mouseEvent.getButton() == 3) {
            this.eIe.jWX.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
        }
    }
}

