// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
class ez
extends JLabel
implements TableCellRenderer {
    final /* synthetic */ bqa if;

    public ez(bqa bqa2) {
        this.if = bqa2;
        this.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        kof kof2 = ((ayh)jTable.getModel()).gy(n2);
        if (!bl2) {
            this.setBackground(Color.white);
        }
        if (kof2 == null) {
            this.setBackground(Color.red);
            this.setText("---INVALID---");
            return this;
        }
        switch (kof2.getObjectType()) {
            case 41: {
                this.setBackground(new Color(0.7f, 0.7f, 0.7f));
                break;
            }
            case 28: {
                this.setBackground(new Color(0.3f, 1.0f, 0.3f));
            }
        }
        String string = object == null ? "null" : object.toString();
        this.setText(string);
        if (bl2) {
            this.setBackground(Color.magenta);
        }
        return this;
    }
}

