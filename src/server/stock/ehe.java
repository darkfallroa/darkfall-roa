// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

class ehe
extends JLabel
implements TableCellRenderer {
    final /* synthetic */ zv Lc;

    public ehe(zv zv2) {
        this.Lc = zv2;
        this.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        guv guv2 = ((gha)jTable.getModel()).wd(n2);
        if (!bl2) {
            this.setBackground(Color.white);
        }
        if (!guv2.isActive()) {
            this.setBackground(Color.orange);
        }
        if (guv2.isLocked()) {
            this.setBackground(Color.red);
        }
        switch (guv2.bkB()) {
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
        if (bl2) {
            this.setBackground(Color.magenta);
        }
        return this;
    }
}

