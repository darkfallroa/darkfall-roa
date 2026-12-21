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

class oks
extends JLabel
implements TableCellRenderer {
    final /* synthetic */ oka bxlt;

    public oks(oka oka2) {
        this.bxlt = oka2;
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        this.setIcon((ImageIcon)object);
        return this;
    }

    @Override
    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        graphics.drawImage(((ImageIcon)this.getIcon()).getImage(), 0, 0, this.getWidth(), this.getHeight(), null);
    }
}

