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

public class jn
extends JLabel {
    boolean isSelected;
    boolean hasFocus;
    final /* synthetic */ lxr pc;

    public jn(lxr lxr2) {
        this.pc = lxr2;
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
            if (this.isSelected) {
                graphics.setColor(UIManager.getColor("Tree.selectionBackground"));
            } else {
                graphics.setColor(UIManager.getColor("Tree.textBackground"));
            }
            Dimension dimension = this.getPreferredSize();
            int n2 = 0;
            Icon icon = this.getIcon();
            if (icon != null) {
                n2 = icon.getIconWidth() + Math.max(0, this.getIconTextGap() - 1);
            }
            graphics.fillRect(n2, 0, dimension.width - 1 - n2, dimension.height);
            if (this.hasFocus) {
                graphics.setColor(UIManager.getColor("Tree.selectionBorderColor"));
                graphics.drawRect(n2, 0, dimension.width - 1 - n2, dimension.height - 1);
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

    public void setSelected(boolean bl2) {
        this.isSelected = bl2;
    }

    public void D(boolean bl2) {
        this.hasFocus = bl2;
    }
}

