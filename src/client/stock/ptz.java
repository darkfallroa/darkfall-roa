// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.util.Vector;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class ptz
extends JComboBox
implements TableCellRenderer {
    final /* synthetic */ psb cbnf;

    public ptz(psb psb2, Vector vector) {
        this.cbnf = psb2;
        super(vector);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        this.setSelectedItem(object);
        return this;
    }
}

