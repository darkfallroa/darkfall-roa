// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.table.TableCellRenderer;

class jse
extends JLabel
implements TableCellRenderer {
    Border jOZ = null;
    Border jPa = null;
    boolean jPb = true;
    final /* synthetic */ aoq ii;

    public jse(aoq aoq2, boolean bl2) {
        this.ii = aoq2;
        this.jPb = bl2;
        this.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        this.setBackground((Color)object);
        if (this.jPb) {
            if (bl2) {
                if (this.jPa == null) {
                    this.jPa = BorderFactory.createMatteBorder(2, 5, 2, 5, jTable.getSelectionBackground());
                }
                this.setBorder(this.jPa);
            } else {
                if (this.jOZ == null) {
                    this.jOZ = BorderFactory.createMatteBorder(2, 5, 2, 5, jTable.getBackground());
                }
                this.setBorder(this.jOZ);
            }
        }
        return this;
    }
}

