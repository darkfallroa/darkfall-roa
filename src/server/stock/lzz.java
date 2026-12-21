// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.util.Vector;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class lzz
extends JComboBox
implements TableCellRenderer {
    final /* synthetic */ clw cFm;

    public lzz(clw clw2, Vector vector) {
        this.cFm = clw2;
        super(vector);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        this.setSelectedItem(object);
        return this;
    }
}

