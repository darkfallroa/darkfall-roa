// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

class br
extends JLabel
implements TableCellRenderer {
    final /* synthetic */ bep cw;

    public br(bep bep2) {
        this.cw = bep2;
        this.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        ehf ehf2 = ((kmv)jTable.getModel()).HC(n2);
        if (!bl2) {
            this.setBackground(Color.white);
        }
        if (!ehf2.aCM().equals(ehf2.aCN())) {
            this.setBackground(Color.red);
        }
        if (ehf2.aCN().equals("n/a")) {
            this.setBackground(Color.orange);
        }
        String string = object == null ? "null" : object.toString();
        this.setText(string);
        if (bl2) {
            this.setBackground(Color.lightGray);
        }
        return this;
    }
}

