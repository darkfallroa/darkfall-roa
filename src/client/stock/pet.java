// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.DefaultCellEditor;
import javax.swing.JTable;
import javax.swing.JTextField;

class pet
extends DefaultCellEditor {
    JTextField bzur;
    final /* synthetic */ ped bzus;

    public pet(ped ped2, JTextField jTextField) {
        this.bzus = ped2;
        super(jTextField);
        this.bzur = null;
        this.bzur = jTextField;
    }

    @Override
    public Object getCellEditorValue() {
        return this.bzur.getText();
    }

    @Override
    public Component getTableCellEditorComponent(JTable jTable, Object object, boolean bl, int n, int n2) {
        return super.getTableCellEditorComponent(jTable, object, bl, n, n2);
    }

    @Override
    public boolean stopCellEditing() {
        return super.stopCellEditing();
    }
}

