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

class okv
extends JSlider
implements TableCellEditor {
    protected transient Vector bxlw = new Vector();
    protected transient int bxlx;
    protected transient boolean bxly;
    final /* synthetic */ oka bxlz;

    public okv(oka oka2) {
        this.bxlz = oka2;
    }

    @Override
    public Component getTableCellEditorComponent(JTable jTable, Object object, boolean bl, int n, int n2) {
        if (object == null) {
            return this;
        }
        if (object instanceof Number) {
            int n3 = ((Number)object).intValue();
            this.setValue(n3);
        } else {
            this.setValue(0);
        }
        jTable.setRowSelectionInterval(n, n);
        jTable.setColumnSelectionInterval(n2, n2);
        this.bxlx = this.getValue();
        this.bxly = true;
        return this;
    }

    @Override
    public void cancelCellEditing() {
        this.tml();
        this.bxly = false;
    }

    @Override
    public Object getCellEditorValue() {
        return new Integer(this.getValue());
    }

    @Override
    public void setValue(int n) {
        super.setValue(n);
        int n2 = this.bxlw.size();
        for (int i = 0; i < n2; ++i) {
            ojq ojq2;
            oju oju2;
            if (!(this.bxlw.get(i) instanceof ojq) || (oju2 = (ojq2 = (ojq)this.bxlw.get(i)).tlo()) == null) continue;
            oju2.ecp(n);
        }
        this.bxlz.tme();
        nhv.aav(0, this.getClass().getSimpleName(), "setValue() " + n);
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
        this.tmm();
        this.bxly = false;
        return true;
    }

    @Override
    public void addCellEditorListener(CellEditorListener cellEditorListener) {
        this.bxlw.addElement(cellEditorListener);
    }

    @Override
    public void removeCellEditorListener(CellEditorListener cellEditorListener) {
        this.bxlw.removeElement(cellEditorListener);
    }

    protected void tml() {
        this.setValue(this.bxlx);
        ChangeEvent changeEvent = new ChangeEvent(this);
        int n = this.bxlw.size();
        for (int i = 0; i < n; ++i) {
            ((CellEditorListener)this.bxlw.elementAt(i)).editingCanceled(changeEvent);
        }
    }

    protected void tmm() {
        ChangeEvent changeEvent = new ChangeEvent(this);
        int n = this.bxlw.size();
        for (int i = 0; i < n; ++i) {
            ((CellEditorListener)this.bxlw.elementAt(i)).editingStopped(changeEvent);
            this.bxlz.tme();
        }
    }
}

