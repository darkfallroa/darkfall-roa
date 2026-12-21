// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JSlider;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

class okw
extends JSlider
implements TableCellRenderer {
    final /* synthetic */ oka bxma;

    public okw(oka oka2) {
        this.bxma = oka2;
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        this.setValue(object instanceof Number ? ((Number)object).intValue() : 0);
        return this;
    }
}

