// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

class pvm
extends JLabel
implements TableCellRenderer {
    final /* synthetic */ pvh cbqf;

    public pvm(pvh pvh2) {
        this.cbqf = pvh2;
        this.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        dxg dxg2 = ((pvp)jTable.getModel()).edz(n);
        if (!bl) {
            this.setBackground(Color.white);
        }
        if (!dxg2.isActive()) {
            this.setBackground(Color.orange);
        }
        if (dxg2.btd()) {
            this.setBackground(Color.red);
        }
        switch (dxg2.kca()) {
            case 2: {
                this.setBackground(new Color(1.0f, 0.8f, 0.8f));
                break;
            }
            case 3: {
                this.setBackground(new Color(0.7f, 0.7f, 1.0f));
                break;
            }
            case 5: {
                this.setBackground(new Color(0.8f, 0.8f, 1.0f));
                break;
            }
            case 13: {
                this.setBackground(new Color(1.0f, 1.0f, 0.55f));
                break;
            }
            case 7: {
                this.setBackground(Color.ORANGE);
                break;
            }
            case 9: {
                this.setBackground(Color.GREEN);
            }
        }
        String string = object == null ? "null" : object.toString();
        this.setText(string);
        if (bl) {
            this.setBackground(Color.magenta);
        }
        return this;
    }
}

