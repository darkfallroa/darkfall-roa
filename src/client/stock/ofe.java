// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

class ofe
extends JLabel
implements TableCellRenderer {
    final /* synthetic */ ofd bwzm;

    public ofe(ofd ofd2) {
        this.bwzm = ofd2;
        this.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        off off2 = ((ofg)jTable.getModel()).ech(n);
        if (!bl) {
            this.setBackground(Color.white);
        }
        if (!off2.tjr().equals(off2.tjs())) {
            this.setBackground(Color.red);
        }
        if (off2.tjs().equals("n/a")) {
            this.setBackground(Color.orange);
        }
        String string = object == null ? "null" : object.toString();
        this.setText(string);
        if (bl) {
            this.setBackground(Color.lightGray);
        }
        return this;
    }
}

