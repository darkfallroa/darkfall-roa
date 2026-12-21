// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JSlider;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

class ff
extends JSlider
implements TableCellRenderer {
    final /* synthetic */ aoq ii;

    public ff(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        this.setValue(object instanceof Number ? ((Number)object).intValue() : 0);
        return this;
    }
}

