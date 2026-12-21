// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.table.JTableHeader;

public class kfw
extends MouseAdapter {
    JTableHeader header;
    bmg kpJ;

    public kfw(JTableHeader jTableHeader, bmg bmg2) {
        this.header = jTableHeader;
        this.kpJ = bmg2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        int n2 = this.header.columnAtPoint(mouseEvent.getPoint());
        int n3 = this.header.getTable().convertColumnIndexToModel(n2);
        this.kpJ.iu(n2);
        this.kpJ.iv(n2);
        this.header.repaint();
        if (this.header.getTable().isEditing()) {
            this.header.getTable().getCellEditor().stopCellEditing();
        }
        boolean bl2 = 1 == this.kpJ.getState(n2);
        ((ggy)this.header.getTable().getModel()).c(n3, bl2);
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        int n2 = this.header.columnAtPoint(mouseEvent.getPoint());
        this.kpJ.iu(-1);
        this.header.repaint();
    }
}

