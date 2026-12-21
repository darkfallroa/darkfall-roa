// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

class hxk
extends JLabel
implements TableCellRenderer {
    final /* synthetic */ aoq ii;

    public hxk(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        this.setIcon((ImageIcon)object);
        return this;
    }

    @Override
    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        graphics.drawImage(((ImageIcon)this.getIcon()).getImage(), 0, 0, this.getWidth(), this.getHeight(), null);
    }
}

