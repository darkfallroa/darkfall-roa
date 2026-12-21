// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class kuo
extends JLabel
implements TableCellRenderer {
    public kuo() {
        this.setOpaque(true);
        this.setBackground(Color.WHITE);
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        if (bl2) {
            this.setBackground(Color.BLUE);
            this.setForeground(Color.WHITE);
            this.setText(((JLabel)object).getText());
        } else {
            this.setBackground(Color.WHITE);
            this.setForeground(Color.BLACK);
            this.setText(((JLabel)object).getText());
        }
        return this;
    }
}

