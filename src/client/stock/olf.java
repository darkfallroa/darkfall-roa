// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;

public class olf
extends JLabel {
    boolean atnt;
    boolean bxnd;
    final /* synthetic */ ole bxne;

    public olf(ole ole2) {
        this.bxne = ole2;
    }

    @Override
    public void setBackground(Color color) {
        if (color instanceof ColorUIResource) {
            color = null;
        }
        super.setBackground(color);
    }

    @Override
    public void paint(Graphics graphics) {
        String string = this.getText();
        if (string != null && 0 < string.length()) {
            if (this.atnt) {
                graphics.setColor(UIManager.getColor("Tree.selectionBackground"));
            } else {
                graphics.setColor(UIManager.getColor("Tree.textBackground"));
            }
            Dimension dimension = this.getPreferredSize();
            int n = 0;
            Icon icon = this.getIcon();
            if (icon != null) {
                n = icon.getIconWidth() + Math.max(0, this.getIconTextGap() - 1);
            }
            graphics.fillRect(n, 0, dimension.width - 1 - n, dimension.height);
            if (this.bxnd) {
                graphics.setColor(UIManager.getColor("Tree.selectionBorderColor"));
                graphics.drawRect(n, 0, dimension.width - 1 - n, dimension.height - 1);
            }
        }
        super.paint(graphics);
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension dimension = super.getPreferredSize();
        if (dimension != null) {
            dimension = new Dimension(dimension.width + 3, dimension.height);
        }
        return dimension;
    }

    public void aap(boolean bl) {
        this.atnt = bl;
    }

    public void bbo(boolean bl) {
        this.bxnd = bl;
    }
}

