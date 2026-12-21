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

class okq
extends JLabel
implements TableCellRenderer {
    Border bxlo = null;
    Border bxlp = null;
    boolean bxlq = true;
    final /* synthetic */ oka bxlr;

    public okq(oka oka2, boolean bl) {
        this.bxlr = oka2;
        this.bxlq = bl;
        this.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        this.setBackground((Color)object);
        if (this.bxlq) {
            if (bl) {
                if (this.bxlp == null) {
                    this.bxlp = BorderFactory.createMatteBorder(2, 5, 2, 5, jTable.getSelectionBackground());
                }
                this.setBorder(this.bxlp);
            } else {
                if (this.bxlo == null) {
                    this.bxlo = BorderFactory.createMatteBorder(2, 5, 2, 5, jTable.getBackground());
                }
                this.setBorder(this.bxlo);
            }
        }
        return this;
    }
}

