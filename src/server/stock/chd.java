// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.DefaultCellEditor;
import javax.swing.JTable;
import javax.swing.JTextField;

class chd
extends DefaultCellEditor {
    JTextField dEn;
    final /* synthetic */ kea dEo;

    public chd(kea kea2, JTextField jTextField) {
        this.dEo = kea2;
        super(jTextField);
        this.dEn = null;
        this.dEn = jTextField;
    }

    @Override
    public Object getCellEditorValue() {
        return this.dEn.getText();
    }

    @Override
    public Component getTableCellEditorComponent(JTable jTable, Object object, boolean bl2, int n2, int n3) {
        return super.getTableCellEditorComponent(jTable, object, bl2, n2, n3);
    }

    @Override
    public boolean stopCellEditing() {
        return super.stopCellEditing();
    }
}

