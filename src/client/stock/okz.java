// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.table.JTableHeader;

public class okz
extends MouseAdapter {
    JTableHeader bxmj;
    ola bxmk;

    public okz(JTableHeader jTableHeader, ola ola2) {
        this.bxmj = jTableHeader;
        this.bxmk = ola2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        int n = this.bxmj.columnAtPoint(mouseEvent.getPoint());
        int n2 = this.bxmj.getTable().convertColumnIndexToModel(n);
        this.bxmk.ecq(n);
        this.bxmk.ecr(n);
        this.bxmj.repaint();
        if (this.bxmj.getTable().isEditing()) {
            this.bxmj.getTable().getCellEditor().stopCellEditing();
        }
        boolean bl = 1 == this.bxmk.ecs(n);
        ((olb)this.bxmj.getTable().getModel()).acc(n2, bl);
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        int n = this.bxmj.columnAtPoint(mouseEvent.getPoint());
        this.bxmk.ecq(-1);
        this.bxmj.repaint();
    }
}

