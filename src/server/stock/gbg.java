// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.util.EventObject;
import java.util.Vector;
import javax.swing.JSlider;
import javax.swing.JTable;
import javax.swing.event.CellEditorListener;
import javax.swing.event.ChangeEvent;
import javax.swing.table.TableCellEditor;

class gbg
extends JSlider
implements TableCellEditor {
    protected transient Vector listeners = new Vector();
    protected transient int hcF;
    protected transient boolean hcG;
    final /* synthetic */ aoq ii;

    public gbg(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public Component getTableCellEditorComponent(JTable jTable, Object object, boolean bl2, int n2, int n3) {
        if (object == null) {
            return this;
        }
        if (object instanceof Number) {
            int n4 = ((Number)object).intValue();
            this.setValue(n4);
        } else {
            this.setValue(0);
        }
        jTable.setRowSelectionInterval(n2, n2);
        jTable.setColumnSelectionInterval(n3, n3);
        this.hcF = this.getValue();
        this.hcG = true;
        return this;
    }

    @Override
    public void cancelCellEditing() {
        this.fireEditingCanceled();
        this.hcG = false;
    }

    @Override
    public Object getCellEditorValue() {
        return new Integer(this.getValue());
    }

    @Override
    public void setValue(int n2) {
        super.setValue(n2);
        int n3 = this.listeners.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            fum fum2;
            cpp cpp2;
            if (!(this.listeners.get(i2) instanceof fum) || (cpp2 = (fum2 = (fum)this.listeners.get(i2)).aWD()) == null) continue;
            cpp2.me(n2);
        }
        aoq.d(this.ii);
        dkh.c(0, this.getClass().getSimpleName(), "setValue() " + n2);
    }

    @Override
    public boolean isCellEditable(EventObject eventObject) {
        return true;
    }

    @Override
    public boolean shouldSelectCell(EventObject eventObject) {
        return true;
    }

    @Override
    public boolean stopCellEditing() {
        this.fireEditingStopped();
        this.hcG = false;
        return true;
    }

    @Override
    public void addCellEditorListener(CellEditorListener cellEditorListener) {
        this.listeners.addElement(cellEditorListener);
    }

    @Override
    public void removeCellEditorListener(CellEditorListener cellEditorListener) {
        this.listeners.removeElement(cellEditorListener);
    }

    protected void fireEditingCanceled() {
        this.setValue(this.hcF);
        ChangeEvent changeEvent = new ChangeEvent(this);
        int n2 = this.listeners.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ((CellEditorListener)this.listeners.elementAt(i2)).editingCanceled(changeEvent);
        }
    }

    protected void fireEditingStopped() {
        ChangeEvent changeEvent = new ChangeEvent(this);
        int n2 = this.listeners.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ((CellEditorListener)this.listeners.elementAt(i2)).editingStopped(changeEvent);
            aoq.d(this.ii);
        }
    }
}

